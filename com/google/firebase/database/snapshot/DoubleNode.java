package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;

public class DoubleNode extends LeafNode<DoubleNode> {
   private final Double value;

   public DoubleNode(Double var1, Node var2) {
      super(var2);
      this.value = var1;
   }

   protected int compareLeafValues(DoubleNode var1) {
      return this.value.compareTo(var1.value);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof DoubleNode;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         var1 = var1;
         var2 = var3;
         if (this.value.equals(var1.value)) {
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
      String var2 = this.getPriorityHash(var1);
      StringBuilder var3 = new StringBuilder();
      var3.append(var2);
      var3.append("number:");
      var2 = var3.toString();
      StringBuilder var4 = new StringBuilder();
      var4.append(var2);
      var4.append(Utilities.doubleToHashString(this.value));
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
      return this.value.hashCode() + this.priority.hashCode();
   }

   public DoubleNode updatePriority(Node var1) {
      Utilities.hardAssert(PriorityUtilities.isValidPriority(var1));
      return new DoubleNode(this.value, var1);
   }
}
