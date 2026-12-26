# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified
# in the build.gradle file.
# You can control which rules are applied by the build system using
# the proguardFiles setting in the build.gradle file.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

-keep class com.orangeprice.calculator.MainActivity { *; }
-keepclassmembers class com.orangeprice.calculator.MainActivity$CalculatorBridge {
    public *;
}
-keepclassmembers class * implements android.os.Parcelable {
    public static final android.os.Parcelable$Creator *;
}