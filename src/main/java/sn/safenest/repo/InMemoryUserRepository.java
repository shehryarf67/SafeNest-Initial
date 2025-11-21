package sn.safenest.repo;

import sn.safenest.model.User;

import java.util.HashMap;
import java.util.Map;

public class InMemoryUserRepository implements UserRepository {

    private final Map<String, User> usersByEmail = new HashMap<>();

    public InMemoryUserRepository() {
        // Seed some demo users for testing
        save(new User(1, "admin@safenest.com", "admin123", "ADMIN"));
        save(new User(2, "user@safenest.com", "user123", "HOMEOWNER"));
    }

    @Override
    public User findByEmail(String email) {
        return usersByEmail.get(email);
    }

    @Override
    public void save(User user) {
        usersByEmail.put(user.getEmail(), user);
    }
}
