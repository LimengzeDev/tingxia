package com.google.common.collect;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Map;
import java.util.Set;

@ElementTypesAreNonnullByDefault
final class Platform {
   private Platform() {
   }

   static void checkGwtRpcEnabled() {
   }

   static <T> T[] copy(Object[] var0, int var1, int var2, T[] var3) {
      return (T[])Arrays.copyOfRange(var0, var1, var2, (Class<? extends T[]>)var3.getClass());
   }

   static <T> T[] newArray(T[] var0, int var1) {
      return (T[])((Object[])Array.newInstance(var0.getClass().getComponentType(), var1));
   }

   static <K, V> Map<K, V> newHashMapWithExpectedSize(int var0) {
      return CompactHashMap.createWithExpectedSize(var0);
   }

   static <E> Set<E> newHashSetWithExpectedSize(int var0) {
      return CompactHashSet.createWithExpectedSize(var0);
   }

   static <K, V> Map<K, V> newLinkedHashMapWithExpectedSize(int var0) {
      return CompactLinkedHashMap.createWithExpectedSize(var0);
   }

   static <E> Set<E> newLinkedHashSetWithExpectedSize(int var0) {
      return CompactLinkedHashSet.createWithExpectedSize(var0);
   }

   static <E> Set<E> preservesInsertionOrderOnAddsSet() {
      return CompactHashSet.create();
   }

   static <K, V> Map<K, V> preservesInsertionOrderOnPutsMap() {
      return CompactHashMap.create();
   }

   static int reduceExponentIfGwt(int var0) {
      return var0;
   }

   static int reduceIterationsIfGwt(int var0) {
      return var0;
   }

   static MapMaker tryWeakKeys(MapMaker var0) {
      return var0.weakKeys();
   }
}
