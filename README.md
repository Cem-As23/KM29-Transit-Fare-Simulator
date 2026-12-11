# KM29 Distance-Based Transit Fare Simulator

A Java simulation modeling a distance-based **tap-in / tap-out** public transit fare collection system along Istanbul's 36-stop **KM29** bus route (*Marmara Eğitim Köyü – Cevizli Peronlar*).

## Fare & Refund Rules

Upon boarding (`tap-in`), the maximum base fare is deducted upfront. When alighting (`tap-out`), a partial refund is calculated based on the number of stops traveled:

| Distance Traveled | Refund Rate | Net Fare |
| :--- | :---: | :---: |
| **0 – 14 stops** | 50% | 27.50 TRY |
| **15 – 29 stops** | 25% | 41.25 TRY |
| **30+ stops** | 0% (Full Fare) | 55.00 TRY |

* **Base Fare:** `55.00 TRY`
* **Missed Tap-Out Penalty:** `20.00 TRY` (automatically deducted on the passenger's next tap-in if they failed to tap out on the previous trip).

## Key Features

* **Object-Oriented Architecture:** Clean separation of route topology (`KM29Route`), card state (`TransitCard`), and pricing logic (`FareCalculator`).
* **Edge-Case Handling:** Detects incomplete trips and enforces missed tap-out penalties.
* **Stop Density Heatmap:** Tracks boarding and alighting frequencies across all 36 stops and renders an ASCII distribution chart at the end of the simulation.

## How to Run

1. Compile the source files:
   ```bash
   javac src/*.java -d bin