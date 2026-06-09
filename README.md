# ApexIntent - Android Intent Lesson

A simple Android application demonstrating the core concepts of Android Intents, specifically focusing on **Implicit Intents**, **Intent Filters**, and **Package Visibility**.

## Concepts Covered

### 1. Implicit Intents
Implicit intents do not name a specific component but instead declare a general action to perform. This allows the Android system to find all components that can handle that action across the device.
- **Example**: Sharing text content using `Intent.ACTION_SEND`.

### 2. Intent Filters
To receive implicit intents, an app must declare intent filters in its `AndroidManifest.xml`. These filters specify the types of intents the component is willing to accept.
- **Action**: The general action (e.g., `android.intent.action.SEND`).
- **Category**: Additional information (e.g., `android.intent.category.DEFAULT`).
- **Data**: The type of data (e.g., `text/plain`).

### 3. Package Visibility (`<queries>`)
Introduced in Android 11, the `<queries>` element is used to declare other apps your app needs to interact with. This improves user privacy by limiting app visibility.

## Code Walkthrough

### Sending an Intent (`MainActivity.kt`)
In the `MainActivity`, we prepare an intent to share plain text:
```kotlin
val intent = Intent(Intent.ACTION_SEND).apply {
    type = "text/plain"
}
// Note: Usually followed by startActivity(intent)
```

### Receiving an Intent (`AndroidManifest.xml`)
To allow this app to appear in the system share sheet:
```xml
<intent-filter>
    <action android:name="android.intent.action.SEND" />
    <category android:name="android.intent.category.DEFAULT"/>
    <data android:mimeType="text/plain"/>
</intent-filter>
```

### Declaring Visibility
To interact with other apps handling the same data type:
```xml
<queries>
    <intent>
        <action android:name="android.intent.action.SEND" />
        <category android:name="android.intent.category.DEFAULT"/>
        <data android:mimeType="text/plain"/>
    </intent>
</queries>
```

## Setup
- **Min SDK**: 24
- **Target SDK**: 36
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
