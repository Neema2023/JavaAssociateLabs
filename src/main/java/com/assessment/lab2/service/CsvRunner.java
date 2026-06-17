package com.assessment.lab2.service;

public class CsvRunner {

    public static void main(String[] args) {

        TransactionCsvProcessor processor =
                new TransactionCsvProcessor();

        processor.processFile("data/transactions.csv");
    }
}