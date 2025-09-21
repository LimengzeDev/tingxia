package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.ChildKey;

public class AckUserWrite extends Operation {
   private final ImmutableTree<Boolean> affectedTree;
   private final boolean revert;

   public AckUserWrite(Path var1, ImmutableTree<Boolean> var2, boolean var3) {
      super(Operation.OperationType.AckUserWrite, OperationSource.USER, var1);
      this.affectedTree = var2;
      this.revert = var3;
   }

   public ImmutableTree<Boolean> getAffectedTree() {
      return this.affectedTree;
   }

   public boolean isRevert() {
      return this.revert;
   }

   @Override
   public Operation operationForChild(ChildKey var1) {
      if (!this.path.isEmpty()) {
         Utilities.hardAssert(this.path.getFront().equals(var1), "operationForChild called for unrelated child.");
         return new AckUserWrite(this.path.popFront(), this.affectedTree, this.revert);
      } else if (this.affectedTree.getValue() != null) {
         Utilities.hardAssert(this.affectedTree.getChildren().isEmpty(), "affectedTree should not have overlapping affected paths.");
         return this;
      } else {
         ImmutableTree var2 = this.affectedTree.subtree(new Path(var1));
         return new AckUserWrite(Path.getEmptyPath(), var2, this.revert);
      }
   }

   @Override
   public String toString() {
      return String.format("AckUserWrite { path=%s, revert=%s, affectedTree=%s }", this.getPath(), this.revert, this.affectedTree);
   }
}
