package service;

import java.util.Optional;
import model.User;
import model.Role;
import repository.UserRepository;
public class AuthenticationService {

    private final UserRepository userRepository;
    private final UserValidationService userValidationService;

    // Поточний залогінений користувач (спрощена сесія)
    private User currentUser;

    public AuthenticationService(UserRepository userRepository,
          UserValidationService userValidationService) {
        this.userRepository = userRepository;
        this.userValidationService = userValidationService;
    }

    /**
     * Реєстрація нового користувача.
     */
    public User register(String username, String email, String password) {
        userValidationService.validateUsername(username);
        userValidationService.validateEmail(email);
        userValidationService.validatePassword(password);

        if (userRepository.findByUsername(username).isPresent()) {
            throw new IllegalArgumentException("Username '" + username + "' is already taken.");
        }
        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException("Email '" + email + "' is already registered.");
        }

        int id = userRepository.generateId();
        User newUser = new User(id, username, email, password, Role.USER);
        userRepository.save(newUser);

        System.out.println("User registered: " + newUser);
        return newUser;
    }

    /**
     * Вхід (автентифікація) за іменем користувача та паролем.
     */
    public User login(String username, String password) {
        Optional<User> userOpt = userRepository.findByUsername(username);

        if (userOpt.isEmpty()) {
            throw new IllegalArgumentException("User not found: " + username);
        }

        User user = userOpt.get();

        if (!user.getPassword().equals(password)) {
            throw new IllegalArgumentException("Incorrect password.");
        }

        this.currentUser = user;
        System.out.println("Login successful: " + user);
        return user;
    }

    /**
     * Вихід із системи.
     */
    public void logout() {
        if (currentUser != null) {
            System.out.println("User logged out: " + currentUser.getUsername());
            currentUser = null;
        }
    }

    /**
     * Повертає поточного користувача або кидає виняток, якщо не залогінений.
     */
    public User getCurrentUser() {
        if (currentUser == null) {
            throw new IllegalStateException("No user is currently logged in.");
        }
        return currentUser;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }
}