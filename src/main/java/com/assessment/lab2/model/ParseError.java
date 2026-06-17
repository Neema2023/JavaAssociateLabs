package com.assessment.lab2.model;

public class ParseError {

    private final String line;
    private final String reason;

    public ParseError(String line, String reason) {
        this.line = line;
        this.reason = reason;
    }

    public String getLine() {
        return line;
    }

    public String getReason() {
        return reason;
    }
}