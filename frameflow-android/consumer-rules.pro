# Keep TensorFlow Lite runtime classes reachable when the host app is minified.
-keep class org.tensorflow.lite.** { *; }
