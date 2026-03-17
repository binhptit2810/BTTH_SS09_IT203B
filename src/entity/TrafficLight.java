package entity;

import entity.observer.TrafficLightObserver;
import entity.state.*;
import util.TrafficLogger;

import java.util.ArrayList;
import java.util.List;

/**
 * Lớp đại diện cho đèn giao thông
 * Sử dụng State Pattern để quản lý các trạng thái (Xanh, Vàng, Đỏ)
 * Sử dụng Observer Pattern để thông báo cho các phương tiện khi thay đổi trạng thái
 */
public class TrafficLight {
    private TrafficLightState currentState;
    private final List<TrafficLightObserver> observers = new ArrayList<>();

    public TrafficLight() {
        // Bắt đầu với trạng thái xanh
        this.currentState = new GreenState();
    }

    /**
     * Đăng ký quan sát viên (phương tiện) để nhận thông báo
     */
    public void subscribe(TrafficLightObserver observer) {
        observers.add(observer);
    }

    /**
     * Hủy đăng ký quan sát viên
     */
    public void unsubscribe(TrafficLightObserver observer) {
        observers.remove(observer);
    }

    /**
     * Thông báo cho tất cả quan sát viên khi đèn thay đổi
     */
    private void notifyObservers() {
        String stateName = currentState.getStateName();
        for (TrafficLightObserver observer : observers) {
            observer.onTrafficLightChanged(stateName);
        }
    }

    /**
     * Chuyển đổi trạng thái đèn theo chu kỳ: Xanh -> Vàng -> Đỏ -> Xanh
     */
    public void changeState() {
        if (currentState instanceof GreenState) {
            currentState = new YellowState();
        } else if (currentState instanceof YellowState) {
            currentState = new RedState();
        } else {
            currentState = new GreenState();
        }

        TrafficLogger.logTrafficLight(currentState.getStateName());
        notifyObservers();
    }

    /**
     * Lấy trạng thái hiện tại của đèn
     */
    public TrafficLightState getCurrentState() {
        return currentState;
    }

    /**
     * Kiểm tra xem có thể đi qua hay không
     */
    public boolean canPass() {
        return currentState.canPass();
    }

    /**
     * Lấy tên trạng thái hiện tại
     */
    public String getStateName() {
        return currentState.getStateName();
    }
}

