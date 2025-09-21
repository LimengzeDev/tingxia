package androidx.fragment.app.strictmode

import androidx.fragment.app.Fragment

abstract class RetainInstanceUsageViolation : Violation {
   open fun RetainInstanceUsageViolation(var1: Fragment, var2: java.lang.String) {
      super(var1, var2);
   }
}
