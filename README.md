# 📱 Remote Volume Controller

A remote volume control application that allows users to control an Android device's volume from another device using Firebase Realtime Database.

The project connects an Android application with a web-based remote controller through Firebase, allowing users to increase volume, mute the device, and adjust volume remotely without requiring a direct Bluetooth or USB connection.

## ✨ Features

- **Remote Volume Control:** Control an Android device's volume from another device.
- **Volume Adjustment:** Adjust the device's volume using a slider.
- **Volume Increase:** Increase the volume remotely.
- **Mute Function:** Mute the Android device remotely.
- **Real-Time Communication:** Uses Firebase Realtime Database to communicate between the controller and Android application.
- **Cross-Device Communication:** Connects devices through the internet without requiring a direct physical connection.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Android application development |
| Android Studio | Android development environment |
| Jetpack Compose | Android user interface |
| Firebase Realtime Database | Real-time communication |
| HTML, CSS, JavaScript | Web-based remote controller |
| Git & GitHub | Version control and project hosting |

## 🏗️ System Architecture

The project consists of three main components:

1. **Web Controller:** Provides the interface for sending volume commands.
2. **Firebase Realtime Database:** Acts as the communication bridge between devices.
3. **Android Application:** Receives commands from Firebase and controls the Android device's volume.

### How It Works

```text
        MacBook / Computer
                |
                |
        Web-Based Controller
                |
                | Sends Commands
                |
                v
      Firebase Realtime Database
                |
                | Real-Time Updates
                |
                v
         Android Application
                |
                |
         Android Audio System
                |
                v
          Volume Changes
```

Both devices need an internet connection and access to the same Firebase project.

## 🔥 Firebase Configuration

Firebase Realtime Database is used to exchange commands and volume values between the web controller and the Android application.

The database structure used in the project is organized around the following paths:

```text
room1/
    |
    |--- command
    |
    |--- volume
```

### Database Values

**1. Command**

The `command` field stores the action sent by the web controller.

Example values:

- `NONE` – No pending command.
- `UP` – Increase volume.
- `MUTE` – Mute the device.

**2. Volume**

The `volume` field stores the volume value selected through the web controller's slider.

The Android application reads the updated value and applies the corresponding volume adjustment.

*Note: Keep the database paths, accepted command values, and volume format consistent with the actual implementation in both the web controller and Android application.*

## 🚀 Getting Started

Follow these steps to set up and run the Android application.

### Prerequisites

Before starting, make sure you have:

- Android Studio installed.
- JDK installed as required by the project's Gradle configuration.
- An Android device or emulator.
- A Google account.
- A Firebase project.
- An active internet connection.

### 1. Clone the Repository

Open your terminal and run:

```bash
git clone https://github.com/ShresthaKrishav07/Volume-controller-.git
```

Navigate into the project directory:

```bash
cd Volume-controller-
```

### 2. Open the Project in Android Studio

1. Open Android Studio.
2. Select **Open**.
3. Choose the cloned project folder.
4. Wait for Gradle synchronization to complete.
5. Resolve any dependency or SDK installation prompts.

### 3. Configure Firebase

The Android application needs to be connected to your own Firebase project.

1. Visit the [Firebase Console](https://console.firebase.google.com/).
2. Create a Firebase project or select an existing one.
3. Add an Android application to the Firebase project.
4. Enter the Android package name used by this project.
5. Download the `google-services.json` configuration file.
6. Place the file inside the Android app module directory:

```text
VolumeControl/
    |
    |--- app/
          |
          |--- google-services.json
          |
          |--- src/
          |
          |--- build.gradle.kts
```

7. Enable **Realtime Database** in the Firebase Console.
8. Configure the database URL and Firebase settings to match the application's implementation.

**Important:** The package name must match the actual Android application ID. Do not assume that it is the same as the project folder name.

### 4. Configure the Realtime Database

Open Firebase Console and navigate to:

**Build → Realtime Database**

Create the database and configure the required data structure.

The web controller and Android application must use the same Firebase project and database instance.

Make sure your Firebase security rules allow the intended authenticated clients to read and write the required data. Do not use unrestricted public read/write rules for a deployed application.

### 5. Configure the Web Controller

The web controller communicates with Firebase and sends commands to the Android application.

To connect it:

1. Open the web controller source file.
2. Locate its Firebase configuration.
3. Replace the configuration values with those from your own Firebase project.
4. Ensure the database URL is correct.
5. Ensure its database paths match those used by the Android application.
6. Open or host the web controller in a browser.

The web controller and Android application must point to the same Firebase Realtime Database.

*The web controller must also be available separately if it is not included in this Android repository.*

### 6. Run the Android Application

1. Connect your Android phone to your computer using USB, or start an Android emulator.
2. Enable USB debugging if using a physical device.
3. Select your connected device in Android Studio.
4. Click the **Run ▶** button.
5. Wait for the application to install and launch.

### 7. Connect and Test

Once the Android application and web controller are configured:

1. Launch the Android application.
2. Open the web controller on your computer.
3. Make sure both are connected to the same Firebase project.
4. Try increasing the volume.
5. Test the mute functionality.
6. Move the volume slider and check whether the Android device responds.

If the configuration is correct, Firebase will transfer the commands to the Android application.

## 🔐 Security Considerations

- Never upload Firebase service-account private keys or other secret credentials.
- Keep your Firebase database security rules properly configured.
- Do not expose unrestricted database write access.
- Use appropriate Firebase Authentication and database rules for production.
- Review configuration files before publishing your project publicly.

## 📂 Project Structure

The Android project follows the standard Android Studio project structure.

```text
VolumeControl/
│
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── ...
│   │       ├── res/
│   │       └── AndroidManifest.xml
│   │
│   ├── build.gradle.kts
│   └── google-services.json
│
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
└── README.md
```

*The exact file names and package structure may vary depending on the current project version.*

## 🧪 Testing

The project was developed and tested using an Android emulator.

Testing environment:

- Android Studio
- Pixel 5 emulator
- Android 14 (API 34)

The project was also intended for testing on a physical Android device.

## 🔮 Future Improvements

- Add support for multiple Android devices.
- Improve connection and synchronization status.
- Add secure user authentication.
- Improve error handling when the internet connection is interrupted.
- Add support for additional volume controls.
- Improve the web controller interface.

## 👨‍💻 Author

**Krishav Shrestha**

BSc CSIT Student

GitHub: [ShresthaKrishav07](https://github.com/ShresthaKrishav07)

---

## 📄 License

This project is available for educational and personal development purposes.

A formal open-source license has not yet been specified.
