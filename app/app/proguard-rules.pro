# Sun Bhai AI - ProGuard Rules
# अभी Debug Build के लिए बेसिक नियम (Release Build में भी काम आएंगे)

-keepattributes Signature
-keepattributes *Annotation*

# OkHttp और Networking के लिए सुरक्षा नियम
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn javax.annotation.**
