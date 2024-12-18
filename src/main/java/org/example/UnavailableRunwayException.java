package org.example;
import java.time.LocalTime;

public class UnavailableRunwayException extends Exception {
    private final LocalTime timestamp;

    public UnavailableRunwayException(LocalTime timestamp, String message) {
        super(message);
        this.timestamp = timestamp;
    }

    public LocalTime getTimestamp() {
        return timestamp;
    }
}
