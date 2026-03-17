package entity.state;

/**
 * Interface định nghĩa các trạng thái của đèn giao thông
 * Sử dụng State Pattern
 */
public interface TrafficLightState {
    /**
     * Lấy tên trạng thái
     */
    String getStateName();

    /**
     * Kiểm tra xem phương tiện có được phép đi qua hay không
     */
    boolean canPass();

    /**
     * Lấy thời gian tồn tại của trạng thái (tính bằng giây)
     */
    int getDuration();
}

