package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

@ElementTypesAreNonnullByDefault
enum DirectExecutor implements Executor {
   INSTANCE;
   private static final DirectExecutor[] $VALUES = $values();

   @Override
   public void execute(Runnable var1) {
      var1.run();
   }

   @Override
   public String toString() {
      return "MoreExecutors.directExecutor()";
   }
}
