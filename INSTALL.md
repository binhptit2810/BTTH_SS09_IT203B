# HƯỚNG DẪN CÀI ĐẶT & CHẠY CHƯƠNG TRÌNH

## 📋 YÊU CẦU HỆ THỐNG

### Yêu cầu tối thiểu
- **Java:** JDK 11 hoặc cao hơn
- **OS:** Windows / Linux / macOS
- **RAM:** 512 MB trở lên
- **Disk:** 50 MB

### Công cụ khác (tuỳ chọn)
- IDE: IntelliJ IDEA, Eclipse, VS Code
- Build tool: Maven, Gradle (không bắt buộc)
- JUnit 5 (nếu muốn chạy unit tests)

---

## ✅ BƯỚC 1: KIỂM TRA JAVA ĐÃ CÀI ĐẶT

### Windows (PowerShell)
```powershell
java -version
javac -version
```

### Linux / macOS (Terminal)
```bash
java -version
javac -version
```

**Kết quả mong đợi:**
```
openjdk version "11.0.x" (hoặc cao hơn)
```

Nếu chưa cài, tải từ: https://www.oracle.com/java/technologies/downloads/

---

## 📂 BƯỚC 2: CHUẨN BỊ THƯ MỤC DỰ ÁN

```
BTTH---SS09/
├── src/              (folder chứa mã nguồn)
├── bin/              (folder sẽ tự tạo khi biên dịch)
├── README.md
├── CLASS_DIAGRAM.md
└── SUMMARY.md
```

**Nếu chưa có folder `bin`, tự tạo:**

### Windows (PowerShell)
```powershell
mkdir bin
```

### Linux / macOS (Terminal)
```bash
mkdir bin
```

---

## 🔨 BƯỚC 3: BIÊN DỊCH CODE

### Windows (PowerShell)

Mở PowerShell tại thư mục project:
```powershell
cd "C:\Users\Dell\OneDrive\Documents\DuLieuCaNhan\Java Andvanced\BTTH---SS09"
```

Biên dịch toàn bộ:
```powershell
$files = Get-ChildItem -Path src -Include *.java -Recurse -Exclude "*Test*" `
         | Select-Object -ExpandProperty FullName
