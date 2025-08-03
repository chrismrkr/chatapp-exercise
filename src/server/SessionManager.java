package server;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SessionManager {
    private final List<Session> sessionStorage = new ArrayList<>();
    private final Map<Session, String> usernameStorage = new HashMap<>();

    public SessionManager() {
    }

    public void addSession(Session session) {
        this.sessionStorage.add(session);
    }

    public void setUserName(String name, Session session) {
        this.usernameStorage.put(session, name);
    }

    public void sendMessage(String message, Session session) {
        session.sendMessage(message);
    }
    public void broadcast(String message) {
        this.sessionStorage.forEach(session -> session.sendMessage(message));
    }

    public String findAllUserNames() {
        return String.join(", ", this.usernameStorage.values());
    }
}
