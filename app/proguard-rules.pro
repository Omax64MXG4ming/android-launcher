# Preserve Cocos2d-x JNI classes and methods
-keep class org.cocos2dx.lib.** { *; }

# Preserve FMOD JNI classes and methods
-keep class org.fmod.** { *; }

# Preserve RobTop JNI classes and methods
-keep class com.customRobTop.** { *; }

# Preserve native methods and their containing classes
-keepclasseswithmembernames,includedescriptorclasses class * {
    native <methods>;
}

# Preserve classes accessed through JNI
-keepattributes *Annotation*
