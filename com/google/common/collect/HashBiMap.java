package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class HashBiMap<K, V> extends AbstractMap<K, V> implements BiMap<K, V>, Serializable {
   private static final int ABSENT = -1;
   private static final int ENDPOINT = -2;
   private transient Set<Entry<K, V>> entrySet;
   private transient int firstInInsertionOrder;
   private transient int[] hashTableKToV;
   private transient int[] hashTableVToK;
   @LazyInit
   @CheckForNull
   private transient BiMap<V, K> inverse;
   private transient Set<K> keySet;
   transient K[] keys;
   private transient int lastInInsertionOrder;
   transient int modCount;
   private transient int[] nextInBucketKToV;
   private transient int[] nextInBucketVToK;
   private transient int[] nextInInsertionOrder;
   private transient int[] prevInInsertionOrder;
   transient int size;
   private transient Set<V> valueSet;
   transient V[] values;

   private HashBiMap(int var1) {
      this.init(var1);
   }

   private int bucket(int var1) {
      return var1 & this.hashTableKToV.length - 1;
   }

   public static <K, V> HashBiMap<K, V> create() {
      return create(16);
   }

   public static <K, V> HashBiMap<K, V> create(int var0) {
      return new HashBiMap<>(var0);
   }

   public static <K, V> HashBiMap<K, V> create(Map<? extends K, ? extends V> var0) {
      HashBiMap var1 = create(var0.size());
      var1.putAll(var0);
      return var1;
   }

   private static int[] createFilledWithAbsent(int var0) {
      int[] var1 = new int[var0];
      Arrays.fill(var1, -1);
      return var1;
   }

   private void deleteFromTableKToV(int var1, int var2) {
      boolean var5;
      if (var1 != -1) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5);
      var2 = this.bucket(var2);
      int[] var7 = this.hashTableKToV;
      if (var7[var2] == var1) {
         int[] var11 = this.nextInBucketKToV;
         var7[var2] = var11[var1];
         var11[var1] = -1;
      } else {
         int var3 = var7[var2];
         var2 = this.nextInBucketKToV[var3];

         while (true) {
            int var4 = var3;
            var3 = var2;
            if (var2 == -1) {
               String var12 = String.valueOf(this.keys[var1]);
               StringBuilder var10 = new StringBuilder(String.valueOf(var12).length() + 32);
               var10.append("Expected to find entry with key ");
               var10.append(var12);
               throw new AssertionError(var10.toString());
            }

            if (var2 == var1) {
               int[] var6 = this.nextInBucketKToV;
               var6[var4] = var6[var1];
               var6[var1] = -1;
               return;
            }

            var2 = this.nextInBucketKToV[var2];
         }
      }
   }

   private void deleteFromTableVToK(int var1, int var2) {
      boolean var5;
      if (var1 != -1) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5);
      var2 = this.bucket(var2);
      int[] var6 = this.hashTableVToK;
      if (var6[var2] == var1) {
         int[] var12 = this.nextInBucketVToK;
         var6[var2] = var12[var1];
         var12[var1] = -1;
      } else {
         int var3 = var6[var2];
         var2 = this.nextInBucketVToK[var3];

         while (true) {
            int var4 = var3;
            var3 = var2;
            if (var2 == -1) {
               String var11 = String.valueOf(this.values[var1]);
               StringBuilder var7 = new StringBuilder(String.valueOf(var11).length() + 34);
               var7.append("Expected to find entry with value ");
               var7.append(var11);
               throw new AssertionError(var7.toString());
            }

            if (var2 == var1) {
               var6 = this.nextInBucketVToK;
               var6[var4] = var6[var1];
               var6[var1] = -1;
               return;
            }

            var2 = this.nextInBucketVToK[var2];
         }
      }
   }

   private void ensureCapacity(int var1) {
      int[] var3 = this.nextInBucketKToV;
      if (var3.length < var1) {
         int var2 = ImmutableCollection.Builder.expandedCapacity(var3.length, var1);
         this.keys = Arrays.copyOf(this.keys, var2);
         this.values = Arrays.copyOf(this.values, var2);
         this.nextInBucketKToV = expandAndFillWithAbsent(this.nextInBucketKToV, var2);
         this.nextInBucketVToK = expandAndFillWithAbsent(this.nextInBucketVToK, var2);
         this.prevInInsertionOrder = expandAndFillWithAbsent(this.prevInInsertionOrder, var2);
         this.nextInInsertionOrder = expandAndFillWithAbsent(this.nextInInsertionOrder, var2);
      }

      if (this.hashTableKToV.length < var1) {
         var1 = Hashing.closedTableSize(var1, 1.0);
         this.hashTableKToV = createFilledWithAbsent(var1);
         this.hashTableVToK = createFilledWithAbsent(var1);
         var1 = 0;

         while (var1 < this.size) {
            int var7 = this.bucket(Hashing.smearedHash(this.keys[var1]));
            var3 = this.nextInBucketKToV;
            int[] var4 = this.hashTableKToV;
            var3[var1] = var4[var7];
            var4[var7] = var1;
            var7 = this.bucket(Hashing.smearedHash(this.values[var1]));
            var3 = this.nextInBucketVToK;
            var4 = this.hashTableVToK;
            var3[var1] = var4[var7];
            var4[var7] = var1++;
         }
      }
   }

   private static int[] expandAndFillWithAbsent(int[] var0, int var1) {
      int var2 = var0.length;
      var0 = Arrays.copyOf(var0, var1);
      Arrays.fill(var0, var2, var1, -1);
      return var0;
   }

   private void insertIntoTableKToV(int var1, int var2) {
      boolean var3;
      if (var1 != -1) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      var2 = this.bucket(var2);
      int[] var4 = this.nextInBucketKToV;
      int[] var5 = this.hashTableKToV;
      var4[var1] = var5[var2];
      var5[var2] = var1;
   }

   private void insertIntoTableVToK(int var1, int var2) {
      boolean var3;
      if (var1 != -1) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkArgument(var3);
      var2 = this.bucket(var2);
      int[] var5 = this.nextInBucketVToK;
      int[] var4 = this.hashTableVToK;
      var5[var1] = var4[var2];
      var4[var2] = var1;
   }

   private void moveEntryToIndex(int var1, int var2) {
      if (var1 != var2) {
         int var4 = this.prevInInsertionOrder[var1];
         int var3 = this.nextInInsertionOrder[var1];
         this.setSucceeds(var4, var2);
         this.setSucceeds(var2, var3);
         Object[] var9 = this.keys;
         Object var8 = var9[var1];
         Object[] var7 = this.values;
         Object var6 = var7[var1];
         var9[var2] = var8;
         var7[var2] = var6;
         var3 = this.bucket(Hashing.smearedHash(var8));
         int[] var19 = this.hashTableKToV;
         if (var19[var3] == var1) {
            var19[var3] = var2;
         } else {
            var4 = var19[var3];
            var3 = this.nextInBucketKToV[var4];

            while (var3 != var1) {
               int var5 = this.nextInBucketKToV[var3];
               var4 = var3;
               var3 = var5;
            }

            this.nextInBucketKToV[var4] = var2;
         }

         int[] var20 = this.nextInBucketKToV;
         var20[var2] = var20[var1];
         var20[var1] = -1;
         var3 = this.bucket(Hashing.smearedHash(var6));
         var6 = this.hashTableVToK;
         if (((Object[])var6)[var3] == var1) {
            ((Object[])var6)[var3] = var2;
         } else {
            var4 = (int)((Object[])var6)[var3];
            var3 = this.nextInBucketVToK[var4];

            while (var3 != var1) {
               int var16 = this.nextInBucketVToK[var3];
               var4 = var3;
               var3 = var16;
            }

            this.nextInBucketVToK[var4] = var2;
         }

         var6 = this.nextInBucketVToK;
         ((Object[])var6)[var2] = ((Object[])var6)[var1];
         ((Object[])var6)[var1] = -1;
      }
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      int var2 = Serialization.readCount(var1);
      this.init(16);
      Serialization.populateMap(this, var1, var2);
   }

   private void removeEntry(int var1, int var2, int var3) {
      boolean var4;
      if (var1 != -1) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4);
      this.deleteFromTableKToV(var1, var2);
      this.deleteFromTableVToK(var1, var3);
      this.setSucceeds(this.prevInInsertionOrder[var1], this.nextInInsertionOrder[var1]);
      this.moveEntryToIndex(this.size - 1, var1);
      Object[] var5 = this.keys;
      var1 = this.size;
      var5[var1 - 1] = null;
      this.values[var1 - 1] = null;
      this.size = var1 - 1;
      this.modCount++;
   }

   private void replaceKeyInEntry(int var1, @ParametricNullness K var2, boolean var3) {
      boolean var11;
      if (var1 != -1) {
         var11 = true;
      } else {
         var11 = false;
      }

      Preconditions.checkArgument(var11);
      int var10 = Hashing.smearedHash(var2);
      int var4 = this.findEntryByKey(var2, var10);
      int var6 = this.lastInInsertionOrder;
      int var5 = -2;
      int var7 = var1;
      if (var4 != -1) {
         if (!var3) {
            String var12 = String.valueOf(var2);
            var2 = new StringBuilder(String.valueOf(var12).length() + 28);
            var2.append("Key already present in map: ");
            var2.append(var12);
            throw new IllegalArgumentException(var2.toString());
         }

         int var8 = this.prevInInsertionOrder[var4];
         int var9 = this.nextInInsertionOrder[var4];
         this.removeEntryKeyHashKnown(var4, var10);
         var6 = var8;
         var5 = var9;
         var7 = var1;
         if (var1 == this.size) {
            var7 = var4;
            var6 = var8;
            var5 = var9;
         }
      }

      if (var6 == var7) {
         var1 = this.prevInInsertionOrder[var7];
      } else {
         var1 = var6;
         if (var6 == this.size) {
            var1 = var4;
         }
      }

      if (var5 == var7) {
         var4 = this.nextInInsertionOrder[var7];
      } else if (var5 != this.size) {
         var4 = var5;
      }

      this.setSucceeds(this.prevInInsertionOrder[var7], this.nextInInsertionOrder[var7]);
      this.deleteFromTableKToV(var7, Hashing.smearedHash(this.keys[var7]));
      this.keys[var7] = (K)var2;
      this.insertIntoTableKToV(var7, Hashing.smearedHash(var2));
      this.setSucceeds(var1, var7);
      this.setSucceeds(var7, var4);
   }

   private void replaceValueInEntry(int var1, @ParametricNullness V var2, boolean var3) {
      boolean var7;
      if (var1 != -1) {
         var7 = true;
      } else {
         var7 = false;
      }

      Preconditions.checkArgument(var7);
      int var6 = Hashing.smearedHash(var2);
      int var5 = this.findEntryByValue(var2, var6);
      int var4 = var1;
      if (var5 != -1) {
         if (!var3) {
            String var8 = String.valueOf(var2);
            var2 = new StringBuilder(String.valueOf(var8).length() + 30);
            var2.append("Value already present in map: ");
            var2.append(var8);
            throw new IllegalArgumentException(var2.toString());
         }

         this.removeEntryValueHashKnown(var5, var6);
         var4 = var1;
         if (var1 == this.size) {
            var4 = var5;
         }
      }

      this.deleteFromTableVToK(var4, Hashing.smearedHash(this.values[var4]));
      this.values[var4] = (V)var2;
      this.insertIntoTableVToK(var4, var6);
   }

   private void setSucceeds(int var1, int var2) {
      if (var1 == -2) {
         this.firstInInsertionOrder = var2;
      } else {
         this.nextInInsertionOrder[var1] = var2;
      }

      if (var2 == -2) {
         this.lastInInsertionOrder = var1;
      } else {
         this.prevInInsertionOrder[var2] = var1;
      }
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      Serialization.writeMap(this, var1);
   }

   @Override
   public void clear() {
      Arrays.fill(this.keys, 0, this.size, null);
      Arrays.fill(this.values, 0, this.size, null);
      Arrays.fill(this.hashTableKToV, -1);
      Arrays.fill(this.hashTableVToK, -1);
      Arrays.fill(this.nextInBucketKToV, 0, this.size, -1);
      Arrays.fill(this.nextInBucketVToK, 0, this.size, -1);
      Arrays.fill(this.prevInInsertionOrder, 0, this.size, -1);
      Arrays.fill(this.nextInInsertionOrder, 0, this.size, -1);
      this.size = 0;
      this.firstInInsertionOrder = -2;
      this.lastInInsertionOrder = -2;
      this.modCount++;
   }

   @Override
   public boolean containsKey(@CheckForNull Object var1) {
      boolean var2;
      if (this.findEntryByKey(var1) != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean containsValue(@CheckForNull Object var1) {
      boolean var2;
      if (this.findEntryByValue(var1) != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public Set<Entry<K, V>> entrySet() {
      Set var2 = this.entrySet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new HashBiMap.EntrySet(this);
         this.entrySet = (Set<Entry<K, V>>)var1;
      }

      return (Set<Entry<K, V>>)var1;
   }

   int findEntry(@CheckForNull Object var1, int var2, int[] var3, int[] var4, Object[] var5) {
      var2 = var3[this.bucket(var2)];

      while (var2 != -1) {
         if (Objects.equal(var5[var2], var1)) {
            return var2;
         }

         var2 = var4[var2];
      }

      return -1;
   }

   int findEntryByKey(@CheckForNull Object var1) {
      return this.findEntryByKey(var1, Hashing.smearedHash(var1));
   }

   int findEntryByKey(@CheckForNull Object var1, int var2) {
      return this.findEntry(var1, var2, this.hashTableKToV, this.nextInBucketKToV, this.keys);
   }

   int findEntryByValue(@CheckForNull Object var1) {
      return this.findEntryByValue(var1, Hashing.smearedHash(var1));
   }

   int findEntryByValue(@CheckForNull Object var1, int var2) {
      return this.findEntry(var1, var2, this.hashTableVToK, this.nextInBucketVToK, this.values);
   }

   @CheckForNull
   @Override
   public V forcePut(@ParametricNullness K var1, @ParametricNullness V var2) {
      return this.put((K)var1, (V)var2, true);
   }

   @CheckForNull
   @Override
   public V get(@CheckForNull Object var1) {
      int var2 = this.findEntryByKey(var1);
      if (var2 == -1) {
         var1 = null;
      } else {
         var1 = this.values[var2];
      }

      return (V)var1;
   }

   @CheckForNull
   K getInverse(@CheckForNull Object var1) {
      int var2 = this.findEntryByValue(var1);
      if (var2 == -1) {
         var1 = null;
      } else {
         var1 = this.keys[var2];
      }

      return (K)var1;
   }

   void init(int var1) {
      CollectPreconditions.checkNonnegative(var1, "expectedSize");
      int var2 = Hashing.closedTableSize(var1, 1.0);
      this.size = 0;
      this.keys = (K[])(new Object[var1]);
      this.values = (V[])(new Object[var1]);
      this.hashTableKToV = createFilledWithAbsent(var2);
      this.hashTableVToK = createFilledWithAbsent(var2);
      this.nextInBucketKToV = createFilledWithAbsent(var1);
      this.nextInBucketVToK = createFilledWithAbsent(var1);
      this.firstInInsertionOrder = -2;
      this.lastInInsertionOrder = -2;
      this.prevInInsertionOrder = createFilledWithAbsent(var1);
      this.nextInInsertionOrder = createFilledWithAbsent(var1);
   }

   @Override
   public BiMap<V, K> inverse() {
      BiMap var2 = this.inverse;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new HashBiMap.Inverse<>(this);
         this.inverse = (BiMap<V, K>)var1;
      }

      return (BiMap<V, K>)var1;
   }

   @Override
   public Set<K> keySet() {
      Set var2 = this.keySet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new HashBiMap.KeySet(this);
         this.keySet = (Set<K>)var1;
      }

      return (Set<K>)var1;
   }

   @CheckForNull
   @Override
   public V put(@ParametricNullness K var1, @ParametricNullness V var2) {
      return this.put((K)var1, (V)var2, false);
   }

   @CheckForNull
   V put(@ParametricNullness K var1, @ParametricNullness V var2, boolean var3) {
      int var4 = Hashing.smearedHash(var1);
      int var5 = this.findEntryByKey(var1, var4);
      if (var5 != -1) {
         var1 = this.values[var5];
         if (Objects.equal(var1, var2)) {
            return (V)var2;
         } else {
            this.replaceValueInEntry(var5, (V)var2, var3);
            return (V)var1;
         }
      } else {
         var5 = Hashing.smearedHash(var2);
         int var6 = this.findEntryByValue(var2, var5);
         if (var3) {
            if (var6 != -1) {
               this.removeEntryValueHashKnown(var6, var5);
            }
         } else {
            if (var6 == -1) {
               var3 = true;
            } else {
               var3 = false;
            }

            Preconditions.checkArgument(var3, "Value already present: %s", var2);
         }

         this.ensureCapacity(this.size + 1);
         Object[] var7 = this.keys;
         var6 = this.size;
         var7[var6] = var1;
         this.values[var6] = (V)var2;
         this.insertIntoTableKToV(var6, var4);
         this.insertIntoTableVToK(this.size, var5);
         this.setSucceeds(this.lastInInsertionOrder, this.size);
         this.setSucceeds(this.size, -2);
         this.size++;
         this.modCount++;
         return null;
      }
   }

   @CheckForNull
   K putInverse(@ParametricNullness V var1, @ParametricNullness K var2, boolean var3) {
      int var5 = Hashing.smearedHash(var1);
      int var4 = this.findEntryByValue(var1, var5);
      if (var4 != -1) {
         var1 = this.keys[var4];
         if (Objects.equal(var1, var2)) {
            return (K)var2;
         } else {
            this.replaceKeyInEntry(var4, (K)var2, var3);
            return (K)var1;
         }
      } else {
         var4 = this.lastInInsertionOrder;
         int var6 = Hashing.smearedHash(var2);
         int var7 = this.findEntryByKey(var2, var6);
         if (var3) {
            if (var7 != -1) {
               var4 = this.prevInInsertionOrder[var7];
               this.removeEntryKeyHashKnown(var7, var6);
            }
         } else {
            if (var7 == -1) {
               var3 = true;
            } else {
               var3 = false;
            }

            Preconditions.checkArgument(var3, "Key already present: %s", var2);
         }

         this.ensureCapacity(this.size + 1);
         Object[] var8 = this.keys;
         var7 = this.size;
         var8[var7] = var2;
         this.values[var7] = (V)var1;
         this.insertIntoTableKToV(var7, var6);
         this.insertIntoTableVToK(this.size, var5);
         if (var4 == -2) {
            var5 = this.firstInInsertionOrder;
         } else {
            var5 = this.nextInInsertionOrder[var4];
         }

         this.setSucceeds(var4, this.size);
         this.setSucceeds(this.size, var5);
         this.size++;
         this.modCount++;
         return null;
      }
   }

   @CheckForNull
   @Override
   public V remove(@CheckForNull Object var1) {
      int var3 = Hashing.smearedHash(var1);
      int var2 = this.findEntryByKey(var1, var3);
      if (var2 == -1) {
         return null;
      } else {
         var1 = this.values[var2];
         this.removeEntryKeyHashKnown(var2, var3);
         return (V)var1;
      }
   }

   void removeEntry(int var1) {
      this.removeEntryKeyHashKnown(var1, Hashing.smearedHash(this.keys[var1]));
   }

   void removeEntryKeyHashKnown(int var1, int var2) {
      this.removeEntry(var1, var2, Hashing.smearedHash(this.values[var1]));
   }

   void removeEntryValueHashKnown(int var1, int var2) {
      this.removeEntry(var1, Hashing.smearedHash(this.keys[var1]), var2);
   }

   @CheckForNull
   K removeInverse(@CheckForNull Object var1) {
      int var2 = Hashing.smearedHash(var1);
      int var3 = this.findEntryByValue(var1, var2);
      if (var3 == -1) {
         return null;
      } else {
         var1 = this.keys[var3];
         this.removeEntryValueHashKnown(var3, var2);
         return (K)var1;
      }
   }

   @Override
   public int size() {
      return this.size;
   }

   @Override
   public Set<V> values() {
      Set var2 = this.valueSet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new HashBiMap.ValueSet(this);
         this.valueSet = (Set<V>)var1;
      }

      return (Set<V>)var1;
   }

   final class EntryForKey extends AbstractMapEntry<K, V> {
      int index;
      @ParametricNullness
      final K key;
      final HashBiMap this$0;

      EntryForKey(HashBiMap var1, int var2) {
         this.this$0 = var1;
         this.key = NullnessCasts.uncheckedCastNullableTToT(var1.keys[var2]);
         this.index = var2;
      }

      @ParametricNullness
      @Override
      public K getKey() {
         return this.key;
      }

      @ParametricNullness
      @Override
      public V getValue() {
         this.updateIndex();
         Object var1;
         if (this.index == -1) {
            var1 = NullnessCasts.unsafeNull();
         } else {
            var1 = NullnessCasts.uncheckedCastNullableTToT(this.this$0.values[this.index]);
         }

         return (V)var1;
      }

      @ParametricNullness
      @Override
      public V setValue(@ParametricNullness V var1) {
         this.updateIndex();
         if (this.index == -1) {
            this.this$0.put(this.key, var1);
            return NullnessCasts.unsafeNull();
         } else {
            Object var2 = NullnessCasts.uncheckedCastNullableTToT(this.this$0.values[this.index]);
            if (Objects.equal(var2, var1)) {
               return (V)var1;
            } else {
               this.this$0.replaceValueInEntry(this.index, var1, false);
               return (V)var2;
            }
         }
      }

      void updateIndex() {
         int var1 = this.index;
         if (var1 == -1 || var1 > this.this$0.size || !Objects.equal(this.this$0.keys[this.index], this.key)) {
            this.index = this.this$0.findEntryByKey(this.key);
         }
      }
   }

   static final class EntryForValue<K, V> extends AbstractMapEntry<V, K> {
      final HashBiMap<K, V> biMap;
      int index;
      @ParametricNullness
      final V value;

      EntryForValue(HashBiMap<K, V> var1, int var2) {
         this.biMap = var1;
         this.value = NullnessCasts.uncheckedCastNullableTToT(var1.values[var2]);
         this.index = var2;
      }

      private void updateIndex() {
         int var1 = this.index;
         if (var1 == -1 || var1 > this.biMap.size || !Objects.equal(this.value, this.biMap.values[this.index])) {
            this.index = this.biMap.findEntryByValue(this.value);
         }
      }

      @ParametricNullness
      @Override
      public V getKey() {
         return this.value;
      }

      @ParametricNullness
      @Override
      public K getValue() {
         this.updateIndex();
         Object var1;
         if (this.index == -1) {
            var1 = NullnessCasts.unsafeNull();
         } else {
            var1 = NullnessCasts.uncheckedCastNullableTToT(this.biMap.keys[this.index]);
         }

         return (K)var1;
      }

      @ParametricNullness
      @Override
      public K setValue(@ParametricNullness K var1) {
         this.updateIndex();
         if (this.index == -1) {
            this.biMap.putInverse(this.value, (K)var1, false);
            return NullnessCasts.unsafeNull();
         } else {
            Object var2 = NullnessCasts.uncheckedCastNullableTToT(this.biMap.keys[this.index]);
            if (Objects.equal(var2, var1)) {
               return (K)var1;
            } else {
               this.biMap.replaceKeyInEntry(this.index, (K)var1, false);
               return (K)var2;
            }
         }
      }
   }

   final class EntrySet extends HashBiMap.View<K, V, Entry<K, V>> {
      final HashBiMap this$0;

      EntrySet(HashBiMap var1) {
         super(var1);
         this.this$0 = var1;
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         boolean var5 = var1 instanceof Entry;
         boolean var4 = false;
         boolean var3 = var4;
         if (var5) {
            Entry var6 = (Entry)var1;
            var1 = var6.getKey();
            Object var8 = var6.getValue();
            int var2 = this.this$0.findEntryByKey(var1);
            var3 = var4;
            if (var2 != -1) {
               var3 = var4;
               if (Objects.equal(var8, this.this$0.values[var2])) {
                  var3 = true;
               }
            }
         }

         return var3;
      }

      Entry<K, V> forEntry(int var1) {
         return this.this$0.new EntryForKey(this.this$0, var1);
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         if (var1 instanceof Entry) {
            Entry var4 = (Entry)var1;
            var1 = var4.getKey();
            Object var6 = var4.getValue();
            int var2 = Hashing.smearedHash(var1);
            int var3 = this.this$0.findEntryByKey(var1, var2);
            if (var3 != -1 && Objects.equal(var6, this.this$0.values[var3])) {
               this.this$0.removeEntryKeyHashKnown(var3, var2);
               return true;
            }
         }

         return false;
      }
   }

   static class Inverse<K, V> extends AbstractMap<V, K> implements BiMap<V, K>, Serializable {
      private final HashBiMap<K, V> forward;
      private transient Set<Entry<V, K>> inverseEntrySet;

      Inverse(HashBiMap<K, V> var1) {
         this.forward = var1;
      }

      private void readObject(ObjectInputStream var1) throws ClassNotFoundException, IOException {
         var1.defaultReadObject();
         this.forward.inverse = (BiMap<V, K>)this;
      }

      @Override
      public void clear() {
         this.forward.clear();
      }

      @Override
      public boolean containsKey(@CheckForNull Object var1) {
         return this.forward.containsValue(var1);
      }

      @Override
      public boolean containsValue(@CheckForNull Object var1) {
         return this.forward.containsKey(var1);
      }

      @Override
      public Set<Entry<V, K>> entrySet() {
         Set var2 = this.inverseEntrySet;
         Object var1 = var2;
         if (var2 == null) {
            var1 = new HashBiMap.InverseEntrySet<>(this.forward);
            this.inverseEntrySet = (Set<Entry<V, K>>)var1;
         }

         return (Set<Entry<V, K>>)var1;
      }

      @CheckForNull
      @Override
      public K forcePut(@ParametricNullness V var1, @ParametricNullness K var2) {
         return this.forward.putInverse((V)var1, (K)var2, true);
      }

      @CheckForNull
      @Override
      public K get(@CheckForNull Object var1) {
         return this.forward.getInverse(var1);
      }

      @Override
      public BiMap<K, V> inverse() {
         return this.forward;
      }

      @Override
      public Set<V> keySet() {
         return this.forward.values();
      }

      @CheckForNull
      @Override
      public K put(@ParametricNullness V var1, @ParametricNullness K var2) {
         return this.forward.putInverse((V)var1, (K)var2, false);
      }

      @CheckForNull
      @Override
      public K remove(@CheckForNull Object var1) {
         return this.forward.removeInverse(var1);
      }

      @Override
      public int size() {
         return this.forward.size;
      }

      @Override
      public Set<K> values() {
         return this.forward.keySet();
      }
   }

   static class InverseEntrySet<K, V> extends HashBiMap.View<K, V, Entry<V, K>> {
      InverseEntrySet(HashBiMap<K, V> var1) {
         super(var1);
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         boolean var5 = var1 instanceof Entry;
         boolean var4 = false;
         boolean var3 = var4;
         if (var5) {
            Entry var6 = (Entry)var1;
            var1 = var6.getKey();
            Object var8 = var6.getValue();
            int var2 = this.biMap.findEntryByValue(var1);
            var3 = var4;
            if (var2 != -1) {
               var3 = var4;
               if (Objects.equal(this.biMap.keys[var2], var8)) {
                  var3 = true;
               }
            }
         }

         return var3;
      }

      Entry<V, K> forEntry(int var1) {
         return (Entry<V, K>)(new HashBiMap.EntryForValue<>(this.biMap, var1));
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         if (var1 instanceof Entry) {
            Entry var4 = (Entry)var1;
            var1 = var4.getKey();
            Object var6 = var4.getValue();
            int var2 = Hashing.smearedHash(var1);
            int var3 = this.biMap.findEntryByValue(var1, var2);
            if (var3 != -1 && Objects.equal(this.biMap.keys[var3], var6)) {
               this.biMap.removeEntryValueHashKnown(var3, var2);
               return true;
            }
         }

         return false;
      }
   }

   final class KeySet extends HashBiMap.View<K, V, K> {
      final HashBiMap this$0;

      KeySet(HashBiMap var1) {
         super(var1);
         this.this$0 = var1;
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         return this.this$0.containsKey(var1);
      }

      @ParametricNullness
      @Override
      K forEntry(int var1) {
         return NullnessCasts.uncheckedCastNullableTToT(this.this$0.keys[var1]);
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         int var2 = Hashing.smearedHash(var1);
         int var3 = this.this$0.findEntryByKey(var1, var2);
         if (var3 != -1) {
            this.this$0.removeEntryKeyHashKnown(var3, var2);
            return true;
         } else {
            return false;
         }
      }
   }

   final class ValueSet extends HashBiMap.View<K, V, V> {
      final HashBiMap this$0;

      ValueSet(HashBiMap var1) {
         super(var1);
         this.this$0 = var1;
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         return this.this$0.containsValue(var1);
      }

      @ParametricNullness
      @Override
      V forEntry(int var1) {
         return NullnessCasts.uncheckedCastNullableTToT(this.this$0.values[var1]);
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         int var3 = Hashing.smearedHash(var1);
         int var2 = this.this$0.findEntryByValue(var1, var3);
         if (var2 != -1) {
            this.this$0.removeEntryValueHashKnown(var2, var3);
            return true;
         } else {
            return false;
         }
      }
   }

   abstract static class View<K, V, T> extends AbstractSet<T> {
      final HashBiMap<K, V> biMap;

      View(HashBiMap<K, V> var1) {
         this.biMap = var1;
      }

      @Override
      public void clear() {
         this.biMap.clear();
      }

      @ParametricNullness
      abstract T forEntry(int var1);

      @Override
      public Iterator<T> iterator() {
         return new Iterator<T>(this) {
            private int expectedModCount;
            private int index;
            private int indexToRemove;
            private int remaining;
            final HashBiMap.View this$0;

            {
               this.this$0 = var1;
               this.index = var1.biMap.firstInInsertionOrder;
               this.indexToRemove = -1;
               this.expectedModCount = var1.biMap.modCount;
               this.remaining = var1.biMap.size;
            }

            private void checkForComodification() {
               if (this.this$0.biMap.modCount != this.expectedModCount) {
                  throw new ConcurrentModificationException();
               }
            }

            @Override
            public boolean hasNext() {
               this.checkForComodification();
               boolean var1;
               if (this.index != -2 && this.remaining > 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            @ParametricNullness
            @Override
            public T next() {
               if (this.hasNext()) {
                  Object var1 = this.this$0.forEntry(this.index);
                  this.indexToRemove = this.index;
                  this.index = this.this$0.biMap.nextInInsertionOrder[this.index];
                  this.remaining--;
                  return (T)var1;
               } else {
                  throw new NoSuchElementException();
               }
            }

            @Override
            public void remove() {
               this.checkForComodification();
               boolean var1;
               if (this.indexToRemove != -1) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               CollectPreconditions.checkRemove(var1);
               this.this$0.biMap.removeEntry(this.indexToRemove);
               if (this.index == this.this$0.biMap.size) {
                  this.index = this.indexToRemove;
               }

               this.indexToRemove = -1;
               this.expectedModCount = this.this$0.biMap.modCount;
            }
         };
      }

      @Override
      public int size() {
         return this.biMap.size;
      }
   }
}
