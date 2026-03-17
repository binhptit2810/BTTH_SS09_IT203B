package entity;

import util.TrafficLogger;

/**
 * Lớp PriorityVehicle - Xe ưu tiên (Xe cứu thương)
 * Có độ ưu tiên cao, được phép vượt đèn đỏ
 */
public class PriorityVehicle extends Vehicle {
    private volatile boolean isEmergency = true; // Trạng thái khẩn cấp

    public PriorityVehicle(VehicleType type, int initialDistance) {
        super(type, initialDistance);
        if (!type.isPriority()) {
            throw new IllegalArgumentException("PriorityVehicle chỉ dành cho xe ưu tiên");
        }
    }

    @Override
    public void move() throws InterruptedException {
        int distance = getDistanceToIntersection();

        TrafficLogger.logVehicle(getType().getDisplayName(), getId(),
                "🚨 KHẨN CẤP - Được phép vượt đèn đỏ");

        // Xe cứu thương di chuyển nhanh hơn và không bị đèn giao thông cản
        while (distance > 0) {
            distance -= getType().getSpeed();
            setDistanceToIntersection(Math.max(0, distance));

            if (distance <= 0) {
                TrafficLogger.logVehicle(getType().getDisplayName(), getId(),
                        "📍 đã VƯỢT ngã tư thành công!");
            }

            Thread.sleep(100); // Mô phỏng thời gian di chuyển
        }
    }

    /**
     * Xe cứu thương bỏ qua tín hiệu đèn giao thông
     */
    @Override
    public void onTrafficLightChanged(String lightState) {
        // Xe cứu thương không tuân theo tín hiệu đèn
        TrafficLogger.logVehicle(getType().getDisplayName(), getId(),
                "🚨 Bỏ qua tín hiệu " + lightState);
    }

    public boolean isEmergency() {
        return isEmergency;
    }

    public void setEmergency(boolean emergency) {
        isEmergency = emergency;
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


