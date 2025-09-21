package androidx.fragment.app.strictmode

import androidx.fragment.app.Fragment

class SetTargetFragmentUsageViolation internal constructor(fragment: Fragment, targetFragment: Fragment, requestCode: Int) : TargetFragmentUsageViolation {
   public final val requestCode: Int
   public final val targetFragment: Fragment

   init {
      var var4: StringBuilder = new StringBuilder();
      var4.append("Attempting to set target fragment ");
      var4.append(var2);
      var4.append(" with request code ");
      var4.append(var3);
      var4.append(" for fragment ");
      var4.append(var1);
      super(var1, var4.toString());
      this.targetFragment = var2;
      this.requestCode = var3;
   }
}
