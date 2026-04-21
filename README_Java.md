# Arrays Programming Problems — Java Solutions
### Advanced Topics in Data Structures and Algorithms

Solutions to 20 real-world array problems implemented in **Java 21**.  
Each file is self-contained with a `main()` method — compile and run directly.

---

## Problem List

| # | Problem | File | Output | Key Technique |
|---|---------|------|--------|---------------|
| 1 | Stock Profit Maximization | `Problem01StockProfit.java` | 865 | Greedy |
| 2 | Temperature Trend Analysis | `Problem02TemperatureTrend.java` | [1,1,4,2,1,1,0,0] | Monotonic Stack |
| 3 | Rainwater Trapping | `Problem03RainwaterTrapping.java` | 6 | Left/Right Max Arrays |
| 4 | Event Attendance Overlap | `Problem04EventAttendance.java` | 3 | Sweep Line |
| 5 | Task Scheduling (CPU Intervals) | `Problem05TaskScheduling.java` | 8 | Frequency Formula |
| 6 | Flight Seat Reservation | `Problem06FlightSeat.java` | Row 1, seats 3–5 | Linear Scan |
| 7 | Social Media Popularity Spike | `Problem07SocialMediaSpike.java` | **5** *(corrected)* | Longest Increasing Subarray |
| 8 | Bank Transaction Fraud Detection | `Problem08FraudDetection.java` | 1 | Sliding Window Median |
| 9 | Parking Lot Occupancy | `Problem09ParkingLot.java` | 3 | Sweep Line |
| 10 | Inventory Shortfall Alert | `Problem10InventoryShortfall.java` | [3, 4] | Linear Filter |
| 11 | Delivery Route Optimization | `Problem11DeliveryRoute.java` | 30 | Greedy |
| 12 | Sensor Data Spike Detection | `Problem12SensorSpike.java` | [1, 4, 6] | Local Maxima Scan |
| 13 | Employee Shift Overlap | `Problem13ShiftOverlap.java` | [3, 4] | Sweep Line |
| 14 | Movie Streaming Buffer | `Problem14StreamingBuffer.java` | **2** *(corrected)* | Sliding Window |
| 15 | Ride-Sharing Surge Pricing | `Problem15SurgePricing.java` | **[2,3,4,5]** *(corrected)* | Rolling Average |
| 16 | Online Store Flash Sale | `Problem16FlashSale.java` | **[1,2,3,4]** *(corrected)* | Sliding Window Sum |
| 17 | Traffic Congestion Detection | `Problem17TrafficCongestion.java` | [[2,3],[5,7]] | Global Avg + Interval Scan |
| 18 | Energy Consumption Spike | `Problem18EnergyConsumption.java` | [3, 6] | Longest Increasing Subarray |
| 19 | Warehouse Storage Optimization | `Problem19WarehouseStorage.java` | [0, 0, 0] | Nested Scan |
| 20 | Flight Delay Analyzer | `Problem20FlightDelay.java` | **3** *(corrected)* | Streak Counter |

---

## How to Run

```bash
# Compile a single file
javac Problem01StockProfit.java

# Run it
java Problem01StockProfit

# Compile all at once
javac *.java
```

No external libraries required — standard Java 21 only.

---

## Notes on Corrections

Several expected outputs in the original handout contain errors:

| # | Problem | PDF Says | Correct |
|---|---------|----------|---------|
| 7 | Social Media Spike | 4 | **5** — streak [90,91,95,96,97] has 5 elements |
| 14 | Streaming Buffer | 3 | **2** — [1,5] sums to 6 which exceeds buffer B=5 |
| 15 | Surge Pricing | [2,4,5] | **[2,3,4,5]** — hour 3 (value=25) exceeds avg=20 |
| 16 | Flash Sale | [1,2] | **[1,2,3,4]** — windows at indices 3 and 4 also exceed T=25 |
| 20 | Flight Delay | 2 | **3** — delay=5 satisfies the ≤5 on-time rule |
