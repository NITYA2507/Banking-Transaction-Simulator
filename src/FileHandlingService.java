
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class FileHandlingService {

    // CHARACTER STREAM: Write transaction report
    public void writeTextFile(String fileName, String content) {

        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write(content);
            System.out.println("Text file created successfully!");
        } catch (IOException e) {
            System.out.println("Error writing text file: " + e.getMessage());
        }
    }

    // CHARACTER STREAM: Read transaction report
    public void readTextFile(String fileName) {

        try (BufferedReader reader = new BufferedReader(
                new FileReader(fileName))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading text file: " + e.getMessage());
        }
    }

    // BYTE STREAM: Save backup
    public void writeByteBackup(String fileName, String content) {

        try (FileOutputStream output = new FileOutputStream(fileName)) {

            output.write(content.getBytes(StandardCharsets.UTF_8));
            System.out.println("Backup saved successfully!");

        } catch (IOException e) {
            System.out.println("Backup error: " + e.getMessage());
        }
    }

    // BYTE STREAM: Read backup
    public void readByteBackup(String fileName) {

        try (FileInputStream input = new FileInputStream(fileName)) {

            byte[] data = input.readAllBytes();

            System.out.println(
                new String(data, StandardCharsets.UTF_8)
            );

        } catch (IOException e) {
            System.out.println("Backup reading error: " + e.getMessage());
        }
    }

    // CSV FILE: Export transactions
    public void exportTransactionsToCSV(
            List<Transaction> transactions, String fileName) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(fileName))) {

            writer.write("Transaction ID,Account Number,Type,Amount,Description,Date");
            writer.newLine();

            for (Transaction t : transactions) {

                writer.write(
                    t.getTransactionId() + "," +
                    t.getAccountNumber() + "," +
                    t.getTransactionType() + "," +
                    t.getAmount() + "," +
                    escapeCSV(t.getDescription()) + "," +
                    t.getTransactionDate()
                );

                writer.newLine();
            }

            System.out.println("CSV file exported successfully!");

        } catch (IOException e) {
            System.out.println("CSV export error: " + e.getMessage());
        }
    }

    // Handle commas and quotation marks in CSV descriptions
    private String escapeCSV(String value) {

        if (value == null) {
            return "";
        }

        return "\"" + value.replace("\"", "\"\"") + "\"";
    }
}
