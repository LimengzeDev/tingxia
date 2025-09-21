package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
class CompactHashMap<K, V> extends AbstractMap<K, V> implements Serializable {
   static final double HASH_FLOODING_FPP = 0.001;
   private static final int MAX_HASH_BUCKET_LENGTH = 9;
   private static final Object NOT_FOUND = new Object();
   @CheckForNull
   transient int[] entries;
   @CheckForNull
   private transient Set<Entry<K, V>> entrySetView;
   @CheckForNull
   private transient Set<K> keySetView;
   @CheckForNull
   transient Object[] keys;
   private transient int metadata;
   private transient int size;
   @CheckForNull
   private transient Object table;
   @CheckForNull
   transient Object[] values;
   @CheckForNull
   private transient Collection<V> valuesView;

   CompactHashMap() {
      this.init(3);
   }

   CompactHashMap(int var1) {
      this.init(var1);
   }

   public static <K, V> CompactHashMap<K, V> create() {
      return new CompactHashMap<>();
   }

   public static <K, V> CompactHashMap<K, V> createWithExpectedSize(int var0) {
      return new CompactHashMap<>(var0);
   }

   private int entry(int var1) {
      return this.requireEntries()[var1];
   }

   private int hashTableMask() {
      return (1 << (this.metadata & 31)) - 1;
   }

   private int indexOf(@CheckForNull Object var1) {
      if (this.needsAllocArrays()) {
         return -1;
      } else {
         int var3 = Hashing.smearedHash(var1);
         int var4 = this.hashTableMask();
         int var2 = CompactHashing.tableGet(this.requireTable(), var3 & var4);
         if (var2 == 0) {
            return -1;
         } else {
            int var5 = CompactHashing.getHashPrefix(var3, var4);

            do {
               var3 = this.entry(--var2);
               if (CompactHashing.getHashPrefix(var3, var4) == var5 && Objects.equal(var1, this.key(var2))) {
                  return var2;
               }

               var3 = CompactHashing.getNext(var3, var4);
               var2 = var3;
            } while (var3 != 0);

            return -1;
         }
      }
   }

   private K key(int var1) {
      return (K)this.requireKeys()[var1];
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      int var3 = var1.readInt();
      if (var3 < 0) {
         StringBuilder var4 = new StringBuilder(25);
         var4.append("Invalid size: ");
         var4.append(var3);
         throw new InvalidObjectException(var4.toString());
      } else {
         this.init(var3);

         for (int var2 = 0; var2 < var3; var2++) {
            this.put((K)var1.readObject(), (V)var1.readObject());
         }
      }
   }

   private Object removeHelper(@CheckForNull Object var1) {
      if (this.needsAllocArrays()) {
         return NOT_FOUND;
      } else {
         int var2 = this.hashTableMask();
         int var3 = CompactHashing.remove(var1, null, var2, this.requireTable(), this.requireEntries(), this.requireKeys(), null);
         if (var3 == -1) {
            return NOT_FOUND;
         } else {
            var1 = this.value(var3);
            this.moveLastEntry(var3, var2);
            this.size--;
            this.incrementModCount();
            return var1;
         }
      }
   }

   private int[] requireEntries() {
      int[] var1 = this.entries;
      java.util.Objects.requireNonNull(var1);
      return var1;
   }

   private Object[] requireKeys() {
      Object[] var1 = this.keys;
      java.util.Objects.requireNonNull(var1);
      return var1;
   }

   private Object requireTable() {
      Object var1 = this.table;
      java.util.Objects.requireNonNull(var1);
      return var1;
   }

   private Object[] requireValues() {
      Object[] var1 = this.values;
      java.util.Objects.requireNonNull(var1);
      return var1;
   }

   private void resizeMeMaybe(int var1) {
      int var2 = this.requireEntries().length;
      if (var1 > var2) {
         var1 = Math.min(1073741823, Math.max(1, var2 >>> 1) + var2 | 1);
         if (var1 != var2) {
            this.resizeEntries(var1);
         }
      }
   }

