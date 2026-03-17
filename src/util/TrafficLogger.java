package util;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

/**
 * Lớp tiện ích để in log hệ thống giao thông
 */
public class TrafficLogger {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void log(String message) {
        String timestamp = LocalTime.now().format(formatter);
        System.out.printf("[%s] %s%n", timestamp, message);
    }

    public static void logVehicle(String vehicleType, int id, String action) {
        log(String.format("Phương tiện %s #%02d: %s", vehicleType, id, action));
    }

    public static void logTrafficLight(String state) {
        log("🚦 Đèn giao thông chuyển: " + state);
    }

    public static void logStatistics(String stats) {
        log("📊 Thống kê: " + stats);
    }

    public static void logError(String error) {
        log("❌ LỖI: " + error);
    }

    public static void logWarning(String warning) {
        log("⚠️ CẢNH BÁO: " + warning);
    }
}

