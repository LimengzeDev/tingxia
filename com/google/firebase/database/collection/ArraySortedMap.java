package com.google.firebase.database.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;

public class ArraySortedMap<K, V> extends ImmutableSortedMap<K, V> {
   private final Comparator<K> comparator;
   private final K[] keys;
   private final V[] values;

   public ArraySortedMap(Comparator<K> var1) {
      this.keys = (K[])(new Object[0]);
      this.values = (V[])(new Object[0]);
      this.comparator = var1;
   }

   private ArraySortedMap(Comparator<K> var1, K[] var2, V[] var3) {
      this.keys = (K[])var2;
      this.values = (V[])var3;
      this.comparator = var1;
   }

   private static <T> T[] addToArray(T[] var0, int var1, T var2) {
      int var3 = var0.length + 1;
      Object[] var4 = new Object[var3];
      System.arraycopy(var0, 0, var4, 0, var1);
      var4[var1] = var2;
      System.arraycopy(var0, var1, var4, var1 + 1, var3 - var1 - 1);
      return (T[])var4;
   }

   public static <A, B, C> ArraySortedMap<A, C> buildFrom(List<A> var0, Map<B, C> var1, ImmutableSortedMap.Builder.KeyTranslator<A, B> var2, Comparator<A> var3) {
      Collections.sort(var0, var3);
      int var4 = var0.size();
      Object[] var6 = new Object[var4];
      Object[] var5 = new Object[var4];
      Iterator var8 = var0.iterator();

      for (int var9 = 0; var8.hasNext(); var9++) {
         Object var7 = var8.next();
         var6[var9] = var7;
         var5[var9] = var1.get(var2.translate(var7));
      }

      return (ArraySortedMap<A, C>)(new ArraySortedMap<>(var3, var6, var5));
   }

   private int findKey(K var1) {
      Object[] var6 = this.keys;
      int var4 = var6.length;
      int var2 = 0;

      for (int var3 = 0; var2 < var4; var2++) {
         Object var5 = var6[var2];
         if (this.comparator.compare((K)var1, (K)var5) == 0) {
            return var3;
         }

         var3++;
      }

      return -1;
   }

   private int findKeyOrInsertPosition(K var1) {
      int var2 = 0;

      while (true) {
         Object[] var3 = this.keys;
         if (var2 >= var3.length || this.comparator.compare((K)var3[var2], (K)var1) >= 0) {
            return var2;
         }

         var2++;
      }
   }

   public static <K, V> ArraySortedMap<K, V> fromMap(Map<K, V> var0, Comparator<K> var1) {
      return buildFrom(new ArrayList<>(var0.keySet()), var0, ImmutableSortedMap.Builder.identityTranslator(), var1);
   }

   private Iterator<Entry<K, V>> iterator(int var1, boolean var2) {
      return new Iterator<Entry<K, V>>(this, var1, var2) {
         int currentPos;
         final ArraySortedMap this$0;
         final int val$pos;
         final boolean val$reverse;

         {
            this.this$0 = var1;
            this.val$pos = var2;
            this.val$reverse = var3;
            this.currentPos = var2;
         }

         @Override
         public boolean hasNext() {
            boolean var2 = this.val$reverse;
            boolean var1 = true;
            if (var2 ? this.currentPos < 0 : this.currentPos >= this.this$0.keys.length) {
               var1 = false;
            }

            return var1;
         }

         public Entry<K, V> next() {
            Object var2 = this.this$0.keys[this.currentPos];
            Object[] var3 = this.this$0.values;
            int var1 = this.currentPos;
            var3 = (Object[])var3[var1];
            if (this.val$reverse) {
               var1--;
            } else {
               var1++;
            }

            this.currentPos = var1;
            return new SimpleImmutableEntry<>((K)var2, (V)var3);
         }

         @Override
         public void remove() {
            throw new UnsupportedOperationException("Can't remove elements from ImmutableSortedMap");
         }
      };
   }

   private static <T> T[] removeFromArray(T[] var0, int var1) {
      int var2 = var0.length - 1;
      Object[] var3 = new Object[var2];
      System.arraycopy(var0, 0, var3, 0, var1);
      System.arraycopy(var0, var1 + 1, var3, var1, var2 - var1);
      return (T[])var3;
   }

   private static <T> T[] replaceInArray(T[] var0, int var1, T var2) {
      int var3 = var0.length;
      Object[] var4 = new Object[var3];
      System.arraycopy(var0, 0, var4, 0, var3);
      var4[var1] = var2;
      return (T[])var4;
   }

