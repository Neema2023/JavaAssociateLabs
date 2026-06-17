package com.assessment.lab2.service;

import com.assessment.lab2.model.ParseError;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TransactionCsvProcessor {

    private static final Logger log =
            LoggerFactory.getLogger(TransactionCsvProcessor.class);

    public void processFile(String filePath) {

        int processed = 0;
        List<ParseError> errors = new ArrayList<>();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {
                    String[] parts = line.split(",");

                    if (parts.length != 3) {
                        throw new IllegalArgumentException("Invalid format");
                    }

                    Double.parseDouble(parts[2]);

                    processed++;

                } catch (Exception e) {
                    errors.add(new ParseError(line, e.getMessage()));
                }
            }

        } catch (IOException e) {
            log.error("Failed to read CSV file", e);
        }

        log.info("Processed: {}, Failed: {}",
                processed, errors.size());

        writeErrors(errors);
    }

    private void writeErrors(List<ParseError> errors) {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter("data/failed.csv"))) {

            for (ParseError error : errors) {
                writer.write(error.getLine() + " | " + error.getReason());
                writer.newLine();
            }

        } catch (IOException e) {
            log.error("Failed to write error file", e);
        }
    }
}