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
        // Utan programargument: skapa tre anteckningar och visa alla.
        String command = args.length == 0 ? "create" : args[0];

        try {
            switch (command) {
                case "create" -> {
                    noteService.createNote("Handlingslista", null, null, null);
                    noteService.createNote("Repetera MongoDB", "Träna på sökningar.", null, 2);
                    noteService.createNote("Läs kursmaterialet", "Läs igenom service-lagret.", false, 1);
                    printNotes();
                }
                case "list" -> printNotes();
                case "update" -> {
                    noteService.updateNote(readId(args), "Uppdaterad anteckning", null, true, 3);
                    IO.println("Anteckningen har uppdaterats.");
                    printNotes();
                }
                case "delete" -> {
                    noteService.deleteNote(readId(args));
                    IO.println("Anteckningen har tagits bort.");
                    printNotes();
                }
                case "test-title" -> noteService.createNote("", null, null, 2);
                case "test-priority" -> noteService.createNote("Test", null, null, 5);
                case "test-id" -> noteService.updateNote("", "Test", null, null, 2);
                default -> IO.println("Okänt kommando. Se README.md för tillgängliga programargument.");
            }
        } catch (IllegalArgumentException e) {
            IO.println("Fel: " + e.getMessage());
        }
    }

    private String readId(String[] args) {
        if (args.length != 2 || args[1].isBlank()) {
            throw new IllegalArgumentException("Ange ett id som programargument efter kommandot.");
        }
        return args[1];
    }

    private void printNotes() {
        List<Note> notes = noteService.findAll();
        for (Note note : notes) {
            IO.println(note);
        }
    }
}
