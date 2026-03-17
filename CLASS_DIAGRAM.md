# Class Diagram - Hệ Thống Mô Phỏng Giao Thông

```
┌─────────────────────────────────────────────────────────────────────────────────┐
│                        DESIGN PATTERNS & ARCHITECTURE                           │
└─────────────────────────────────────────────────────────────────────────────────┘

════════════════════════════════════════════════════════════════════════════════════
1. STATE PATTERN (Quản lý trạng thái đèn giao thông)
════════════════════════════════════════════════════════════════════════════════════

        ┌──────────────────────┐
        │ TrafficLightState    │ (Interface)
        │ <<interface>>        │
        ├──────────────────────┤
        │ + getStateName()     │
        │ + canPass()          │
        │ + getDuration()      │
        └──────────┬───────────┘
                   │
        ┌──────────┼──────────┐
        │          │          │
        ▼          ▼          ▼
   ┌────────┐  ┌────────┐  ┌────────┐
   │ Green  │  │ Yellow │  │ Red    │
   │ State  │  │ State  │  │ State  │
   ├────────┤  ├────────┤  ├────────┤
   │canPass │  │canPass │  │canPass │
   │= true  │  │= true  │  │= false │
   │        │  │        │  │        │
   │duration│  │duration│  │duration│
   │= 10s   │  │= 3s    │  │= 10s   │
   └────────┘  └────────┘  └────────┘

        ┌──────────────────────────┐
        │    TrafficLight          │
        ├──────────────────────────┤
        │ - currentState           │────────┐
        │ - observers: List        │        │ Uses
        ├──────────────────────────┤        │
        │ + subscribe()            │        │
        │ + unsubscribe()          │        │
        │ + changeState()          │        │
        │ + canPass()              │        │
        │ + notifyObservers()      │────────┘
        └──────────────────────────┘


════════════════════════════════════════════════════════════════════════════════════
2. OBSERVER PATTERN (Phương tiện quan sát đèn giao thông)
════════════════════════════════════════════════════════════════════════════════════

    ┌──────────────────────────────┐
    │ TrafficLightObserver         │ (Interface)
    │ <<interface>>                │
    ├──────────────────────────────┤
    │ + onTrafficLightChanged()    │
    └──────────┬───────────────────┘
               │ implements
        ┌──────┴──────┐
        │             │
        ▼             ▼
   ┌──────────┐  ┌──────────────┐
   │ Vehicle  │  │ (Others)     │
   │(abstract)│  │              │
   └──────────┘  └──────────────┘


════════════════════════════════════════════════════════════════════════════════════
3. FACTORY METHOD PATTERN (Tạo phương tiện)
════════════════════════════════════════════════════════════════════════════════════

        ┌─────────────────────┐
        │  VehicleFactory     │
        │  <<Factory>>        │
        ├─────────────────────┤
        │ + createRandomVehicle()     │
        │ + createVehicle(type)       │
        │ + createMultipleVehicles()  │
        └─────────────────────┘
               │ creates
        ┌──────┴──────┐
        │             │
        ▼             ▼
    ┌─────────┐  ┌─────────────┐
    │Standard │  │ Priority    │
    │Vehicle  │  │ Vehicle     │
    └─────────┘  └─────────────┘


════════════════════════════════════════════════════════════════════════════════════
4. COMPLETE CLASS HIERARCHY (Toàn bộ lớp)
════════════════════════════════════════════════════════════════════════════════════

┌─────────────────────────────────────────────────────────────────────────────┐
│                              entity Package                                  │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌──────────────────────────────┐                                           │
│  │ VehicleType                  │ (Enum)                                    │
│  ├──────────────────────────────┤                                           │
│  │ + MOTORCYCLE(priority=1)     │                                           │
│  │ + CAR(priority=2)            │                                           │
│  │ + TRUCK(priority=1)          │                                           │
│  │ + AMBULANCE(priority=10)     │                                           │
│  │ + isPriority()               │                                           │
│  └──────────────────────────────┘                                           │
│                                                                              │
│  ┌──────────────────────────────────────────────┐                           │
│  │ Vehicle (Abstract)                           │                           │
│  │ <<abstract>> implements Runnable,            │                           │
│  │               TrafficLightObserver           │                           │
│  ├──────────────────────────────────────────────┤                           │
│  │ # id: int                                    │                           │
│  │ # type: VehicleType                          │                           │
│  │ # canMove: volatile boolean                  │                           │
│  │ # distanceToIntersection: volatile int       │                           │
│  ├──────────────────────────────────────────────┤                           │
│  │ + getId()                                    │                           │
│  │ + getType()                                  │                           │
│  │ + getDistanceToIntersection()                │                           │
│  │ + hasPriority()                              │                           │
│  │ + canMove()                                  │                           │
│  │ + abstract move()                            │                           │
│  │ + run()                                      │                           │
│  │ + onTrafficLightChanged()                    │                           │
│  └────────────┬─────────────────────────────────┘                           │
│               │                                                             │
│        ┌──────┴──────┐                                                      │
│        │             │                                                      │
│        ▼             ▼                                                      │
│  ┌──────────────┐  ┌──────────────────┐                                   │
│  │StandardVehicle                    │PriorityVehicle                      │
│  ├──────────────┤  ├──────────────────┤                                   │
│  │- waitingAt   │  │- isEmergency:    │                                   │
│  │  Light       │  │  boolean         │                                   │
│  ├──────────────┤  ├──────────────────┤                                   │
│  │+ move()      │  │+ move()          │                                   │
│  │+ on Traffic  │  │+ on Traffic      │                                   │
│  │  LightChanged   │  LightChanged    │                                   │
│  │+ run()       │  │+ run()           │                                   │
│  │+ isWaiting() │  │+ isEmergency()   │                                   │
│  └──────────────┘  └──────────────────┘                                   │
│                                                                              │
│  ┌─────────────────────────────────────────────┐                           │
│  │ Intersection                                 │ (CRITICAL SECTION)        │
│  │ <<Thread Safe>>                              │                           │
│  ├─────────────────────────────────────────────┤                           │
│  │ - intersectionLock: ReentrantLock            │                           │
│  │ - waitingQueue: BlockingQueue<Vehicle>       │                           │
│  │ - trafficLight: TrafficLight                 │                           │
│  │ - vehiclesInIntersection: volatile int       │                           │
│  │ - vehiclesPassedCount: volatile int          │                           │
│  │ - trafficJamCount: volatile int              │                           │
│  ├─────────────────────────────────────────────┤                           │
│  │ + requestCrossing(Vehicle)                   │                           │
│  │ + crossIntersection(Vehicle)                 │ Synchronized!             │
│  │ + dequeueWaitingVehicle()                    │                           │
│  │ + getWaitingQueueSize()                      │                           │
│  │ + printStatistics()                          │                           │
│  └─────────────────────────────────────────────┘                           │
│                                                                              │
│  ┌─────────────────────────────────────────────┐                           │
│  │ TrafficLight                                 │                           │
│  │ (State Pattern + Observer Pattern)           │                           │
│  ├─────────────────────────────────────────────┤                           │
│  │ - currentState: TrafficLightState            │                           │
│  │ - observers: List<TrafficLightObserver>      │                           │
│  ├─────────────────────────────────────────────┤                           │
│  │ + subscribe(Observer)                        │                           │
│  │ + unsubscribe(Observer)                      │                           │
│  │ + changeState()                              │                           │
│  │ + canPass()                                  │                           │
│  │ + notifyObservers()                          │                           │
│  └─────────────────────────────────────────────┘                           │
└─────────────────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────────────────┐
│                         entity.factory Package                               │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌──────────────────────────────┐                                           │
│  │   VehicleFactory             │ (Factory Method Pattern)                  │
│  │   <<Factory>>                │                                           │
│  ├──────────────────────────────┤                                           │
│  │ + createRandomVehicle()      │                                           │
│  │ + createVehicle(type)        │                                           │
│  │ + createVehicle(type, dist)  │                                           │
│  │ + createMultiple(count)      │                                           │
│  └──────────────────────────────┘                                           │
│           │ creates                                                         │
│           ├─────────────────┬──────────────────────────────────┐           │
│           ▼                 ▼                                  ▼           │
│    StandardVehicle   StandardVehicle              PriorityVehicle        │
│    (MOTORCYCLE)      (CAR/TRUCK)                  (AMBULANCE)            │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────────────────┐
│                           engine Package                                     │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌──────────────────────────────────────────────┐                           │
│  │  SimulationEngine                            │                           │
│  │  (Facade Pattern)                            │                           │
│  ├──────────────────────────────────────────────┤                           │
│  │ - trafficLight: TrafficLight                 │                           │
│  │ - intersection: Intersection                 │                           │
│  │ - vehicleExecutor: ExecutorService           │                           │
│  │ - trafficLightThread: Thread                 │                           │
│  │ - running: volatile boolean                  │                           │
│  ├──────────────────────────────────────────────┤                           │
│  │ + start()                                    │                           │
│  │ + stop()                                     │                           │
│  │ - startVehicleGeneration()                   │                           │
│  │ - submitVehicle(Vehicle)                     │                           │
│  │ - printFinalReport()                         │                           │
│  │ + getIntersection()                          │                           │
│  └──────────────────────────────────────────────┘                           │
│           │                                                                 │
│           ├─ uses ──────┬─────────────────┐                                │
│           │             │                 │                                │
│           ▼             ▼                 ▼                                │
│     TrafficLight   Intersection    VehicleFactory                         │
│                                                                              │
│  ┌──────────────────────────────────────────────┐                           │
│  │  TrafficLightController                      │                           │
│  │  (Runs on Daemon Thread)                     │                           │
│  ├──────────────────────────────────────────────┤                           │
│  │ - trafficLight: TrafficLight                 │                           │
│  │ - running: volatile boolean                  │                           │
│  ├──────────────────────────────────────────────┤                           │
│  │ + run()                                      │                           │
│  │ + stop()                                     │                           │
│  └──────────────────────────────────────────────┘                           │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────────────────┐
│                        exception Package                                     │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌──────────────────────────┐  ┌──────────────────────────┐                 │
│  │ TrafficJamException      │  │ CollisionException       │                 │
│  │ <<Exception>>            │  │ <<Exception>>            │                 │
│  ├──────────────────────────┤  ├──────────────────────────┤                 │
│  │ Kẹt xe xảy ra            │  │ Va chạm xảy ra           │                 │
│  │ (Hàng chờ quá dài)       │  │ (Lock không đúng)        │                 │
│  └──────────────────────────┘  └──────────────────────────┘                 │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────────────────────────┐
│                           util Package                                       │
├─────────────────────────────────────────────────────────────────────────────┤
│                                                                              │
│  ┌──────────────────────────┐                                               │
│  │   TrafficLogger          │                                               │
│  │   <<Utility>>            │                                               │
│  ├──────────────────────────┤                                               │
│  │ + log(message)           │                                               │
│  │ + logVehicle()           │                                               │
│  │ + logTrafficLight()      │                                               │
│  │ + logStatistics()        │                                               │
│  │ + logError()             │                                               │
│  │ + logWarning()           │                                               │
│  └──────────────────────────┘                                               │
│                                                                              │
└─────────────────────────────────────────────────────────────────────────────┘

═════════════════════════════════════════════════════════════════════════════════════
THREAD LIFECYCLE DIAGRAM
═════════════════════════════════════════════════════════════════════════════════════

┌────────────────────────────────────────────────────────────────────────────┐
│                         MAIN THREAD                                         │
├────────────────────────────────────────────────────────────────────────────┤
│ main()                                                                       │
│  ├─ Create SimulationEngine                                                │
│  └─ engine.start()                                                         │
│      ├─ Create TrafficLight (shared resource)                              │
│      ├─ Create Intersection (critical section)                             │
│      ├─ Launch TrafficLightController Thread (Daemon)                      │
│      │   └─ Loop: change state every 10/3/10 seconds                       │
│      │      └─ Notify observers (vehicles)                                 │
│      │                                                                      │
│      ├─ Launch VehicleGenerator Thread (Daemon)                            │
│      │   └─ Loop: create vehicles every 0.5 seconds                        │
│      │      └─ Submit to ExecutorService                                   │
│      │                                                                      │
│      ├─ Wait 60 seconds                                                    │
│      └─ engine.stop() & print report                                       │
│                                                                              │
│  Vehicle Thread Pool (ExecutorService, max 50 threads)                     │
│  ├─ Vehicle #1 Thread                                                      │
│  │  └─ move()                                                              │
│  │     └─ intersection.crossIntersection()  [Lock acquired]                │
│  │                                                                          │
│  ├─ Vehicle #2 Thread                                                      │
│  │  └─ move()                                                              │
│  │     └─ intersection.crossIntersection()  [Waiting for lock]             │
│  │                                                                          │
│  └─ Vehicle #N Thread                                                      │
│     └─ move()                                                              │
│        └─ intersection.crossIntersection()  [Waiting for lock]             │
│                                                                              │
└────────────────────────────────────────────────────────────────────────────┘

═════════════════════════════════════════════════════════════════════════════════════
CRITICAL SECTION SYNCHRONIZATION
═════════════════════════════════════════════════════════════════════════════════════

┌─────────────────────────────────────────┐
│   Intersection.crossIntersection()      │
│   (Critical Section)                    │
├─────────────────────────────────────────┤
│                                         │
│  intersectionLock.lock()                │
│      ↓                                  │
│  Check: vehiclesInIntersection < 3?     │
│      ↓                                  │
│  Check: trafficLight.canPass() ||       │
│         vehicle instanceof              │
│         PriorityVehicle?                │
│      ↓                                  │
│  vehiclesInIntersection++               │
│      ↓                                  │
│  Thread.sleep(2000)                     │
│      ↓                                  │
│  vehiclesInIntersection--               │
│  vehiclesPassedCount++                  │
│      ↓                                  │
│  finally {                              │
│      intersectionLock.unlock()          │
│  }                                      │
│                                         │
└─────────────────────────────────────────┘

═════════════════════════════════════════════════════════════════════════════════════
SEQUENCE DIAGRAM: Một xe ô tô và một xe cứu thương đi qua ngã tư
═════════════════════════════════════════════════════════════════════════════════════

Time    Ô tô #01              Xe cứu thương #02      Giao lộ           Đèn
────────────────────────────────────────────────────────────────────────────────────
T0      [tạo]                 [tạo]                  [tạo]             [XANH]
        di_chuyển()           di_chuyển()
        
T1      khoảng cách           khoảng cách
        = 450m                = 480m                 

T2      khoảng cách           khoảng cách
        = 400m                = 420m
        
T3                                                  [đèn chuyển
                                                    VÀNG]
                              onTrafficLightChanged()
                              [bỏ qua]

T4      khoảng cách           khoảng cách
        = 350m                = 360m

T5      khoảng cách           khoảng cách
        = 300m                = 300m               [đèn chuyển
                                                    ĐỎ]
                              
                              onTrafficLightChanged()
                              [bỏ qua]

T6      khoảng cách           ✅ vượt ngã tư
        = 250m                

                                                    ← lock acquired
                                                    vehicles = 1

T7      khoảng cách
        = 200m                

                              requestCrossing()
                              [xếp hàng]

T8      khoảng cách           [chờ trong hàng]
        = 150m

T9      khoảng cách           [chờ trong hàng]
        = 100m

T10     khoảng cách           [chờ trong hàng]     [đèn chuyển
        = 50m                                       XANH]
                                                   onTrafficLightChanged()
                                                   Ô tô #01 [có thể đi]

T11     khoảng cách
        = 0m                  [chờ trong hàng]
        
        requestCrossing()                         ← lock acquired
        [xếp hàng]                                   vehicles = 1

                                                   onTrafficLightChanged()
                                                   Xe cứu thương #02
                                                   [bỏ qua đèn]

T12     [chờ trong hàng]      [chờ trong hàng]

T13                                                ← vehicles = 0
                                                   ← lock released
                                                   [Ô tô bắt đầu]
                                                   
                                                   ← lock acquired
                                                   vehicles = 1

T14     [quá ngã tư]

T15                                                ← vehicles = 0
                                                   [Ô tô xong]
                                                   ← lock released
                                                   
                                                   ← lock acquired
                                                   vehicles = 1

T16     ✅ qua thành công    [quá ngã tư]

                                                   ← vehicles = 0
T17                          ✅ qua thành công     [Xe cứu thương xong]
                                                   ← lock released

════════════════════════════════════════════════════════════════════════════════════
LEGEND
════════════════════════════════════════════════════════════════════════════════════

[Icon]     Ý nghĩa
──────     ──────────────────────────────────────────────────────────
+          Public method
-          Private method
#          Protected method
*          Abstract method
<<>>       Stereotype / Pattern
Abstract   Lớp trừu tượng
Interface  Giao diện
Enum       Kiểu liệt kê
⟶          Sử dụng / Tham chiếu
⟵          Implements / Extends
────       Composition
────■      Aggregation

════════════════════════════════════════════════════════════════════════════════════
SOLID PRINCIPLES APPLIED
════════════════════════════════════════════════════════════════════════════════════

S (Single Responsibility)
  • TrafficLight    → Chỉ quản lý đèn
  • Intersection    → Chỉ quản lý giao lộ
  • Vehicle         → Chỉ quản lý hành động phương tiện
  
O (Open/Closed)
  • Thêm VehicleType mới không cần sửa VehicleFactory
  • Thêm State mới không cần sửa TrafficLight logic

L (Liskov Substitution)
  • StandardVehicle và PriorityVehicle thay thế được cho Vehicle
  
I (Interface Segregation)
  • TrafficLightState: chỉ 3 methods cần thiết
  • TrafficLightObserver: chỉ 1 method cần thiết

D (Dependency Inversion)
  • Phụ thuộc abstraction (Interface)
  • Không phụ thuộc concrete classes

════════════════════════════════════════════════════════════════════════════════════
```

