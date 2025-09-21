package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;

public class LongNode extends LeafNode<LongNode> {
   private final long value;

   public LongNode(Long var1, Node var2) {
      super(var2);
      this.value = var1;
   }

   protected int compareLeafValues(LongNode var1) {
      return Utilities.compareLongs(this.value, var1.value);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof LongNode;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         var1 = var1;
         var2 = var3;
         if (this.value == var1.value) {
            var2 = var3;
            if (this.priority.equals(var1.priority)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   @Override
   public String getHashRepresentation(Node.HashVersion var1) {
      String var3 = this.getPriorityHash(var1);
      StringBuilder var2 = new StringBuilder();
      var2.append(var3);
      var2.append("number:");
      String var5 = var2.toString();
      StringBuilder var4 = new StringBuilder();
      var4.append(var5);
      var4.append(Utilities.doubleToHashString((double)this.value));
      return var4.toString();
   }

   @Override
   protected LeafNode.LeafType getLeafType() {
      return LeafNode.LeafType.Number;
   }

   @Override
   public Object getValue() {
      return this.value;
   }

   @Override
   public int hashCode() {
      long var1 = this.value;
      return (int)(var1 ^ var1 >>> 32) + this.priority.hashCode();
   }

   public LongNode updatePriority(Node var1) {
      return new LongNode(this.value, var1);
   }
}
