package androidx.fragment.app.strictmode

import android.view.ViewGroup
import androidx.fragment.app.Fragment

class FragmentTagUsageViolation internal constructor(fragment: Fragment, parentContainer: ViewGroup?) : Violation {
   public final val parentContainer: ViewGroup?

   init {
      var var3: StringBuilder = new StringBuilder();
      var3.append("Attempting to use <fragment> tag to add fragment ");
      var3.append(var1);
      var3.append(" to container ");
      var3.append(var2);
      super(var1, var3.toString());
      this.parentContainer = var2;
   }
}
