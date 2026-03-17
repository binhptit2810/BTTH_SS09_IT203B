package entity.state;

/**
 * Trạng thái đèn đỏ - phương tiện phải dừng lại
 */
public class RedState implements TrafficLightState {
    private static final int DURATION = 10; // 10 giây

    @Override
    public String getStateName() {
        return "🔴 ĐỎ";
    }

    @Override
    public boolean canPass() {
        return false; // Không được đi qua
    }

    @Override
    public int getDuration() {
        return DURATION;
    }
}

