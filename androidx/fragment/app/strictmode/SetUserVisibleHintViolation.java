package androidx.fragment.app.strictmode

import androidx.fragment.app.Fragment

class SetUserVisibleHintViolation internal constructor(fragment: Fragment, isVisibleToUser: Boolean) : Violation {
   public final val isVisibleToUser: Boolean

   init {
      var var3: StringBuilder = new StringBuilder();
      var3.append("Attempting to set user visible hint to ");
      var3.append(var2);
      var3.append(" for fragment ");
      var3.append(var1);
      super(var1, var3.toString());
      this.isVisibleToUser = var2;
   }
}
