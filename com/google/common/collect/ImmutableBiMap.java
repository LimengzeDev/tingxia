package com.google.common.collect;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Map;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ImmutableBiMap<K, V> extends ImmutableMap<K, V> implements BiMap<K, V> {
   ImmutableBiMap() {
   }

   public static <K, V> ImmutableBiMap.Builder<K, V> builder() {
      return new ImmutableBiMap.Builder<>();
   }

   public static <K, V> ImmutableBiMap.Builder<K, V> builderWithExpectedSize(int var0) {
      CollectPreconditions.checkNonnegative(var0, "expectedSize");
      return new ImmutableBiMap.Builder<>(var0);
   }

   public static <K, V> ImmutableBiMap<K, V> copyOf(Iterable<? extends Entry<? extends K, ? extends V>> var0) {
      int var1;
      if (var0 instanceof Collection) {
         var1 = ((Collection)var0).size();
      } else {
         var1 = 4;
      }

      return new ImmutableBiMap.Builder<K, V>(var1).putAll(var0).build();
   }

   public static <K, V> ImmutableBiMap<K, V> copyOf(Map<? extends K, ? extends V> var0) {
      if (var0 instanceof ImmutableBiMap) {
         ImmutableBiMap var1 = (ImmutableBiMap)var0;
         if (!var1.isPartialView()) {
            return var1;
         }
      }

      return copyOf(var0.entrySet());
   }

   public static <K, V> ImmutableBiMap<K, V> of() {
      return (ImmutableBiMap<K, V>)RegularImmutableBiMap.EMPTY;
   }

   public static <K, V> ImmutableBiMap<K, V> of(K var0, V var1) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      return new RegularImmutableBiMap<>(new Object[]{var0, var1}, 1);
   }

   public static <K, V> ImmutableBiMap<K, V> of(K var0, V var1, K var2, V var3) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      return new RegularImmutableBiMap<>(new Object[]{var0, var1, var2, var3}, 2);
   }

   public static <K, V> ImmutableBiMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      return new RegularImmutableBiMap<>(new Object[]{var0, var1, var2, var3, var4, var5}, 3);
   }

   public static <K, V> ImmutableBiMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      return new RegularImmutableBiMap<>(new Object[]{var0, var1, var2, var3, var4, var5, var6, var7}, 4);
   }

   public static <K, V> ImmutableBiMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      CollectPreconditions.checkEntryNotNull(var8, var9);
      return new RegularImmutableBiMap<>(new Object[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9}, 5);
   }

   public static <K, V> ImmutableBiMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      CollectPreconditions.checkEntryNotNull(var8, var9);
      CollectPreconditions.checkEntryNotNull(var10, var11);
      return new RegularImmutableBiMap<>(new Object[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11}, 6);
   }

   public static <K, V> ImmutableBiMap<K, V> of(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11, K var12, V var13
   ) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      CollectPreconditions.checkEntryNotNull(var8, var9);
      CollectPreconditions.checkEntryNotNull(var10, var11);
      CollectPreconditions.checkEntryNotNull(var12, var13);
      return new RegularImmutableBiMap<>(new Object[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13}, 7);
   }

   public static <K, V> ImmutableBiMap<K, V> of(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11, K var12, V var13, K var14, V var15
   ) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      CollectPreconditions.checkEntryNotNull(var8, var9);
      CollectPreconditions.checkEntryNotNull(var10, var11);
      CollectPreconditions.checkEntryNotNull(var12, var13);
      CollectPreconditions.checkEntryNotNull(var14, var15);
      return new RegularImmutableBiMap<>(new Object[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15}, 8);
   }

   public static <K, V> ImmutableBiMap<K, V> of(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11, K var12, V var13, K var14, V var15, K var16, V var17
   ) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      CollectPreconditions.checkEntryNotNull(var8, var9);
      CollectPreconditions.checkEntryNotNull(var10, var11);
      CollectPreconditions.checkEntryNotNull(var12, var13);
      CollectPreconditions.checkEntryNotNull(var14, var15);
      CollectPreconditions.checkEntryNotNull(var16, var17);
      return new RegularImmutableBiMap<>(
         new Object[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17}, 9
      );
   }

   public static <K, V> ImmutableBiMap<K, V> of(
      K var0,
      V var1,
      K var2,
      V var3,
      K var4,
      V var5,
      K var6,
      V var7,
      K var8,
      V var9,
      K var10,
      V var11,
      K var12,
      V var13,
      K var14,
      V var15,
      K var16,
      V var17,
      K var18,
      V var19
   ) {
      CollectPreconditions.checkEntryNotNull(var0, var1);
      CollectPreconditions.checkEntryNotNull(var2, var3);
      CollectPreconditions.checkEntryNotNull(var4, var5);
      CollectPreconditions.checkEntryNotNull(var6, var7);
      CollectPreconditions.checkEntryNotNull(var8, var9);
      CollectPreconditions.checkEntryNotNull(var10, var11);
      CollectPreconditions.checkEntryNotNull(var12, var13);
      CollectPreconditions.checkEntryNotNull(var14, var15);
      CollectPreconditions.checkEntryNotNull(var16, var17);
      CollectPreconditions.checkEntryNotNull(var18, var19);
      return new RegularImmutableBiMap<>(
         new Object[]{var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14, var15, var16, var17, var18, var19}, 10
      );
   }

   @SafeVarargs
   public static <K, V> ImmutableBiMap<K, V> ofEntries(Entry<? extends K, ? extends V>... var0) {
      return copyOf(Arrays.asList(var0));
   }

   final ImmutableSet<V> createValues() {
      throw new AssertionError("should never be called");
   }

   @Deprecated
   @CheckForNull
   @Override
   public final V forcePut(K var1, V var2) {
      throw new UnsupportedOperationException();
   }

   public abstract ImmutableBiMap<V, K> inverse();

   public ImmutableSet<V> values() {
      return this.inverse().keySet();
   }

   @Override
   Object writeReplace() {
      return new ImmutableBiMap.SerializedForm<>(this);
   }

   public static final class Builder<K, V> extends ImmutableMap.Builder<K, V> {
      public Builder() {
      }

      Builder(int var1) {
         super(var1);
      }

      public ImmutableBiMap<K, V> build() {
         return this.buildOrThrow();
      }

      public ImmutableBiMap<K, V> buildOrThrow() {
         if (this.size == 0) {
            return ImmutableBiMap.of();
         } else {
            this.sortEntries();
            this.entriesUsed = true;
            return new RegularImmutableBiMap<>(this.alternatingKeysAndValues, this.size);
         }
      }

      ImmutableBiMap.Builder<K, V> combine(ImmutableMap.Builder<K, V> var1) {
         super.combine(var1);
         return this;
      }

      public ImmutableBiMap.Builder<K, V> orderEntriesByValue(Comparator<? super V> var1) {
         super.orderEntriesByValue(var1);
         return this;
      }

      public ImmutableBiMap.Builder<K, V> put(K var1, V var2) {
         super.put((K)var1, (V)var2);
         return this;
      }

      public ImmutableBiMap.Builder<K, V> put(Entry<? extends K, ? extends V> var1) {
         super.put(var1);
         return this;
      }

      public ImmutableBiMap.Builder<K, V> putAll(Iterable<? extends Entry<? extends K, ? extends V>> var1) {
         super.putAll(var1);
         return this;
      }

      public ImmutableBiMap.Builder<K, V> putAll(Map<? extends K, ? extends V> var1) {
         super.putAll(var1);
         return this;
      }
   }

   private static class SerializedForm<K, V> extends ImmutableMap.SerializedForm<K, V> {
      private static final long serialVersionUID = 0L;

      SerializedForm(ImmutableBiMap<K, V> var1) {
         super(var1);
      }

      ImmutableBiMap.Builder<K, V> makeBuilder(int var1) {
         return new ImmutableBiMap.Builder<>(var1);
      }
   }
}
