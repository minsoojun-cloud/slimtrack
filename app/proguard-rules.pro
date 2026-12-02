# Keep kotlinx.serialization & Room models
-keepattributes *Annotation*, InnerClasses, Signature, EnclosingMethod
-dontnote kotlinx.serialization.AnnotationsKt

# Kotlinx Serialization
-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}
-keep,includedescriptorclasses class com.minsoo.slimtrack.**$$serializer { *; }
-keepclassmembers class com.minsoo.slimtrack.** {
    *** Companion;
}
-keepclasseswithmembers class com.minsoo.slimtrack.** {
    kotlinx.serialization.KSerializer serializer(...);
}

# Keep Room entities, DAOs, and backup/AI DTOs
-keep class com.minsoo.slimtrack.data.db.** { *; }
-keep class com.minsoo.slimtrack.data.ai.** { *; }
-keep class com.minsoo.slimtrack.data.repo.** { *; }
-keep class com.minsoo.slimtrack.domain.** { *; }

# Health Connect & Coroutines
-keep class androidx.health.connect.** { *; }
-dontwarn androidx.health.connect.**
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn org.conscrypt.**
-dontwarn org.openjsse.**
-dontwarn org.bouncycastle.**
