package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public final class UShortValue extends UnsignedValueConstant<Short> {
   public UShortValue(short var1) {
      super(var1);
   }

   @Override
   public KotlinType getType(ModuleDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "module");
      ClassDescriptor var2 = FindClassInModuleKt.findClassAcrossModuleDependencies(var1, StandardNames.FqNames.uShort);
      SimpleType var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.getDefaultType();
      }

      KotlinType var5;
      if (var3 == null) {
         SimpleType var4 = ErrorUtils.createErrorType("Unsigned type UShort not found");
         Intrinsics.checkNotNullExpressionValue(var4, "createErrorType(\"Unsigned type UShort not found\")");
         var5 = var4;
      } else {
         var5 = var3;
      }

      return var5;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getValue().intValue());
      var1.append(".toUShort()");
      return var1.toString();
   }
}