javac -d bin -encoding UTF-8 @files
```

**Hoặc (cách khác):**
```powershell
javac -d bin -encoding UTF-8 src/Main.java src/entity/*.java `
  src/entity/state/*.java src/entity/observer/*.java `
  src/entity/factory/*.java src/engine/*.java src/exception/*.java src/util/*.java
```

### Linux / macOS (Terminal)

Mở Terminal tại thư mục project:
```bash
cd ~/path/to/BTTH---SS09
```

Biên dịch toàn bộ:
```bash
find src -name "*.java" -not -name "*Test*" | xargs javac -d bin -encoding UTF-8
```

**Hoặc (cách khác):**
```bash
javac -d bin -encoding UTF-8 \
  src/Main.java \
  src/entity/*.java \
  src/entity/state/*.java \
  src/entity/observer/*.java \
  src/entity/factory/*.java \
  src/engine/*.java \
  src/exception/*.java \
  src/util/*.java
```

### ✅ Kết quả biên dịch thành công
- Không có lỗi trong terminal
- Thư mục `bin/` chứa các file `.class`

---

## 🚀 BƯỚC 4: CHẠY CHƯƠNG TRÌNH

### Windows (PowerShell)
```powershell
java -cp bin Main
```

### Linux / macOS (Terminal)
```bash
java -cp bin Main
```

### 📊 Output
Chương trình sẽ chạy trong 60 giây và hiển thị:

1. **Header:**
   ```
   [HH:MM:SS] ════════════════════════════════════════════════════════════════════
   [HH:MM:SS]    HỆ THỐNG MÔ PHỎNG GIAO THÔNG THÔNG MINH - SIMULATION ENGINE
   [HH:MM:SS] ════════════════════════════════════════════════════════════════════
   ```

2. **Log events:**
   ```
   [HH:MM:SS] 🚦 Hệ thống đèn giao thông khởi động
   [HH:MM:SS] Phương tiện Ô tô #01: xếp hàng chờ (1 xe đang chờ)
   [HH:MM:SS] 🟢 Đèn giao thông chuyển: 🟢 XANH
   ...
   ```

3. **Final report:**
   ```
   [HH:MM:SS] 📊 BÁO CÁO THỐNG KÊ GIAO THÔNG
   [HH:MM:SS] ────────────────────────────────────────────────────────────
   [HH:MM:SS] 📊 Thống kê: Tổng phương tiện tạo: XX
   [HH:MM:SS] 📊 Thống kê: Phương tiện đã qua: XX
   [HH:MM:SS] 📊 Thống kê: Phương tiện đang chờ: X
   [HH:MM:SS] 📊 Thống kê: Số lần kẹt xe: X
   [HH:MM:SS] ✅ Mô phỏng kết thúc
   ```

---

## 🧪 BƯỚC 5: CHẠY UNIT TESTS (TUỲ CHỌN)

### Cài đặt JUnit 5

#### Windows (PowerShell)

1. Tải JAR files từ: https://junit.org/junit5/docs/current/user-guide/
2. Hoặc dùng Maven:
```powershell
# Cần cài Maven trước
mvn test
```

#### Linux / macOS (Terminal)

```bash
# Cần cài Maven trước
mvn test
```

### Hoặc chạy test thủ công (nếu có JUnit 5 JAR)

```bash
java -cp bin:junit-jupiter-api-5.x.x.jar:junit-platform-console-standalone-1.x.x.jar \
     org.junit.platform.console.ConsoleLauncher --scan-classpath
```

**Lưu ý:** Test classes hiện chưa được biên dịch (cần JUnit 5 library)

---

## 🐛 TROUBLESHOOTING

### Lỗi: "javac: command not found"
**Giải pháp:** Java chưa được thêm vào PATH
- Windows: Thêm `C:\Program Files\Java\jdk-xx\bin` vào Environment Variables
- Linux/Mac: Export PATH: `export PATH=$PATH:/usr/libexec/java_home/bin`

### Lỗi: "package entity does not exist"
**Giải pháp:** Biên dịch toàn bộ file cùng lúc, không biên dịch từng file

### Lỗi: "Cannot find main class Main"
**Giải pháp:** Chỉ định classpath đúng: `java -cp bin Main`

### Chương trình chạy nhưng log hiển thị lỗi encoding
**Giải pháp:** Bình thường trên Windows Console, code vẫn chạy đúng

### Không thấy output
**Giải pháp:** 
- Chờ 2-3 giây để daemon thread khởi động
- Kiểm tra console đang chạy hay không

---

## 📝 CÁCH CHỈNH SỬA THAM SỐ SIMULATION

Mở file `src/engine/SimulationEngine.java`:

```java
// Dòng 25-26
private static final int THREAD_POOL_SIZE = 50;        // Số thread tối đa
private static final int SIMULATION_DURATION = 60;     // Thời gian chạy (giây)
```

Dòng `src/entity/Intersection.java`:
```java
// Dòng 25-26
private static final int MAX_VEHICLES_IN_INTERSECTION = 3;   // Max xe qua cùng lúc
private static final int CROSS_TIME = 2000;                  // Thời gian qua (ms)
```

Sau khi chỉnh sửa, biên dịch lại rồi chạy.

---

## 📚 CÁCH THÊM LOẠI XE MỚI

Ví dụ: Thêm "Xe cứu hỏa"

### 1. Sửa `src/entity/VehicleType.java`:
```java
public enum VehicleType {
    // ... existing ...
    FIRE_TRUCK("Xe cứu hỏa", 10, 65);  // Thêm dòng này
    // ... rest ...
}
```

### 2. Biên dịch lại:
```powershell
javac -d bin -encoding UTF-8 src/entity/VehicleType.java
```

### 3. Chạy chương trình:
```powershell
java -cp bin Main
```

VehicleFactory sẽ tự tạo FIRE_TRUCK như PriorityVehicle (vì priority >= 5)

---

## 🔧 CÁCH CUSTOM CÁC THÀNH PHẦN

### Thay đổi thời gian đèn giao thông

File `src/entity/state/GreenState.java`:
```java
private static final int DURATION = 10;  // Thay số giây ở đây
```

### Thay đổi công suất hàng chờ

File `src/entity/Intersection.java`:
```java
private final BlockingQueue<Vehicle> waitingQueue = new LinkedBlockingQueue<>(20);  // Thay 20 thành số khác
```

### Thay đổi khoảng cách ban đầu xe

File `src/entity/factory/VehicleFactory.java`:
```java
private static final int INITIAL_DISTANCE = 500;  // Thay 500 thành số mét khác
```

---

## 📖 TÀI LIỆU THÊM

- **README.md** - Hướng dẫn chi tiết, giải thích Deadlock
- **CLASS_DIAGRAM.md** - Sơ đồ lớp và sequence diagram
- **SUMMARY.md** - Tóm tắt dự án

---

## ✨ MẸO & THỦ THUẬT

### 1. Lưu output vào file
```bash
# Windows (PowerShell)
java -cp bin Main | Out-File output.txt

# Linux/Mac
java -cp bin Main > output.txt
```

### 2. Chạy multiple lần
```bash
# Windows (PowerShell)
For ($i=1; $i -le 3; $i++) { java -cp bin Main }

# Linux/Mac
for i in {1..3}; do java -cp bin Main; done
```

### 3. Kiểm tra file đã biên dịch
```bash
# Windows
Get-ChildItem -Path bin -Recurse | Measure-Object

# Linux/Mac
find bin -name "*.class" | wc -l
```

---

## ✅ CHECKLIST CÀI ĐẶT

- [ ] Java 11+ được cài đặt
- [ ] Folder `bin/` đã tạo
- [ ] Code đã biên dịch (không có lỗi)
- [ ] `bin/` chứa `.class` files
- [ ] Chạy `java -cp bin Main` thành công
- [ ] Thấy log output trên console
- [ ] Chương trình chạy 60 giây
- [ ] Thấy báo cáo cuối cùng

---

**Nếu gặp vấn đề, hãy tham khảo phần TROUBLESHOOTING ở trên.**

*Phiên bản: 1.0*  
*Cập nhật: 2026-03-18*

