package com.alibaba.fastjson.util;

import java.util.Arrays;

public class IdentityHashMap<K, V> {
   public static final int DEFAULT_SIZE = 8192;
   private final IdentityHashMap.Entry<K, V>[] buckets;
   private final int indexMask;

   public IdentityHashMap() {
      this(8192);
   }

   public IdentityHashMap(int var1) {
      this.indexMask = var1 - 1;
      this.buckets = new IdentityHashMap.Entry[var1];
   }

   public void clear() {
      Arrays.fill(this.buckets, null);
   }

   public Class findClass(String var1) {
      int var2 = 0;

      while (true) {
         IdentityHashMap.Entry[] var3 = this.buckets;
         if (var2 >= var3.length) {
            return null;
         }

         IdentityHashMap.Entry var4 = var3[var2];
         if (var4 != null) {
            for (IdentityHashMap.Entry var6 = var4; var6 != null; var6 = var6.next) {
               Class var5 = var4.key;
               if (var5 instanceof Class) {
                  var5 = var5;
                  if (var5.getName().equals(var1)) {
                     return var5;
                  }
               }
            }
         }

         var2++;
      }
   }

   public final V get(K var1) {
      int var2 = System.identityHashCode(var1);
      int var3 = this.indexMask;

      for (IdentityHashMap.Entry var4 = this.buckets[var2 & var3]; var4 != null; var4 = var4.next) {
         if (var1 == var4.key) {
            return var4.value;
         }
      }

      return null;
   }

   public boolean put(K var1, V var2) {
      int var4 = System.identityHashCode(var1);
      int var3 = this.indexMask & var4;

      for (IdentityHashMap.Entry var5 = this.buckets[var3]; var5 != null; var5 = var5.next) {
         if (var1 == var5.key) {
            var5.value = (V)var2;
            return true;
         }
      }

      var1 = new IdentityHashMap.Entry<>(var1, var2, var4, this.buckets[var3]);
      this.buckets[var3] = var1;
      return false;
   }

   public int size() {
      IdentityHashMap.Entry[] var5 = this.buckets;
      int var3 = var5.length;
      int var1 = 0;

      int var2;
      for (var2 = 0; var1 < var3; var1++) {
         for (IdentityHashMap.Entry var4 = var5[var1]; var4 != null; var4 = var4.next) {
            var2++;
         }
      }

      return var2;
   }

   protected static final class Entry<K, V> {
      public final int hashCode;
      public final K key;
      public final IdentityHashMap.Entry<K, V> next;
      public V value;

      public Entry(K var1, V var2, int var3, IdentityHashMap.Entry<K, V> var4) {
         this.key = (K)var1;
         this.value = (V)var2;
         this.next = var4;
         this.hashCode = var3;
      }
   }
}
