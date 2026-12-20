package readFiles;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class Main {
    public static void main(String[] args) {
        // How to read a file using Java: three popular options

        // BufferedReader + FileReader = Best for reading text files line by line .
        // FileInputStream = Best for binary files(e.g. images, audio files).
        // RandomAccessFile = Best for read/write Specific portions of a large file


        // This one below is BufferedReader + FileReader. 
        String filePath = "C:\\Users\\SYAIHAN\\OneDrive\\Desktop\\text.txt";

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not locate file");
        } catch (Exception e) {
            System.out.println("Something ain't right.");
        }
    }
}
