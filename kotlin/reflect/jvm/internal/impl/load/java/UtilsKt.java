package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;

public final class UtilsKt {
   public static final DescriptorVisibility toDescriptorVisibility(Visibility var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      DescriptorVisibility var1 = JavaDescriptorVisibilities.toDescriptorVisibility(var0);
      Intrinsics.checkNotNullExpressionValue(var1, "toDescriptorVisibility(this)");
      return var1;
   }
}
