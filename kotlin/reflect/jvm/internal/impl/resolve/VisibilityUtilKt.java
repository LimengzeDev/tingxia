package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;

public final class VisibilityUtilKt {
   public static final CallableMemberDescriptor findMemberWithMaxVisibility(Collection<? extends CallableMemberDescriptor> var0) {
      Intrinsics.checkNotNullParameter(var0, "descriptors");
      var0.isEmpty();
      Object var1 = null;
      Iterator var2 = var0.iterator();
      CallableMemberDescriptor var4 = (CallableMemberDescriptor)var1;

      while (var2.hasNext()) {
         var1 = (CallableMemberDescriptor)var2.next();
         if (var4 != null) {
            Integer var3 = DescriptorVisibilities.compare(var4.getVisibility(), ((CallableMemberDescriptor)var1).getVisibility());
            if (var3 == null || var3 >= 0) {
               continue;
            }
         }

         var4 = (CallableMemberDescriptor)var1;
      }

      Intrinsics.checkNotNull(var4);
      return var4;
   }
}
