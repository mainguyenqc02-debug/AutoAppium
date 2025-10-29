package org.example.utils.log;

import com.opencsv.CSVWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class CsvLogger {
    private static final String CSV_FILE_PATH = "reportLogCSV/test_results.csv";

    // This will create the CSV file and add headers if it doesn't exist
    private static void initializeCsvFile() {
        File file = new File(CSV_FILE_PATH);

        if (!file.exists()) {
            try (CSVWriter writer = new CSVWriter(new FileWriter(CSV_FILE_PATH))) {
                // Write the header row if the file doesn't exist
                String[] header = {"Tag", "Test Name", "Result", "Notes"};
                writer.writeNext(header);
                System.out.println("CSV file created with headers.");
            } catch (IOException e) {
                e.printStackTrace();
                throw new RuntimeException("Error creating CSV file: " + e.getMessage());
            }
        }
    }

    // Log the test result to the CSV file
    public static void logTestCaseResult(String tag, String testName, boolean result, String notes) {
        initializeCsvFile();  // Ensure the file is initialized with headers before logging

        try (CSVWriter writer = new CSVWriter(new FileWriter(CSV_FILE_PATH, true))) {
            // Write the test result to the CSV file
            String[] data = {tag, testName, result ? "PASS" : "FAIL", notes};
            writer.writeNext(data);
            System.out.println("Logged to CSV: " + testName + " - " + (result ? "PASS" : "FAIL"));
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Error writing to CSV file: " + e.getMessage());
        }
    }
}
