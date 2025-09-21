package androidx.annotation.experimental

import java.lang.annotation.ElementType
import java.lang.annotation.Retention
import java.lang.annotation.RetentionPolicy
import java.lang.annotation.Target

@Retention(RetentionPolicy.CLASS)
@Target([ElementType.ANNOTATION_TYPE])
@Deprecated(message = "This annotation has been replaced by `@RequiresOptIn`", replaceWith = @ReplaceWith(expression = "RequiresOptIn", imports = ["androidx.annotation.RequiresOptIn"]))
@kotlin.annotation.Retention(AnnotationRetention.BINARY)
@kotlin.annotation.Target(allowedTargets = [AnnotationTarget.ANNOTATION_CLASS])
annotation class Experimental(
   val level: androidx.annotation.experimental.Experimental.Level = Experimental.Level.ERROR
) {
   enum class Level {
      @JvmStatic
      ERROR,
      @JvmStatic
      WARNING;
      @JvmStatic
      private Experimental.Level[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @JvmStatic
      fun {
         var var1: Experimental.Level = new Experimental.Level();
         WARNING = var1;
         var var0: Experimental.Level = new Experimental.Level();
         ERROR = var0;
         $VALUES = new Experimental.Level[]{var1, var0};
      }

   }
}
