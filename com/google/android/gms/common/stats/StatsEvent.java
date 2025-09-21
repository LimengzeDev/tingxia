package com.google.android.gms.common.stats;

import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;

@Deprecated
public abstract class StatsEvent extends AbstractSafeParcelable implements ReflectedParcelable {
   @Override
   public final String toString() {
      long var4 = this.zzc();
      int var1 = this.zza();
      long var2 = this.zzb();
      String var7 = this.zzd();
      StringBuilder var6 = new StringBuilder(var7.length() + 53);
      var6.append(var4);
      var6.append("\t");
      var6.append(var1);
      var6.append("\t");
      var6.append(var2);
      var6.append(var7);
      return var6.toString();
   }

   public abstract int zza();

   public abstract long zzb();

   public abstract long zzc();

   public abstract String zzd();

   public interface Types {
      int EVENT_TYPE_ACQUIRE_WAKE_LOCK = 7;
      int EVENT_TYPE_RELEASE_WAKE_LOCK = 8;
   }
}
