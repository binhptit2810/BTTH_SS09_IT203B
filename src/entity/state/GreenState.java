package entity.state;

/**
 * Trạng thái đèn xanh - phương tiện được phép đi qua
 */
public class GreenState implements TrafficLightState {
    private static final int DURATION = 10; // 10 giây

    @Override
    public String getStateName() {
        return "🟢 XANH";
    }

    @Override
    public boolean canPass() {
        return true;
    }

    @Override
    public int getDuration() {
        return DURATION;
    }
}

