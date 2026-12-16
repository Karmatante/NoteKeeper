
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

        boolean running = true;

        while (running) {

            printMenu();

            String choice = IO.readln();

            try {
                switch (choice) {
                    case "1" -> createNote();
                    case "2" -> showNotes();
                    case "3" -> updateNote();
                    case "4" -> deleteNote();
                    case "0" -> running = false;
                    default -> IO.println("Ogiltigt val.");
                }
            } catch (IllegalArgumentException e) {
                IO.println("Fel: " + e.getMessage());
            }
        }

        IO.println("Programmet avslutas.");
    }

    private void printMenu() {
        IO.println("\n--- NoteKeeper ---");
        IO.println("1. Skapa anteckning");
        IO.println("2. Visa alla anteckningar");
        IO.println("3. Uppdatera anteckning");
        IO.println("4. Ta bort anteckning");
        IO.println("0. Avsluta");
        IO.println("\nAnge ditt val:");
    }

    // CREATE
    private void createNote() {
        IO.println("\n--- Skapa anteckning ---");

        IO.println("Ange titel:");
        String title = IO.readln();

        String content = readContent();
        Boolean archived = readArchived();
        Integer priority = readPriority();

        noteService.createNote(title, content, archived, priority);

        IO.println("Anteckningen har skapats.");
    }

    // READ
    private void showNotes() {
        IO.println("\n--- Alla anteckningar ---");

        List<Note> notes = noteService.findAll();

        if (notes.isEmpty()) {
            IO.println("Det finns inga anteckningar.");
        } else {
            for (Note note : notes) {
                IO.println(note);
            }
        }
    }

    // UPDATE
    private void updateNote() {
        showNotes();

        IO.println("\n--- Uppdatera anteckning ---");

        IO.println("Ange id:");
        String id = IO.readln();

        IO.println("Ange ny titel:");
        String title = IO.readln();

        String content = readContent();
        Boolean archived = readArchived();
        Integer priority = readPriority();

        noteService.updateNote(id, title, content, archived, priority);

        IO.println("Anteckningen har uppdaterats.");
    }

    // DELETE
    private void deleteNote() {
        showNotes();

        IO.println("\n--- Ta bort anteckning ---");

        IO.println("Ange id:");
        String id = IO.readln();

        noteService.deleteNote(id);

        IO.println("Anteckningen har tagits bort.");
    }

    // Valfritt innehåll
    private String readContent() {
        IO.println("Ange innehåll (Enter för inget innehåll):");
        String content = IO.readln();

        if (content.isBlank()) {
            return null;
        }

        return content;
    }

    // Valfri arkiveringsstatus
    private Boolean readArchived() {
        IO.println("Arkiverad? (ja/nej eller Enter):");
        String input = IO.readln();

        if (input.isBlank()) {
            return null;
        }

        if (input.equalsIgnoreCase("ja")) {
            return true;
        }

        if (input.equalsIgnoreCase("nej")) {
            return false;
        }

        throw new IllegalArgumentException("Ange ja eller nej.");
    }

    // Valfri prioritet
    private Integer readPriority() {
        IO.println("Ange prioritet (1-3 eller Enter):");
        String input = IO.readln();

        if (input.isBlank()) {
            return null;
        }

        return Integer.parseInt(input);
    }
}
