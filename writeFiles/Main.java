package writeFiles;

import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        // FileWritter = Good for small or medium-sized text files.
        // BufferedWritter = Better performance for large amounts of text .
        // PrintWriter = Best for structured data, like reports or logs.
        // FileOutputStream = Best for binary files (e.g. images, audio files)

        String filePath = "D:\\Coding\\Learning\\java\\tes.txt";
        String textContent = """
                    Daun yang jatuh tak pernak membenci angin.
                    Dia membiarkan dirinya jatuh begitu saja.
                    Tak melawan.
                    Mengikhlaskan semuanya.

                    ~Tere Liye~
                """;

        try (FileWriter tulisan = new FileWriter(filePath)) {
            tulisan.write(textContent);
            System.out.println("File has been written!");
        } catch (FileNotFoundException e) {
            System.out.println("Could not find file location!");
        } catch (IOException e) {
            System.out.println("Could not write file");
        }
    }
}
