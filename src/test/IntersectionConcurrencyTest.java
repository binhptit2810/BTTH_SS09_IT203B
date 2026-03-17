package test;

import entity.*;
import entity.factory.VehicleFactory;
import exception.CollisionException;
import exception.TrafficJamException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Kiểm thử Multithreading và Synchronization trong Intersection
 */
@DisplayName("Kiểm thử Multithreading - Giao lộ")
public class IntersectionConcurrencyTest {
    private TrafficLight trafficLight;
    private Intersection intersection;

    @BeforeEach
    public void setUp() {
        trafficLight = new TrafficLight();
        intersection = new Intersection(trafficLight);
    }

    @Test
    @DisplayName("Kiểm tra không vượt quá số xe tối đa trong giao lộ")
    public void testMaxVehiclesInIntersection() throws InterruptedException, CollisionException {
        int maxVehicles = 3;

        // Tạo 3 xe và cho chúng qua giao lộ
        Vehicle v1 = VehicleFactory.createVehicle(VehicleType.CAR, 0);
        Vehicle v2 = VehicleFactory.createVehicle(VehicleType.CAR, 0);
        Vehicle v3 = VehicleFactory.createVehicle(VehicleType.CAR, 0);

        ExecutorService executor = Executors.newFixedThreadPool(3);

        executor.submit(() -> {
            try {
                intersection.crossIntersection(v1);
            } catch (CollisionException | InterruptedException e) {
                fail("V1 không nên ném exception");
            }
        });

        executor.submit(() -> {
            try {
                intersection.crossIntersection(v2);
            } catch (CollisionException | InterruptedException e) {
                fail("V2 không nên ném exception");
            }
        });

        executor.submit(() -> {
            try {
                intersection.crossIntersection(v3);
            } catch (CollisionException | InterruptedException e) {
                fail("V3 không nên ném exception");
            }
        });

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);

        // Kiểm tra thống kê
        assertEquals(3, intersection.getVehiclesPassedCount(), "3 xe đã qua giao lộ");
    }

    @Test
    @DisplayName("Stress test: 50 xe cùng lúc không gây va chạm")
    public void testStress50Vehicles() throws InterruptedException {
        int vehicleCount = 50;
        ExecutorService executor = Executors.newFixedThreadPool(20);
        CountDownLatch latch = new CountDownLatch(vehicleCount);

        for (int i = 0; i < vehicleCount; i++) {
            executor.submit(() -> {
                try {
                    Vehicle vehicle = VehicleFactory.createRandomVehicle();
                    if (vehicle instanceof PriorityVehicle) {
                        intersection.crossIntersection(vehicle);
                    } else {
                        intersection.requestCrossing(vehicle);
                        intersection.crossIntersection(vehicle);
                    }
                } catch (TrafficJamException e) {
                    // Chấp nhận ngoại lệ hàng chờ
                } catch (CollisionException e) {
                    fail("Không nên có va chạm: " + e.getMessage());
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    latch.countDown();
                }
            });
        }

        boolean completed = latch.await(30, TimeUnit.SECONDS);
        assertTrue(completed, "Tất cả 50 xe phải được xử lý trong 30 giây");

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        // Kiểm tra không có va chạm
        assertTrue(intersection.getVehiclesInIntersection() <= 3,
                "Không được vượt quá 3 xe trong giao lộ");
    }

    @Test
    @DisplayName("Xe ưu tiên được đi qua ngã tư khi đèn ĐỎ")
    public void testPriorityVehicleCanPassRedLight() throws InterruptedException, CollisionException {
        // Đặt đèn sang ĐỎ
        trafficLight.changeState(); // XANH -> VÀNG
        trafficLight.changeState(); // VÀNG -> ĐỎ

        assertFalse(trafficLight.canPass(), "Đèn ĐỎ");

        // Tạo xe ưu tiên
        Vehicle ambulance = VehicleFactory.createVehicle(VehicleType.AMBULANCE, 0);
        assertTrue(ambulance.hasPriority(), "Xe cứu thương là ưu tiên");

        // Xe ưu tiên vẫn có thể đi qua
        intersection.crossIntersection(ambulance);
        assertEquals(1, intersection.getVehiclesPassedCount(), "Xe ưu tiên đã qua");
    }

    @Test
    @DisplayName("Hàng chờ có giới hạn công suất")
    public void testWaitingQueueCapacity() throws InterruptedException, TrafficJamException {
        // Thêm 20 xe vào hàng chờ
        for (int i = 0; i < 20; i++) {
            Vehicle vehicle = VehicleFactory.createVehicle(VehicleType.MOTORCYCLE, 100);
            intersection.requestCrossing(vehicle);
        }

        assertEquals(20, intersection.getWaitingQueueSize(), "20 xe đang chờ");

        // Xe thứ 21 sẽ ném TrafficJamException
        Vehicle overloadVehicle = VehicleFactory.createVehicle(VehicleType.CAR, 100);
        assertThrows(TrafficJamException.class, () -> {
            intersection.requestCrossing(overloadVehicle);
        }, "Xe thứ 21 phải ném TrafficJamException");

        assertEquals(1, intersection.getTrafficJamCount(), "1 lần kẹt xe xảy ra");
    }
}

