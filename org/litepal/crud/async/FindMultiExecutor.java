package org.litepal.crud.async;

import org.litepal.crud.callback.FindMultiCallback;

public class FindMultiExecutor<T> extends AsyncExecutor {
   private FindMultiCallback<T> cb;

   public FindMultiCallback<T> getListener() {
      return this.cb;
   }

   public void listen(FindMultiCallback<T> var1) {
      this.cb = var1;
      this.execute();
   }
}
