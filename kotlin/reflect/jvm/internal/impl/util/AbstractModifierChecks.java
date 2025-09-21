package kotlin.reflect.jvm.internal.impl.util;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;

public abstract class AbstractModifierChecks {
   public final CheckResult check(FunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");

      for (Checks var2 : this.getChecks$descriptors()) {
         if (var2.isApplicable(var1)) {
            return var2.checkAll(var1);
         }
      }

      return CheckResult.IllegalFunctionName.INSTANCE;
   }

   public abstract List<Checks> getChecks$descriptors();
}
