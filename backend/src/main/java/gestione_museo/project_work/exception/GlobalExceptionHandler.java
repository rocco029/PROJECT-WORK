package gestione_museo.project_work.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;


@RestControllerAdvice  // controlla tutti i controlelr e intercetta gli errori
public class GlobalExceptionHandler {


    @ExceptionHandler(RuntimeException.class) // gli errori di tipo RuntimeException vengono gestiti qui
    public ResponseEntity<ErroreResponse> handleRuntimeException(RuntimeException ex) {

    ErroreResponse errore = new ErroreResponse(
            ex.getMessage(),
            LocalDateTime.now(),
            HttpStatus.BAD_REQUEST.value()
    );

    return new ResponseEntity<>(errore, HttpStatus.BAD_REQUEST);
}

    @ExceptionHandler(Exception.class)  // gli errori generici vengono gestiti qui
    public ResponseEntity<ErroreResponse> handleGenericException(Exception ex){

        ErroreResponse errore = new ErroreResponse(
                "Errore interno del server",
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value()
                );

        return new ResponseEntity<>(errore, HttpStatus.INTERNAL_SERVER_ERROR);
    }


    //errore di tipo not found
    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErroreResponse> handleNotFound(NotFoundException ex) {

        return new ResponseEntity<>(
                new ErroreResponse(ex.getMessage(), LocalDateTime.now(), 404),
                HttpStatus.NOT_FOUND
        );
    }

        //errori di tipo bad request
        @ExceptionHandler(BadRequestException.class)
        public ResponseEntity<ErroreResponse> handleBadRequest(BadRequestException ex) {

            return new ResponseEntity<>(
                    new ErroreResponse(ex.getMessage(),  LocalDateTime.now(),400),
                    HttpStatus.BAD_REQUEST
            );
        }

      //errori di tipo conflict
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<ErroreResponse> handleConflict(ConflictException ex){

        return new ResponseEntity<>(
                new ErroreResponse(ex.getMessage(),LocalDateTime.now(),409),
                HttpStatus.CONFLICT
        );
    }


    //Gestione per gli errori di validazione
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroreResponse> handleValidation(MethodArgumentNotValidException ex){

        String message = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(e -> e.getDefaultMessage())
                .findFirst()
                .orElse("Errore di validazione");

        ErroreResponse errore = new ErroreResponse(
                message,
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value()
                );

        return new ResponseEntity<>(errore, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(jakarta.validation.ConstraintViolationException.class)
    public ResponseEntity<ErroreResponse> handleConstraintViolation(jakarta.validation.ConstraintViolationException ex){

        String message = ex.getConstraintViolations()
                .stream()
                .map(v -> v.getMessage())
                .findFirst()
                .orElse("Errore di validazione");

        ErroreResponse errore = new ErroreResponse(
                message,
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value()

        );

        return new ResponseEntity<>(errore, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErroreResponse> handleDuplicateKey(DataIntegrityViolationException ex) {

        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ErroreResponse(
                        "Email già registrata",
                        LocalDateTime.now(),
                        409
                ));
    }



}
