package entity.observer;

/**
 * Interface Observer - Sử dụng Observer Pattern
 * Các phương tiện sẽ quan sát trạng thái đèn giao thông
 */
public interface TrafficLightObserver {
    /**
     * Được gọi khi đèn giao thông thay đổi trạng thái
     * @param lightState Tên trạng thái của đèn
     */
    void onTrafficLightChanged(String lightState);
}

