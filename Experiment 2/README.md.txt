# 📱 Experiment 2: Cellular Co-Channel Reuse Game

An educational Android application built with **Kotlin** and **Jetpack Compose** to demonstrate the concept of **Frequency Reuse** in Wireless Communications.

## 🚀 About the Project
This app is a gamified simulation of cellular network planning. It challenges users to calculate the **Cluster Size (N)** based on the shift parameters **i** and **j** used to locate co-channel cells in a hexagonal grid.

**Core Concept:**
In cellular networks, frequency channels are reused in different cells to increase capacity. The distance between two cells using the same frequency (co-channel cells) is determined by the cluster size $N$.

## 🎮 How to Play
1. The app generates random values for **i** (shift along 60° axis) and **j** (shift along 0° axis).
2. The user must calculate the correct Cluster Size ($N$) using the cellular reuse formula.
3. Enter the value and click **Check Answer**.
4. **Visual Feedback:**
   - If correct, the grid lights up to show the **Reference Cell (Red)** and the **Co-Channel Neighbors (Blue)**.
   - If incorrect, the correct formula is displayed.

## 🧮 The Mathematics
The relationship between the shift parameters ($i, j$) and the Cluster Size ($N$) is given by:

$$N = i^2 + i \cdot j + j^2$$

**Common Examples:**
| i | j | Cluster Size (N) |
|---|---|------------------|
| 1 | 1 | **3** |
| 2 | 1 | **7** |
| 0 | 3 | **9** |
| 2 | 2 | **12** |

## 🛠️ Tech Stack
* **Language:** Kotlin
* **UI Toolkit:** Jetpack Compose (Modern Android UI)
* **Architecture:** Single Activity (No XML Layouts)
* **IDE:** Android Studio Ladybug/Koala

## 📸 Screenshots
*(You can upload the screenshots you took here. Drag and drop them into your GitHub repo issue or folder and paste the link here)*

<img src="https://via.placeholder.com/300x600?text=Game+Screen" width="250" />

## 🔧 How to Run
1. Clone this repository.
2. Open the project in **Android Studio**.
3. Sync Gradle files (Ensure you are using JDK 17+).
4. Run on an Emulator or Physical Device.
   * *Note: Requires Android SDK 35 or higher.*

## 👨‍💻 Author
* **Name:** [Your Name Here]
* **Experiment:** Wireless Communication Lab - Exp 2

---
*Built for educational purposes to demonstrate Hexagonal Cellular Geometry.*