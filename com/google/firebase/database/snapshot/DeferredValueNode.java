package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;
import java.util.Map;

public class DeferredValueNode extends LeafNode<DeferredValueNode> {
   private Map<Object, Object> value;

   public DeferredValueNode(Map<Object, Object> var1, Node var2) {
      super(var2);
      this.value = var1;
   }

   protected int compareLeafValues(DeferredValueNode var1) {
      return 0;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof DeferredValueNode;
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
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getPriorityHash(var1));
      var2.append("deferredValue:");
      var2.append(this.value);
      return var2.toString();
   }

   @Override
   protected LeafNode.LeafType getLeafType() {
      return LeafNode.LeafType.DeferredValue;
   }

   @Override
   public Object getValue() {
      return this.value;
   }

   @Override
   public int hashCode() {
      return this.value.hashCode() + this.priority.hashCode();
   }

   public DeferredValueNode updatePriority(Node var1) {
      Utilities.hardAssert(PriorityUtilities.isValidPriority(var1));
      return new DeferredValueNode(this.value, var1);
   }
}
