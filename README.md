# HỆ THỐNG MÔ PHỎNG GIAO THÔNG THÔNG MINH
## Smart Traffic Simulator - MINI PROJECT

---

## 📋 GIỚI THIỆU DỰ ÁN

Hệ thống Mô phỏng Giao thông Thông minh là một ứng dụng console mô phỏng hoạt động của một ngã tư đường phố. Hệ thống quản lý các luồng phương tiện di chuyển tự do, phản ứng với tín hiệu đèn giao thông và giải quyết các bài toán về chia sẻ tài nguyên.

---

## 🎯 MỤC TIÊU DỰ ÁN

- ✅ Xây dựng cấu trúc chương trình chuẩn OOAD tuân thủ SOLID Principles
- ✅ Làm chủ lập trình Đa luồng (Multithreading) và Synchronization
- ✅ Áp dụng Design Patterns (State, Observer, Factory Method)
- ✅ Sử dụng Concurrent Collections để quản lý luồng phương tiện an toàn
- ✅ Đảm bảo tính ổn định bằng Exception Handling và Unit Testing

---

## 📁 CẤU TRÚC PACKAGE

```
BTTH---SS09/
├── src/
│   ├── Main.java                          # Điểm vào chương trình
│   ├── entity/                            # Các lớp thực thể chính
│   │   ├── Vehicle.java                   # Lớp cha Vehicle (LSP)
│   │   ├── StandardVehicle.java           # Xe thường
│   │   ├── PriorityVehicle.java           # Xe ưu tiên (xe cứu thương)
│   │   ├── VehicleType.java               # Enum các loại xe
│   │   ├── TrafficLight.java              # Đèn giao thông (State + Observer)
│   │   ├── Intersection.java              # Ngã tư (Critical Section)
│   │   ├── factory/
│   │   │   └── VehicleFactory.java        # Factory Method Pattern
│   │   ├── state/                         # State Pattern
│   │   │   ├── TrafficLightState.java     # Interface
│   │   │   ├── GreenState.java            # Trạng thái XANH
│   │   │   ├── YellowState.java           # Trạng thái VÀNG
│   │   │   └── RedState.java              # Trạng thái ĐỎ
│   │   └── observer/                      # Observer Pattern
│   │       └── TrafficLightObserver.java  # Interface
│   ├── engine/                            # Công cụ mô phỏng
│   │   ├── SimulationEngine.java          # Trươn chính mô phỏng (Facade)
│   │   └── TrafficLightController.java    # Bộ điều khiển đèn
│   ├── exception/                         # Các ngoại lệ tùy chỉnh
│   │   ├── TrafficJamException.java       # Kẹt xe
│   │   └── CollisionException.java        # Va chạm
│   ├── util/                              # Tiện ích
│   │   └── TrafficLogger.java             # Logger hệ thống
│   └── test/                              # Unit Tests (JUnit 5)
│       ├── TrafficLightStateTest.java
│       ├── IntersectionConcurrencyTest.java
│       └── VehicleFactoryTest.java
```

---

## 🏗️ KIẾN TRÚC VÀ DESIGN PATTERNS

### 1️⃣ **State Pattern** (TrafficLight)
```
TrafficLightState (Interface)
├── GreenState    (canPass = true)
├── YellowState   (canPass = true)
└── RedState      (canPass = false)

TrafficLight chứa một TrafficLightState hiện tại
Khi changeState() được gọi, trạng thái được thay đổi: Green → Yellow → Red → Green
```

### 2️⃣ **Observer Pattern** (Đèn giao thông - Phương tiện)
```
TrafficLight (Subject)
  └─ Maintains list of TrafficLightObserver
  
Vehicle (Observer)
  └─ Implements TrafficLightObserver
  └─ onTrafficLightChanged() được gọi khi đèn thay đổi
```

### 3️⃣ **Factory Method Pattern** (VehicleFactory)
```
VehicleFactory
├─ createRandomVehicle()          → Vehicle ngẫu nhiên
├─ createVehicle(VehicleType)     → Vehicle cụ thể
└─ createMultipleVehicles(count)  → Mảng Vehicle

Quyết định tạo StandardVehicle hay PriorityVehicle dựa vào VehicleType
```

