# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.

# Keep Room entities
-keep class com.clinicasangabriel.data.model.** { *; }

# Keep Retrofit model classes
-keep class com.clinicasangabriel.data.api.** { *; }

# Keep enums
-keepclassmembers enum * { *; }
