package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public interface ExternalOverridabilityCondition {
   ExternalOverridabilityCondition.Contract getContract();

   ExternalOverridabilityCondition.Result isOverridable(CallableDescriptor var1, CallableDescriptor var2, ClassDescriptor var3);

   public static enum Contract {
      BOTH,
      CONFLICTS_ONLY,
      SUCCESS_ONLY;
      private static final ExternalOverridabilityCondition.Contract[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ExternalOverridabilityCondition.Contract var2 = new ExternalOverridabilityCondition.Contract();
         CONFLICTS_ONLY = var2;
         ExternalOverridabilityCondition.Contract var0 = new ExternalOverridabilityCondition.Contract();
         SUCCESS_ONLY = var0;
         ExternalOverridabilityCondition.Contract var1 = new ExternalOverridabilityCondition.Contract();
         BOTH = var1;
         $VALUES = new ExternalOverridabilityCondition.Contract[]{var2, var0, var1};
      }
   }

   public static enum Result {
      CONFLICT,
      INCOMPATIBLE,
      OVERRIDABLE,
      UNKNOWN;
      private static final ExternalOverridabilityCondition.Result[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         ExternalOverridabilityCondition.Result var0 = new ExternalOverridabilityCondition.Result();
         OVERRIDABLE = var0;
         ExternalOverridabilityCondition.Result var2 = new ExternalOverridabilityCondition.Result();
         CONFLICT = var2;
         ExternalOverridabilityCondition.Result var1 = new ExternalOverridabilityCondition.Result();
         INCOMPATIBLE = var1;
         ExternalOverridabilityCondition.Result var3 = new ExternalOverridabilityCondition.Result();
         UNKNOWN = var3;
         $VALUES = new ExternalOverridabilityCondition.Result[]{var0, var2, var1, var3};
      }
   }
}
