# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.

# Fix for Missing class java.lang.invoke.StringConcatFactory
-dontwarn java.lang.invoke.StringConcatFactory

##---------------Begin: proguard configuration for ViewBinding ----------
-keep class androidx.viewbinding.** { *; }
-keep class * implements androidx.viewbinding.ViewBinding {
  public static *** inflate(...);
  public static *** bind(android.view.View);
}

##---------------Begin: proguard configuration for Data Classes ----------
-keep class com.ahmaddudayef.moviesmade.core.data.remote.response.** { *; }
-keep class com.ahmaddudayef.moviesmade.core.data.local.entity.** { *; }
-keep class com.ahmaddudayef.moviesmade.core.domain.model.** { *; }

##---------------Begin: proguard configuration for Koin ----------
-keepclassmembers class * {
    @org.koin.core.annotation.KoinInternalApi *;
}
-dontwarn org.koin.**
