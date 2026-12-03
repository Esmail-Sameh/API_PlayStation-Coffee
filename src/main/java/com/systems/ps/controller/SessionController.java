package com.systems.ps.controller;

import com.systems.ps.abstracts.SessionServise;
import com.systems.ps.dto.session.PlayModeRequest;
import com.systems.ps.dto.session.SessionDrinkCreate;
import com.systems.ps.dto.session.SessionStart;
import com.systems.ps.entities.Session;
import com.systems.ps.shared.error.GlobalResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping("/api/v1/session")
@RestController
public class SessionController {

    @Autowired
    private SessionServise sessionServise;

    @GetMapping
    public ResponseEntity<GlobalResponse<List<Session>>> getAllSessions() {
        List<Session> sessions = sessionServise.getAllSessions();
        return new ResponseEntity<>(new GlobalResponse<>(sessions), HttpStatus.OK);
    }

    @PostMapping("/start")
    public ResponseEntity<GlobalResponse<Session>> startSession(
            @RequestBody @Valid SessionStart sessionStart
    ) {
        Session s = sessionServise.startSession(sessionStart);
        return new ResponseEntity<>(new GlobalResponse<>(s), HttpStatus.CREATED);
    }

    @PatchMapping("/{sessionId}")
    public ResponseEntity<GlobalResponse<Session>> switchPlayMode(
            @PathVariable @Valid UUID sessionId,
            @RequestBody @Valid PlayModeRequest newMode
    ) {
        Session session = sessionServise.switchPlayMode(sessionId, newMode.playMode());
        return new ResponseEntity<>(new GlobalResponse<>(session), HttpStatus.OK);
    }

    @PostMapping("/{sessionId}/end")
    public ResponseEntity<GlobalResponse<Session>> endSession(
            @PathVariable @Valid UUID sessionId
    ) {
        Session session = sessionServise.endSession(sessionId);
        return new ResponseEntity<>(new GlobalResponse<>(session), HttpStatus.CREATED);
    }

    @GetMapping("/open")
    public ResponseEntity<GlobalResponse<List<Session>>> getOpenSession() {
        List<Session> sessions = sessionServise.getAllOpenSessions();
        return new ResponseEntity<>(new GlobalResponse<>(sessions), HttpStatus.OK);
    }

    @PostMapping("/{sessionId}/drink")
    public ResponseEntity<GlobalResponse<Session>> addDrinkToSession(
            @PathVariable UUID sessionId,
            @RequestBody @Valid SessionDrinkCreate sessionDrinkCreate
    ) {
        Session session = sessionServise.addDrinkToSession(sessionId, sessionDrinkCreate);
        return new ResponseEntity<>(new GlobalResponse<>(session), HttpStatus.OK);

    }


}
