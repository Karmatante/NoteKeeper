package se.iths.katharina.notekeeper.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import se.iths.katharina.notekeeper.model.Note;

public interface NoteRepository extends MongoRepository<Note, String> {
}
