package entity.state;

/**
 * Trạng thái đèn vàng - cảnh báo chuyển sang đỏ
 */
public class YellowState implements TrafficLightState {
    private static final int DURATION = 3; // 3 giây

    @Override
    public String getStateName() {
        return "🟡 VÀNG";
    }

    @Override
    public boolean canPass() {
        return true; // Xe vẫn có thể vào nếu quá muộn phanh
    }

    @Override
    public int getDuration() {
        return DURATION;
    }
}

