package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize.CapitalizeDecapitalizeKt;
import kotlin.text.StringsKt;

public final class JvmAbi {
   public static final JvmAbi INSTANCE = new JvmAbi();
   public static final FqName JVM_FIELD_ANNOTATION_FQ_NAME = new FqName("kotlin.jvm.JvmField");
   private static final ClassId REFLECTION_FACTORY_IMPL;

   static {
      ClassId var0 = ClassId.topLevel(new FqName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl"));
      Intrinsics.checkNotNullExpressionValue(var0, "topLevel(FqName(\"kotlin.reflect.jvm.internal.ReflectionFactoryImpl\"))");
      REFLECTION_FACTORY_IMPL = var0;
   }

   private JvmAbi() {
   }

   @JvmStatic
   public static final String getterName(String var0) {
      Intrinsics.checkNotNullParameter(var0, "propertyName");
      if (!startsWithIsPrefix(var0)) {
         var0 = Intrinsics.stringPlus("get", CapitalizeDecapitalizeKt.capitalizeAsciiOnly(var0));
      }

      return var0;
   }

   @JvmStatic
   public static final boolean isGetterName(String var0) {
      Intrinsics.checkNotNullParameter(var0, "name");
      boolean var1 = false;
      if (StringsKt.startsWith$default(var0, "get", false, 2, null) || StringsKt.startsWith$default(var0, "is", false, 2, null)) {
         var1 = true;
      }

      return var1;
   }

   @JvmStatic
   public static final boolean isSetterName(String var0) {
      Intrinsics.checkNotNullParameter(var0, "name");
      return StringsKt.startsWith$default(var0, "set", false, 2, null);
   }

   @JvmStatic
   public static final String setterName(String var0) {
      Intrinsics.checkNotNullParameter(var0, "propertyName");
      if (startsWithIsPrefix(var0)) {
         var0 = var0.substring(2);
         Intrinsics.checkNotNullExpressionValue(var0, "(this as java.lang.String).substring(startIndex)");
      } else {
         var0 = CapitalizeDecapitalizeKt.capitalizeAsciiOnly(var0);
      }

      return Intrinsics.stringPlus("set", var0);
   }

   @JvmStatic
   public static final boolean startsWithIsPrefix(String var0) {
      Intrinsics.checkNotNullParameter(var0, "name");
      boolean var2 = false;
      if (!StringsKt.startsWith$default(var0, "is", false, 2, null)) {
         return false;
      } else if (var0.length() == 2) {
         return false;
      } else {
         char var1 = var0.charAt(2);
         if (Intrinsics.compare(97, var1) > 0 || Intrinsics.compare(var1, 122) > 0) {
            var2 = true;
         }

         return var2;
      }
   }
}