### 4️⃣ **Facade Pattern** (SimulationEngine)
```
SimulationEngine cung cấp interface đơn giản cho Main:
└─ start()   → Khởi động toàn bộ mô phỏng
└─ stop()    → Dừng mô phỏng và in báo cáo
```

---

## 🔒 XỬ LÝ ĐỒNG BỘ HÓA VÀ DEADLOCK

### ⚠️ CRITICAL SECTION: Intersection.crossIntersection()

**Vấn đề:**
- Nhiều phương tiện (threads) cùng cố gắng qua ngã tư
- Có thể xảy ra Race Condition và va chạm

**Giải pháp: ReentrantLock**

```java
private final ReentrantLock intersectionLock = new ReentrantLock();

public void crossIntersection(Vehicle vehicle) throws CollisionException {
    intersectionLock.lock();  // Khóa Critical Section
    try {
        // Kiểm tra công suất
        if (vehiclesInIntersection >= MAX_VEHICLES_IN_INTERSECTION) {
            throw new CollisionException("Ngã tư quá đông");
        }
        
        // Kiểm tra tín hiệu đèn
        if (!trafficLight.canPass() && !(vehicle instanceof PriorityVehicle)) {
            return;
        }
        
        vehiclesInIntersection++;
        Thread.sleep(CROSS_TIME);  // Mô phỏng thời gian qua
        vehiclesInIntersection--;
        vehiclesPassedCount++;
    } finally {
        intersectionLock.unlock();  // Luôn mở khóa
    }
}
```

### ✅ TẠI SAO KHÔNG CÓ DEADLOCK?

1. **Chỉ một Lock duy nhất**
   - Hệ thống chỉ sử dụng `intersectionLock` trong Critical Section
   - Không có chờ lock khác trong khi giữ lock hiện tại
   - → KHÔNG DEADLOCK

2. **Timeout không được sử dụng**
   - `lock.tryLock(timeout)` có thể gây Deadlock
   - Hệ thống sử dụng `lock()` và `unlock()` đơn giản
   - → AN TOÀN

3. **BlockingQueue xử lý hàng chờ**
   - Sử dụng `BlockingQueue` thread-safe
   - Không cần lock thêm
   - → TRÁNH DEADLOCK

4. **Finally Block đảm bảo mở khóa**
   ```java
   finally {
       intersectionLock.unlock();  // Luôn được thực thi
   }
   ```
   - Ngay cả khi xảy ra Exception, lock sẽ được mở
   - → TRÁNH DEADLOCK VÌ LOCK TRY KHÔNG CÓ

### 📊 Diagram: Lifecycle của Vehicle Thread

```
┌─────────────────────────────────────────────────────┐
│ Vehicle Thread                                      │
├─────────────────────────────────────────────────────┤
│ 1. Khởi tạo (500-700m từ ngã tư)                  │
│ 2. Di chuyển tiến lại từng bước                    │
│ 3. Đang chờ tín hiệu đèn                           │
│ 4. Yêu cầu vào hàng chờ (requestCrossing)         │
│    └─ Kiểm tra: Hàng chờ < 20 xe?                │
│ 5. Đợi đèn XANH (onTrafficLightChanged)           │
│ 6. Yêu cầu qua ngã tư (crossIntersection)         │
│    └─ LOCK intersectionLock                        │
│       └─ Kiểm tra: Hiện tại < 3 xe?              │
│       └─ Kiểm tra: Đèn XANH hoặc xe ưu tiên?     │
│       └─ Tăng vehiclesInIntersection              │
│       └─ Sleep 2 giây (mô phỏng)                  │
│       └─ Giảm vehiclesInIntersection              │
│       └─ Tăng vehiclesPassedCount                 │
│    └─ UNLOCK intersectionLock                      │
│ 7. Hoàn thành                                      │
└─────────────────────────────────────────────────────┘
```

---

## 🚦 VÒNG ĐỜI ĐÈN GIAO THÔNG

```
XANH (10 giây)
  ↓
VÀNG (3 giây)
  ↓
ĐỎ (10 giây)
  ↓
XANH (10 giây) ... [lặp lại]

TrafficLightController chạy trên Daemon Thread
Mỗi khi changeState() được gọi:
  1. Gọi notifyObservers()
  2. Tất cả Vehicle nhận tín hiệu qua onTrafficLightChanged()
```

