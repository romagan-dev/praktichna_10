package repository;

import model.Note;  // ← ДОдай цей імпорт
import java.util.*;

public class NoteRepository {
    private final Map<Integer, Note> storage = new HashMap<>();
    private int nextId = 1;

    public Note save(Note note) {
        storage.put(note.getId(), note);
        return note;
    }

    public Optional<Note> findById(int id) {
        return Optional.ofNullable(storage.get(id));
    }

    public List<Note> findAll() {
        return new ArrayList<>(storage.values());
    }

    public List<Note> findByOwnerId(int ownerId) {
        return storage.values().stream()
              .filter(n -> n.getOwnerId() == ownerId)
              .toList();
    }

    public void deleteById(int id) {
        storage.remove(id);
    }

    public int generateId() {
        return nextId++;
    }
}