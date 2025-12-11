package project1;

import java.io.*;
import java.util.List;
import java.util.ArrayList;

public class ProgressManager {
    private static String getProgressFile(String name) {
        return "progress_" + name + ".txt";
    }

    public static void saveProgress(String name, int index, int correctGuesses, List<Integer> did) {
        String fileName = getProgressFile(name);
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            writer.println(index);
            writer.println(correctGuesses);
            // Save did list as comma-separated string
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < did.size(); i++) {
                sb.append(did.get(i));
                if (i < did.size() - 1) sb.append(",");
            }
            writer.println(sb.toString());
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

    public static List<Integer> loadDid(String name) {
        String fileName = getProgressFile(name);
        List<Integer> did = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            reader.readLine(); // skip index
            reader.readLine(); // skip correctGuesses
            String didLine = reader.readLine();
            if (didLine != null && !didLine.trim().isEmpty()) {
                String[] ids = didLine.split(",");
                for (String id : ids) {
                    did.add(Integer.parseInt(id.trim()));
                }
            }
        } catch (IOException | NumberFormatException e) {
            // Return empty list if error
        }
        return did;
    }

    public static void resetProgress(String name) {
        saveProgress(name, 0, 0, new ArrayList<>());
    }

    public static boolean hasProgress(String name) {
        String fileName = getProgressFile(name);
        File file = new File(fileName);
        return file.exists() && file.length() > 0;
    }
}
