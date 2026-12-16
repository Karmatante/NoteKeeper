package se.iths.katharina.notekeeper;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.katharina.notekeeper.model.Note;
import se.iths.katharina.notekeeper.service.NoteService;

import java.util.List;

@SpringBootApplication
public class NoteKeeperApplication implements CommandLineRunner {

    private final NoteService noteService;

    public NoteKeeperApplication(NoteService noteService) {
        this.noteService = noteService;
    }

    public static void main(String[] args) {
        SpringApplication.run(NoteKeeperApplication.class, args);
    }

    @Override
    public void run(String... args) {

        try {
            // CREATE
            IO.println("\n--- Skapa anteckningar ---");

            noteService.createNote("Handlingslista", null, null, null);
            noteService.createNote("MongoDB", "Träna på sökningar", null, 2);
            noteService.createNote("Kursmaterial", "Läs om service-lagret", false, 1);

            IO.println("Anteckningarna har skapats.");

            // READ
            IO.println("\n--- Visa alla anteckningar ---");

            List<Note> notes = noteService.findAll();

            for (Note note : notes) {
                IO.println(note);
            }

            // UPDATE
            IO.println("\n--- Uppdatera anteckning ---");

            IO.println("Ange id:");
            String id = IO.readln();

            noteService.updateNote(id, "Ny titel", "Nytt innehåll", true, 3);

            IO.println("Anteckningen har uppdaterats.");

            notes = noteService.findAll();

            for (Note note : notes) {
                IO.println(note);
            }

            // DELETE
            IO.println("\n--- Ta bort anteckning ---");

            noteService.deleteNote(id);

            IO.println("Anteckningen har tagits bort.");

            notes = noteService.findAll();

            for (Note note : notes) {
                IO.println(note);
            }

        } catch (IllegalArgumentException e) {
            IO.println("Fel: " + e.getMessage());
        }
    }
}