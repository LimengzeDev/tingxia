package javax.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import javax.annotation.meta.TypeQualifier;
import javax.annotation.meta.TypeQualifierValidator;
import javax.annotation.meta.When;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@TypeQualifier(
   applicableTo = Number.class
)
public @interface Nonnegative {
   When when() default When.ALWAYS;

   public static class Checker implements TypeQualifierValidator<Nonnegative> {
      public When forConstantValue(Nonnegative var1, Object var2) {
         if (!(var2 instanceof Number)) {
            return When.NEVER;
         } else {
            Number var5 = (Number)var2;
            boolean var4 = var5 instanceof Long;
            boolean var3 = true;
            if (var4
               ? var5.longValue() >= 0L
               : (var5 instanceof Double ? !(var5.doubleValue() < 0.0) : (var5 instanceof Float ? !(var5.floatValue() < 0.0F) : var5.intValue() >= 0))) {
               var3 = false;
            }

            return var3 ? When.NEVER : When.ALWAYS;
         }
      }
   }
}
