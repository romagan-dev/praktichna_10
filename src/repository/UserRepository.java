package repository;

import model.User;  // ← ДОдай цей імпорт
import java.util.*;

public class UserRepository {
    private final Map<Integer, User> storage = new HashMap<>();
    private int nextId = 1;

    public User save(User user) {
        storage.put(user.getId(), user);
        return user;
    }

    public Optional<User> findById(int id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Optional<User> findByUsername(String username) {
        return storage.values().stream()
              .filter(u -> u.getUsername().equals(username))
              .findFirst();
    }

    public Optional<User> findByEmail(String email) {
        return storage.values().stream()
              .filter(u -> u.getEmail().equals(email))
              .findFirst();
    }

    public List<User> findAll() {
        return new ArrayList<>(storage.values());
    }

    public void deleteById(int id) {
        storage.remove(id);
    }

    public int generateId() {
        return nextId++;
    }
}