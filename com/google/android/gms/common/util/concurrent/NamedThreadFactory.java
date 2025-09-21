package com.google.android.gms.common.util.concurrent;

import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

public class NamedThreadFactory implements ThreadFactory {
   private final String zza;
   private final ThreadFactory zzb = Executors.defaultThreadFactory();

   public NamedThreadFactory(String var1) {
      Preconditions.checkNotNull(var1, "Name must not be null");
      this.zza = var1;
   }

   @Override
   public final Thread newThread(Runnable var1) {
      Thread var2 = this.zzb.newThread(new zza(var1, 0));
      var2.setName(this.zza);
      return var2;
   }
}
