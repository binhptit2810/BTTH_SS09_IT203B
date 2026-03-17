package entity;

import util.TrafficLogger;

/**
 * Lớp StandardVehicle - Xe thường (Xe máy, Ô tô, Xe tải)
 * Không có độ ưu tiên, phải tuân thủ đèn giao thông
 */
public class StandardVehicle extends Vehicle {
    private volatile boolean waitingAtLight = false; // Cờ chỉ đang chờ đèn

    public StandardVehicle(VehicleType type, int initialDistance) {
        super(type, initialDistance);
    }

    @Override
    public void move() throws InterruptedException {
        int distance = getDistanceToIntersection();

        // Tiến gần đến ngã tư từng bước
        while (distance > 0) {
            if (canMove()) {
                distance -= getType().getSpeed();
                setDistanceToIntersection(Math.max(0, distance));

                if (distance <= 0) {
                    TrafficLogger.logVehicle(getType().getDisplayName(), getId(),
                            "đã đến gần ngã tư, chờ tín hiệu");
                }
            }

            Thread.sleep(100); // Mô phỏng thời gian di chuyển
        }
    }

    /**
     * Nhận thông báo từ đèn giao thông
     */
    @Override
    public void onTrafficLightChanged(String lightState) {
        if (lightState.contains("XANH")) {
            setCanMove(true);
            if (waitingAtLight) {
                TrafficLogger.logVehicle(getType().getDisplayName(), getId(),
                        "nhận tín hiệu XANH, bắt đầu di chuyển");
                waitingAtLight = false;
            }
        } else if (lightState.contains("ĐỎ") && getDistanceToIntersection() <= 0) {
            setCanMove(false);
            waitingAtLight = true;
            TrafficLogger.logVehicle(getType().getDisplayName(), getId(),
                    "dừng lại - đèn ĐỎ");
        }
    }

    public boolean isWaitingAtLight() {
        return waitingAtLight;
    }

    /**
     * Triển khai phương thức run() từ Runnable interface
     */
    @Override
    public void run() {
        try {
            move();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}


