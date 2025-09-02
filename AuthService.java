package quiz;

import java.util.HashMap;
import java.util.Map;

public class AuthService {
    private final Map<String, String> users = new HashMap<>();

    public AuthService() {
        // demo users (username -> password)
        users.put("alice", "alice123");
        users.put("bob", "bob123");
    }

    public boolean register(String username, String password) {
        if (username == null || username.isBlank() || password == null || password.isBlank()) return false;
        if (users.containsKey(username)) return false;
        users.put(username, password);
        return true;
    }

    public User login(String username, String password) {
        String stored = users.get(username);
        if (stored != null && stored.equals(password)) {
            return new User(username);
        }
        return null;
    }
}
