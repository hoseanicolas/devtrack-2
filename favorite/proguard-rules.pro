# ProGuard rules for favorite dynamic feature module

# Keep all core module classes
-keep class com.sample.devtrack2.core.** { *; }
-keepclassmembers class com.sample.devtrack2.core.** { *; }

# Keep favorite module classes
-keep class com.sample.devtrack2.favorite.** { *; }
-keepclassmembers class com.sample.devtrack2.favorite.** { *; }

# Hilt
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-dontwarn dagger.hilt.**

# Glide
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep class * extends com.bumptech.glide.module.AppGlideModule { <init>(...); }
-dontwarn com.bumptech.glide.**

# Navigation
-keepnames class androidx.navigation.fragment.NavHostFragment
