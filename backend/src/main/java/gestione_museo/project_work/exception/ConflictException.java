package gestione_museo.project_work.exception;

//errori di tipo conflict (duplicazione)
public class ConflictException extends RuntimeException {

    public ConflictException(String message) {
        super(message);
    }
}