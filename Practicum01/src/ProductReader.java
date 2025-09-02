import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;

public class ProductReader {
    public static void main(String[] args) {
        System.out.println("=== Product Reader ===");

        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Select Product Data File");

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


            System.out.printf("%-8s %-15s %-30s %-10s%n",
                    "ID#", "Name", "Description", "Cost");
            System.out.println("===============================================================");

            for (String rec : lines) {
                String[] parts = rec.split(",\\s*");
                System.out.printf("%-8s %-15s %-30s $%-10s%n",
                        parts[0], parts[1], parts[2], parts[3]);
            }
        } else {
            System.out.println("No file selected. Exiting...");
        }
    }
}

