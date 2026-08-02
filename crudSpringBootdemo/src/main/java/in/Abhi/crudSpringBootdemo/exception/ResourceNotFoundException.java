package in.Abhi.crudSpringBootdemo.exception;

public class ResourceNotFoundException extends  RuntimeException {
    public  ResourceNotFoundException(String message){
        super(message);
    }


}