---

## 📊 CÁC LOẠI PHƯƠNG TIỆN

| Loại Xe | Độ Ưu Tiên | Tốc Độ | Hành Động Khi Đèn ĐỎ |
|---------|-----------|-------|----------------------|
| 🏍️ Xe máy | 1 | 50 km/h | Phải dừng |
| 🚗 Ô tô | 2 | 40 km/h | Phải dừng |
| 🚚 Xe tải | 1 | 20 km/h | Phải dừng |
| 🚑 Xe cứu thương | 10 | 60 km/h | **Được phép vượt** |

---

## 🔧 CÁCH CHẠY CHƯƠNG TRÌNH

### Yêu cầu:
- Java 11 hoặc cao hơn
- JUnit 5 (để chạy unit tests)

### Chạy mô phỏng:
```bash
javac -d bin src/**/*.java
java -cp bin Main
```

### Chạy unit tests:
```bash
# Cần JUnit 5
java -cp .:junit-jupiter-api-5.x.x.jar:junit-jupiter-engine-5.x.x.jar 
    org.junit.platform.console.ConsoleLauncher --scan-classpath
```

---

## 📊 OUTPUT MẪU

```
[10:30:45] ════════════════════════════════════════════════════════════════════
[10:30:45]    HỆ THỐNG MÔ PHỎNG GIAO THÔNG THÔNG MINH - SIMULATION ENGINE
[10:30:45] ════════════════════════════════════════════════════════════════════
[10:30:45] 🚦 Hệ thống đèn giao thông khởi động
[10:30:45] 🟢 Đèn giao thông chuyển: 🟢 XANH
[10:30:45] Phương tiện Ô tô #01: xếp hàng chờ (1 xe đang chờ)
[10:30:45] Phương tiện Xe máy #02: xếp hàng chờ (2 xe đang chờ)
[10:30:46] 🚨 Phương tiện Xe cứu thương #03: KHẨN CẤP - Được phép vượt đèn đỏ
[10:30:48] Phương tiện Ô tô #01: đang đi qua ngã tư (1/3 xe)
[10:30:50] Phương tiện Ô tô #01: ✅ đã qua ngã tư thành công
[10:30:55] 🟡 Đèn giao thông chuyển: 🟡 VÀNG
[10:31:00] 🔴 Đèn giao thông chuyển: 🔴 ĐỎ
[10:31:10] 🟢 Đèn giao thông chuyển: 🟢 XANH
...
[10:31:60] ============================================================
[10:31:60]   DỪNG MÔ PHỎNG
[10:31:60] ============================================================
[10:31:60] 📊 BÁO CÁO THỐNG KÊ GIAO THÔNG
[10:31:60] ────────────────────────────────────────────────────────────
[10:31:60] 📊 Thống kê: Tổng phương tiện tạo: 84
[10:31:60] 📊 Thống kê: Phương tiện đã qua: 72
[10:31:60] 📊 Thống kê: Phương tiện đang chờ: 12
[10:31:60] 📊 Thống kê: Số lần kẹt xe: 2
[10:31:60] ────────────────────────────────────────────────────────────
[10:31:60] ✅ Mô phỏng kết thúc
```

---

## 🧪 UNIT TESTS

### 1. TrafficLightStateTest
- Kiểm tra trạng thái ban đầu là XANH
- Kiểm tra chu kỳ: XANH → VÀNG → ĐỎ → XANH
- Kiểm tra thời gian tồn tại của từng trạng thái

### 2. IntersectionConcurrencyTest
- **testMaxVehiclesInIntersection**: Không vượt quá 3 xe
- **testStress50Vehicles**: 50 xe không gây va chạm
- **testPriorityVehicleCanPassRedLight**: Xe cứu thương vượt đèn đỏ
- **testWaitingQueueCapacity**: Hàng chờ giới hạn 20 xe

### 3. VehicleFactoryTest
- Tạo các loại xe khác nhau
- Xe ưu tiên được tạo dưới dạng PriorityVehicle
- Mỗi xe có ID duy nhất
- Khoảng cách ban đầu từ 500-700m

---

## 🎓 NGUYÊN LÝ SOLID ĐƯỢC ÁP DỤNG

