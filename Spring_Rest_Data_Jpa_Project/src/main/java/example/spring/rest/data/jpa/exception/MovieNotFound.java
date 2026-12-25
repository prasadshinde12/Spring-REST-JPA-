package example.spring.rest.data.jpa.exception;

public class MovieNotFound extends RuntimeException{

    public MovieNotFound(String errorMessage){
        super(errorMessage);
    }
}
