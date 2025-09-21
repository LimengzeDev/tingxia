package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.ChildKey;

public class ListenComplete extends Operation {
   public ListenComplete(OperationSource var1, Path var2) {
      super(Operation.OperationType.ListenComplete, var1, var2);
      Utilities.hardAssert(var1.isFromUser() ^ true, "Can't have a listen complete from a user source");
   }

   @Override
   public Operation operationForChild(ChildKey var1) {
      return this.path.isEmpty() ? new ListenComplete(this.source, Path.getEmptyPath()) : new ListenComplete(this.source, this.path.popFront());
   }

   @Override
   public String toString() {
      return String.format("ListenComplete { path=%s, source=%s }", this.getPath(), this.getSource());
   }
}
