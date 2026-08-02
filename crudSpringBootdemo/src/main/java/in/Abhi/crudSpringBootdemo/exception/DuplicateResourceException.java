package in.Abhi.crudSpringBootdemo.exception;

public class DuplicateResourceException extends  RuntimeException{
    public DuplicateResourceException(String message){
        super(message);
    }
}
