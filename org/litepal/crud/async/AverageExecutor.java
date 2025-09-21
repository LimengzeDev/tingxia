package org.litepal.crud.async;

import org.litepal.crud.callback.AverageCallback;

public class AverageExecutor extends AsyncExecutor {
   private AverageCallback cb;

   public AverageCallback getListener() {
      return this.cb;
   }

   public void listen(AverageCallback var1) {
      this.cb = var1;
      this.execute();
   }
}
