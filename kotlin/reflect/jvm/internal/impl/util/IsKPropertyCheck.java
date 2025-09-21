package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

final class IsKPropertyCheck implements Check {
   public static final IsKPropertyCheck INSTANCE = new IsKPropertyCheck();
   private static final String description = "second parameter must be of type KProperty<*> or its supertype";

   private IsKPropertyCheck() {
   }

   @Override
   public boolean check(FunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
      ValueParameterDescriptor var3 = var1.getValueParameters().get(1);
      ReflectionTypes.Companion var4 = ReflectionTypes.Companion;
      Intrinsics.checkNotNullExpressionValue(var3, "secondParameter");
      KotlinType var5 = var4.createKPropertyStarType(DescriptorUtilsKt.getModule(var3));
      boolean var2;
      if (var5 == null) {
         var2 = false;
      } else {
         KotlinType var6 = var3.getType();
         Intrinsics.checkNotNullExpressionValue(var6, "secondParameter.type");
         var2 = TypeUtilsKt.isSubtypeOf(var5, TypeUtilsKt.makeNotNullable(var6));
      }

      return var2;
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
