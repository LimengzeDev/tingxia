package com.google.android.gms.common.util.concurrent;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class NumberedThreadFactory implements ThreadFactory {
   private final String zza;
   private final AtomicInteger zzb = new AtomicInteger();
   private final ThreadFactory zzc = Executors.defaultThreadFactory();

   public NumberedThreadFactory(String var1) {
      Preconditions.checkNotNull(var1, "Name must not be null");
      this.zza = var1;
   }

   @Override
   public final Thread newThread(Runnable var1) {
      Thread var4 = this.zzc.newThread(new zza(var1, 0));
      String var3 = this.zza;
      int var2 = this.zzb.getAndIncrement();
      StringBuilder var5 = new StringBuilder(var3.length() + 13);
      var5.append(var3);
      var5.append("[");
      var5.append(var2);
      var5.append("]");
      var4.setName(var5.toString());
      return var4;
   }
}
