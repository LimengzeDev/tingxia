package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.CompoundWrite;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;

public class Merge extends Operation {
   private final CompoundWrite children;

   public Merge(OperationSource var1, Path var2, CompoundWrite var3) {
      super(Operation.OperationType.Merge, var1, var2);
      this.children = var3;
   }

   public CompoundWrite getChildren() {
      return this.children;
   }

   @Override
   public Operation operationForChild(ChildKey var1) {
      if (this.path.isEmpty()) {
         CompoundWrite var2 = this.children.childCompoundWrite(new Path(var1));
         if (var2.isEmpty()) {
            return null;
         } else {
            return (Operation)(var2.rootWrite() != null
               ? new Overwrite(this.source, Path.getEmptyPath(), var2.rootWrite())
               : new Merge(this.source, Path.getEmptyPath(), var2));
         }
      } else {
         return this.path.getFront().equals(var1) ? new Merge(this.source, this.path.popFront(), this.children) : null;
      }
   }

   @Override
   public String toString() {
      return String.format("Merge { path=%s, source=%s, children=%s }", this.getPath(), this.getSource(), this.children);
   }
}
