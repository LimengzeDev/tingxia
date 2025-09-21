package kotlinx.coroutines.channels

import kotlinx.coroutines.Waiter

private class WaiterEB(waiter: Waiter) {
   public final val waiter: Waiter

   init {
      this.waiter = var1;
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("WaiterEB(");
      var1.append(this.waiter);
      var1.append(')');
      return var1.toString();
   }
}
