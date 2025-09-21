package kotlin.reflect.jvm.internal.impl.builtins.functions;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class FunctionClassScope extends GivenFunctionsMemberScope {
   public FunctionClassScope(StorageManager var1, FunctionClassDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "storageManager");
      Intrinsics.checkNotNullParameter(var2, "containingClass");
      super(var1, var2);
   }

   @Override
   protected List<FunctionDescriptor> computeDeclaredFunctions() {
      FunctionClassKind var2 = ((FunctionClassDescriptor)this.getContainingClass()).getFunctionKind();
      int var1 = FunctionClassScope.WhenMappings.$EnumSwitchMapping$0[var2.ordinal()];
      List var3;
      if (var1 != 1) {
         if (var1 != 2) {
            var3 = CollectionsKt.emptyList();
         } else {
            var3 = CollectionsKt.listOf(FunctionInvokeDescriptor.Factory.create((FunctionClassDescriptor)this.getContainingClass(), true));
         }
      } else {
         var3 = CollectionsKt.listOf(FunctionInvokeDescriptor.Factory.create((FunctionClassDescriptor)this.getContainingClass(), false));
      }

      return var3;
   }
}
