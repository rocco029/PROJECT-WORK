package gestione_museo.project_work.exception;

//errori di tipo bad request (input sbagliato)
public class BadRequestException extends RuntimeException {

    public BadRequestException(String message) {
        super(message);
    }
}