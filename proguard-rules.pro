# Add project specific ProGuard rules here.

# Keep native methods
-keepclasseswithmembernames class * {
    native <methods>;
}

# Keep classes from Room
-keep class androidx.room.** { *; }
-dontwarn androidx.room.**

# Keep Hilt classes
-keep class dagger.hilt.** { *; }
-keep class com.google.dagger.hilt.** { *; }
-dontwarn dagger.hilt.**
-dontwarn com.google.dagger.hilt.**

# Keep data classes
-keep class com.trevor.moneymanager.data.models.** { *; }

# Preserve line numbers for debugging
-keepattributes SourceFile,LineNumberTable
