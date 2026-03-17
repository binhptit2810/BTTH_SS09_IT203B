package exception;

/**
 * Ngoại lệ được ném khi hàng đợi tại ngã tư vượt quá công suất cho phép
 */
public class TrafficJamException extends Exception {
    public TrafficJamException(String message) {
        super(message);
    }

    public TrafficJamException(String message, Throwable cause) {
        super(message, cause);
    }
}

