package org.example;

import java.time.LocalTime;

public class IncorrectRunwayException extends Exception {

    private final LocalTime timestamp;

    public IncorrectRunwayException(LocalTime timestamp, String message) {
        super(message);
        this.timestamp = timestamp;
    }

    public LocalTime getTimestamp() {
        return timestamp;
    }
}
