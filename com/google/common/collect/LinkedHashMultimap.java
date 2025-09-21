package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class LinkedHashMultimap<K, V> extends LinkedHashMultimapGwtSerializationDependencies<K, V> {
   private static final int DEFAULT_KEY_CAPACITY = 16;
   private static final int DEFAULT_VALUE_SET_CAPACITY = 2;
   static final double VALUE_SET_LOAD_FACTOR = 1.0;
   private static final long serialVersionUID = 1L;
   private transient LinkedHashMultimap.ValueEntry<K, V> multimapHeaderEntry;
   transient int valueSetCapacity = 2;

   private LinkedHashMultimap(int var1, int var2) {
      super(Platform.newLinkedHashMapWithExpectedSize(var1));
      CollectPreconditions.checkNonnegative(var2, "expectedValuesPerKey");
      this.valueSetCapacity = var2;
      LinkedHashMultimap.ValueEntry var3 = LinkedHashMultimap.ValueEntry.newHeader();
      this.multimapHeaderEntry = var3;
      succeedsInMultimap(var3, var3);
   }

   public static <K, V> LinkedHashMultimap<K, V> create() {
      return new LinkedHashMultimap<>(16, 2);
   }

   public static <K, V> LinkedHashMultimap<K, V> create(int var0, int var1) {
      return new LinkedHashMultimap<>(Maps.capacity(var0), Maps.capacity(var1));
   }

   public static <K, V> LinkedHashMultimap<K, V> create(Multimap<? extends K, ? extends V> var0) {
      LinkedHashMultimap var1 = create(var0.keySet().size(), 2);
      var1.putAll(var0);
      return var1;
   }

   private static <K, V> void deleteFromMultimap(LinkedHashMultimap.ValueEntry<K, V> var0) {
      succeedsInMultimap(var0.getPredecessorInMultimap(), var0.getSuccessorInMultimap());
   }

   private static <K, V> void deleteFromValueSet(LinkedHashMultimap.ValueSetLink<K, V> var0) {
      succeedsInValueSet(var0.getPredecessorInValueSet(), var0.getSuccessorInValueSet());
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      LinkedHashMultimap.ValueEntry var5 = LinkedHashMultimap.ValueEntry.newHeader();
      this.multimapHeaderEntry = var5;
      succeedsInMultimap(var5, var5);
      this.valueSetCapacity = 2;
      int var4 = var1.readInt();
      Map var10 = Platform.newLinkedHashMapWithExpectedSize(12);
      byte var3 = 0;

      for (int var2 = 0; var2 < var4; var2++) {
         Object var6 = var1.readObject();
         var10.put(var6, this.createCollection((K)var6));
      }

      var4 = var1.readInt();

      for (int var8 = var3; var8 < var4; var8++) {
         Object var7 = var1.readObject();
         Object var11 = var1.readObject();
         var7 = (Collection)var10.get(var7);
         Objects.requireNonNull(var7);
         ((Collection)var7).add(var11);
      }

      this.setMap(var10);
   }

   private static <K, V> void succeedsInMultimap(LinkedHashMultimap.ValueEntry<K, V> var0, LinkedHashMultimap.ValueEntry<K, V> var1) {
      var0.setSuccessorInMultimap(var1);
      var1.setPredecessorInMultimap(var0);
   }

   private static <K, V> void succeedsInValueSet(LinkedHashMultimap.ValueSetLink<K, V> var0, LinkedHashMultimap.ValueSetLink<K, V> var1) {
      var0.setSuccessorInValueSet(var1);
      var1.setPredecessorInValueSet(var0);
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      var1.writeInt(this.keySet().size());
      Iterator var2 = this.keySet().iterator();

      while (var2.hasNext()) {
         var1.writeObject(var2.next());
      }

      var1.writeInt(this.size());

      for (Entry var4 : this.entries()) {
         var1.writeObject(var4.getKey());
         var1.writeObject(var4.getValue());
      }
   }

   @Override
   public void clear() {
      super.clear();
      LinkedHashMultimap.ValueEntry var1 = this.multimapHeaderEntry;
      succeedsInMultimap(var1, var1);
   }

   @Override
   Collection<V> createCollection(@ParametricNullness K var1) {
      return new LinkedHashMultimap.ValueSet(this, (int)var1, this.valueSetCapacity);
   }

   @Override
   Set<V> createCollection() {
      return Platform.newLinkedHashSetWithExpectedSize(this.valueSetCapacity);
   }

   @Override
   public Set<Entry<K, V>> entries() {
      return super.entries();
   }

   @Override
   Iterator<Entry<K, V>> entryIterator() {
      return new Iterator<Entry<K, V>>(this) {
         LinkedHashMultimap.ValueEntry<K, V> nextEntry;
         final LinkedHashMultimap this$0;
         @CheckForNull
         LinkedHashMultimap.ValueEntry<K, V> toRemove;

         {
            this.this$0 = var1;
            this.nextEntry = var1.multimapHeaderEntry.getSuccessorInMultimap();
         }

         @Override
         public boolean hasNext() {
            boolean var1;
            if (this.nextEntry != this.this$0.multimapHeaderEntry) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public Entry<K, V> next() {
            if (this.hasNext()) {
               LinkedHashMultimap.ValueEntry var1 = this.nextEntry;
               this.toRemove = var1;
               this.nextEntry = var1.getSuccessorInMultimap();
               return var1;
            } else {
               throw new NoSuchElementException();
            }
         }

         @Override
         public void remove() {
            boolean var1;
            if (this.toRemove != null) {
               var1 = true;
            } else {
               var1 = false;
            }

            Preconditions.checkState(var1, "no calls to next() since the last call to remove()");
            this.this$0.remove(this.toRemove.getKey(), this.toRemove.getValue());
            this.toRemove = null;
         }
      };
   }

   @Override
   public Set<K> keySet() {
      return super.keySet();
   }

   @Override
   public Set<V> replaceValues(@ParametricNullness K var1, Iterable<? extends V> var2) {
      return super.replaceValues((K)var1, var2);
   }

   @Override
   Iterator<V> valueIterator() {
      return Maps.valueIterator(this.entryIterator());
   }

   @Override
   public Collection<V> values() {
      return super.values();
   }

   static final class ValueEntry<K, V> extends ImmutableEntry<K, V> implements LinkedHashMultimap.ValueSetLink<K, V> {
      @CheckForNull
      LinkedHashMultimap.ValueEntry<K, V> nextInValueBucket;
      @CheckForNull
      LinkedHashMultimap.ValueEntry<K, V> predecessorInMultimap;
      @CheckForNull
      LinkedHashMultimap.ValueSetLink<K, V> predecessorInValueSet;
      final int smearedValueHash;
      @CheckForNull
      LinkedHashMultimap.ValueEntry<K, V> successorInMultimap;
      @CheckForNull
      LinkedHashMultimap.ValueSetLink<K, V> successorInValueSet;

      ValueEntry(@ParametricNullness K var1, @ParametricNullness V var2, int var3, @CheckForNull LinkedHashMultimap.ValueEntry<K, V> var4) {
         super((K)var1, (V)var2);
         this.smearedValueHash = var3;
         this.nextInValueBucket = var4;
      }

      static <K, V> LinkedHashMultimap.ValueEntry<K, V> newHeader() {
         return new LinkedHashMultimap.ValueEntry<>(null, null, 0, null);
      }

      public LinkedHashMultimap.ValueEntry<K, V> getPredecessorInMultimap() {
         LinkedHashMultimap.ValueEntry var1 = this.predecessorInMultimap;
         Objects.requireNonNull(var1);
         return var1;
      }

      @Override
      public LinkedHashMultimap.ValueSetLink<K, V> getPredecessorInValueSet() {
         LinkedHashMultimap.ValueSetLink var1 = this.predecessorInValueSet;
         Objects.requireNonNull(var1);
         return var1;
      }

      public LinkedHashMultimap.ValueEntry<K, V> getSuccessorInMultimap() {
         LinkedHashMultimap.ValueEntry var1 = this.successorInMultimap;
         Objects.requireNonNull(var1);
         return var1;
      }

      @Override
      public LinkedHashMultimap.ValueSetLink<K, V> getSuccessorInValueSet() {
         LinkedHashMultimap.ValueSetLink var1 = this.successorInValueSet;
         Objects.requireNonNull(var1);
         return var1;
      }

      boolean matchesValue(@CheckForNull Object var1, int var2) {
         boolean var3;
         if (this.smearedValueHash == var2 && com.google.common.base.Objects.equal(this.getValue(), var1)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public void setPredecessorInMultimap(LinkedHashMultimap.ValueEntry<K, V> var1) {
         this.predecessorInMultimap = var1;
      }

      @Override
      public void setPredecessorInValueSet(LinkedHashMultimap.ValueSetLink<K, V> var1) {
         this.predecessorInValueSet = var1;
      }

      public void setSuccessorInMultimap(LinkedHashMultimap.ValueEntry<K, V> var1) {
         this.successorInMultimap = var1;
      }

      @Override
      public void setSuccessorInValueSet(LinkedHashMultimap.ValueSetLink<K, V> var1) {
         this.successorInValueSet = var1;
      }
   }

   final class ValueSet extends Sets.ImprovedAbstractSet<V> implements LinkedHashMultimap.ValueSetLink<K, V> {
      private LinkedHashMultimap.ValueSetLink<K, V> firstEntry;
      LinkedHashMultimap.ValueEntry<K, V>[] hashTable;
      @ParametricNullness
      private final K key;
      private LinkedHashMultimap.ValueSetLink<K, V> lastEntry;
      private int modCount;
      private int size;
      final LinkedHashMultimap this$0;

      ValueSet(@ParametricNullness K var1, int var2, int var3) {
         this.this$0 = var1;
         this.size = 0;
         this.modCount = 0;
         this.key = (K)var2;
         this.firstEntry = this;
         this.lastEntry = this;
         this.hashTable = new LinkedHashMultimap.ValueEntry[Hashing.closedTableSize(var3, 1.0)];
      }

      private int mask() {
         return this.hashTable.length - 1;
      }

      private void rehashIfNecessary() {
         if (Hashing.needsResizing(this.size, this.hashTable.length, 1.0)) {
            int var1 = this.hashTable.length * 2;
            LinkedHashMultimap.ValueEntry[] var4 = new LinkedHashMultimap.ValueEntry[var1];
            this.hashTable = var4;

            for (LinkedHashMultimap.ValueSetLink var3 = this.firstEntry; var3 != this; var3 = var3.getSuccessorInValueSet()) {
               LinkedHashMultimap.ValueEntry var5 = (LinkedHashMultimap.ValueEntry)var3;
               int var2 = var5.smearedValueHash & var1 - 1;
               var5.nextInValueBucket = var4[var2];
               var4[var2] = var5;
            }
         }
      }

      @Override
      public boolean add(@ParametricNullness V var1) {
         int var2 = Hashing.smearedHash(var1);
         int var3 = this.mask() & var2;
         LinkedHashMultimap.ValueEntry var5 = this.hashTable[var3];

         for (LinkedHashMultimap.ValueEntry var4 = var5; var4 != null; var4 = var4.nextInValueBucket) {
            if (var4.matchesValue(var1, var2)) {
               return false;
            }
         }

         var1 = new LinkedHashMultimap.ValueEntry<>(this.key, var1, var2, var5);
         LinkedHashMultimap.succeedsInValueSet(this.lastEntry, var1);
         LinkedHashMultimap.succeedsInValueSet(var1, this);
         LinkedHashMultimap.succeedsInMultimap(this.this$0.multimapHeaderEntry.getPredecessorInMultimap(), var1);
         LinkedHashMultimap.succeedsInMultimap(var1, this.this$0.multimapHeaderEntry);
         this.hashTable[var3] = var1;
         this.size++;
         this.modCount++;
         this.rehashIfNecessary();
         return true;
      }

      @Override
      public void clear() {
         Arrays.fill(this.hashTable, null);
         this.size = 0;

         for (LinkedHashMultimap.ValueSetLink var1 = this.firstEntry; var1 != this; var1 = var1.getSuccessorInValueSet()) {
            LinkedHashMultimap.deleteFromMultimap((LinkedHashMultimap.ValueEntry<K, V>)var1);
         }

         LinkedHashMultimap.succeedsInValueSet(this, this);
         this.modCount++;
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         int var2 = Hashing.smearedHash(var1);

         for (LinkedHashMultimap.ValueEntry var3 = this.hashTable[this.mask() & var2]; var3 != null; var3 = var3.nextInValueBucket) {
            if (var3.matchesValue(var1, var2)) {
               return true;
            }
         }

         return false;
      }

      @Override
      public LinkedHashMultimap.ValueSetLink<K, V> getPredecessorInValueSet() {
         return this.lastEntry;
      }

      @Override
      public LinkedHashMultimap.ValueSetLink<K, V> getSuccessorInValueSet() {
         return this.firstEntry;
      }

      @Override
      public Iterator<V> iterator() {
         return new Iterator<V>(this) {
            int expectedModCount;
            LinkedHashMultimap.ValueSetLink<K, V> nextEntry;
            final LinkedHashMultimap.ValueSet this$1;
            @CheckForNull
            LinkedHashMultimap.ValueEntry<K, V> toRemove;

            {
               this.this$1 = var1;
               this.nextEntry = var1.firstEntry;
               this.expectedModCount = var1.modCount;
            }

            private void checkForComodification() {
               if (this.this$1.modCount != this.expectedModCount) {
                  throw new ConcurrentModificationException();
               }
            }

            @Override
            public boolean hasNext() {
               this.checkForComodification();
               boolean var1;
               if (this.nextEntry != this.this$1) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            @ParametricNullness
            @Override
            public V next() {
               if (this.hasNext()) {
                  LinkedHashMultimap.ValueEntry var2 = (LinkedHashMultimap.ValueEntry)this.nextEntry;
                  Object var1 = var2.getValue();
                  this.toRemove = var2;
                  this.nextEntry = var2.getSuccessorInValueSet();
                  return (V)var1;
               } else {
                  throw new NoSuchElementException();
               }
            }

            @Override
            public void remove() {
               this.checkForComodification();
               boolean var1;
               if (this.toRemove != null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               Preconditions.checkState(var1, "no calls to next() since the last call to remove()");
               this.this$1.remove(this.toRemove.getValue());
               this.expectedModCount = this.this$1.modCount;
               this.toRemove = null;
            }
         };
      }

      @Override
      public boolean remove(@CheckForNull Object var1) {
         int var3 = Hashing.smearedHash(var1);
         int var2 = this.mask() & var3;
         LinkedHashMultimap.ValueEntry var4 = this.hashTable[var2];
         LinkedHashMultimap.ValueEntry var5 = null;

         while (var4 != null) {
            if (var4.matchesValue(var1, var3)) {
               if (var5 == null) {
                  this.hashTable[var2] = var4.nextInValueBucket;
               } else {
                  var5.nextInValueBucket = var4.nextInValueBucket;
               }

               LinkedHashMultimap.deleteFromValueSet(var4);
               LinkedHashMultimap.deleteFromMultimap(var4);
               this.size--;
               this.modCount++;
               return true;
            }

            LinkedHashMultimap.ValueEntry var6 = var4.nextInValueBucket;
            var5 = var4;
            var4 = var6;
         }

         return false;
      }

      @Override
      public void setPredecessorInValueSet(LinkedHashMultimap.ValueSetLink<K, V> var1) {
         this.lastEntry = var1;
      }

      @Override
      public void setSuccessorInValueSet(LinkedHashMultimap.ValueSetLink<K, V> var1) {
         this.firstEntry = var1;
      }

      @Override
      public int size() {
         return this.size;
      }
   }

   private interface ValueSetLink<K, V> {
      LinkedHashMultimap.ValueSetLink<K, V> getPredecessorInValueSet();

      LinkedHashMultimap.ValueSetLink<K, V> getSuccessorInValueSet();

      void setPredecessorInValueSet(LinkedHashMultimap.ValueSetLink<K, V> var1);

      void setSuccessorInValueSet(LinkedHashMultimap.ValueSetLink<K, V> var1);
   }
}
