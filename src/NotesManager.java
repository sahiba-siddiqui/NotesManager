import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class NotesManager {

    private static final String NOTES_FILE = "notes.txt";

    public static void main(String[] args) {
        ensureFileExists();

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n--- Notes Manager ---");
            System.out.println("1. Add note");
            System.out.println("2. View notes");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Enter your note: ");
                    String note = sc.nextLine();
                    addNote(note);
                    break;
                case "2":
                    viewNotes();
                    break;
                case "3":
                    System.out.println("Exiting program...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void ensureFileExists() {
        try {
            File f = new File(NOTES_FILE);
            if (!f.exists()) {
                f.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }
    }

    private static void addNote(String note) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(NOTES_FILE, true))) {
            String ts = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            bw.write(ts + " - " + note);
            bw.newLine();
            System.out.println("Note saved.");
        } catch (IOException e) {
            System.out.println("Could not save note: " + e.getMessage());
        }
    }

    private static void viewNotes() {
        try (BufferedReader br = new BufferedReader(new FileReader(NOTES_FILE))) {
            String line;
            int i = 1;
            System.out.println("\n--- Saved Notes ---");
            while ((line = br.readLine()) != null) {
                System.out.println(i++ + ". " + line);
            }
            if (i == 1) {
                System.out.println("No notes found.");
            }
        } catch (IOException e) {
            System.out.println("Could not read notes: " + e.getMessage());
        }
    }
}
