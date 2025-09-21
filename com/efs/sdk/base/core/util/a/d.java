package com.efs.sdk.base.core.util.a;

import com.efs.sdk.base.core.util.Log;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.ThreadPoolExecutor.DiscardOldestPolicy;

public final class d {
   private static ThreadPoolExecutor a = new ThreadPoolExecutor(
      2, 2, 10L, TimeUnit.MINUTES, new LinkedBlockingQueue<>(Integer.MAX_VALUE), new DiscardOldestPolicy()
   );

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Future<?> a(Runnable var0) {
      try {
         return a.submit(var0);
      } catch (Throwable var2) {
         Log.e("efs.util.concurrent", "submit task error!", var2);
         return null;
      }
   }
}
