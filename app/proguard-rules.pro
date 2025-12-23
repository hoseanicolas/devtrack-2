# Add project specific ProGuard rules here.

# Keep Kotlin Metadata
-keepattributes *Annotation*
-keepattributes RuntimeVisibleAnnotations
-keepattributes RuntimeInvisibleAnnotations
-keepattributes RuntimeVisibleParameterAnnotations
-keepattributes RuntimeInvisibleParameterAnnotations

# Preserve the line number information for debugging stack traces
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile

# Keep all core module classes
-keep class com.sample.devtrack2.core.** { *; }
-keepclassmembers class com.sample.devtrack2.core.** { *; }

# Keep Resource sealed class and all subclasses
-keep class com.sample.devtrack2.core.utils.Resource { *; }
-keep class com.sample.devtrack2.core.utils.Resource$Success { *; }
-keep class com.sample.devtrack2.core.utils.Resource$Error { *; }
-keep class com.sample.devtrack2.core.utils.Resource$Loading { *; }

# Retrofit & OkHttp
-keepattributes Signature
-dontwarn retrofit2.**
-keep class retrofit2.** { *; }
-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}
-dontwarn okhttp3.**
-dontwarn okio.**
-keep class okhttp3.** { *; }
-keep interface okhttp3.** { *; }

# Gson
-keep class com.google.gson.** { *; }
-keep class * implements com.google.gson.TypeAdapterFactory
-keep class * implements com.google.gson.JsonSerializer
-keep class * implements com.google.gson.JsonDeserializer
-keepclassmembers,allowobfuscation class * {
    @com.google.gson.annotations.SerializedName <fields>;
}

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keep @androidx.room.Dao class *
-dontwarn androidx.room.paging.**

# Hilt
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-keep class * extends dagger.hilt.android.internal.managers.ViewComponentManager$FragmentContextWrapper { *; }
-dontwarn dagger.hilt.**

# Navigation
-keepnames class androidx.navigation.fragment.NavHostFragment
-keepnames class * extends android.os.Parcelable
-keepnames class * extends java.io.Serializable

# Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-keepclassmembers class kotlinx.coroutines.** {
    volatile <fields>;
}
-dontwarn kotlinx.coroutines.**

# Glide
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep class * extends com.bumptech.glide.module.AppGlideModule { <init>(...); }
-keep public enum com.bumptech.glide.load.ImageHeaderParser$** {
    **[] $VALUES;
    public *;
}
-dontwarn com.bumptech.glide.**

# SQLCipher (sqlcipher-android)
-keep class net.zetetic.database.** { *; }
-dontwarn net.zetetic.database.**

# Data classes
-keepclassmembers class com.sample.devtrack2.core.data.source.remote.response.** { *; }
-keepclassmembers class com.sample.devtrack2.core.data.source.local.entity.** { *; }
-keepclassmembers class com.sample.devtrack2.core.domain.model.** { *; }

# App module classes
-keep class com.sample.devtrack2.ui.** { *; }
-keepclassmembers class com.sample.devtrack2.ui.** { *; }

# Dynamic Feature
-keep class com.sample.devtrack2.favorite.** { *; }
-keepclassmembers class com.sample.devtrack2.favorite.** { *; }

# Kotlin
-keep class kotlin.** { *; }
-keep class kotlin.Metadata { *; }
-dontwarn kotlin.**

# AndroidX Security Crypto (EncryptedSharedPreferences)
-keep class androidx.security.crypto.** { *; }
-keepclassmembers class androidx.security.crypto.** { *; }
-dontwarn androidx.security.crypto.**

# Tink (used by security-crypto)
-keep class com.google.crypto.tink.** { *; }
-dontwarn com.google.crypto.tink.**

# App Utils
-keep class com.sample.devtrack2.utils.** { *; }
-keepclassmembers class com.sample.devtrack2.utils.** { *; }

# Lottie
-dontwarn com.airbnb.lottie.**
-keep class com.airbnb.lottie.** { *; }
