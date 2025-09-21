package com.google.android.gms.internal.common;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.RandomAccess;
import javax.annotation.CheckForNull;

public abstract class zzag<E> extends zzac<E> implements List<E>, RandomAccess {
   private static final zzak<Object> zza = new zzae<>(zzai.zza, 0);

   zzag() {
   }

   static <E> zzag<E> zzi(Object[] var0, int var1) {
      return (zzag<E>)(var1 == 0 ? zzai.zza : new zzai<>(var0, var1));
   }

   public static <E> zzag<E> zzj(Iterable<? extends E> var0) {
      Objects.requireNonNull(var0);
      zzag var3;
      if (var0 instanceof Collection) {
         var3 = zzk((Collection<? extends E>)var0);
      } else {
         Iterator var2 = var0.iterator();
         if (!var2.hasNext()) {
            var3 = zzai.zza;
         } else {
            Object var1 = var2.next();
            if (!var2.hasNext()) {
               var3 = zzm(var1);
            } else {
               zzad var4 = new zzad(4);
               var4.zzb(var1);
               var4.zzc(var2);
               var4.zzc = true;
               var3 = zzi(var4.zza, var4.zzb);
            }
         }
      }

      return var3;
   }

   public static <E> zzag<E> zzk(Collection<? extends E> var0) {
      if (var0 instanceof zzac) {
         zzag var2 = ((zzac)var0).zzd();
         zzag var4 = var2;
         if (var2.zzf()) {
            Object[] var5 = var2.toArray();
            var4 = zzi(var5, var5.length);
         }

         return var4;
      } else {
         Object[] var3 = var0.toArray();
         int var1 = var3.length;
         zzah.zza(var3, var1);
         return zzi(var3, var1);
      }
   }

   public static <E> zzag<E> zzl() {
      return (zzag<E>)zzai.zza;
   }

   public static <E> zzag<E> zzm(E var0) {
      Object[] var1 = new Object[]{var0};
      zzah.zza(var1, 1);
      return zzi(var1, 1);
   }

   public static <E> zzag<E> zzn(E var0, E var1) {
      Object[] var2 = new Object[]{var0, var1};
      zzah.zza(var2, 2);
      return zzi(var2, 2);
   }

   @Deprecated
   @Override
   public final void add(int var1, E var2) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final boolean addAll(int var1, Collection<? extends E> var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   public final boolean contains(@CheckForNull Object var1) {
      return this.indexOf(var1) >= 0;
   }

   @Override
   public final boolean equals(@CheckForNull Object var1) {
      boolean var5 = true;
      boolean var4;
      if (var1 == this) {
         var4 = var5;
      } else {
         if (var1 instanceof List) {
            List var6 = (List)var1;
            int var3 = this.size();
            if (var3 == var6.size()) {
               if (var6 instanceof RandomAccess) {
                  int var2 = 0;

                  while (true) {
                     if (var2 >= var3) {
                        return var5;
                     }

                     if (!zzr.zza(this.get(var2), var6.get(var2))) {
                        break;
                     }

                     var2++;
                  }
               } else {
                  var1 = this.iterator();
                  Iterator var8 = var6.iterator();

                  do {
                     if (!var1.hasNext()) {
                        if (!var8.hasNext()) {
                           return var5;
                        }
                        break;
                     }
                  } while (var8.hasNext() && zzr.zza(var1.next(), var8.next()));
               }
            }
         }

         var4 = false;
      }

      return var4;
   }

   @Override
   public final int hashCode() {
      int var3 = this.size();
      int var2 = 1;

      for (int var1 = 0; var1 < var3; var1++) {
         var2 = var2 * 31 + this.get(var1).hashCode();
      }

      return var2;
   }

   @Override
   public final int indexOf(@CheckForNull Object var1) {
      byte var4 = -1;
      if (var1 == null) {
         return -1;
      } else {
         int var5 = this.size();
         int var2 = 0;

         int var3;
         while (true) {
            var3 = var4;
            if (var2 >= var5) {
               break;
            }

            if (var1.equals(this.get(var2))) {
               var3 = var2;
               break;
            }

            var2++;
         }

         return var3;
      }
   }

   @Override
   public final int lastIndexOf(@CheckForNull Object var1) {
      byte var4 = -1;
      if (var1 == null) {
         return -1;
      } else {
         int var2 = this.size() - 1;

         int var3;
         while (true) {
            var3 = var4;
            if (var2 < 0) {
               break;
            }

            if (var1.equals(this.get(var2))) {
               var3 = var2;
               break;
            }

            var2--;
         }

         return var3;
      }
   }

   @Deprecated
   @Override
   public final E remove(int var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final E set(int var1, E var2) {
      throw new UnsupportedOperationException();
   }

   @Override
   int zza(Object[] var1, int var2) {
      int var3 = this.size();

      for (int var4 = 0; var4 < var3; var4++) {
         var1[var4] = this.get(var4);
      }

      return var3;
   }

   @Deprecated
   @Override
   public final zzag<E> zzd() {
      return this;
   }

   @Override
   public final zzaj<E> zze() {
      return this.zzo(0);
   }

   public zzag<E> zzh(int var1, int var2) {
      zzs.zzc(var1, var2, this.size());
      var2 -= var1;
      if (var2 == this.size()) {
         return this;
      } else {
         return (zzag<E>)(var2 == 0 ? zzai.zza : new zzaf(this, var1, var2));
      }
   }

   public final zzak<E> zzo(int var1) {
      zzs.zzb(var1, this.size(), "index");
      return (zzak<E>)(this.isEmpty() ? zza : new zzae<>(this, var1));
   }
}
