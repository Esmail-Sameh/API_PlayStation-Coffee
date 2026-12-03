package com.systems.ps.servise;

import com.systems.ps.abstracts.SessionServise;
import com.systems.ps.dto.session.SessionDrinkCreate;
import com.systems.ps.dto.session.SessionStart;
import com.systems.ps.entities.Device;
import com.systems.ps.entities.Drink;
import com.systems.ps.entities.Session;
import com.systems.ps.entities.SessionDrink;
import com.systems.ps.enums.DeviceStatus;
import com.systems.ps.enums.PlayMode;
import com.systems.ps.enums.SessionStatus;
import com.systems.ps.repositpories.DeviceRepo;
import com.systems.ps.repositpories.DrinkRepo;
import com.systems.ps.repositpories.SessionDrinkRepo;
import com.systems.ps.repositpories.SessionRepo;
import com.systems.ps.shared.error.CustomResponseException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class SessionServiseImpl implements SessionServise {

    @Autowired
    private SessionRepo sessionRepo;
    @Autowired
    private DeviceRepo deviceRepo;
    @Autowired
    private DrinkRepo drinkRepo;
    @Autowired
    private SessionDrinkRepo sessionDrinkRepo;


    @Override
    public List<Session> getAllSessions() {
        return sessionRepo.findAll();
    }

    @Transactional
    public Session startSession(SessionStart sessionStart) {
        Device device = deviceRepo.findById(sessionStart.deviceId())
                .orElseThrow(() -> CustomResponseException
                        .ResourceNotFound("Device with id" + (sessionStart.deviceId()) + " not found"));

        if (device.getStatus() != DeviceStatus.AVAILABLE) {
            throw CustomResponseException.badRequest("This device is busy");

        }
        LocalDateTime now = LocalDateTime.now();

        device.setStatus(DeviceStatus.BUSY);
        Session session = new Session();
        session.setDevice(device);
        session.setStartTime(now);
        session.setPlayMode(sessionStart.playMode());
        deviceRepo.save(device);
        sessionRepo.save(session);
        return session;
    }

    @Transactional
    public Session switchPlayMode(UUID sessionId, PlayMode newMode) {
        Session session = getOpenSessionForUpdate(sessionId);

        if (session.getPlayMode().equals(newMode)) {
            throw CustomResponseException.badRequest("play mode is already (" + newMode + ")");
        }

        session.setPlayMode(newMode);
        sessionRepo.save(session);

        return session;
    }

    @Transactional
    public Session endSession(UUID sessionId) {
        Session session = getOpenSessionForUpdate(sessionId);
        LocalDateTime now = LocalDateTime.now();

        Device device = deviceRepo.findById(session.getDevice())
                .orElseThrow(() -> CustomResponseException
                        .ResourceNotFound("Device with id" + (session.getDevice()) + " not found"));

        session.setEndTime(now);
        session.setStatus(SessionStatus.CLOSED);
        device.setStatus(DeviceStatus.AVAILABLE);
        double hourePrice = priceFor(session.getPlayMode(), device);
        session.setTimeCost(calcTimeCost(session.getStartTime(), hourePrice));
        session.setTotalCost(session.getDrinkCost() + session.getTimeCost());
        deviceRepo.save(device);
        sessionRepo.save(session);

        return session;

    }

    public List<Session> getAllOpenSessions() {
        return sessionRepo.getAllOpenSessions();
    }

    @Transactional
    public Session addDrinkToSession(UUID sessionId, SessionDrinkCreate sessionDrinkCreate) {
        Session session = getOpenSessionForUpdate(sessionId);
        Drink drink = drinkRepo.findById(sessionDrinkCreate.drink())
                .orElseThrow(() -> CustomResponseException
                        .ResourceNotFound("Drink with id" + (sessionDrinkCreate.drink()) + " not found"));

        if (!drink.isActive()) {
            throw CustomResponseException.badRequest("This drink is not available");
        }

        SessionDrink sessionDrink = new SessionDrink();
        sessionDrink.setDrink(drink);
        sessionDrink.setSession(session);
        sessionDrink.setQuantity(sessionDrinkCreate.quantity());
        sessionDrink.setUnitPrice(drink.getPrice());
        sessionDrink.setCreatedAt(LocalDateTime.now());
        sessionDrinkRepo.save(sessionDrink);

        List<SessionDrink> sessionDrinks = sessionDrinkRepo.findBySessionId(session.getId());
        session.setDrinkCost(sumItems(sessionDrinks));
        sessionRepo.save(session);

        return session;
    }

    public double calcTimeCost(LocalDateTime startDate, double hourePrice) {
        long duration = Duration.between(startDate, LocalDateTime.now()).toMinutes();
        System.out.println(duration);
        return hourePrice * duration / 60;
    }


    /// //***** Helper *****/////

    private Session getOpenSessionForUpdate(UUID sessionId) {
        Session session = sessionRepo.findById(sessionId)
                .orElseThrow(() -> CustomResponseException
                        .ResourceNotFound("Session with id" + (sessionId) + " not found"));

        if (session.getStatus() != SessionStatus.OPEN)
            throw CustomResponseException.badRequest("session is not open");

        return session;
    }

    private double priceFor(PlayMode mode, Device device) {
        return mode == PlayMode.SINGLE ? device.getSinglePrice() : device.getMultiPrice();
    }

    private double sumItems(List<SessionDrink> sessionDrinks) {
        double sum = 0;
        for (SessionDrink sessionDrink : sessionDrinks) {
            sum += sessionDrink.getQuantity() * sessionDrink.getUnitPrice();
        }
        return sum;
    }
}
