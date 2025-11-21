package sn.safenest.model;

import java.time.LocalDateTime;

public class Alert {

    public enum Severity {
        LOW,
        MEDIUM,
        HIGH
    }

    private final int id;
    private String message;
    private String source;          // e.g. "Living Room Motion"
    private Severity severity;
    private boolean acknowledged;
    private LocalDateTime timestamp;

    public Alert(int id, String message, String source,
                 Severity severity, boolean acknowledged,
                 LocalDateTime timestamp) {

        this.id = id;
        this.message = message;
        this.source = source;
        this.severity = severity;
        this.acknowledged = acknowledged;
        this.timestamp = timestamp;
    }

    public int getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public String getSource() {
        return source;
    }

    public Severity getSeverity() {
        return severity;
    }

    public boolean isAcknowledged() {
        return acknowledged;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setSeverity(Severity severity) {
        this.severity = severity;
    }

    public void setAcknowledged(boolean acknowledged) {
        this.acknowledged = acknowledged;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