   @Override
   public boolean containsKey(K var1) {
      boolean var2;
      if (this.findKey((K)var1) != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public V get(K var1) {
      int var2 = this.findKey((K)var1);
      if (var2 != -1) {
         var1 = this.values[var2];
      } else {
         var1 = null;
      }

      return (V)var1;
   }

   @Override
   public Comparator<K> getComparator() {
      return this.comparator;
   }

   @Override
   public K getMaxKey() {
      Object[] var1 = this.keys;
      if (var1.length > 0) {
         var1 = (Object[])var1[var1.length - 1];
      } else {
         var1 = null;
      }

      return (K)var1;
   }

   @Override
   public K getMinKey() {
      Object[] var1 = this.keys;
      if (var1.length > 0) {
         var1 = (Object[])var1[0];
      } else {
         var1 = null;
      }

      return (K)var1;
   }

   @Override
   public K getPredecessorKey(K var1) {
      int var2 = this.findKey((K)var1);
      if (var2 != -1) {
         if (var2 > 0) {
            var1 = this.keys[var2 - 1];
         } else {
            var1 = null;
         }

         return (K)var1;
      } else {
         throw new IllegalArgumentException("Can't find predecessor of nonexistent key");
      }
   }

   @Override
   public K getSuccessorKey(K var1) {
      int var2 = this.findKey((K)var1);
      if (var2 != -1) {
         var1 = this.keys;
         if (var2 < var1.length - 1) {
            var1 = var1[var2 + 1];
         } else {
            var1 = null;
         }

         return (K)var1;
      } else {
         throw new IllegalArgumentException("Can't find successor of nonexistent key");
      }
   }

   @Override
   public void inOrderTraversal(LLRBNode.NodeVisitor<K, V> var1) {
      int var2 = 0;

      while (true) {
         Object[] var3 = this.keys;
         if (var2 >= var3.length) {
            return;
         }

         var1.visitEntry(var3[var2], this.values[var2]);
         var2++;
      }
   }

   @Override
   public int indexOf(K var1) {
      return this.findKey((K)var1);
   }

   @Override
   public ImmutableSortedMap<K, V> insert(K var1, V var2) {
      int var3 = this.findKey((K)var1);
      if (var3 != -1) {
         Object[] var12 = this.keys;
         if (var12[var3] == var1 && this.values[var3] == var2) {
            return this;
         } else {
            var1 = replaceInArray(var12, var3, var1);
            var2 = replaceInArray(this.values, var3, var2);
            return new ArraySortedMap<>(this.comparator, (K[])var1, (V[])var2);
         }
      } else if (this.keys.length <= 25) {
         var3 = this.findKeyOrInsertPosition((K)var1);
         var1 = addToArray(this.keys, var3, var1);
         var2 = addToArray(this.values, var3, var2);
         return new ArraySortedMap<>(this.comparator, (K[])var1, (V[])var2);
      } else {
         HashMap var4 = new HashMap(this.keys.length + 1);
         var3 = 0;

         while (true) {
            Object[] var5 = this.keys;
            if (var3 >= var5.length) {
               var4.put(var1, var2);
               return RBTreeSortedMap.fromMap(var4, this.comparator);
            }

            var4.put(var5[var3], this.values[var3]);
            var3++;
         }
      }
   }

   @Override
   public boolean isEmpty() {
      boolean var1;
      if (this.keys.length == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Iterator<Entry<K, V>> iterator() {
      return this.iterator(0, false);
   }

   @Override
   public Iterator<Entry<K, V>> iteratorFrom(K var1) {
      return this.iterator(this.findKeyOrInsertPosition((K)var1), false);
   }

   @Override
   public ImmutableSortedMap<K, V> remove(K var1) {
      int var2 = this.findKey((K)var1);
      if (var2 == -1) {
         return this;
      } else {
         var1 = removeFromArray(this.keys, var2);
         Object[] var3 = removeFromArray(this.values, var2);
         return new ArraySortedMap<>(this.comparator, (K[])var1, (V[])var3);
      }
   }

   @Override
   public Iterator<Entry<K, V>> reverseIterator() {
      return this.iterator(this.keys.length - 1, true);
   }

   @Override
   public Iterator<Entry<K, V>> reverseIteratorFrom(K var1) {
      int var2 = this.findKeyOrInsertPosition((K)var1);
      Object[] var3 = this.keys;
      return var2 < var3.length && this.comparator.compare((K)var3[var2], (K)var1) == 0 ? this.iterator(var2, true) : this.iterator(var2 - 1, true);
   }

   @Override
   public int size() {
      return this.keys.length;
   }
}
