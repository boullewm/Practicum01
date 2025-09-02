import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class PersonReader {
    public static void main(String[] args) {
        System.out.println("=== Person Reader ===");

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Person Data File");

        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            Path file = chooser.getSelectedFile().toPath();
            ArrayList<String> lines = new ArrayList<>();

            try (BufferedReader reader = Files.newBufferedReader(file)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    lines.add(line);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }


            System.out.printf("%-8s %-12s %-12s %-6s %-5s%n",
                    "ID#", "Firstname", "Lastname", "Title", "YOB");
            System.out.println("====================================================");

            for (String rec : lines) {
                String[] parts = rec.split(",\\s*");
                System.out.printf("%-8s %-12s %-12s %-6s %-5s%n",
                        parts[0], parts[1], parts[2], parts[3], parts[4]);
            }
        } else {
            System.out.println("No file selected. Exiting...");
        }
    }
}

