package com.bumptech.glide.util;

import androidx.collection.ArrayMap;
import androidx.collection.SimpleArrayMap;

public final class CachedHashCodeArrayMap<K, V> extends ArrayMap<K, V> {
   private int hashCode;

   @Override
   public void clear() {
      this.hashCode = 0;
      super.clear();
   }

   @Override
   public int hashCode() {
      if (this.hashCode == 0) {
         this.hashCode = super.hashCode();
      }

      return this.hashCode;
   }

   @Override
   public V put(K var1, V var2) {
      this.hashCode = 0;
      return super.put((K)var1, (V)var2);
   }

   @Override
   public void putAll(SimpleArrayMap<? extends K, ? extends V> var1) {
      this.hashCode = 0;
      super.putAll(var1);
   }

   @Override
   public V removeAt(int var1) {
      this.hashCode = 0;
      return super.removeAt(var1);
   }

   @Override
   public V setValueAt(int var1, V var2) {
      this.hashCode = 0;
      return super.setValueAt(var1, (V)var2);
   }
}
