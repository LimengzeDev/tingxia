package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class CompanionObjectMappingUtilsKt {
   public static final boolean isMappedIntrinsicCompanionObject(CompanionObjectMapping var0, ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      if (DescriptorUtils.isCompanionObject(var1)) {
         Iterable var3 = var0.getClassIds();
         ClassId var4 = DescriptorUtilsKt.getClassId(var1);
         ClassId var5;
         if (var4 == null) {
            var5 = null;
         } else {
            var5 = var4.getOuterClassId();
         }

         if (CollectionsKt.contains(var3, var5)) {
            return true;
         }
      }

      return false;
   }
}
