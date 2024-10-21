package com.restserver;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.core.WorkoutSession;

@Service
public class WorkoutSessionService {

    private final Map<String, List<WorkoutSession>> userSessions = new ConcurrentHashMap<>();

    // Get all sessions for a user
    public List<WorkoutSession> getAllSessions(String username) {
        return userSessions.getOrDefault(username, new ArrayList<>());
    }

    // Get a session by name
    public WorkoutSession getSessionByName(String username, String sessionName) {
        List<WorkoutSession> sessions = userSessions.get(username);
        if (sessions != null) {
            for (WorkoutSession session : sessions) {
                if (session.getName().equals(sessionName)) {
                    return session;
                }
            }
        }
        return null;
    }

    // Add a new session
    public boolean addSession(String username, WorkoutSession session) {
        userSessions.putIfAbsent(username, new ArrayList<>());
        List<WorkoutSession> sessions = userSessions.get(username);

        for (WorkoutSession existingSession : sessions) {
            if (existingSession.getName().equals(session.getName())) {
                return false; // Duplicate session name    ??? Mulig denne kan lage feil, sjekker om navnet på en økt er lik
            }
        }

        sessions.add(session);
        return true;
    }

    // Update a session
    public boolean updateSession(String username, String sessionName, WorkoutSession updatedSession) {
        List<WorkoutSession> sessions = userSessions.get(username);
        if (sessions != null) {
            for (int i = 0; i < sessions.size(); i++) {
                if (sessions.get(i).getName().equals(sessionName)) {
                    sessions.set(i, updatedSession);
                    return true;
                }
            }
        }
        return false; // Session not found
    }

    // Delete a session
    public boolean deleteSession(String username, String sessionName) {
        List<WorkoutSession> sessions = userSessions.get(username);
        if (sessions != null) {
            return sessions.removeIf(s -> s.getName().equals(sessionName));
        }
        return false; // User or session not found
    }
}
