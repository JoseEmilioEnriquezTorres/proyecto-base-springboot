package mx.edu.utez.aplicacion5e.error.errorTypes;

public class CustomNotFoundException extends RuntimeException{
    public CustomNotFoundException(String message){
        super(message);
    }
}
