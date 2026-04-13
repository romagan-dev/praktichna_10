package service;
import model.Note;
import model.User;
import model.Role;

public class NoteAccessValidationService {

    /**
     * Перевіряє, чи має користувач право читати нотатку.
     * ADMIN може читати будь-яку нотатку, USER — лише свою.
     */
    public void validateReadAccess(User user, Note note) {
        if (user.getRole() == Role.ADMIN || user.getRole() == Role.MODERATOR) {
            return; // повний доступ
        }
        if (note.getOwnerId() != user.getId()) {
            throw new SecurityException("Access denied: you can only read your own notes.");
        }
    }

    /**
     * Перевіряє, чи має користувач право редагувати нотатку.
     * Тільки власник або ADMIN можуть редагувати.
     */
    public void validateWriteAccess(User user, Note note) {
        if (user.getRole() == Role.ADMIN) {
            return;
        }
        if (note.getOwnerId() != user.getId()) {
            throw new SecurityException("Access denied: you can only edit your own notes.");
        }
    }

    /**
     * Перевіряє, чи має користувач право видаляти нотатку.
     */
    public void validateDeleteAccess(User user, Note note) {
        if (user.getRole() == Role.ADMIN) {
            return;
        }
        if (note.getOwnerId() != user.getId()) {
            throw new SecurityException("Access denied: you can only delete your own notes.");
        }
    }
}