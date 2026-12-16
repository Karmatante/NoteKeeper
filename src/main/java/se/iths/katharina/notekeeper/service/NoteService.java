package se.iths.katharina.notekeeper.service;

import org.springframework.stereotype.Service;
import se.iths.katharina.notekeeper.model.Note;
import se.iths.katharina.notekeeper.repository.NoteRepository;

import java.util.List;
import java.util.Optional;

@Service
public class NoteService {
    private final NoteRepository noteRepository;

    public NoteService(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    private void validateNote(String title, Integer priority) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Anteckningen måste ha en titel.");
        }
        if (priority != null && (priority < 1 || priority > 3)) {
            throw new IllegalArgumentException("Prioriteten måste vara mellan 1 och 3.");
        }
    }

    public void createNote(String title, String content, Boolean archived, Integer priority) {
        validateNote(title, priority);
        Note note = new Note(title);
        note.setContent(content);
        note.setArchived(archived);
        note.setPriority(priority);
        noteRepository.save(note);
    }

    public List<Note> findAll() {
        return noteRepository.findAll();
    }

    public void updateNote(String id, String title, String content, Boolean archived, Integer priority) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Id måste anges.");
        }
        validateNote(title, priority);
        Optional<Note> result = noteRepository.findById(id);
        if (result.isPresent()) {
            Note note = result.get();
            note.setTitle(title);
            note.setContent(content);
            note.setArchived(archived);
            note.setPriority(priority);
            noteRepository.save(note);
        } else {
            throw new IllegalArgumentException("Ingen anteckning finns med angivet id.");
        }
    }

    public void deleteNote(String id) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Id måste anges.");
        }
        Optional<Note> result = noteRepository.findById(id);
        if (result.isPresent()) {
            noteRepository.deleteById(id);
        } else {
            throw new IllegalArgumentException("Ingen anteckning finns med angivet id.");
        }
    }

}

