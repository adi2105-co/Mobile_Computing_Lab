# 📡 Experiment 3: Bluetooth File Transfer

An Android application that demonstrates **Wireless File Transfer** between devices using the Bluetooth protocol. This project implements a text-to-file conversion and shares it using Android's native Bluetooth stack.

## 🚀 About the Project
This app was built to demonstrate how data is packetized and transmitted over the 2.4GHz ISM band (Bluetooth). Instead of complex socket programming, this implementation uses the robust **Android Share Intent (`ACTION_SEND`)** to ensure compatibility with all Android versions and device manufacturers.

**Core Functionality:**
1.  **Input:** User types a message (Payload).
2.  **Processing:** App converts the text into a temporary `.txt` file.
3.  **Transmission:** The file is handed off to the Bluetooth system service for discovery and transfer.

## 📱 Features
* **📝 Dynamic File Creation:** Instantly generates files from user text.
* **⚡ Native Performance:** Uses the system's optimized Bluetooth stack.
* **🔒 Secure Sharing:** Implements `StrictMode.VmPolicy` to handle file URI exposure.
* **🎨 Modern UI:** Built completely with **Jetpack Compose** (Material3).

## 📸 Screenshots
*(Take a screenshot of the app and the "Share via Bluetooth" menu and upload them here)*

| **App Interface** | **Bluetooth Selection** |
|:---:|:---:|
| <img src="https://via.placeholder.com/250x500?text=App+Input" width="200" /> | <img src="https://via.placeholder.com/250x500?text=Share+Menu" width="200" /> |

## 🛠️ Technical Details
* **Language:** Kotlin
* **Minimum SDK:** 24 (Android 7.0)
* **Target SDK:** 35 (Android 15)
* **Permissions Used:**
    * `BLUETOOTH` & `BLUETOOTH_ADMIN` (Legacy)
    * `BLUETOOTH_CONNECT` (Android 12+)
    * `READ_EXTERNAL_STORAGE` / `WRITE_EXTERNAL_STORAGE`

## 🔧 How to Run
1.  Clone the repository.
2.  Open in **Android Studio**.
3.  **Important:** This app requires a **Physical Device** to test Bluetooth (Emulators often lack Bluetooth radios).
4.  Connect two Android phones.
5.  Type a message on Phone A -> Click Send -> Select Phone B.
6.  Accept the file on Phone B.

## 👨‍💻 Author
* **Name:** [Your Name Here]
* **Experiment:** Mobile Application Development - Exp 3

---
*Built for educational purposes to demonstrate Bluetooth Intent sharing.*