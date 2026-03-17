package entity;

/**
 * Enum định nghĩa các loại phương tiện
 * Mỗi loại có độ ưu tiên và tốc độ riêng
 */
public enum VehicleType {
    // Xe máy - độ ưu tiên thấp, tốc độ cao
    MOTORCYCLE("Xe máy", 1, 50),

    // Ô tô - độ ưu tiên trung bình, tốc độ trung bình
    CAR("Ô tô", 2, 40),

    // Xe tải - độ ưu tiên thấp, tốc độ thấp
    TRUCK("Xe tải", 1, 20),

    // Xe cứu thương - độ ưu tiên cao nhất, tốc độ cao
    AMBULANCE("Xe cứu thương", 10, 60);

    private final String displayName;
    private final int priority;      // Mức độ ưu tiên (càng cao càng ưu tiên)
    private final int speed;         // Tốc độ (km/h)

    VehicleType(String displayName, int priority, int speed) {
        this.displayName = displayName;
        this.priority = priority;
        this.speed = speed;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getPriority() {
        return priority;
    }

    public int getSpeed() {
        return speed;
    }

    /**
     * Kiểm tra xem loại xe này có độ ưu tiên hay không (ví dụ: xe cứu thương)
     */
    public boolean isPriority() {
        return priority >= 5;
    }
}

