package com.google.android.gms.internal.common;

import java.io.Serializable;
import java.lang.reflect.Array;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import javax.annotation.CheckForNull;

public abstract class zzac<E> extends AbstractCollection<E> implements Serializable {
   private static final Object[] zza = new Object[0];

   zzac() {
   }

   @Deprecated
   @Override
   public final boolean add(E var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final boolean addAll(Collection<? extends E> var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final void clear() {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final boolean remove(@CheckForNull Object var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final boolean removeAll(Collection<?> var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   @Override
   public final boolean retainAll(Collection<?> var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public final Object[] toArray() {
      return this.toArray(zza);
   }

   @Override
   public final <T> T[] toArray(T[] var1) {
      Objects.requireNonNull(var1);
      int var3 = this.size();
      int var2 = var1.length;
      Object[] var5;
      if (var2 < var3) {
         var5 = this.zzg();
         if (var5 != null) {
            return (T[])Arrays.copyOfRange(var5, this.zzc(), this.zzb(), (Class<? extends T[]>)var1.getClass());
         }

         var5 = (Object[])Array.newInstance(var1.getClass().getComponentType(), var3);
      } else {
         var5 = var1;
         if (var2 > var3) {
            var1[var3] = null;
            var5 = var1;
         }
      }

      this.zza(var5, 0);
      return (T[])var5;
   }

   int zza(Object[] var1, int var2) {
      throw null;
   }

   int zzb() {
      throw null;
   }

   int zzc() {
      throw null;
   }

   public zzag<E> zzd() {
      throw null;
   }

   public abstract zzaj<E> zze();

   abstract boolean zzf();

   @CheckForNull
   Object[] zzg() {
      throw null;
   }
}
