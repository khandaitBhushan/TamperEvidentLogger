import java.io.*;
import java.security.MessageDigest;
import java.util.*;

public class LoggerSystem {

    private static final String FILE_NAME = "logs.txt";

    // SHA-256 Hash Function
    public static String generateHash(String data) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = md.digest(data.getBytes());
            StringBuilder hex = new StringBuilder();

            for (byte b : hashBytes) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Get last hash from file
    public static String getLastHash() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line, lastLine = "";
            while ((line = br.readLine()) != null) {
                lastLine = line;
            }

            if (lastLine.isEmpty()) return "0";

            String[] parts = lastLine.split("\\|");
            return parts[5]; // currentHash
        } catch (IOException e) {
            return "0";
        }
    }

    // Count existing logs
    public static int getNextId() {
        int count = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            while (br.readLine() != null) count++;
        } catch (IOException e) {
            return 1;
        }
        return count + 1;
    }

    // Add new log
    public static void addLog(String eventType, String description) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {

            int id = getNextId();
            String prevHash = getLastHash();

            LogEntry log = new LogEntry(id, eventType, description, prevHash);
            String currentHash = generateHash(log.getData());

            log.currentHash = currentHash;

            String record = id + "|" + log.timestamp + "|" + eventType + "|" +
                    description + "|" + prevHash + "|" + currentHash;

            bw.write(record);
            bw.newLine();

            System.out.println("Log Added Successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Verify logs
    public static void verifyLogs() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            String prevHash = "0";
            int lineNumber = 1;

            while ((line = br.readLine()) != null) {

                String[] parts = line.split("\\|");

                int id = Integer.parseInt(parts[0]);
                String timestamp = parts[1];
                String eventType = parts[2];
                String description = parts[3];
                String storedPrevHash = parts[4];
                String storedHash = parts[5];

                String data = id + timestamp + eventType + description + storedPrevHash;
                String recalculatedHash = generateHash(data);

                // Check chain integrity
                if (!storedPrevHash.equals(prevHash)) {
                    System.out.println("Tampering detected at log " + lineNumber + " (chain broken)");
                    return;
                }

                // Check hash integrity
                if (!storedHash.equals(recalculatedHash)) {
                    System.out.println("Tampering detected at log " + lineNumber + " (data modified)");
                    return;
                }

                prevHash = storedHash;
                lineNumber++;
            }

            System.out.println("All logs are valid. No tampering detected.");

        } catch (IOException e) {
            System.out.println("No logs found.");
        }
    }
}