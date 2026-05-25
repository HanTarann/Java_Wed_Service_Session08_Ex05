package ra.edu.exception;

public class MarketClosedException extends RuntimeException {
    public MarketClosedException(
            String message
    ) {
        super(message);
    }
}