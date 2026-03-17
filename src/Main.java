import engine.SimulationEngine;

/**
 * HỆ THỐNG MÔ PHỎNG GIAO THÔNG THÔNG MINH
 * SMART TRAFFIC SIMULATOR - MINI PROJECT
 *
 * Chương trình chính khởi động hệ thống mô phỏng giao thông
 *
 * Các chức năng chính:
 * 1. Quản lý phương tiện (Xe máy, Ô tô, Xe tải, Xe cứu thương)
 * 2. Điều khiển đèn giao thông (Xanh, Vàng, Đỏ)
 * 3. Xử lý va chạm và kẹt xe
 * 4. Thống kê lưu lượng giao thông
 *
 * Công nghệ sử dụng:
 * - Multithreading: ExecutorService, Thread, Daemon Thread
 * - Synchronization: ReentrantLock, BlockingQueue
 * - Design Patterns: State, Observer, Factory Method
 * - SOLID Principles: SRP, OCP, LSP
 */
public class Main {
    public static void main(String[] args) {
        // Khởi tạo và chạy engine mô phỏng
        SimulationEngine engine = new SimulationEngine();
        engine.start();
    }
}
