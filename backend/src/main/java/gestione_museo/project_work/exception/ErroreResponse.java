package gestione_museo.project_work.exception;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class ErroreResponse {

    private String message;
    private int status;
    private LocalDateTime timestamp;

    public ErroreResponse(){}

    public ErroreResponse(String message, LocalDateTime timestamp, int status) {
        this.message = message;
        this.timestamp = timestamp;
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}
