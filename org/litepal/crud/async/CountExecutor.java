package org.litepal.crud.async;

import org.litepal.crud.callback.CountCallback;

public class CountExecutor extends AsyncExecutor {
   private CountCallback cb;

   public CountCallback getListener() {
      return this.cb;
   }

   public void listen(CountCallback var1) {
      this.cb = var1;
      this.execute();
   }
}
