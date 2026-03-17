package entity;

import entity.observer.TrafficLightObserver;
import util.TrafficLogger;

/**
 * Lớp cha Vehicle - Đại diện cho một phương tiện
 * Áp dụng nguyên lý Liskov Substitution Principle (LSP)
 * Các lớp con phải thay thế được cho lớp cha mà không thay đổi logic lõi
 */
public abstract class Vehicle implements TrafficLightObserver, Runnable {
    private static int vehicleCounter = 0;
    private final int id;
    private final VehicleType type;
    private volatile boolean canMove = true; // Cờ để kiểm soát di chuyển
    private volatile int distanceToIntersection; // Khoảng cách đến ngã tư (mét)

    protected Vehicle(VehicleType type, int initialDistance) {
        this.id = ++vehicleCounter;
        this.type = type;
        this.distanceToIntersection = initialDistance;
    }

    /**
     * Lấy ID duy nhất của phương tiện
     */
    public int getId() {
        return id;
    }

    /**
     * Lấy loại phương tiện
     */
    public VehicleType getType() {
        return type;
    }

    /**
     * Lấy khoảng cách đến ngã tư
     */
    public int getDistanceToIntersection() {
        return distanceToIntersection;
    }

    /**
     * Thiết lập khoảng cách đến ngã tư
     */
    public void setDistanceToIntersection(int distance) {
        this.distanceToIntersection = distance;
    }

    /**
     * Kiểm tra xem phương tiện có độ ưu tiên hay không
     */
    public boolean hasPriority() {
        return type.isPriority();
    }

    /**
     * Lấy độ ưu tiên của phương tiện
     */
    public int getPriority() {
        return type.getPriority();
    }

    /**
     * Thiết lập khả năng di chuyển
     */
    public void setCanMove(boolean canMove) {
        this.canMove = canMove;
    }

    /**
     * Kiểm tra xem phương tiện có thể di chuyển không
     */
    public boolean canMove() {
        return canMove;
    }

    /**
     * Phương thức trừu tượng - các lớp con phải override
     * Định nghĩa hành vi di chuyển
     */
    public abstract void move() throws InterruptedException;

    /**
     * Nhận thông báo từ đèn giao thông khi thay đổi trạng thái
     */
    @Override
    public void onTrafficLightChanged(String lightState) {
        // Các lớp con sẽ override phương thức này để xử lý
    }

    @Override
    public String toString() {
        return String.format("%s #%02d", type.getDisplayName(), id);
    }
}

