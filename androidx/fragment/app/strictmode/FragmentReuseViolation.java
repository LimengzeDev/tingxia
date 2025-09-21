package androidx.fragment.app.strictmode

import androidx.fragment.app.Fragment

class FragmentReuseViolation internal constructor(fragment: Fragment, previousFragmentId: String) : Violation {
   public final val previousFragmentId: String

   init {
      var var3: StringBuilder = new StringBuilder();
      var3.append("Attempting to reuse fragment ");
      var3.append(var1);
      var3.append(" with previous ID ");
      var3.append(var2);
      super(var1, var3.toString());
      this.previousFragmentId = var2;
   }
}
