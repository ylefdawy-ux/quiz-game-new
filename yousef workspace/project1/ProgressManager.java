package project1;

import java.io.*;

public class ProgressManager {
    private static String getProgressFile(String name) {
        return "progress_" + name + ".txt";
    }

    public static void saveProgress(String name, int index, int correctGuesses) {
        String fileName = getProgressFile(name);
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println(index);
            writer.println(correctGuesses);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static int[] loadProgress(String name) {
        String fileName = getProgressFile(name);
        int[] progress = new int[2]; // index, correctGuesses
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            progress[0] = Integer.parseInt(reader.readLine());
            progress[1] = Integer.parseInt(reader.readLine());
        } catch (IOException | NumberFormatException e) {
            progress[0] = 0; // default to start
            progress[1] = 0;
        }
        return progress;
    }

    public static void resetProgress(String name) {
        saveProgress(name, 0, 0);
    }

    public static boolean hasProgress(String name) {
        String fileName = getProgressFile(name);
        File file = new File(fileName);
        return file.exists() && file.length() > 0;
    }
}
