package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

public abstract class JvmType {
   private static final JvmType.Primitive BOOLEAN = new JvmType.Primitive(JvmPrimitiveType.BOOLEAN);
   private static final JvmType.Primitive BYTE = new JvmType.Primitive(JvmPrimitiveType.BYTE);
   private static final JvmType.Primitive CHAR = new JvmType.Primitive(JvmPrimitiveType.CHAR);
   public static final JvmType.Companion Companion = new JvmType.Companion(null);
   private static final JvmType.Primitive DOUBLE = new JvmType.Primitive(JvmPrimitiveType.DOUBLE);
   private static final JvmType.Primitive FLOAT = new JvmType.Primitive(JvmPrimitiveType.FLOAT);
   private static final JvmType.Primitive INT = new JvmType.Primitive(JvmPrimitiveType.INT);
   private static final JvmType.Primitive LONG = new JvmType.Primitive(JvmPrimitiveType.LONG);
   private static final JvmType.Primitive SHORT = new JvmType.Primitive(JvmPrimitiveType.SHORT);

   private JvmType() {
   }

   @Override
   public String toString() {
      return JvmTypeFactoryImpl.INSTANCE.toString(this);
   }

   public static final class Array extends JvmType {
      private final JvmType elementType;

      public Array(JvmType var1) {
         Intrinsics.checkNotNullParameter(var1, "elementType");
         super(null);
         this.elementType = var1;
      }

      public final JvmType getElementType() {
         return this.elementType;
      }
   }

   public static final class Companion {
      private Companion() {
      }

      public final JvmType.Primitive getBOOLEAN$descriptors_jvm() {
         return JvmType.BOOLEAN;
      }

      public final JvmType.Primitive getBYTE$descriptors_jvm() {
         return JvmType.BYTE;
      }

      public final JvmType.Primitive getCHAR$descriptors_jvm() {
         return JvmType.CHAR;
      }

      public final JvmType.Primitive getDOUBLE$descriptors_jvm() {
         return JvmType.DOUBLE;
      }

      public final JvmType.Primitive getFLOAT$descriptors_jvm() {
         return JvmType.FLOAT;
      }

      public final JvmType.Primitive getINT$descriptors_jvm() {
         return JvmType.INT;
      }

      public final JvmType.Primitive getLONG$descriptors_jvm() {
         return JvmType.LONG;
      }

      public final JvmType.Primitive getSHORT$descriptors_jvm() {
         return JvmType.SHORT;
      }
   }

   public static final class Object extends JvmType {
      private final String internalName;

      public Object(String var1) {
         Intrinsics.checkNotNullParameter(var1, "internalName");
         super(null);
         this.internalName = var1;
      }

      public final String getInternalName() {
         return this.internalName;
      }
   }

   public static final class Primitive extends JvmType {
      private final JvmPrimitiveType jvmPrimitiveType;

      public Primitive(JvmPrimitiveType var1) {
         super(null);
         this.jvmPrimitiveType = var1;
      }

      public final JvmPrimitiveType getJvmPrimitiveType() {
         return this.jvmPrimitiveType;
      }
   }
}
