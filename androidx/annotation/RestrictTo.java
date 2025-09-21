package androidx.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Retention(RetentionPolicy.CLASS)
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD, ElementType.PACKAGE})
public @interface RestrictTo {
   RestrictTo.Scope[] value();

   public static enum Scope {
      @Deprecated
      GROUP_ID,
      LIBRARY,
      LIBRARY_GROUP,
      LIBRARY_GROUP_PREFIX,
      SUBCLASSES,
      TESTS;
      private static final RestrictTo.Scope[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         RestrictTo.Scope var5 = new RestrictTo.Scope();
         LIBRARY = var5;
         RestrictTo.Scope var1 = new RestrictTo.Scope();
         LIBRARY_GROUP = var1;
         RestrictTo.Scope var2 = new RestrictTo.Scope();
         LIBRARY_GROUP_PREFIX = var2;
         RestrictTo.Scope var3 = new RestrictTo.Scope();
         GROUP_ID = var3;
         RestrictTo.Scope var4 = new RestrictTo.Scope();
         TESTS = var4;
         RestrictTo.Scope var0 = new RestrictTo.Scope();
         SUBCLASSES = var0;
         $VALUES = new RestrictTo.Scope[]{var5, var1, var2, var3, var4, var0};
      }
   }
}
