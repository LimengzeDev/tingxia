package androidx.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Deprecated
@Retention(RetentionPolicy.SOURCE)
@Target({ElementType.METHOD})
public @interface InspectableProperty {
   int attributeId() default 0;

   InspectableProperty.EnumEntry[] enumMapping() default {};

   InspectableProperty.FlagEntry[] flagMapping() default {};

   boolean hasAttributeId() default true;

   String name() default "";

   InspectableProperty.ValueType valueType() default InspectableProperty.ValueType.INFERRED;

   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE})
   public @interface EnumEntry {
      String name();

      int value();
   }

   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE})
   public @interface FlagEntry {
      int mask() default 0;

      String name();

      int target();
   }

   public static enum ValueType {
      COLOR,
      GRAVITY,
      INFERRED,
      INT_ENUM,
      INT_FLAG,
      NONE,
      RESOURCE_ID;
      private static final InspectableProperty.ValueType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         InspectableProperty.ValueType var1 = new InspectableProperty.ValueType();
         NONE = var1;
         InspectableProperty.ValueType var3 = new InspectableProperty.ValueType();
         INFERRED = var3;
         InspectableProperty.ValueType var6 = new InspectableProperty.ValueType();
         INT_ENUM = var6;
         InspectableProperty.ValueType var2 = new InspectableProperty.ValueType();
         INT_FLAG = var2;
         InspectableProperty.ValueType var0 = new InspectableProperty.ValueType();
         COLOR = var0;
         InspectableProperty.ValueType var4 = new InspectableProperty.ValueType();
         GRAVITY = var4;
         InspectableProperty.ValueType var5 = new InspectableProperty.ValueType();
         RESOURCE_ID = var5;
         $VALUES = new InspectableProperty.ValueType[]{var1, var3, var6, var2, var0, var4, var5};
      }
   }
}
