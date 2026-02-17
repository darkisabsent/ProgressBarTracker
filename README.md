# ProgressBarTracker

A simple yet elegant Android application that demonstrates progress tracking functionality with an auto-incrementing progress bar. This app showcases fundamental Android development concepts including UI component management, handler-based timing, and activity lifecycle handling.

## 📱 Overview

ProgressBarTracker is an educational Android application built with Java that provides a visual demonstration of progress tracking. The app features a horizontal progress bar that automatically increments from 0% to 100% at one-second intervals, with full control over starting, pausing, and resuming the progress.

## ✨ Features

- **Auto-Incrementing Progress**: Progress automatically increments every second from 0% to 100%
- **Interactive Controls**: Single button interface with dynamic text (Start/Pause/Resume/Restart)
- **Real-Time Display**: Live percentage display updates alongside the visual progress bar
- **Lifecycle Management**: Automatically pauses when app goes to background and resumes when returning
- **Smart Reset**: Automatically resets to 0% when reaching 100% and restarted
- **Clean UI**: Minimal, centered design with clear visual feedback

## 🎯 Use Cases

- Learning Android development fundamentals
- Understanding Android Handler and Runnable concepts
- Demonstrating activity lifecycle methods
- UI component interaction examples
- Progress tracking implementation reference

## 🛠 Technical Details

### Built With
- **Language**: Java
- **Platform**: Android
- **UI Framework**: Android XML Layouts
- **Architecture**: Single Activity Application

### Key Components

#### MainActivity.java
The main activity class that handles all application logic:
- **Widget Management**: ProgressBar, TextView, and Button components
- **Progress Control**: Handler-based timer implementation with 1-second intervals
- **State Management**: Tracks current progress and running state
- **Lifecycle Handling**: Properly manages progress during onPause/onResume cycles

#### activity_main.xml
The layout file defining the user interface:
- **LinearLayout**: Vertical orientation with centered gravity
- **TextView**: Displays current progress percentage
- **ProgressBar**: Horizontal style progress indicator (0-100 range)
- **Button**: Multi-purpose control button for Start/Pause/Resume/Restart

#### androidManifest.xml
Application configuration:
- Defines the main launcher activity
- Sets application theme and metadata
- Package: `com.project.progressbar`

## 📋 Requirements

- Android SDK (Minimum API level based on your project configuration)
- Java Development Kit (JDK)
- Android Studio (recommended)
- AndroidX libraries

## 🚀 Installation & Setup

1. **Clone the Repository**
   ```bash
   git clone https://github.com/darkisabsent/ProgressBarTracker.git
   cd ProgressBarTracker
   ```

2. **Open in Android Studio**
   - Launch Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned repository directory
   - Wait for Gradle sync to complete

3. **Build the Project**
   - Click "Build" → "Make Project" or press `Ctrl+F9` (Windows/Linux) / `Cmd+F9` (Mac)

4. **Run the Application**
   - Connect an Android device or start an emulator
   - Click the "Run" button or press `Shift+F10` (Windows/Linux) / `Ctrl+R` (Mac)

## 📖 Usage

1. **Starting Progress**
   - Launch the app
   - Tap the "Start Progress" button
   - Watch the progress bar fill and percentage increase every second

2. **Pausing Progress**
   - While progress is running, tap the "Pause" button
   - Progress will stop at current percentage

3. **Resuming Progress**
   - After pausing, tap the "Resume" button
   - Progress continues from where it was paused

4. **Restarting Progress**
   - When progress reaches 100%, button changes to "Restart"
   - Tap "Restart" to begin from 0% again

5. **Background Behavior**
   - Press home or switch apps - progress automatically pauses
   - Return to the app - progress automatically resumes if it was running

## 📁 Project Structure

```
ProgressBarTracker/
├── MainActivity.java           # Main application logic
├── activity_main.xml          # UI layout definition
├── androidManifest.xml        # App configuration
└── README.md                  # This file
```

## 🔧 Implementation Highlights

- **Handler Pattern**: Uses Android Handler and Runnable for delayed execution
- **Event-Driven UI**: Button click listeners for user interaction
- **Lifecycle Awareness**: Properly implements onPause() and onResume()
- **State Preservation**: Maintains progress state across activity lifecycle
- **Dynamic UI Updates**: Real-time updates to both visual and textual progress indicators

## 🎓 Learning Points

This project is excellent for understanding:
- Android activity lifecycle management
- Handler and Runnable for timed operations
- UI widget initialization and interaction
- findViewById() and view binding concepts
- Button click event handling
- Progress bar manipulation
- TextView dynamic text updates
- Layout design with LinearLayout

## 🤝 Contributing

Contributions are welcome! Feel free to:
- Report bugs
- Suggest new features
- Submit pull requests
- Improve documentation

## 📄 License

This project is open source and available for educational purposes.

## 👤 Author

**darkisabsent**
- GitHub: [@darkisabsent](https://github.com/darkisabsent)

## 🙏 Acknowledgments

Created as a learning resource for Android development fundamentals.

---

*Simple, educational, and effective - Perfect for learning Android progress tracking!*
