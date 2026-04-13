package service;

public class NoteValidationService {

    public void validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Note title cannot be empty.");
        }
        if (title.length() > 100) {
            throw new IllegalArgumentException("Note title must not exceed 100 characters.");
        }
    }

    public void validateContent(String content) {
        if (content == null || content.isBlank()) {
            throw new IllegalArgumentException("Note content cannot be empty.");
        }
        if (content.length() > 5000) {
            throw new IllegalArgumentException("Note content must not exceed 5000 characters.");
        }
    }
}