# --- OSINT Search proguard ---
-keepattributes Signature, *Annotation*, InnerClasses
-dontwarn org.slf4j.impl.StaticLoggerBinder

# Gson
-keep class com.jb.osintsearch.model.** { *; }
-keep class com.google.gson.reflect.TypeToken { *; }
-keepclassmembers class * implements com.google.gson.TypeAdapterFactory { *; }

# Retrofit / OkHttp
-keepclasseswithmembers class * {
    @retrofit2.http.* <methods>;
}
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn retrofit2.**

# Room
-keep class * extends androidx.room.RoomDatabase { <init>(); }

# iText7
-dontwarn com.itextpdf.**
-keep class com.itextpdf.** { *; }

# Adapters
-keep class com.jb.osintsearch.ui.** { *; }