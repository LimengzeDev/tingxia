package kotlin

import java.lang.annotation.ElementType
import java.lang.annotation.Retention
import java.lang.annotation.RetentionPolicy
import java.lang.annotation.Target

@Retention(RetentionPolicy.CLASS)
@Target([ElementType.ANNOTATION_TYPE])
@kotlin.annotation.Retention(AnnotationRetention.BINARY)
@kotlin.annotation.Target(allowedTargets = [AnnotationTarget.ANNOTATION_CLASS])
annotation class RequiresOptIn(
   val message: String = "",
   val level: kotlin.RequiresOptIn.Level = RequiresOptIn.Level.ERROR
) {
   enum class Level {
      @JvmStatic
      ERROR,
      @JvmStatic
      WARNING;
      @JvmStatic
      private RequiresOptIn.Level[] $VALUES = $values();

   }
}
