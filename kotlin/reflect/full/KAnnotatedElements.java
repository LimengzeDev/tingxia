package kotlin.reflect.full

import kotlin.jvm.internal.Intrinsics
import kotlin.reflect.KAnnotatedElement

@JvmSynthetic
public inline fun <reified T : Annotation> KAnnotatedElement.findAnnotation(): T? {
   var var2: java.util.Iterator = var0.getAnnotations().iterator();

   var var1: java.lang.annotation.Annotation;
   do {
      if (!var2.hasNext()) {
         var3 = null;
         break;
      }

      var3 = var2.next();
      var1 = var3 as java.lang.annotation.Annotation;
      Intrinsics.reifiedOperationMarker(3, "T");
   } while (!(var1 instanceof java.lang.annotation.Annotation));

   Intrinsics.reifiedOperationMarker(1, "T?");
   return (T)(var3 as java.lang.annotation.Annotation);
}

@JvmSynthetic
public inline fun <reified T : Annotation> KAnnotatedElement.hasAnnotation(): Boolean {
   var var3: java.util.Iterator = var0.getAnnotations().iterator();

   var var2: java.lang.annotation.Annotation;
   do {
      if (!var3.hasNext()) {
         var4 = null;
         break;
      }

      var4 = var3.next();
      var2 = var4 as java.lang.annotation.Annotation;
      Intrinsics.reifiedOperationMarker(3, "T");
   } while (!(var2 instanceof java.lang.annotation.Annotation));

   var var1: Boolean = true;
   Intrinsics.reifiedOperationMarker(1, "T?");
   if (var4 as java.lang.annotation.Annotation == null) {
      var1 = false;
   }

   return var1;
}

