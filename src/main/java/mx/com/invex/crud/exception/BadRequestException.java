package mx.com.invex.crud.exception;

/**
 * Bad request exception
 */
public class BadRequestException  extends Exception {

    public BadRequestException(String message){
        super(message);
    }
}