   private int resizeTable(int var1, int var2, int var3, int var4) {
      Object var12 = CompactHashing.createTable(var2);
      int var5 = var2 - 1;
      if (var4 != 0) {
         CompactHashing.tableSet(var12, var3 & var5, var4 + 1);
      }

      Object var11 = this.requireTable();
      int[] var10 = this.requireEntries();

      for (int var13 = 0; var13 <= var1; var13++) {
         var3 = CompactHashing.tableGet(var11, var13);

         while (var3 != 0) {
            var4 = var3 - 1;
            int var9 = var10[var4];
            int var7 = CompactHashing.getHashPrefix(var9, var1) | var13;
            int var6 = var7 & var5;
            int var8 = CompactHashing.tableGet(var12, var6);
            CompactHashing.tableSet(var12, var6, var3);
            var10[var4] = CompactHashing.maskCombine(var7, var8, var5);
            var3 = CompactHashing.getNext(var9, var1);
         }
      }

      this.table = var12;
      this.setHashTableMask(var5);
      return var5;
   }

   private void setEntry(int var1, int var2) {
      this.requireEntries()[var1] = var2;
   }

   private void setHashTableMask(int var1) {
      var1 = Integer.numberOfLeadingZeros(var1);
      this.metadata = CompactHashing.maskCombine(this.metadata, 32 - var1, 31);
   }

   private void setKey(int var1, K var2) {
      this.requireKeys()[var1] = var2;
   }

   private void setValue(int var1, V var2) {
      this.requireValues()[var1] = var2;
   }

   private V value(int var1) {
      return (V)this.requireValues()[var1];
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      var1.writeInt(this.size());
      Iterator var3 = this.entrySetIterator();

      while (var3.hasNext()) {
         Entry var2 = (Entry)var3.next();
         var1.writeObject(var2.getKey());
         var1.writeObject(var2.getValue());
      }
   }

   void accessEntry(int var1) {
   }

   int adjustAfterRemove(int var1, int var2) {
      return var1 - 1;
   }

   int allocArrays() {
      Preconditions.checkState(this.needsAllocArrays(), "Arrays already allocated");
      int var2 = this.metadata;
      int var1 = CompactHashing.tableSize(var2);
      this.table = CompactHashing.createTable(var1);
      this.setHashTableMask(var1 - 1);
      this.entries = new int[var2];
      this.keys = new Object[var2];
      this.values = new Object[var2];
      return var2;
   }

   @Override
   public void clear() {
      if (!this.needsAllocArrays()) {
         this.incrementModCount();
         Map var1 = this.delegateOrNull();
         if (var1 != null) {
            this.metadata = Ints.constrainToRange(this.size(), 3, 1073741823);
            var1.clear();
            this.table = null;
            this.size = 0;
         } else {
            Arrays.fill(this.requireKeys(), 0, this.size, null);
            Arrays.fill(this.requireValues(), 0, this.size, null);
            CompactHashing.tableClear(this.requireTable());
            Arrays.fill(this.requireEntries(), 0, this.size, 0);
            this.size = 0;
         }
      }
   }

