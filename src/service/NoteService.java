package service;

import java.util.List;
import java.util.Optional;
import model.Note;
import model.User;
import model.Role;
import repository.NoteRepository;

public class NoteService {

    private final NoteRepository noteRepository;
    private final NoteValidationService noteValidationService;
    private final NoteAccessValidationService noteAccessValidationService;

    public NoteService(NoteRepository noteRepository,
          NoteValidationService noteValidationService,
          NoteAccessValidationService noteAccessValidationService) {
        this.noteRepository = noteRepository;
        this.noteValidationService = noteValidationService;
        this.noteAccessValidationService = noteAccessValidationService;
    }

    public Note create(User currentUser, String title, String content) {
        noteValidationService.validateTitle(title);
        noteValidationService.validateContent(content);

        int id = noteRepository.generateId();
        Note note = new Note(id, title, content, currentUser.getId());
        noteRepository.save(note);

        System.out.println("Note created: " + note);
        return note;
    }

    public Note getById(User currentUser, int noteId) {
        Note note = findOrThrow(noteId);
        noteAccessValidationService.validateReadAccess(currentUser, note);
        return note;
    }

    public List<Note> getAllForUser(User currentUser) {
        if (currentUser.getRole() == Role.ADMIN) {
            return noteRepository.findAll();
        }
        return noteRepository.findByOwnerId(currentUser.getId());
    }

    public Note update(User currentUser, int noteId, String newTitle, String newContent) {
        noteValidationService.validateTitle(newTitle);
        noteValidationService.validateContent(newContent);

        Note note = findOrThrow(noteId);
        noteAccessValidationService.validateWriteAccess(currentUser, note);

        note.setTitle(newTitle);
        note.setContent(newContent);
        noteRepository.save(note);

        System.out.println("Note updated: " + note);
        return note;
    }

    public void delete(User currentUser, int noteId) {
        Note note = findOrThrow(noteId);
        noteAccessValidationService.validateDeleteAccess(currentUser, note);
        noteRepository.deleteById(noteId);
        System.out.println("Note deleted: id=" + noteId);
    }

    private Note findOrThrow(int noteId) {
        return noteRepository.findById(noteId)
              .orElseThrow(() -> new IllegalArgumentException("Note not found: id=" + noteId));
    }
}
