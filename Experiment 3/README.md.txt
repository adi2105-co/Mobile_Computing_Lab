# 🎨 Canvas Pro: Modern Drawing App

A feature-rich Android drawing application built entirely with **Kotlin** and **Jetpack Compose**. This app demonstrates advanced usage of the Android Canvas API, custom paths, and Material Design 3 components.

## 🚀 About the Project
**Canvas Pro** is designed to be a lightweight but powerful digital whiteboard. Unlike basic drawing tutorials, this app features a professional UI with distinct tools for different artistic needs, including a transparency-supporting highlighter and a variable-size eraser.

## ✨ Key Features

### 🛠️ Professional Tools
* **🖊️ Pen Tool:** High-precision solid strokes for sketching and writing.
* **🖍️ Highlighter:** A semi-transparent marker that layers color (multiply effect) over existing drawings.
* **🧹 Eraser:** A dedicated tool to cleanly remove mistakes without clearing the whole screen.

### 🎛️ Dynamic Controls
* **Smart Toolbar:** Context-aware menus. Color palettes only appear when a drawing tool is selected.
* **Adjustable Stroke:** A precise slider to control brush thickness (5px to 60px).
* **Color Palette:** Curated set of modern, vibrant colors.

### ⚡ User Experience
* **Undo Function:** Instantly remove the last stroke.
* **Clear All:** Reset the canvas with a single tap.
* **Modern UI:** Built with Material3 `TopAppBar` and `NavigationBar` for a familiar, intuitive feel.

## 📱 Screenshots
*(Add your screenshots here. Drag and drop images into your GitHub repo and paste the links below)*

| **Drawing Interface** | **Tool Selection** |
|:---:|:---:|
| <img src="https://via.placeholder.com/250x500?text=Canvas+Drawing" width="200" /> | <img src="https://via.placeholder.com/250x500?text=Tools+Menu" width="200" /> |

## 🛠️ Tech Stack
* **Language:** Kotlin
* **UI Framework:** Jetpack Compose (Material3)
* **Graphics:** Android Canvas API & Native Path Drawing
* **Architecture:** Single Activity (No XML Layouts)
* **IDE:** Android Studio

## 🔧 How to Run
1.  **Clone the Repository:**
    ```bash
    git clone [https://github.com/your-username/canvas-pro.git](https://github.com/your-username/canvas-pro.git)
    ```
2.  **Open in Android Studio:**
    * Select "Open" and navigate to the project folder.
3.  **Sync Gradle:**
    * Ensure you have Internet access to download the Compose dependencies.
4.  **Run:**
    * Connect your Android device or use an Emulator (API 26+ recommended).
    * Click the green **Play** button.

## 🧩 Code Highlight
The app uses a custom data class to manage drawing paths, preserving specific styles (color, alpha, width) for every single stroke:

```kotlin
data class DrawnPath(
    val path: Path,
    val color: Color,
    val width: Float,
    val alpha: Float, // Supports transparency for Highlighter
    val isEraser: Boolean
)