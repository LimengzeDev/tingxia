package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;

public class StringNode extends LeafNode<StringNode> {
   private final String value;

   public StringNode(String var1, Node var2) {
      super(var2);
      this.value = var1;
   }

   protected int compareLeafValues(StringNode var1) {
      return this.value.compareTo(var1.value);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof StringNode;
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
      int var2 = <unrepresentable>.$SwitchMap$com$google$firebase$database$snapshot$Node$HashVersion[var1.ordinal()];
      if (var2 != 1) {
         if (var2 == 2) {
            StringBuilder var5 = new StringBuilder();
            var5.append(this.getPriorityHash(var1));
            var5.append("string:");
            var5.append(Utilities.stringHashV2Representation(this.value));
            return var5.toString();
         } else {
            StringBuilder var4 = new StringBuilder();
            var4.append("Invalid hash version for string node: ");
            var4.append(var1);
            throw new IllegalArgumentException(var4.toString());
         }
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(this.getPriorityHash(var1));
         var3.append("string:");
         var3.append(this.value);
         return var3.toString();
      }
   }

   @Override
   protected LeafNode.LeafType getLeafType() {
      return LeafNode.LeafType.String;
   }

   @Override
   public Object getValue() {
      return this.value;
   }

   @Override
   public int hashCode() {
      return this.value.hashCode() + this.priority.hashCode();
   }

   public StringNode updatePriority(Node var1) {
      return new StringNode(this.value, var1);
   }
}
