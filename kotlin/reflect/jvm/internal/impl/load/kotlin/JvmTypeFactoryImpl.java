package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.StringsKt;

final class JvmTypeFactoryImpl implements JvmTypeFactory<JvmType> {
   public static final JvmTypeFactoryImpl INSTANCE = new JvmTypeFactoryImpl();

   private JvmTypeFactoryImpl() {
   }

   public JvmType boxType(JvmType var1) {
      Intrinsics.checkNotNullParameter(var1, "possiblyPrimitiveType");
      JvmType var2 = var1;
      if (var1 instanceof JvmType.Primitive) {
         JvmType.Primitive var3 = (JvmType.Primitive)var1;
         var2 = var1;
         if (var3.getJvmPrimitiveType() != null) {
            String var4 = JvmClassName.byFqNameWithoutInnerClasses(var3.getJvmPrimitiveType().getWrapperFqName()).getInternalName();
            Intrinsics.checkNotNullExpressionValue(var4, "byFqNameWithoutInnerClasses(possiblyPrimitiveType.jvmPrimitiveType.wrapperFqName).internalName");
            var2 = this.createObjectType(var4);
         }
      }

      return var2;
   }

   public JvmType createFromString(String var1) {
      Intrinsics.checkNotNullParameter(var1, "representation");
      CharSequence var7 = var1;
      var7.length();
      char var4 = var1.charAt(0);
      JvmPrimitiveType[] var8 = JvmPrimitiveType.values();
      int var5 = var8.length;
      int var2 = 0;

      JvmPrimitiveType var6;
      while (true) {
         if (var2 >= var5) {
            var6 = null;
            break;
         }

         var6 = var8[var2];
         boolean var3;
         if (var6.getDesc().charAt(0) == var4) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3) {
            break;
         }

         var2++;
      }

      if (var6 == null) {
         JvmType var9;
         if (var4 == 'V') {
            var9 = new JvmType.Primitive(null);
         } else if (var4 == '[') {
            var1 = var1.substring(1);
            Intrinsics.checkNotNullExpressionValue(var1, "(this as java.lang.String).substring(startIndex)");
            var9 = new JvmType.Array(this.createFromString(var1));
         } else {
            if (var4 == 'L') {
               StringsKt.endsWith$default(var7, ';', false, 2, null);
            }

            var1 = var1.substring(1, var1.length() - 1);
            Intrinsics.checkNotNullExpressionValue(var1, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            var9 = new JvmType.Object(var1);
         }

         return var9;
      } else {
         return new JvmType.Primitive(var6);
      }
   }

   public JvmType.Object createObjectType(String var1) {
      Intrinsics.checkNotNullParameter(var1, "internalName");
      return new JvmType.Object(var1);
   }

   public JvmType createPrimitiveType(PrimitiveType var1) {
      Intrinsics.checkNotNullParameter(var1, "primitiveType");
      JvmType var2;
      switch (JvmTypeFactoryImpl.WhenMappings.$EnumSwitchMapping$0[var1.ordinal()]) {
         case 1:
            var2 = JvmType.Companion.getBOOLEAN$descriptors_jvm();
            break;
         case 2:
            var2 = JvmType.Companion.getCHAR$descriptors_jvm();
            break;
         case 3:
            var2 = JvmType.Companion.getBYTE$descriptors_jvm();
            break;
         case 4:
            var2 = JvmType.Companion.getSHORT$descriptors_jvm();
            break;
         case 5:
            var2 = JvmType.Companion.getINT$descriptors_jvm();
            break;
         case 6:
            var2 = JvmType.Companion.getFLOAT$descriptors_jvm();
            break;
         case 7:
            var2 = JvmType.Companion.getLONG$descriptors_jvm();
            break;
         case 8:
            var2 = JvmType.Companion.getDOUBLE$descriptors_jvm();
            break;
         default:
            throw new NoWhenBranchMatchedException();
      }

      return var2;
   }

   public JvmType getJavaLangClassType() {
      return this.createObjectType("java/lang/Class");
   }

   public String toString(JvmType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      String var3;
      if (var1 instanceof JvmType.Array) {
         var3 = Intrinsics.stringPlus("[", this.toString(((JvmType.Array)var1).getElementType()));
      } else if (var1 instanceof JvmType.Primitive) {
         JvmPrimitiveType var4 = ((JvmType.Primitive)var1).getJvmPrimitiveType();
         if (var4 != null) {
            String var2 = var4.getDesc();
            if (var2 != null) {
               return var2;
            }
         }

         var3 = "V";
      } else {
         if (!(var1 instanceof JvmType.Object)) {
            throw new NoWhenBranchMatchedException();
         }

         StringBuilder var5 = new StringBuilder();
         var5.append('L');
         var5.append(((JvmType.Object)var1).getInternalName());
         var5.append(';');
         var3 = var5.toString();
      }

      return var3;
   }
}
