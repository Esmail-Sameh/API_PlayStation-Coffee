package com.systems.ps.abstracts;

import com.systems.ps.dto.session.SessionDrinkCreate;
import com.systems.ps.dto.session.SessionStart;
import com.systems.ps.entities.Session;
import com.systems.ps.enums.PlayMode;

import java.util.List;
import java.util.UUID;

public interface SessionServise {

    public List<Session> getAllSessions();

    public Session startSession(SessionStart sessionStart);

    public Session switchPlayMode(UUID sessionId, PlayMode playMode);

    public Session endSession(UUID sessionId);

    public List<Session> getAllOpenSessions();

    public Session addDrinkToSession(UUID sessionId, SessionDrinkCreate sessionDrinkCreate);


}
