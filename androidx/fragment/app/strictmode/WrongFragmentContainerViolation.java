package androidx.fragment.app.strictmode

import android.view.ViewGroup
import androidx.fragment.app.Fragment

class WrongFragmentContainerViolation internal constructor(fragment: Fragment, container: ViewGroup) : Violation {
   public final val container: ViewGroup

   init {
      var var3: StringBuilder = new StringBuilder();
      var3.append("Attempting to add fragment ");
      var3.append(var1);
      var3.append(" to container ");
      var3.append(var2);
      var3.append(" which is not a FragmentContainerView");
      super(var1, var3.toString());
      this.container = var2;
   }
}
