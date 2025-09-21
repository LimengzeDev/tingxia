package androidx.concurrent.futures;

import java.util.concurrent.Executor;

enum DirectExecutor implements Executor {
   INSTANCE;
   private static final DirectExecutor[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      DirectExecutor var0 = new DirectExecutor();
      INSTANCE = var0;
      $VALUES = new DirectExecutor[]{var0};
   }

   @Override
   public void execute(Runnable var1) {
      var1.run();
   }

   @Override
   public String toString() {
      return "DirectExecutor";
   }
}
