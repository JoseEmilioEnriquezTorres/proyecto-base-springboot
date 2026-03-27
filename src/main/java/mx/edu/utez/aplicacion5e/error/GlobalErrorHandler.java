package mx.edu.utez.aplicacion5e.error;

import mx.edu.utez.aplicacion5e.error.errorTypes.CustomAtributeAlreadyExist;
import mx.edu.utez.aplicacion5e.error.errorTypes.CustomNotContentException;
import mx.edu.utez.aplicacion5e.error.errorTypes.CustomNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;

@RestControllerAdvice
public class GlobalErrorHandler {

    // manear el error de los valid
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {

        // para hacer un list con todos los errores que encuentre valid en nuestro dto
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage())
        );

        // colocar un logger
        Logger.getLogger(GlobalErrorHandler.class.getName()).log(Level.SEVERE, null, ex);

        // vamos retornar al cliente los mensajes de error
        // envuelto en un response entity
        return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CustomAtributeAlreadyExist.class)
    public ResponseEntity<String> handleCustomAtributeAlreadyExist(CustomAtributeAlreadyExist ex) {

        return new ResponseEntity<>(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CustomNotFoundException.class)
    public ResponseEntity<String> handleCustomNotFoundException(CustomNotFoundException ex) {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CustomNotContentException.class)
    public ResponseEntity<String> handleCustomNotContentException(CustomNotContentException ex){
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NO_CONTENT);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGlobalException(Exception ex) {
        // Aquí podrías loguear el error real para el equipo de dev

        Logger.getLogger(GlobalErrorHandler.class.getName())
                .log(Level.SEVERE, null, ex);

        return new ResponseEntity<>("Ocurrió un error interno inesperado", HttpStatus.INTERNAL_SERVER_ERROR);
    }



    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<String> handleBadCredentials(BadCredentialsException ex)
    {
        return new ResponseEntity<>("Usuario o contraseña incorrectos",
                HttpStatus.UNAUTHORIZED);

    }
    @ExceptionHandler(DisabledException.class)
    public ResponseEntity<String> handleDisabled(DisabledException ex) {
        return new ResponseEntity<>("Cuenta deshabilitada", HttpStatus.FORBIDDEN);
    }
}
