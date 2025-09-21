package com.google.common.collect;

import java.util.Map.Entry;

@ElementTypesAreNonnullByDefault
abstract class ImmutableSortedMapFauxverideShim<K, V> extends ImmutableMap<K, V> {
   @Deprecated
   public static <K, V> ImmutableSortedMap.Builder<K, V> builder() {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static <K, V> ImmutableSortedMap.Builder<K, V> builderWithExpectedSize(int var0) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static <K, V> ImmutableSortedMap<K, V> of(K var0, V var1) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static <K, V> ImmutableSortedMap<K, V> of(K var0, V var1, K var2, V var3) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static <K, V> ImmutableSortedMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static <K, V> ImmutableSortedMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static <K, V> ImmutableSortedMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static <K, V> ImmutableSortedMap<K, V> of(K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static <K, V> ImmutableSortedMap<K, V> of(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11, K var12, V var13
   ) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static <K, V> ImmutableSortedMap<K, V> of(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11, K var12, V var13, K var14, V var15
   ) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static <K, V> ImmutableSortedMap<K, V> of(
      K var0, V var1, K var2, V var3, K var4, V var5, K var6, V var7, K var8, V var9, K var10, V var11, K var12, V var13, K var14, V var15, K var16, V var17
   ) {
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static <K, V> ImmutableSortedMap<K, V> of(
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
      throw new UnsupportedOperationException();
   }

   @Deprecated
   public static <K, V> ImmutableSortedMap<K, V> ofEntries(Entry<? extends K, ? extends V>... var0) {
      throw new UnsupportedOperationException();
   }
}