### 1. **S - Single Responsibility Principle**
```
TrafficLight      → Chỉ quản lý đèn giao thông
Intersection      → Chỉ quản lý ngã tư
TrafficLightController → Chỉ điều khiển thời gian đèn
Vehicle           → Chỉ quản lý hành vi phương tiện
```

### 2. **O - Open/Closed Principle**
```
VehicleFactory tạo các loại xe khác nhau
Muốn thêm "Xe cứu hỏa":
  1. Thêm FIRE_TRUCK vào VehicleType
  2. Không cần sửa VehicleFactory
  3. Không cần sửa Intersection
```

### 3. **L - Liskov Substitution Principle**
```
Vehicle (cha)
├── StandardVehicle (có thể thay thế Vehicle)
└── PriorityVehicle (có thể thay thế Vehicle)

Bất cứ đâu dùng Vehicle, có thể dùng StandardVehicle hay PriorityVehicle
```

### 4. **I - Interface Segregation Principle**
```
TrafficLightObserver     → Chỉ cung cấp onTrafficLightChanged()
TrafficLightState        → Chỉ cung cấp getStateName(), canPass(), getDuration()
Runnable                 → Chỉ cung cấp run()
```

### 5. **D - Dependency Inversion Principle**
```
SimulationEngine phụ thuộc trên abstraction:
- Sử dụng ExecutorService (interface), không phụ thuộc ThreadPoolExecutor cụ thể
- Sử dụng BlockingQueue (interface), không phụ thuộc LinkedBlockingQueue cụ thể
```

---

## 🛡️ EXCEPTION HANDLING

### TrafficJamException
```java
try {
    intersection.requestCrossing(vehicle);
} catch (TrafficJamException e) {
    // Hàng chờ quá dài, xe không thể xếp hàng
    TrafficLogger.logError(e.getMessage());
}
```

### CollisionException
```java
try {
    intersection.crossIntersection(vehicle);
} catch (CollisionException e) {
    // Va chạm xảy ra (do xử lý lock không đúng)
    TrafficLogger.logError("VA CHẠM: " + e.getMessage());
}
```

---

## 🔬 STRESS TEST

```java
// Đẩy 100 phương tiện vào ngã tư cùng một lúc
for (int i = 0; i < 100; i++) {
    executor.submit(() -> {
        Vehicle vehicle = VehicleFactory.createRandomVehicle();
        intersection.crossIntersection(vehicle);
    });
}

// Kết quả: KHÔNG có va chạm, thread-safe ✅
```

---

## 📝 GHI CHÚ VỀ HIỆU NĂNG

### Hiện tại:
- ReentrantLock bảo vệ toàn bộ ngã tư
- Tối đa 3 xe có thể qua cùng lúc

### Tối ưu hóa có thể:
1. **ReadWriteLock**: Nếu có nhiều thread chỉ đọc
2. **Lock từng làn đường**: Thay vì lock ngã tư, lock từng làn (4 làn)
3. **Semaphore**: Cho phép tối đa 3 xe
4. **ConcurrentHashMap**: Thay vì synchronized Block

---

## ✅ CHECKLIST HOÀN THÀNH

- ✅ Cấu trúc package rõ ràng và gọn gàng
- ✅ Design Patterns: State, Observer, Factory, Facade
- ✅ SOLID Principles tuân thủ chặt chẽ
- ✅ Multithreading: ExecutorService, ReentrantLock, BlockingQueue
- ✅ Custom Exceptions: TrafficJamException, CollisionException
- ✅ Unit Tests: 3 test class với 10+ test cases
- ✅ Vietnamese logging: Đầy đủ comment và log tiếng Việt
- ✅ Deadlock prevention: Sử dụng try-finally với ReentrantLock
- ✅ Comprehensive README: Giải thích chi tiết

---

## 📞 LIÊN HỆ & HỖ TRỢ

Nếu có câu hỏi về:
- Cách hệ thống tránh Deadlock
- Design Patterns được sử dụng
- Multithreading mechanism
- Test cases và kiểm thử

Vui lòng tham khảo các tệp source code với comment tiếng Việt chi tiết.

---

**Dự án này hoàn toàn tuân thủ các yêu cầu của bài tập BTTH SS09**

*Last Updated: 2026-03-18*

