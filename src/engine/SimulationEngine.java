package engine;

import entity.TrafficLight;
import entity.Vehicle;
import entity.Intersection;
import entity.factory.VehicleFactory;
import entity.VehicleType;
import exception.CollisionException;
import exception.TrafficJamException;
import util.TrafficLogger;

import java.util.concurrent.*;

/**
 * SimulationEngine - Truyển chính của hệ thống mô phỏng
 * Quản lý toàn bộ luồng mô phỏng giao thông
 * Sử dụng ExecutorService để quản lý hàng trăm phương tiện với Thread Pool
 * Áp dụng Facade Pattern để cung cấp interface đơn giản cho lớp Main
 */
public class SimulationEngine {
    private final TrafficLight trafficLight;
    private final Intersection intersection;
    private final ExecutorService vehicleExecutor; // Thread pool cho phương tiện
    private final TrafficLightController trafficLightController;
    private Thread trafficLightThread;
    private volatile boolean running = true;
    private volatile int totalVehiclesCreated = 0;
    // sửa số lượng phương tiện tối đa chạy cùng lúc từ 50 xuống 10 để giảm thiểu rủi ro va chạm và kẹt xe trong mô phỏng
    private static final int THREAD_POOL_SIZE = 10; // Tối đa 10 phương tiện chạy cùng lúc
    private static final int SIMULATION_DURATION = 10; // Chạy 10 giây

    public SimulationEngine() {
        this.trafficLight = new TrafficLight();
        this.intersection = new Intersection(trafficLight);
        this.vehicleExecutor = Executors.newFixedThreadPool(THREAD_POOL_SIZE);
        this.trafficLightController = new TrafficLightController(trafficLight);
    }

    /**
     * Khởi động mô phỏng
     */
    public void start() {
        TrafficLogger.log("=" + "=".repeat(70) + "=");
        TrafficLogger.log("   HỆ THỐNG MÔ PHỎNG GIAO THÔNG THÔNG MINH - SIMULATION ENGINE");
        TrafficLogger.log("=" + "=".repeat(70) + "=");

        // Khởi động bộ điều khiển đèn giao thông
        trafficLightThread = new Thread(trafficLightController, "TrafficLightController");
        trafficLightThread.setDaemon(true);
        trafficLightThread.start();

        // Khởi động thread tạo phương tiện
        startVehicleGeneration();

        // Chạy mô phỏng trong SIMULATION_DURATION giây
        try {
            Thread.sleep(SIMULATION_DURATION * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Dừng mô phỏng
        stop();
    }

    /**
     * Tạo phương tiện ngẫu nhiên và đưa vào mô phỏng
     */
    private void startVehicleGeneration() {
        Thread generatorThread = new Thread(() -> {
            try {
                while (running) {
                    // Tạo một phương tiện ngẫu nhiên mỗi 0.5 giây
                    Vehicle vehicle = VehicleFactory.createRandomVehicle();
                    totalVehiclesCreated++;

                    // Đăng ký phương tiện với đèn giao thông
                    trafficLight.subscribe(vehicle);

                    // Thêm vào ngã tư
                    try {
                        intersection.requestCrossing(vehicle);
                        // Submit phương tiện để xử lý
                        submitVehicle(vehicle);
                    } catch (TrafficJamException e) {
                        TrafficLogger.logError(e.getMessage());
                        trafficLight.unsubscribe(vehicle);
                    }

                    Thread.sleep(500); // Tạo phương tiện mỗi 0.5 giây
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "VehicleGenerator");

        generatorThread.setDaemon(true);
        generatorThread.start();
    }

    /**
     * Đưa phương tiện vào Thread Pool để xử lý
     */
    private void submitVehicle(Vehicle vehicle) {
        vehicleExecutor.submit(() -> {
            try {
                // Phương tiện bắt đầu di chuyển
                vehicle.move();

                // Yêu cầu qua ngã tư
                intersection.crossIntersection(vehicle);
            } catch (CollisionException e) {
                TrafficLogger.logError("VA CHẠM: " + e.getMessage());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }

    /**
     * Dừng mô phỏng
     */
    public void stop() {
        TrafficLogger.log("\n" + "=".repeat(72));
        TrafficLogger.log("  DỪNG MÔ PHỎNG");
        TrafficLogger.log("=".repeat(72) + "\n");

        running = false;

        // Dừng bộ điều khiển đèn
        trafficLightController.stop();

        // Dừng Thread pool
        vehicleExecutor.shutdown();
        try {
            if (!vehicleExecutor.awaitTermination(5, TimeUnit.SECONDS)) {
                vehicleExecutor.shutdownNow();
            }
        } catch (InterruptedException e) {
            vehicleExecutor.shutdownNow();
            Thread.currentThread().interrupt();
        }

        // In báo cáo cuối cùng
        printFinalReport();
    }

    /**
     * In báo cáo thống kê cuối cùng
     */
    private void printFinalReport() {
        TrafficLogger.log("\n📊 BÁO CÁO THỐNG KÊ GIAO THÔNG");
        TrafficLogger.log("─".repeat(2));
        TrafficLogger.logStatistics(String.format("Tổng phương tiện tạo: %d", totalVehiclesCreated));
        TrafficLogger.logStatistics(String.format("Phương tiện đã qua: %d",
                intersection.getVehiclesPassedCount()));
        TrafficLogger.logStatistics(String.format("Phương tiện đang chờ: %d",
                intersection.getWaitingQueueSize()));
        TrafficLogger.logStatistics(String.format("Số lần kẹt xe: %d",
                intersection.getTrafficJamCount()));
        TrafficLogger.log("─".repeat(72));
        TrafficLogger.log("✅ Mô phỏng kết thúc\n");
    }

    /**
     * Lấy thông tin ngã tư
     */
    public Intersection getIntersection() {
        return intersection;
    }

    /**
     * Lấy thông tin đèn giao thông
     */
    public TrafficLight getTrafficLight() {
        return trafficLight;
    }
}

