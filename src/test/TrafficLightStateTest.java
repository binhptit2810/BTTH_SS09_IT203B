package test;

import entity.TrafficLight;
import entity.Vehicle;
import entity.VehicleType;
import entity.factory.VehicleFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Kiểm thử State Pattern của đèn giao thông
 */
@DisplayName("Kiểm thử trạng thái đèn giao thông")
public class TrafficLightStateTest {
    private TrafficLight trafficLight;

    @BeforeEach
    public void setUp() {
        trafficLight = new TrafficLight();
    }

    @Test
    @DisplayName("Đèn bắt đầu ở trạng thái XANH")
    public void testInitialStateIsGreen() {
        assertTrue(trafficLight.canPass(), "Đèn XANH cho phép đi qua");
        assertTrue(trafficLight.getStateName().contains("XANH"));
    }

    @Test
    @DisplayName("Chuyển đổi trạng thái XANH -> VÀNG -> ĐỎ")
    public void testStateTransition() {
        // Bắt đầu: XANH
        assertTrue(trafficLight.canPass(), "Trạng thái XANH");

        // Chuyển sang VÀNG
        trafficLight.changeState();
        assertTrue(trafficLight.canPass(), "Trạng thái VÀNG");
        assertTrue(trafficLight.getStateName().contains("VÀNG"));

        // Chuyển sang ĐỎ
        trafficLight.changeState();
        assertFalse(trafficLight.canPass(), "Trạng thái ĐỎ");
        assertTrue(trafficLight.getStateName().contains("ĐỎ"));

        // Quay lại XANH
        trafficLight.changeState();
        assertTrue(trafficLight.canPass(), "Quay lại trạng thái XANH");
    }

    @Test
    @DisplayName("Kiểm tra thời gian tồn tại của các trạng thái")
    public void testStateDuration() {
        var greenState = trafficLight.getCurrentState();
        assertTrue(greenState.getDuration() > 0, "XANH có thời gian > 0");

        trafficLight.changeState();
        var yellowState = trafficLight.getCurrentState();
        assertTrue(yellowState.getDuration() > 0, "VÀNG có thời gian > 0");

        trafficLight.changeState();
        var redState = trafficLight.getCurrentState();
        assertTrue(redState.getDuration() > 0, "ĐỎ có thời gian > 0");
    }
}

