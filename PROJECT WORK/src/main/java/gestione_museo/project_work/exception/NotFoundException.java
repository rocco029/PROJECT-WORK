package gestione_museo.project_work.exception;

//errori di tipo notFound (non esiste)
public class NotFoundException extends RuntimeException {

    public NotFoundException(String message) {
        super(message);
    }
}