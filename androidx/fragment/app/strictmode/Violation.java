package androidx.fragment.app.strictmode

import androidx.fragment.app.Fragment

abstract class Violation : RuntimeException {
   public final val fragment: Fragment

   open fun Violation(var1: Fragment, var2: java.lang.String) {
      super(var2);
      this.fragment = var1;
   }
}
