# Keep kotlinx.serialization generated serializers for our data models.
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.**

-keepclassmembers class com.awaaz.app.data.** {
    *** Companion;
}
-keepclasseswithmembers class com.awaaz.app.data.** {
    kotlinx.serialization.KSerializer serializer(...);
}
