package androidx.annotation

import java.lang.annotation.ElementType
import java.lang.annotation.Retention
import java.lang.annotation.RetentionPolicy
import java.lang.annotation.Target

@Retention(RetentionPolicy.CLASS)
@Target([ElementType.ANNOTATION_TYPE])
@kotlin.annotation.Retention(AnnotationRetention.BINARY)
@kotlin.annotation.Target(allowedTargets = [AnnotationTarget.ANNOTATION_CLASS])
annotation class RequiresOptIn(
   val level: androidx.annotation.RequiresOptIn.Level = RequiresOptIn.Level.ERROR
) {
   enum class Level {
      @JvmStatic
      ERROR,
      @JvmStatic
      WARNING;
      @JvmStatic
      private RequiresOptIn.Level[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @JvmStatic
      fun {
         var var1: RequiresOptIn.Level = new RequiresOptIn.Level();
         WARNING = var1;
         var var0: RequiresOptIn.Level = new RequiresOptIn.Level();
         ERROR = var0;
         $VALUES = new RequiresOptIn.Level[]{var1, var0};
      }

   }
}
