# What the APK actually is

The `suki-blood-native-apk` artifact is built with blood-native, which uses
Expo / React Native's Fabric renderer as the Android host.

- Blood logic and view trees compile to machine code in release builds.
- The APK still contains React Native, Expo and the JS runtime; it is not a
  zero-Java pure Blood APK.
- A pure Blood APK needs the official `ui.android` NativeActivity lane
  (`android:hasCode="false"`, C23 host, Android NDK).
