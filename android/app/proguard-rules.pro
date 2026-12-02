# libmpv calls back into these from JNI by name
-keep class dev.jdtech.mpv.** { *; }
-keepclassmembers class * implements dev.jdtech.mpv.MPVLib$EventObserver { *; }
-keepclassmembers class * implements dev.jdtech.mpv.MPVLib$LogObserver { *; }

# debug tracing is for development builds only: strip it (and its string building) from release
-assumenosideeffects class android.util.Log {
    public static int d(...);
    public static int v(...);
}
