package androidx.fragment.app.strictmode

import androidx.fragment.app.Fragment

abstract class TargetFragmentUsageViolation : Violation {
   open fun TargetFragmentUsageViolation(var1: Fragment, var2: java.lang.String) {
      super(var1, var2);
   }
}
