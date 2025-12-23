# Consumer rules for core module
# These rules are applied to modules that consume this library

# Keep all core module public API classes
-keep class com.sample.devtrack2.core.** { *; }
-keepclassmembers class com.sample.devtrack2.core.** { *; }

# Keep domain models
-keep class com.sample.devtrack2.core.domain.model.** { *; }
-keepclassmembers class com.sample.devtrack2.core.domain.model.** { *; }

# Keep use cases
-keep class com.sample.devtrack2.core.domain.usecase.** { *; }
-keepclassmembers class com.sample.devtrack2.core.domain.usecase.** { *; }

# Keep repository interfaces and implementations
-keep class com.sample.devtrack2.core.domain.repository.** { *; }
-keep class com.sample.devtrack2.core.data.repository.** { *; }
-keepclassmembers class com.sample.devtrack2.core.data.repository.** { *; }

# Keep data sources
-keep class com.sample.devtrack2.core.data.source.local.** { *; }
-keep class com.sample.devtrack2.core.data.source.remote.** { *; }
-keepclassmembers class com.sample.devtrack2.core.data.source.local.** { *; }
-keepclassmembers class com.sample.devtrack2.core.data.source.remote.** { *; }

# Keep Room DAO
-keep class com.sample.devtrack2.core.data.source.local.room.** { *; }
-keepclassmembers class com.sample.devtrack2.core.data.source.local.room.** { *; }

# Keep Resource sealed class and subclasses
-keep class com.sample.devtrack2.core.utils.Resource { *; }
-keep class com.sample.devtrack2.core.utils.Resource$* { *; }
-keepclassmembers class com.sample.devtrack2.core.utils.Resource { *; }
-keepclassmembers class com.sample.devtrack2.core.utils.Resource$* { *; }

# Keep all utils
-keep class com.sample.devtrack2.core.utils.** { *; }
-keepclassmembers class com.sample.devtrack2.core.utils.** { *; }

# Keep DI modules
-keep class com.sample.devtrack2.core.di.** { *; }
-keepclassmembers class com.sample.devtrack2.core.di.** { *; }

# Keep data classes for Gson
-keepclassmembers class com.sample.devtrack2.core.data.source.remote.response.** { *; }
-keepclassmembers class com.sample.devtrack2.core.data.source.local.entity.** { *; }

# Keep Room entities
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keepclassmembers class * extends androidx.room.RoomDatabase { *; }

# Keep Hilt generated classes
-keep class dagger.hilt.** { *; }
-keep class * extends dagger.hilt.internal.GeneratedComponent { *; }
-keep class * implements dagger.hilt.internal.GeneratedComponent { *; }
-keepclasseswithmembers class * {
    @dagger.hilt.* <methods>;
}
-keepclasseswithmembers class * {
    @javax.inject.* <fields>;
}
-keepclasseswithmembers class * {
    @javax.inject.* <methods>;
}
