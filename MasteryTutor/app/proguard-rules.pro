# Mastery Tutor ProGuard Rules

# Keep Anthropic API DTOs (Gson serialization)
-keep class com.masterytutor.app.data.remote.dto.** { *; }
-keepattributes *Annotation*
-keepattributes Signature

# Keep Room entities
-keep class com.masterytutor.app.data.local.db.entity.** { *; }

# Gson
-keepclassmembers,allowobfuscation class * {
    @com.google.gson.annotations.SerializedName <fields>;
}

# OkHttp
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn javax.annotation.**
-keepnames class okhttp3.internal.publicsuffix.PublicSuffixDatabase

# Retrofit
-keepattributes Exceptions
-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}
-dontwarn retrofit2.**

# Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}

# Hilt
-dontwarn com.google.dagger.**

# Security Crypto
-keep class androidx.security.crypto.** { *; }
