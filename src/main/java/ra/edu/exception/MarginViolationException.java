package ra.edu.exception;

public class MarginViolationException extends RuntimeException {
    public MarginViolationException(
            String message
    ) {
        super(message);
    }
}