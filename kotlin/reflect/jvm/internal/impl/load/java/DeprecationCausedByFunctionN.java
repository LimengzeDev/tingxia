package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;

public final class DeprecationCausedByFunctionN {
   private final DeclarationDescriptor target;

   public DeprecationCausedByFunctionN(DeclarationDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "target");
      super();
      this.target = var1;
   }
}
