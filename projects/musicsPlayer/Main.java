package projects.musicsPlayer;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Main {
  public static void main(String[] args) {
    // How to Play audio with java (.wav, .au, .aiff)

    String filePath = "projects\\musicsPlayer\\blue-in.wav";

    File file = new File(filePath);
    try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(file);
        Scanner scan = new Scanner(System.in)) {
      Clip clip = AudioSystem.getClip(); // A clip is like a music or sound player. It allows you to load audio
                                         // file And then play, pause, stop, or reset the audio. It gives u some
                                         // control
      clip.open(audioStream);

      String response = "";
      while (!response.equals("Q")) {
        System.out.println("P = Play");
        System.out.println("S = Stop/Pause");
        System.out.println("R = Reset");
        System.out.println("Q = Quit");
        System.out.print("Enter your choice: ");
        response = scan.next().toUpperCase();

        switch(response) {
          case "P" -> clip.start();
          case "S" -> clip.stop();
          case "R" -> clip.setMicrosecondPosition(0);
          case "Q" -> clip.close();
          default -> System.out.println("Invalid Choice.");
        }
      }
    } catch (FileNotFoundException e) {
      System.out.println("File not found.");
    } catch (UnsupportedAudioFileException e) {
      System.out.println("Audio file is not supported.");
    } catch (LineUnavailableException e) {
      System.out.println("Unable to access audio resource");
    } catch (IOException e) {
      System.out.println("Something ain't right.");
    } finally {
      System.out.println("Good bye.");
    }
  }
}
