package kotlin.reflect.jvm.internal.impl.util;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

final class NoDefaultAndVarargsCheck implements Check {
   public static final NoDefaultAndVarargsCheck INSTANCE = new NoDefaultAndVarargsCheck();
   private static final String description = "should not have varargs or parameters with default values";

   private NoDefaultAndVarargsCheck() {
   }

   @Override
   public boolean check(FunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
      List var6 = var1.getValueParameters();
      Intrinsics.checkNotNullExpressionValue(var6, "functionDescriptor.valueParameters");
      Iterable var7 = var6;
      boolean var4 = var7 instanceof Collection;
      boolean var3 = false;
      if (!var4 || !((Collection)var7).isEmpty()) {
         for (ValueParameterDescriptor var5 : var7) {
            Intrinsics.checkNotNullExpressionValue(var5, "it");
            boolean var2;
            if (!DescriptorUtilsKt.declaresOrInheritsDefaultValue(var5) && var5.getVarargElementType() == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (!var2) {
               return var3;
            }
         }
      }

      return true;
   }

   @Override
   public String getDescription() {
      return description;
   }

   @Override
   public String invoke(FunctionDescriptor var1) {
      return Check.DefaultImpls.invoke(this, var1);
   }
}
