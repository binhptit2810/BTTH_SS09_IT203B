package entity.factory;

import entity.Vehicle;
import entity.VehicleType;
import entity.StandardVehicle;
import entity.PriorityVehicle;

import java.util.Random;

/**
 * VehicleFactory - Sử dụng Factory Method Pattern
 * Tạo các phương tiện khác nhau theo loại
 * Tuân thủ nguyên lý Open/Closed Principle (OCP)
 * Việc thêm loại xe mới không ảnh hưởng đến logic lõi
 */
public class VehicleFactory {
    private static final Random random = new Random();
    private static final int INITIAL_DISTANCE = 500; // 500 mét từ ngã tư

    /**
     * Tạo phương tiện ngẫu nhiên
     */
    public static Vehicle createRandomVehicle() {
        VehicleType[] types = VehicleType.values();
        VehicleType randomType = types[random.nextInt(types.length)];
        return createVehicle(randomType);
    }

    /**
     * Tạo phương tiện theo loại chỉ định
     */
    public static Vehicle createVehicle(VehicleType type) {
        int initialDistance = INITIAL_DISTANCE + random.nextInt(200); // Khoảng cách ngẫu nhiên

        if (type.isPriority()) {
            return new PriorityVehicle(type, initialDistance);
        } else {
            return new StandardVehicle(type, initialDistance);
        }
    }

    /**
     * Tạo phương tiện cụ thể
     */
    public static Vehicle createVehicle(VehicleType type, int initialDistance) {
        if (type.isPriority()) {
            return new PriorityVehicle(type, initialDistance);
        } else {
            return new StandardVehicle(type, initialDistance);
        }
    }

    /**
     * Tạo nhiều phương tiện cùng lúc
     */
    public static Vehicle[] createMultipleVehicles(int count) {
        Vehicle[] vehicles = new Vehicle[count];
        for (int i = 0; i < count; i++) {
            vehicles[i] = createRandomVehicle();
        }
        return vehicles;
    }
}

