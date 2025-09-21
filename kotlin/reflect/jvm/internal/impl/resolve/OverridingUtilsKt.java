package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

public final class OverridingUtilsKt {
   public static final <H> Collection<H> selectMostSpecificInEachOverridableGroup(
      Collection<? extends H> var0, Function1<? super H, ? extends CallableDescriptor> var1
   ) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "descriptorByHandle");
      if (var0.size() <= 1) {
         return var0;
      } else {
         LinkedList var8 = new LinkedList(var0);
         SmartSet var2 = SmartSet.Companion.create();

         while (true) {
            Collection var5 = var8;
            if (!(var5.isEmpty() ^ true)) {
               return var2;
            }

            Object var4 = CollectionsKt.first(var8);
            SmartSet var3 = SmartSet.Companion.create();
            Collection var6 = OverridingUtil.extractMembersOverridableInBothWays(var4, var5, var1, (Function1<Object, Unit>)(new Function1<H, Unit>(var3) {
               final SmartSet<H> $conflictedHandles;

               {
                  this.$conflictedHandles = var1;
               }

               public final void invoke(H var1) {
                  SmartSet var2 = this.$conflictedHandles;
                  Intrinsics.checkNotNullExpressionValue(var1, "it");
                  var2.add(var1);
               }
            }));
            Intrinsics.checkNotNullExpressionValue(
               var6,
               "val conflictedHandles = SmartSet.create<H>()\n\n        val overridableGroup =\n            OverridingUtil.extractMembersOverridableInBothWays(nextHandle, queue, descriptorByHandle) { conflictedHandles.add(it) }"
            );
            if (var6.size() == 1 && var3.isEmpty()) {
               var3 = CollectionsKt.single(var6);
               Intrinsics.checkNotNullExpressionValue(var3, "overridableGroup.single()");
               var2.add(var3);
            } else {
               var4 = OverridingUtil.selectMostSpecificMember(var6, var1);
               Intrinsics.checkNotNullExpressionValue(var4, "selectMostSpecificMember(overridableGroup, descriptorByHandle)");
               CallableDescriptor var12 = (CallableDescriptor)var1.invoke(var4);

               for (var6 : var6) {
                  Intrinsics.checkNotNullExpressionValue(var6, "it");
                  if (!OverridingUtil.isMoreSpecific(var12, (CallableDescriptor)var1.invoke(var6))) {
                     var3.add(var6);
                  }
               }

               Collection var9 = var3;
               if (var9.isEmpty() ^ true) {
                  var2.addAll(var9);
               }

               var2.add(var4);
            }
         }
      }
   }
}