   @Override
   public boolean containsKey(@CheckForNull Object var1) {
      Map var3 = this.delegateOrNull();
      boolean var2;
      if (var3 != null) {
         var2 = var3.containsKey(var1);
      } else if (this.indexOf(var1) != -1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean containsValue(@CheckForNull Object var1) {
      Map var3 = this.delegateOrNull();
      if (var3 != null) {
         return var3.containsValue(var1);
      } else {
         for (int var2 = 0; var2 < this.size; var2++) {
            if (Objects.equal(var1, this.value(var2))) {
               return true;
            }
         }

         return false;
      }
   }

   Map<K, V> convertToHashFloodingResistantImplementation() {
      Map var2 = this.createHashFloodingResistantDelegate(this.hashTableMask() + 1);

      for (int var1 = this.firstEntryIndex(); var1 >= 0; var1 = this.getSuccessor(var1)) {
         var2.put(this.key(var1), this.value(var1));
      }

      this.table = var2;
      this.entries = null;
      this.keys = null;
      this.values = null;
      this.incrementModCount();
      return var2;
   }

   Set<Entry<K, V>> createEntrySet() {
      return new CompactHashMap.EntrySetView(this);
   }

   Map<K, V> createHashFloodingResistantDelegate(int var1) {
      return new LinkedHashMap<>(var1, 1.0F);
   }

   Set<K> createKeySet() {
      return new CompactHashMap.KeySetView(this);
   }

   Collection<V> createValues() {
      return new CompactHashMap.ValuesView(this);
   }

   @CheckForNull
   Map<K, V> delegateOrNull() {
      Object var1 = this.table;
      return var1 instanceof Map ? (Map)var1 : null;
   }

   @Override
   public Set<Entry<K, V>> entrySet() {
      Set var2 = this.entrySetView;
      Set var1 = var2;
      if (var2 == null) {
         var1 = this.createEntrySet();
         this.entrySetView = var1;
      }

      return var1;
   }

   Iterator<Entry<K, V>> entrySetIterator() {
      Map var1 = this.delegateOrNull();
      return (Iterator<Entry<K, V>>)(var1 != null ? var1.entrySet().iterator() : new CompactHashMap<K, V>.Itr<Entry<K, V>>(this) {
         final CompactHashMap this$0;

         {
            this.this$0 = var1;
         }

         Entry<K, V> getOutput(int var1) {
            return this.this$0.new MapEntry(this.this$0, var1);
         }
      });
   }

   int firstEntryIndex() {
      byte var1;
      if (this.isEmpty()) {
         var1 = -1;
      } else {
         var1 = 0;
      }

      return var1;
   }

   @CheckForNull
   @Override
   public V get(@CheckForNull Object var1) {
      Map var3 = this.delegateOrNull();
      if (var3 != null) {
         return (V)var3.get(var1);
      } else {
         int var2 = this.indexOf(var1);
         if (var2 == -1) {
            return null;
         } else {
            this.accessEntry(var2);
            return this.value(var2);
         }
      }
   }

   int getSuccessor(int var1) {
      if (++var1 >= this.size) {
         var1 = -1;
      }

      return var1;
   }

   void incrementModCount() {
      this.metadata += 32;
   }

   void init(int var1) {
      boolean var2;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "Expected size must be >= 0");
      this.metadata = Ints.constrainToRange(var1, 1, 1073741823);
   }

   void insertEntry(int var1, @ParametricNullness K var2, @ParametricNullness V var3, int var4, int var5) {
      this.setEntry(var1, CompactHashing.maskCombine(var4, 0, var5));
      this.setKey(var1, (K)var2);
      this.setValue(var1, (V)var3);
   }

   @Override
   public boolean isEmpty() {
      boolean var1;
      if (this.size() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Set<K> keySet() {
      Set var2 = this.keySetView;
      Set var1 = var2;
      if (var2 == null) {
         var1 = this.createKeySet();
         this.keySetView = var1;
      }

      return var1;
   }

   Iterator<K> keySetIterator() {
      Map var1 = this.delegateOrNull();
      return (Iterator<K>)(var1 != null ? var1.keySet().iterator() : new CompactHashMap<K, V>.Itr<K>(this) {
         final CompactHashMap this$0;

         {
            this.this$0 = var1;
         }

         @ParametricNullness
         @Override
         K getOutput(int var1) {
            return (K)this.this$0.key(var1);
         }
      });
   }

   void moveLastEntry(int var1, int var2) {
      Object var9 = this.requireTable();
      int[] var10 = this.requireEntries();
      Object[] var7 = this.requireKeys();
      Object[] var8 = this.requireValues();
      int var3 = this.size() - 1;
      if (var1 < var3) {
         Object var11 = var7[var3];
         var7[var1] = var11;
         var8[var1] = var8[var3];
         var7[var3] = null;
         var8[var3] = null;
         var10[var1] = var10[var3];
         var10[var3] = 0;
         int var6 = Hashing.smearedHash(var11) & var2;
         int var4 = CompactHashing.tableGet(var9, var6);
         int var5 = var3 + 1;
         var3 = var4;
         if (var4 == var5) {
            CompactHashing.tableSet(var9, var6, var1 + 1);
         } else {
            do {
               var4 = var3 - 1;
               var6 = var10[var4];
               var3 = CompactHashing.getNext(var6, var2);
            } while (var3 != var5);

            var10[var4] = CompactHashing.maskCombine(var6, var1 + 1, var2);
         }
      } else {
         var7[var1] = null;
         var8[var1] = null;
         var10[var1] = 0;
      }
   }

   boolean needsAllocArrays() {
      boolean var1;
      if (this.table == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @CheckForNull
   @Override
   public V put(@ParametricNullness K var1, @ParametricNullness V var2) {
      if (this.needsAllocArrays()) {
         this.allocArrays();
      }

      Map var12 = this.delegateOrNull();
      if (var12 != null) {
         return (V)var12.put(var1, var2);
      } else {
         int var6;
         int var7;
         int var8;
         int var16;
         label42: {
            int[] var13 = this.requireEntries();
            Object[] var14 = this.requireKeys();
            Object[] var18 = this.requireValues();
            var8 = this.size;
            var6 = var8 + 1;
            var7 = Hashing.smearedHash(var1);
            int var5 = this.hashTableMask();
            var16 = var7 & var5;
            int var4 = CompactHashing.tableGet(this.requireTable(), var16);
            if (var4 == 0) {
               if (var6 > var5) {
                  var16 = this.resizeTable(var5, CompactHashing.newCapacity(var5), var7, var8);
                  break label42;
               }

               CompactHashing.tableSet(this.requireTable(), var16, var6);
            } else {
               int var9 = CompactHashing.getHashPrefix(var7, var5);
               var16 = 0;

               int var10;
               int var11;
               do {
                  var10 = var4 - 1;
                  var11 = var13[var10];
                  if (CompactHashing.getHashPrefix(var11, var5) == var9 && Objects.equal(var1, var14[var10])) {
                     var1 = var18[var10];
                     var18[var10] = var2;
                     this.accessEntry(var10);
                     return (V)var1;
                  }

                  var4 = CompactHashing.getNext(var11, var5);
                  var16++;
               } while (var4 != 0);

               if (var16 >= 9) {
                  return this.convertToHashFloodingResistantImplementation().put((K)var1, (V)var2);
               }

               if (var6 > var5) {
                  var16 = this.resizeTable(var5, CompactHashing.newCapacity(var5), var7, var8);
                  break label42;
               }

               var13[var10] = CompactHashing.maskCombine(var11, var6, var5);
            }

            var16 = var5;
         }

         this.resizeMeMaybe(var6);
         this.insertEntry(var8, (K)var1, (V)var2, var7, var16);
         this.size = var6;
         this.incrementModCount();
         return null;
      }
   }

   @CheckForNull
   @Override
   public V remove(@CheckForNull Object var1) {
      Map var2 = this.delegateOrNull();
      if (var2 != null) {
         return (V)var2.remove(var1);
      } else {
         var2 = (Map)this.removeHelper(var1);
         var1 = var2;
         if (var2 == NOT_FOUND) {
            var1 = null;
         }

         return (V)var1;
      }
   }

   void resizeEntries(int var1) {
      this.entries = Arrays.copyOf(this.requireEntries(), var1);
      this.keys = Arrays.copyOf(this.requireKeys(), var1);
      this.values = Arrays.copyOf(this.requireValues(), var1);
   }

   @Override
   public int size() {
      Map var2 = this.delegateOrNull();
      int var1;
      if (var2 != null) {
         var1 = var2.size();
      } else {
         var1 = this.size;
      }

      return var1;
   }

   public void trimToSize() {
      if (!this.needsAllocArrays()) {
         Map var3 = this.delegateOrNull();
         if (var3 != null) {
            Map var4 = this.createHashFloodingResistantDelegate(this.size());
            var4.putAll(var3);
            this.table = var4;
         } else {
            int var1 = this.size;
            if (var1 < this.requireEntries().length) {
               this.resizeEntries(var1);
            }

            var1 = CompactHashing.tableSize(var1);
            int var2 = this.hashTableMask();
            if (var1 < var2) {
               this.resizeTable(var2, var1, 0, 0);
            }
         }
      }
   }

   @Override
   public Collection<V> values() {
      Collection var2 = this.valuesView;
      Collection var1 = var2;
      if (var2 == null) {
         var1 = this.createValues();
         this.valuesView = var1;
      }

      return var1;
   }

   Iterator<V> valuesIterator() {
      Map var1 = this.delegateOrNull();
      return (Iterator<V>)(var1 != null ? var1.values().iterator() : new CompactHashMap<K, V>.Itr<V>(this) {
         final CompactHashMap this$0;

         {
            this.this$0 = var1;
         }

         @ParametricNullness
         @Override
         V getOutput(int var1) {
            return (V)this.this$0.value(var1);
         }
      });
   }

   class EntrySetView extends AbstractSet<Entry<K, V>> {
      final CompactHashMap this$0;

      EntrySetView(CompactHashMap var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         Map var6 = this.this$0.delegateOrNull();
         if (var6 != null) {
            return var6.entrySet().contains(var1);
         } else {
            boolean var5 = var1 instanceof Entry;
            boolean var4 = false;
            boolean var3 = var4;
            if (var5) {
               var1 = var1;
               int var2 = this.this$0.indexOf(var1.getKey());
               var3 = var4;
               if (var2 != -1) {
                  var3 = var4;
                  if (Objects.equal(this.this$0.value(var2), var1.getValue())) {
                     var3 = true;
                  }
               }
            }

            return var3;
         }
      }

      @Override
      public Iterator<Entry<K, V>> iterator() {
         return this.this$0.entrySetIterator();
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         Map var4 = this.this$0.delegateOrNull();
         if (var4 != null) {
            return var4.entrySet().remove(var1);
         } else if (var1 instanceof Entry) {
            var1 = var1;
            if (this.this$0.needsAllocArrays()) {
               return false;
            } else {
               int var2 = this.this$0.hashTableMask();
               int var3 = CompactHashing.remove(
                  var1.getKey(),
                  var1.getValue(),
                  var2,
                  this.this$0.requireTable(),
                  this.this$0.requireEntries(),
                  this.this$0.requireKeys(),
                  this.this$0.requireValues()
               );
               if (var3 == -1) {
                  return false;
               } else {
                  this.this$0.moveLastEntry(var3, var2);
                  this.this$0.size--;
                  this.this$0.incrementModCount();
                  return true;
               }
            }
         } else {
            return false;
         }
      }

      @Override
      public int size() {
         return this.this$0.size();
      }
   }

   private abstract class Itr<T> implements Iterator<T> {
      int currentIndex;
      int expectedMetadata;
      int indexToRemove;
      final CompactHashMap this$0;

      private Itr(CompactHashMap var1) {
         this.this$0 = var1;
         this.expectedMetadata = var1.metadata;
         this.currentIndex = var1.firstEntryIndex();
         this.indexToRemove = -1;
      }

      private void checkForConcurrentModification() {
         if (this.this$0.metadata != this.expectedMetadata) {
            throw new ConcurrentModificationException();
         }
      }

      @ParametricNullness
      abstract T getOutput(int var1);

      @Override
      public boolean hasNext() {
         boolean var1;
         if (this.currentIndex >= 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      void incrementExpectedModCount() {
         this.expectedMetadata += 32;
      }

      @ParametricNullness
      @Override
      public T next() {
         this.checkForConcurrentModification();
         if (this.hasNext()) {
            int var1 = this.currentIndex;
            this.indexToRemove = var1;
            Object var2 = this.getOutput(var1);
            this.currentIndex = this.this$0.getSuccessor(this.currentIndex);
            return (T)var2;
         } else {
            throw new NoSuchElementException();
         }
      }

      @Override
      public void remove() {
         this.checkForConcurrentModification();
         boolean var1;
         if (this.indexToRemove >= 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         CollectPreconditions.checkRemove(var1);
         this.incrementExpectedModCount();
         CompactHashMap var2 = this.this$0;
         var2.remove(var2.key(this.indexToRemove));
         this.currentIndex = this.this$0.adjustAfterRemove(this.currentIndex, this.indexToRemove);
         this.indexToRemove = -1;
      }
   }

   class KeySetView extends AbstractSet<K> {
      final CompactHashMap this$0;

      KeySetView(CompactHashMap var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         return this.this$0.containsKey(var1);
      }

      @Override
      public Iterator<K> iterator() {
         return this.this$0.keySetIterator();
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         Map var3 = this.this$0.delegateOrNull();
         boolean var2;
         if (var3 != null) {
            var2 = var3.keySet().remove(var1);
         } else if (this.this$0.removeHelper(var1) != CompactHashMap.NOT_FOUND) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public int size() {
         return this.this$0.size();
      }
   }

   final class MapEntry extends AbstractMapEntry<K, V> {
      @ParametricNullness
      private final K key;
      private int lastKnownIndex;
      final CompactHashMap this$0;

      MapEntry(CompactHashMap var1, int var2) {
         this.this$0 = var1;
         this.key = (K)var1.key(var2);
         this.lastKnownIndex = var2;
      }

      private void updateLastKnownIndex() {
         int var1 = this.lastKnownIndex;
         if (var1 == -1 || var1 >= this.this$0.size() || !Objects.equal(this.key, this.this$0.key(this.lastKnownIndex))) {
            this.lastKnownIndex = this.this$0.indexOf(this.key);
         }
      }

      @ParametricNullness
      @Override
      public K getKey() {
         return this.key;
      }

      @ParametricNullness
      @Override
      public V getValue() {
         Map var2 = this.this$0.delegateOrNull();
         if (var2 != null) {
            return NullnessCasts.uncheckedCastNullableTToT((V)var2.get(this.key));
         } else {
            this.updateLastKnownIndex();
            int var1 = this.lastKnownIndex;
            if (var1 == -1) {
               var2 = NullnessCasts.unsafeNull();
            } else {
               var2 = (Map)this.this$0.value(var1);
            }

            return (V)var2;
         }
      }

      @ParametricNullness
      @Override
      public V setValue(@ParametricNullness V var1) {
         Map var3 = this.this$0.delegateOrNull();
         if (var3 != null) {
            return NullnessCasts.uncheckedCastNullableTToT((V)var3.put(this.key, var1));
         } else {
            this.updateLastKnownIndex();
            int var2 = this.lastKnownIndex;
            if (var2 == -1) {
               this.this$0.put(this.key, var1);
               return NullnessCasts.unsafeNull();
            } else {
               var3 = (Map)this.this$0.value(var2);
               this.this$0.setValue(this.lastKnownIndex, var1);
               return (V)var3;
            }
         }
      }
   }

   class ValuesView extends AbstractCollection<V> {
      final CompactHashMap this$0;

      ValuesView(CompactHashMap var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public Iterator<V> iterator() {
         return this.this$0.valuesIterator();
      }

      @Override
      public int size() {
         return this.this$0.size();
      }
   }
}
