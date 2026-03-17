package test;

import entity.*;
import entity.factory.VehicleFactory;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Kiểm thử Factory Method Pattern
 */
@DisplayName("Kiểm thử VehicleFactory")
public class VehicleFactoryTest {

    @Test
    @DisplayName("Factory tạo được các loại xe khác nhau")
    public void testCreateDifferentVehicleTypes() {
        // Tạo xe máy
        Vehicle motorcycle = VehicleFactory.createVehicle(VehicleType.MOTORCYCLE);
        assertEquals(VehicleType.MOTORCYCLE, motorcycle.getType());
        assertFalse(motorcycle.hasPriority(), "Xe máy không ưu tiên");

        // Tạo ô tô
        Vehicle car = VehicleFactory.createVehicle(VehicleType.CAR);
        assertEquals(VehicleType.CAR, car.getType());
        assertFalse(car.hasPriority(), "Ô tô không ưu tiên");

        // Tạo xe cứu thương
        Vehicle ambulance = VehicleFactory.createVehicle(VehicleType.AMBULANCE);
        assertEquals(VehicleType.AMBULANCE, ambulance.getType());
        assertTrue(ambulance.hasPriority(), "Xe cứu thương là ưu tiên");
    }

    @Test
    @DisplayName("Factory tạo xe ưu tiên từ StandardVehicle hay PriorityVehicle")
    public void testFactoryCreatesCorrectSubclass() {
        Vehicle car = VehicleFactory.createVehicle(VehicleType.CAR);
        assertInstanceOf(StandardVehicle.class, car, "Ô tô là StandardVehicle");

        Vehicle ambulance = VehicleFactory.createVehicle(VehicleType.AMBULANCE);
        assertInstanceOf(PriorityVehicle.class, ambulance, "Xe cứu thương là PriorityVehicle");
    }

    @Test
    @DisplayName("Factory tạo nhiều phương tiện cùng lúc")
    public void testCreateMultipleVehicles() {
        Vehicle[] vehicles = VehicleFactory.createMultipleVehicles(10);
        assertEquals(10, vehicles.length, "Tạo 10 xe");

        for (Vehicle vehicle : vehicles) {
            assertNotNull(vehicle, "Mỗi xe phải không null");
        }
    }

    @Test
    @DisplayName("Mỗi xe tạo có ID duy nhất")
    public void testUniqueVehicleIds() {
        Vehicle v1 = VehicleFactory.createVehicle(VehicleType.CAR);
        Vehicle v2 = VehicleFactory.createVehicle(VehicleType.CAR);

        assertNotEquals(v1.getId(), v2.getId(), "Mỗi xe có ID khác nhau");
    }

    @Test
    @DisplayName("Xe được tạo với khoảng cách ban đầu từ 500-700 mét")
    public void testVehicleInitialDistance() {
        for (int i = 0; i < 10; i++) {
            Vehicle vehicle = VehicleFactory.createRandomVehicle();
            int distance = vehicle.getDistanceToIntersection();
            assertTrue(distance >= 500 && distance <= 700,
                    "Khoảng cách phải từ 500-700 mét");
        }
    }
}

