package org.litepal.crud.async;

public abstract class AsyncExecutor {
   private Runnable pendingTask;

   void execute() {
      if (this.pendingTask != null) {
         new Thread(this.pendingTask).start();
      }
   }

   public void submit(Runnable var1) {
      this.pendingTask = var1;
   }
}
