package com.alibaba.fastjson.util;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Random;
import java.util.Set;

public class AntiCollisionHashMap<K, V> extends AbstractMap<K, V> implements Map<K, V>, Cloneable, Serializable {
   static final int DEFAULT_INITIAL_CAPACITY = 16;
   static final float DEFAULT_LOAD_FACTOR = 0.75F;
   static final int KEY = 16777619;
   static final int MAXIMUM_CAPACITY = 1073741824;
   static final int M_MASK = -2023358765;
   static final int SEED = -2128831035;
   private static final long serialVersionUID = 362498820763181265L;
   private transient Set<java.util.Map.Entry<K, V>> entrySet;
   transient volatile Set<K> keySet = null;
   final float loadFactor;
   transient volatile int modCount;
   final int random;
   transient int size;
   transient AntiCollisionHashMap.Entry<K, V>[] table;
   int threshold;
   transient volatile Collection<V> values = null;

   public AntiCollisionHashMap() {
      this.random = new Random().nextInt(99999);
      this.entrySet = null;
      this.loadFactor = 0.75F;
      this.threshold = 12;
      this.table = new AntiCollisionHashMap.Entry[16];
      this.init();
   }

   public AntiCollisionHashMap(int var1) {
      this(var1, 0.75F);
   }

   public AntiCollisionHashMap(int var1, float var2) {
      this.random = new Random().nextInt(99999);
      this.entrySet = null;
      if (var1 >= 0) {
         int var3 = var1;
         if (var1 > 1073741824) {
            var3 = 1073741824;
         }

         if (!(var2 <= 0.0F) && !Float.isNaN(var2)) {
            byte var5 = 1;

            while (var5 < var3) {
               var5 <<= 1;
            }

            this.loadFactor = var2;
            this.threshold = (int)((float)var5 * var2);
            this.table = new AntiCollisionHashMap.Entry[var5];
            this.init();
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append("Illegal load factor: ");
            var6.append(var2);
            throw new IllegalArgumentException(var6.toString());
         }
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("Illegal initial capacity: ");
         var4.append(var1);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public AntiCollisionHashMap(Map<? extends K, ? extends V> var1) {
      this(Math.max((int)((float)var1.size() / 0.75F) + 1, 16), 0.75F);
      this.putAllForCreate(var1);
   }

   private boolean containsNullValue() {
      AntiCollisionHashMap.Entry[] var3 = this.table;

      for (int var1 = 0; var1 < var3.length; var1++) {
         for (AntiCollisionHashMap.Entry var2 = var3[var1]; var2 != null; var2 = var2.next) {
            if (var2.value == null) {
               return true;
            }
         }
      }

      return false;
   }

   private Set<java.util.Map.Entry<K, V>> entrySet0() {
      Object var1 = this.entrySet;
      if (var1 == null) {
         var1 = new AntiCollisionHashMap.EntrySet(this);
         this.entrySet = (Set<java.util.Map.Entry<K, V>>)var1;
      }

      return (Set<java.util.Map.Entry<K, V>>)var1;
   }

   private V getForNullKey() {
      for (AntiCollisionHashMap.Entry var1 = this.table[0]; var1 != null; var1 = var1.next) {
         if (var1.key == null) {
            return var1.value;
         }
      }

      return null;
   }

   static int hash(int var0) {
      var0 *= var0;
      var0 ^= var0 >>> 20 ^ var0 >>> 12;
      return var0 >>> 4 ^ var0 >>> 7 ^ var0;
   }

   private int hashString(String var1) {
      int var3 = this.random * -2128831035;

      for (int var2 = 0; var2 < var1.length(); var2++) {
         var3 = var3 * 16777619 ^ var1.charAt(var2);
      }

      return (var3 >> 1 ^ var3) & -2023358765;
   }

   static int indexFor(int var0, int var1) {
      return var0 & var1 - 1;
   }

   private void putAllForCreate(Map<? extends K, ? extends V> var1) {
      for (java.util.Map.Entry var3 : var1.entrySet()) {
         this.putForCreate((K)var3.getKey(), (V)var3.getValue());
      }
   }

   private void putForCreate(K var1, V var2) {
      int var3;
      if (var1 == null) {
         var3 = 0;
      } else if (var1 instanceof String) {
         var3 = hash(this.hashString((String)var1));
      } else {
         var3 = hash(var1.hashCode());
      }

      int var4 = indexFor(var3, this.table.length);

      for (AntiCollisionHashMap.Entry var5 = this.table[var4]; var5 != null; var5 = var5.next) {
         if (var5.hash == var3) {
            Object var6 = var5.key;
            if (var6 == var1 || var1 != null && var1.equals(var6)) {
               var5.value = (V)var2;
               return;
            }
         }
      }

      this.createEntry(var3, (K)var1, (V)var2, var4);
   }

   private V putForNullKey(V var1) {
      for (AntiCollisionHashMap.Entry var2 = this.table[0]; var2 != null; var2 = var2.next) {
         if (var2.key == null) {
            Object var3 = var2.value;
            var2.value = (V)var1;
            return (V)var3;
         }
      }

      this.modCount++;
      this.addEntry(0, null, (V)var1, 0);
      return null;
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      this.table = new AntiCollisionHashMap.Entry[var1.readInt()];
      this.init();
      int var3 = var1.readInt();

      for (int var2 = 0; var2 < var3; var2++) {
         this.putForCreate((K)var1.readObject(), (V)var1.readObject());
      }
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      Iterator var2;
      if (this.size > 0) {
         var2 = this.entrySet0().iterator();
      } else {
         var2 = null;
      }

      var1.defaultWriteObject();
      var1.writeInt(this.table.length);
      var1.writeInt(this.size);
      if (var2 != null) {
         while (var2.hasNext()) {
            java.util.Map.Entry var3 = (java.util.Map.Entry)var2.next();
            var1.writeObject(var3.getKey());
            var1.writeObject(var3.getValue());
         }
      }
   }

   void addEntry(int var1, K var2, V var3, int var4) {
      AntiCollisionHashMap.Entry[] var5 = this.table;
      var5[var4] = new AntiCollisionHashMap.Entry<>(var1, var2, var3, var5[var4]);
      var1 = this.size++;
      if (var1 >= this.threshold) {
         this.resize(this.table.length * 2);
      }
   }

   @Override
   public void clear() {
      this.modCount++;
      AntiCollisionHashMap.Entry[] var2 = this.table;

      for (int var1 = 0; var1 < var2.length; var1++) {
         var2[var1] = null;
      }

      this.size = 0;
   }

   @Override
   public Object clone() {
      AntiCollisionHashMap var1;
      try {
         var1 = (AntiCollisionHashMap)super.clone();
      } catch (CloneNotSupportedException var2) {
         var1 = null;
      }

      var1.table = new AntiCollisionHashMap.Entry[this.table.length];
      var1.entrySet = null;
      var1.modCount = 0;
      var1.size = 0;
      var1.init();
      var1.putAllForCreate(this);
      return var1;
   }

   @Override
   public boolean containsKey(Object var1) {
      boolean var2;
      if (this.getEntry(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean containsValue(Object var1) {
      if (var1 == null) {
         return this.containsNullValue();
      } else {
         AntiCollisionHashMap.Entry[] var4 = this.table;

         for (int var2 = 0; var2 < var4.length; var2++) {
            for (AntiCollisionHashMap.Entry var3 = var4[var2]; var3 != null; var3 = var3.next) {
               if (var1.equals(var3.value)) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   void createEntry(int var1, K var2, V var3, int var4) {
      AntiCollisionHashMap.Entry[] var5 = this.table;
      var5[var4] = new AntiCollisionHashMap.Entry<>(var1, var2, var3, var5[var4]);
      this.size++;
   }

   @Override
   public Set<java.util.Map.Entry<K, V>> entrySet() {
      return this.entrySet0();
   }

   @Override
   public V get(Object var1) {
      if (var1 == null) {
         return this.getForNullKey();
      } else {
         int var2;
         if (var1 instanceof String) {
            var2 = hash(this.hashString((String)var1));
         } else {
            var2 = hash(var1.hashCode());
         }

         AntiCollisionHashMap.Entry[] var3 = this.table;

         for (AntiCollisionHashMap.Entry var5 = var3[indexFor(var2, var3.length)]; var5 != null; var5 = var5.next) {
            if (var5.hash == var2) {
               Object var4 = var5.key;
               if (var4 == var1 || var1.equals(var4)) {
                  return var5.value;
               }
            }
         }

         return null;
      }
   }

   final AntiCollisionHashMap.Entry<K, V> getEntry(Object var1) {
      int var2;
      if (var1 == null) {
         var2 = 0;
      } else if (var1 instanceof String) {
         var2 = hash(this.hashString((String)var1));
      } else {
         var2 = hash(var1.hashCode());
      }

      AntiCollisionHashMap.Entry[] var3 = this.table;

      for (AntiCollisionHashMap.Entry var5 = var3[indexFor(var2, var3.length)]; var5 != null; var5 = var5.next) {
         if (var5.hash == var2) {
            Object var4 = var5.key;
            if (var4 == var1 || var1 != null && var1.equals(var4)) {
               return var5;
            }
         }
      }

      return null;
   }

   void init() {
   }

   @Override
   public boolean isEmpty() {
      boolean var1;
      if (this.size == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Set<K> keySet() {
      Object var1 = this.keySet;
      if (var1 == null) {
         var1 = new AntiCollisionHashMap.KeySet(this);
         this.keySet = (Set<K>)var1;
      }

      return (Set<K>)var1;
   }

   Iterator<java.util.Map.Entry<K, V>> newEntryIterator() {
      return new AntiCollisionHashMap.EntryIterator(this);
   }

   Iterator<K> newKeyIterator() {
      return new AntiCollisionHashMap.KeyIterator(this);
   }

   Iterator<V> newValueIterator() {
      return new AntiCollisionHashMap.ValueIterator(this);
   }

   @Override
   public V put(K var1, V var2) {
      if (var1 == null) {
         return this.putForNullKey((V)var2);
      } else {
         int var3;
         if (var1 instanceof String) {
            var3 = hash(this.hashString((String)var1));
         } else {
            var3 = hash(var1.hashCode());
         }

         int var4 = indexFor(var3, this.table.length);

         for (AntiCollisionHashMap.Entry var5 = this.table[var4]; var5 != null; var5 = var5.next) {
            if (var5.hash == var3) {
               Object var6 = var5.key;
               if (var6 == var1 || var1.equals(var6)) {
                  var1 = var5.value;
                  var5.value = (V)var2;
                  return (V)var1;
               }
            }
         }

         this.modCount++;
         this.addEntry(var3, (K)var1, (V)var2, var4);
         return null;
      }
   }

   @Override
   public void putAll(Map<? extends K, ? extends V> var1) {
      int var2 = var1.size();
      if (var2 != 0) {
         if (var2 > this.threshold) {
            int var3 = (int)((float)var2 / this.loadFactor + 1.0F);
            var2 = var3;
            if (var3 > 1073741824) {
               var2 = 1073741824;
            }

            var3 = this.table.length;

            while (var3 < var2) {
               var3 <<= 1;
            }

            if (var3 > this.table.length) {
               this.resize(var3);
            }
         }

         for (java.util.Map.Entry var5 : var1.entrySet()) {
            this.put((K)var5.getKey(), (V)var5.getValue());
         }
      }
   }

   @Override
   public V remove(Object var1) {
      var1 = this.removeEntryForKey(var1);
      if (var1 == null) {
         var1 = null;
      } else {
         var1 = var1.value;
      }

      return (V)var1;
   }

   final AntiCollisionHashMap.Entry<K, V> removeEntryForKey(Object var1) {
      int var2;
      if (var1 == null) {
         var2 = 0;
      } else if (var1 instanceof String) {
         var2 = hash(this.hashString((String)var1));
      } else {
         var2 = hash(var1.hashCode());
      }

      int var3 = indexFor(var2, this.table.length);
      AntiCollisionHashMap.Entry var4 = this.table[var3];
      AntiCollisionHashMap.Entry var5 = var4;

      while (var4 != null) {
         AntiCollisionHashMap.Entry var6 = var4.next;
         if (var4.hash == var2) {
            Object var7 = var4.key;
            if (var7 == var1 || var1 != null && var1.equals(var7)) {
               this.modCount++;
               this.size--;
               if (var5 == var4) {
                  this.table[var3] = var6;
               } else {
                  var5.next = var6;
               }

               return var4;
            }
         }

         var5 = var4;
         var4 = var6;
      }

      return var4;
   }

   final AntiCollisionHashMap.Entry<K, V> removeMapping(Object var1) {
      if (!(var1 instanceof java.util.Map.Entry)) {
         return null;
      } else {
         java.util.Map.Entry var6 = var1;
         var1 = var6.getKey();
         int var2;
         if (var1 == null) {
            var2 = 0;
         } else if (var1 instanceof String) {
            var2 = hash(this.hashString((String)var1));
         } else {
            var2 = hash(var1.hashCode());
         }

         int var3 = indexFor(var2, this.table.length);
         var1 = this.table[var3];
         AntiCollisionHashMap.Entry var4 = var1;

         while (var1 != null) {
            AntiCollisionHashMap.Entry var5 = var1.next;
            if (var1.hash == var2 && var1.equals(var6)) {
               this.modCount++;
               this.size--;
               if (var4 == var1) {
                  this.table[var3] = var5;
               } else {
                  var4.next = var5;
               }

               return var1;
            }

            var4 = var1;
            var1 = var5;
         }

         return var1;
      }
   }

   void resize(int var1) {
      if (this.table.length == 1073741824) {
         this.threshold = Integer.MAX_VALUE;
      } else {
         AntiCollisionHashMap.Entry[] var2 = new AntiCollisionHashMap.Entry[var1];
         this.transfer(var2);
         this.table = var2;
         this.threshold = (int)((float)var1 * this.loadFactor);
      }
   }

   @Override
   public int size() {
      return this.size;
   }

   void transfer(AntiCollisionHashMap.Entry[] var1) {
      AntiCollisionHashMap.Entry[] var7 = this.table;
      int var3 = var1.length;

      for (int var2 = 0; var2 < var7.length; var2++) {
         AntiCollisionHashMap.Entry var5 = var7[var2];
         if (var5 != null) {
            var7[var2] = null;

            while (true) {
               AntiCollisionHashMap.Entry var6 = var5.next;
               int var4 = indexFor(var5.hash, var3);
               var5.next = var1[var4];
               var1[var4] = var5;
               if (var6 == null) {
                  break;
               }

               var5 = var6;
            }
         }
      }
   }

   @Override
   public Collection<V> values() {
      Object var1 = this.values;
      if (var1 == null) {
         var1 = new AntiCollisionHashMap.Values(this);
         this.values = (Collection<V>)var1;
      }

      return (Collection<V>)var1;
   }

   static class Entry<K, V> implements java.util.Map.Entry<K, V> {
      final int hash;
      final K key;
      AntiCollisionHashMap.Entry<K, V> next;
      V value;

      Entry(int var1, K var2, V var3, AntiCollisionHashMap.Entry<K, V> var4) {
         this.value = (V)var3;
         this.next = var4;
         this.key = (K)var2;
         this.hash = var1;
      }

      @Override
      public final boolean equals(Object var1) {
         boolean var2 = var1 instanceof java.util.Map.Entry;
         boolean var3 = false;
         if (!var2) {
            return false;
         } else {
            var1 = (java.util.Map.Entry)var1;
            Object var5 = this.getKey();
            Object var4 = var1.getKey();
            if (var5 == var4 || var5 != null && var5.equals(var4)) {
               var4 = this.getValue();
               var1 = var1.getValue();
               if (var4 != var1) {
                  if (var4 == null) {
                     return var3;
                  }

                  if (!var4.equals(var1)) {
                     return var3;
                  }
               }

               return true;
            } else {
               return false;
            }
         }
      }

      @Override
      public final K getKey() {
         return this.key;
      }

      @Override
      public final V getValue() {
         return this.value;
      }

      @Override
      public final int hashCode() {
         Object var3 = this.key;
         int var2 = 0;
         int var1;
         if (var3 == null) {
            var1 = 0;
         } else {
            var1 = var3.hashCode();
         }

         var3 = this.value;
         if (var3 != null) {
            var2 = var3.hashCode();
         }

         return var1 ^ var2;
      }

      @Override
      public final V setValue(V var1) {
         Object var2 = this.value;
         this.value = (V)var1;
         return (V)var2;
      }

      @Override
      public final String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.getKey());
         var1.append("=");
         var1.append(this.getValue());
         return var1.toString();
      }
   }

   private final class EntryIterator extends AntiCollisionHashMap<K, V>.HashIterator<java.util.Map.Entry<K, V>> {
      final AntiCollisionHashMap this$0;

      private EntryIterator(AntiCollisionHashMap var1) {
         super(var1);
         this.this$0 = var1;
      }

      public java.util.Map.Entry<K, V> next() {
         return this.nextEntry();
      }
   }

   private final class EntrySet extends AbstractSet<java.util.Map.Entry<K, V>> {
      final AntiCollisionHashMap this$0;

      private EntrySet(AntiCollisionHashMap var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public boolean contains(Object var1) {
         boolean var2 = var1 instanceof java.util.Map.Entry;
         boolean var3 = false;
         if (!var2) {
            return false;
         } else {
            java.util.Map.Entry var4 = var1;
            var1 = this.this$0.getEntry(var4.getKey());
            var2 = var3;
            if (var1 != null) {
               var2 = var3;
               if (var1.equals(var4)) {
                  var2 = true;
               }
            }

            return var2;
         }
      }

      @Override
      public Iterator<java.util.Map.Entry<K, V>> iterator() {
         return this.this$0.newEntryIterator();
      }

      @Override
      public boolean remove(Object var1) {
         boolean var2;
         if (this.this$0.removeMapping(var1) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public int size() {
         return this.this$0.size;
      }
   }

   private abstract class HashIterator<E> implements Iterator<E> {
      AntiCollisionHashMap.Entry<K, V> current;
      int expectedModCount;
      int index;
      AntiCollisionHashMap.Entry<K, V> next;
      final AntiCollisionHashMap this$0;

      HashIterator(AntiCollisionHashMap var1) {
         this.this$0 = var1;
         this.expectedModCount = var1.modCount;
         if (var1.size > 0) {
            AntiCollisionHashMap.Entry[] var3 = var1.table;

            do {
               int var2 = this.index;
               if (var2 >= var3.length) {
                  break;
               }

               this.index = var2 + 1;
               var4 = var3[var2];
               this.next = var4;
            } while (var4 == null);
         }
      }

      @Override
      public final boolean hasNext() {
         boolean var1;
         if (this.next != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      final AntiCollisionHashMap.Entry<K, V> nextEntry() {
         if (this.this$0.modCount == this.expectedModCount) {
            AntiCollisionHashMap.Entry var2 = this.next;
            if (var2 == null) {
               throw new NoSuchElementException();
            } else {
               AntiCollisionHashMap.Entry var3 = var2.next;
               this.next = var3;
               if (var3 == null) {
                  AntiCollisionHashMap.Entry[] var5 = this.this$0.table;

                  AntiCollisionHashMap.Entry var4;
                  do {
                     int var1 = this.index;
                     if (var1 >= var5.length) {
                        break;
                     }

                     this.index = var1 + 1;
                     var4 = var5[var1];
                     this.next = var4;
                  } while (var4 == null);
               }

               this.current = var2;
               return var2;
            }
         } else {
            throw new ConcurrentModificationException();
         }
      }

      @Override
      public void remove() {
         if (this.current != null) {
            if (this.this$0.modCount == this.expectedModCount) {
               Object var1 = this.current.key;
               this.current = null;
               this.this$0.removeEntryForKey(var1);
               this.expectedModCount = this.this$0.modCount;
            } else {
               throw new ConcurrentModificationException();
            }
         } else {
            throw new IllegalStateException();
         }
      }
   }

   private final class KeyIterator extends AntiCollisionHashMap<K, V>.HashIterator<K> {
      final AntiCollisionHashMap this$0;

      private KeyIterator(AntiCollisionHashMap var1) {
         super(var1);
         this.this$0 = var1;
      }

      @Override
      public K next() {
         return (K)this.nextEntry().getKey();
      }
   }

   private final class KeySet extends AbstractSet<K> {
      final AntiCollisionHashMap this$0;

      private KeySet(AntiCollisionHashMap var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public boolean contains(Object var1) {
         return this.this$0.containsKey(var1);
      }

      @Override
      public Iterator<K> iterator() {
         return this.this$0.newKeyIterator();
      }

      @Override
      public boolean remove(Object var1) {
         boolean var2;
         if (this.this$0.removeEntryForKey(var1) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public int size() {
         return this.this$0.size;
      }
   }

   private final class ValueIterator extends AntiCollisionHashMap<K, V>.HashIterator<V> {
      final AntiCollisionHashMap this$0;

      private ValueIterator(AntiCollisionHashMap var1) {
         super(var1);
         this.this$0 = var1;
      }

      @Override
      public V next() {
         return this.nextEntry().value;
      }
   }

   private final class Values extends AbstractCollection<V> {
      final AntiCollisionHashMap this$0;

      private Values(AntiCollisionHashMap var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public boolean contains(Object var1) {
         return this.this$0.containsValue(var1);
      }

      @Override
      public Iterator<V> iterator() {
         return this.this$0.newValueIterator();
      }

      @Override
      public int size() {
         return this.this$0.size;
      }
   }
}
