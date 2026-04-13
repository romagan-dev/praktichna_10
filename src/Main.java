import model.Note;
import model.User;
import repository.NoteRepository;
import repository.UserRepository;
import service.AuthenticationService;
import service.NoteAccessValidationService;
import service.NoteService;
import service.NoteValidationService;
import service.UserValidationService;

public class Main {
    public static void main(String[] args) {

        // --- Ініціалізація репозиторіїв ---
        UserRepository userRepository = new UserRepository();
        NoteRepository noteRepository = new NoteRepository();

        // --- Ініціалізація сервісів валідації ---
        UserValidationService userValidationService = new UserValidationService();
        NoteValidationService noteValidationService = new NoteValidationService();
        NoteAccessValidationService noteAccessValidationService = new NoteAccessValidationService();

        // --- Ініціалізація сервісного шару ---
        AuthenticationService authService =
              new AuthenticationService(userRepository, userValidationService);

        NoteService noteService =
              new NoteService(noteRepository, noteValidationService, noteAccessValidationService);

        // ==========================================
        // 1. Реєстрація та вхід
        // ==========================================
        System.out.println("=== РЕЄСТРАЦІЯ ===");
        authService.register("alice", "alice@example.com", "pass123");
        authService.register("bob", "bob@example.com", "qwerty");

        System.out.println("\n=== ВХІД ===");
        User alice = authService.login("alice", "pass123");

        // ==========================================
        // 2. Робота з нотатками
        // ==========================================
        System.out.println("\n=== СТВОРЕННЯ НОТАТОК ===");
        Note n1 = noteService.create(alice, "Shopping list", "Milk, Bread, Eggs");
        Note n2 = noteService.create(alice, "Meeting notes", "Discuss sprint goals");

        System.out.println("\n=== МОЇ НОТАТКИ ===");
        noteService.getAllForUser(alice).forEach(System.out::println);

        System.out.println("\n=== ОНОВЛЕННЯ НОТАТКИ ===");
        noteService.update(alice, n1.getId(), "Shopping list (updated)", "Milk, Bread, Eggs, Butter");

        System.out.println("\n=== ВИДАЛЕННЯ НОТАТКИ ===");
        noteService.delete(alice, n2.getId());

        // ==========================================
        // 3. Перевірка авторизації (спроба bob читати нотатку alice)
        // ==========================================
        System.out.println("\n=== ТЕСТ АВТОРИЗАЦІЇ ===");
        authService.logout();
        User bob = authService.login("bob", "qwerty");

        try {
            noteService.getById(bob, n1.getId()); // ❌ має викинути виняток
        } catch (SecurityException e) {
            System.out.println("SecurityException: " + e.getMessage());
        }

        // ==========================================
        // 4. Тест валідації
        // ==========================================
        System.out.println("\n=== ТЕСТ ВАЛІДАЦІЇ ===");
        try {
            authService.register("x", "bad-email", "123"); // ❌ невірні дані
        } catch (IllegalArgumentException e) {
            System.out.println("Validation error: " + e.getMessage());
        }

        System.out.println("\nДемонстрацію завершено.");
    }
}