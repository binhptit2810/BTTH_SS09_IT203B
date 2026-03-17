package engine;

import entity.TrafficLight;
import entity.Vehicle;
import entity.Intersection;
import util.TrafficLogger;

import java.util.concurrent.*;

/**
 * TrafficLightController - Quản lý đèn giao thông
 * Chạy trên một Daemon Thread riêng biệt
 * Chuyển đổi trạng thái đèn theo chu kỳ thời gian
 */
public class TrafficLightController implements Runnable {
    private final TrafficLight trafficLight;
    private volatile boolean running = true;

    public TrafficLightController(TrafficLight trafficLight) {
        this.trafficLight = trafficLight;
    }

    @Override
    public void run() {
        try {
            TrafficLogger.log("🚦 Hệ thống đèn giao thông khởi động");

            while (running) {
                int duration = trafficLight.getCurrentState().getDuration();

                // Chờ theo thời gian của trạng thái hiện tại
                Thread.sleep(duration * 1000L);

                // Chuyển sang trạng thái tiếp theo
                trafficLight.changeState();
            }
        } catch (InterruptedException e) {
            TrafficLogger.logWarning("Hệ thống đèn giao thông bị dừng");
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Dừng bộ điều khiển đèn giao thông
     */
    public void stop() {
        running = false;
    }
}

