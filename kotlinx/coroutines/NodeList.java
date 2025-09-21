package kotlinx.coroutines

import kotlinx.coroutines.internal.LockFreeLinkedListHead
import kotlinx.coroutines.internal.LockFreeLinkedListNode

internal class NodeList : LockFreeLinkedListHead, Incomplete {
   public open val isActive: Boolean
      public open get() {
         return true;
      }

   public open val list: NodeList
      public open get() {
         return this;
      }



   public fun getString(state: String): String {
      var var4: StringBuilder = new StringBuilder();
      var4.append("List{");
      var4.append(var1);
      var4.append("}[");
      var var5: LockFreeLinkedListHead = this;
      var var7: LockFreeLinkedListNode = (LockFreeLinkedListNode)this.getNext();
      var7 = var7;
      var var2: Boolean = true;

      while (!(var7 == var5)) {
         var var3: Boolean = var2;
         if (var7 is JobNode) {
            var var6: JobNode = var7 as JobNode;
            if (var2) {
               var2 = false;
            } else {
               var4.append(", ");
            }

            var4.append(var6);
            var3 = var2;
         }

         var7 = var7.getNextNode();
         var2 = var3;
      }

      var4.append("]");
      var var9: java.lang.String = var4.toString();
      return var9;
   }

   public override fun toString(): String {
      var var1: java.lang.String;
      if (DebugKt.getDEBUG()) {
         var1 = this.getString("Active");
      } else {
         var1 = super.toString();
      }

      return var1;
   }
}
