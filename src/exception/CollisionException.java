package exception;

/**
 * Ngoại lệ được ném khi xảy ra va chạm giữa hai phương tiện
 * (Do xử lý đồng bộ hóa không đúng)
 */
public class CollisionException extends Exception {
    public CollisionException(String message) {
        super(message);
    }

    public CollisionException(String message, Throwable cause) {
        super(message, cause);
    }
}

