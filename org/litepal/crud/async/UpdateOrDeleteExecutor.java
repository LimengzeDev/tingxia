package org.litepal.crud.async;

import org.litepal.crud.callback.UpdateOrDeleteCallback;

public class UpdateOrDeleteExecutor extends AsyncExecutor {
   private UpdateOrDeleteCallback cb;

   public UpdateOrDeleteCallback getListener() {
      return this.cb;
   }

   public void listen(UpdateOrDeleteCallback var1) {
      this.cb = var1;
      this.execute();
   }
}
