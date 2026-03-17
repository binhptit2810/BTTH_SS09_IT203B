package entity;

import exception.CollisionException;
import exception.TrafficJamException;
import util.TrafficLogger;

import java.util.concurrent.*;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Lớp Intersection - Đại diện cho ngã tư đường phố
 * Đây là Critical Section - Nơi xảy ra cạnh tranh (Race Condition)
 * Sử dụng ReentrantLock để đồng bộ hóa truy cập vào ngã tư
 * Áp dụng Single Responsibility Principle (SRP)
 */
public class Intersection {
    private final ReentrantLock intersectionLock = new ReentrantLock();
    private final BlockingQueue<Vehicle> waitingQueue = new LinkedBlockingQueue<>(20);
    private final TrafficLight trafficLight;
    private volatile int vehiclesPassedCount = 0; // Số xe đã đi qua thành công
    private volatile int trafficJamCount = 0; // Số lần kẹt xe xảy ra
    private volatile int vehiclesInIntersection = 0; // Số xe hiện đang trong ngã tư

    private static final int MAX_VEHICLES_IN_INTERSECTION = 3; // Tối đa 3 xe cùng lúc
    private static final int CROSS_TIME = 2000; // 2 giây để qua ngã tư

    public Intersection(TrafficLight trafficLight) {
        this.trafficLight = trafficLight;
    }

    /**
     * Phương tiện yêu cầu đi qua ngã tư
     */
    public void requestCrossing(Vehicle vehicle) throws TrafficJamException, InterruptedException {
        // Kiểm tra hàng chờ có quá công suất không
        if (waitingQueue.size() >= 20) {
            trafficJamCount++;
            TrafficLogger.logWarning(
                    String.format("Hàng chờ quá dài! %s đang chờ", vehicle));
            throw new TrafficJamException("Hàng chờ tại ngã tư quá dài - " + vehicle);
        }

        // Thêm vào hàng chờ
        waitingQueue.offer(vehicle);
        TrafficLogger.logVehicle(vehicle.getType().getDisplayName(), vehicle.getId(),
                "xếp hàng chờ (" + waitingQueue.size() + " xe đang chờ)");
    }

    /**
     * Cho phép phương tiện đi qua ngã tư
     * Sử dụng ReentrantLock để bảo vệ Critical Section
     */
    public void crossIntersection(Vehicle vehicle) throws CollisionException, InterruptedException {
        intersectionLock.lock();
        try {
            // Kiểm tra xem có vượt công suất không
            if (vehiclesInIntersection >= MAX_VEHICLES_IN_INTERSECTION) {
                throw new CollisionException("Ngã tư quá đông - " + vehicle);
            }

            // Kiểm tra tín hiệu đèn
            if (!trafficLight.canPass() && !(vehicle instanceof PriorityVehicle)) {
                TrafficLogger.logVehicle(vehicle.getType().getDisplayName(), vehicle.getId(),
                        "phải chờ - đèn ĐỎ");
                return;
            }

            // Xe được phép đi qua
            vehiclesInIntersection++;
            TrafficLogger.logVehicle(vehicle.getType().getDisplayName(), vehicle.getId(),
                    String.format("đang đi qua ngã tư (%d/%d xe)",
                            vehiclesInIntersection, MAX_VEHICLES_IN_INTERSECTION));

            // Mô phỏng thời gian qua ngã tư
            Thread.sleep(CROSS_TIME);

            vehiclesInIntersection--;
            vehiclesPassedCount++;

            TrafficLogger.logVehicle(vehicle.getType().getDisplayName(), vehicle.getId(),
                    "✅ đã qua ngã tư thành công");
        } finally {
            intersectionLock.unlock();
        }
    }

    /**
     * Xử lý hàng chờ - Lấy phương tiện tiếp theo từ hàng đợi
     */
    public Vehicle dequeueWaitingVehicle() {
        return waitingQueue.poll();
    }

    /**
     * Lấy số lượng xe đang chờ trong hàng đợi
     */
    public int getWaitingQueueSize() {
        return waitingQueue.size();
    }

    /**
     * Lấy số xe đã đi qua thành công
     */
    public int getVehiclesPassedCount() {
        return vehiclesPassedCount;
    }

    /**
     * Lấy số lần kẹt xe xảy ra
     */
    public int getTrafficJamCount() {
        return trafficJamCount;
    }

    /**
     * Lấy số xe hiện đang trong ngã tư
     */
    public int getVehiclesInIntersection() {
        return vehiclesInIntersection;
    }

    /**
     * In báo cáo thống kê
     */
    public void printStatistics() {
        TrafficLogger.logStatistics(
                String.format("Xe đã qua: %d, Hàng chờ: %d, Kẹt xe: %d lần",
                        vehiclesPassedCount, waitingQueue.size(), trafficJamCount));
    }
}

