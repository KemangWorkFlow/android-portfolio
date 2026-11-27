# Keep Hilt / Dagger generated classes readable in stack traces.
-keepnames class dagger.hilt.** { *; }

# kotlinx.serialization keeps generated serializers for @Serializable classes.
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.**

# Keep generic signatures for Retrofit-less OkHttp-free networking (none yet),
# but preserve for any future reflective DI.
-keepclassmembers class * {
    @javax.inject.Inject <init>(...);
}
