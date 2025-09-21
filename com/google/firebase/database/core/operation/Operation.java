package com.google.firebase.database.core.operation;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;

public abstract class Operation {
   protected final Path path;
   protected final OperationSource source;
   protected final Operation.OperationType type;

   protected Operation(Operation.OperationType var1, OperationSource var2, Path var3) {
      this.type = var1;
      this.source = var2;
      this.path = var3;
   }

   public Path getPath() {
      return this.path;
   }

   public OperationSource getSource() {
      return this.source;
   }

   public Operation.OperationType getType() {
      return this.type;
   }

   public abstract Operation operationForChild(ChildKey var1);

   public static enum OperationType {
      AckUserWrite,
      ListenComplete,
      Merge,
      Overwrite;
      private static final Operation.OperationType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Operation.OperationType var1 = new Operation.OperationType();
         Overwrite = var1;
         Operation.OperationType var0 = new Operation.OperationType();
         Merge = var0;
         Operation.OperationType var2 = new Operation.OperationType();
         AckUserWrite = var2;
         Operation.OperationType var3 = new Operation.OperationType();
         ListenComplete = var3;
         $VALUES = new Operation.OperationType[]{var1, var0, var2, var3};
      }
   }
}
