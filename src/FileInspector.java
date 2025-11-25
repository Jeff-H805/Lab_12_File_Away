import javax.swing.*;
import java.io.*;

public class FileInspector {
    public static void main(String[] args) {
        // JFileChooser opens in src directory
        JFileChooser chooser = new JFileChooser("src");
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            System.out.println("Contents of the file:\n");

            try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                    lineCount++;

                    // Count words
                    String[] words = line.trim().split("\\s+");
                    if (!line.trim().isEmpty()) {
                        wordCount += words.length;
                    }

                    // Count characters
                    charCount += line.length();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }

            // Summary report
            System.out.println("\n--- File Summary Report ---");
            System.out.println("File name: " + file.getName());
            System.out.println("Number of lines: " + lineCount);
            System.out.println("Number of words: " + wordCount);
            System.out.println("Number of characters: " + charCount);
        } else {
            System.out.println("No file selected.");
        }
    }
}