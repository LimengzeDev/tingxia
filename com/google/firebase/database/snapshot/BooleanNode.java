package com.google.firebase.database.snapshot;

public class BooleanNode extends LeafNode<BooleanNode> {
   private final boolean value;

   public BooleanNode(Boolean var1, Node var2) {
      super(var2);
      this.value = var1;
   }

   protected int compareLeafValues(BooleanNode var1) {
      boolean var3 = this.value;
      byte var2;
      if (var3 == var1.value) {
         var2 = 0;
      } else if (var3) {
         var2 = 1;
      } else {
         var2 = -1;
      }

      return var2;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof BooleanNode;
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
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getPriorityHash(var1));
      var2.append("boolean:");
      var2.append(this.value);
      return var2.toString();
   }

   @Override
   protected LeafNode.LeafType getLeafType() {
      return LeafNode.LeafType.Boolean;
   }

   @Override
   public Object getValue() {
      return this.value;
   }

   @Override
   public int hashCode() {
      return this.value + this.priority.hashCode();
   }

   public BooleanNode updatePriority(Node var1) {
      return new BooleanNode(this.value, var1);
   }
}
