package org.litepal.crud.async;

import org.litepal.crud.callback.FindCallback;

public class FindExecutor<T> extends AsyncExecutor {
   private FindCallback<T> cb;

   public FindCallback<T> getListener() {
      return this.cb;
   }

   public void listen(FindCallback<T> var1) {
      this.cb = var1;
      this.execute();
   }
}
