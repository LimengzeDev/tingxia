package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;

public class Overwrite extends Operation {
   private final Node snapshot;

   public Overwrite(OperationSource var1, Path var2, Node var3) {
      super(Operation.OperationType.Overwrite, var1, var2);
      this.snapshot = var3;
   }

   public Node getSnapshot() {
      return this.snapshot;
   }

   @Override
   public Operation operationForChild(ChildKey var1) {
      return this.path.isEmpty()
         ? new Overwrite(this.source, Path.getEmptyPath(), this.snapshot.getImmediateChild(var1))
         : new Overwrite(this.source, this.path.popFront(), this.snapshot);
   }

   @Override
   public String toString() {
      return String.format("Overwrite { path=%s, source=%s, snapshot=%s }", this.getPath(), this.getSource(), this.snapshot);
   }
}
