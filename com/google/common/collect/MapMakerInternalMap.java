package com.google.common.collect;

import com.google.common.base.Equivalence;
import com.google.common.base.Preconditions;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

class MapMakerInternalMap<K, V, E extends MapMakerInternalMap.InternalEntry<K, V, E>, S extends MapMakerInternalMap.Segment<K, V, E, S>>
   extends AbstractMap<K, V>
   implements ConcurrentMap<K, V>,
   Serializable {
   static final long CLEANUP_EXECUTOR_DELAY_SECS = 60L;
   static final int CONTAINS_VALUE_RETRIES = 3;
   static final int DRAIN_MAX = 16;
   static final int DRAIN_THRESHOLD = 63;
   static final int MAXIMUM_CAPACITY = 1073741824;
   static final int MAX_SEGMENTS = 65536;
   static final MapMakerInternalMap.WeakValueReference<Object, Object, MapMakerInternalMap.DummyInternalEntry> UNSET_WEAK_VALUE_REFERENCE = new MapMakerInternalMap.WeakValueReference<Object, Object, MapMakerInternalMap.DummyInternalEntry>() {
      @Override
      public void clear() {
      }

      public MapMakerInternalMap.WeakValueReference<Object, Object, MapMakerInternalMap.DummyInternalEntry> copyFor(
         ReferenceQueue<Object> var1, MapMakerInternalMap.DummyInternalEntry var2
      ) {
         return this;
      }

      @Override
      public Object get() {
         return null;
      }

      public MapMakerInternalMap.DummyInternalEntry getEntry() {
         return null;
      }
   };
   private static final long serialVersionUID = 5L;
   final int concurrencyLevel;
   final transient MapMakerInternalMap.InternalEntryHelper<K, V, E, S> entryHelper;
   @NullableDecl
   transient Set<Entry<K, V>> entrySet;
   final Equivalence<Object> keyEquivalence;
   @NullableDecl
   transient Set<K> keySet;
   final transient int segmentMask;
   final transient int segmentShift;
   final transient MapMakerInternalMap.Segment<K, V, E, S>[] segments;
   @NullableDecl
   transient Collection<V> values;

   private MapMakerInternalMap(MapMaker var1, MapMakerInternalMap.InternalEntryHelper<K, V, E, S> var2) {
      this.concurrencyLevel = Math.min(var1.getConcurrencyLevel(), 65536);
      this.keyEquivalence = var1.getKeyEquivalence();
      this.entryHelper = var2;
      int var9 = Math.min(var1.getInitialCapacity(), 1073741824);
      byte var6 = 0;
      byte var7 = 1;
      int var5 = 1;

      int var3;
      for (var3 = 0; var5 < this.concurrencyLevel; var5 <<= 1) {
         var3++;
      }

      this.segmentShift = 32 - var3;
      this.segmentMask = var5 - 1;
      this.segments = this.newSegmentArray(var5);
      int var8 = var9 / var5;
      byte var11 = var7;
      int var4 = var8;
      if (var5 * var8 < var9) {
         var4 = var8 + 1;
         var11 = var7;
      }

      while (true) {
         var5 = var6;
         if (var11 >= var4) {
            while (true) {
               MapMakerInternalMap.Segment[] var10 = this.segments;
               if (var5 >= var10.length) {
                  return;
               }

               var10[var5] = this.createSegment(var11, -1);
               var5++;
            }
         }

         var11 <<= 1;
      }
   }

   static <K, V> MapMakerInternalMap<K, V, ? extends MapMakerInternalMap.InternalEntry<K, V, ?>, ?> create(MapMaker var0) {
      if (var0.getKeyStrength() == MapMakerInternalMap.Strength.STRONG && var0.getValueStrength() == MapMakerInternalMap.Strength.STRONG) {
         return (MapMakerInternalMap<K, V, ? extends MapMakerInternalMap.InternalEntry<K, V, ?>, ?>)(new MapMakerInternalMap<>(
            var0, MapMakerInternalMap.StrongKeyStrongValueEntry.Helper.instance()
         ));
      } else if (var0.getKeyStrength() == MapMakerInternalMap.Strength.STRONG && var0.getValueStrength() == MapMakerInternalMap.Strength.WEAK) {
         return (MapMakerInternalMap<K, V, ? extends MapMakerInternalMap.InternalEntry<K, V, ?>, ?>)(new MapMakerInternalMap<>(
            var0, MapMakerInternalMap.StrongKeyWeakValueEntry.Helper.instance()
         ));
      } else if (var0.getKeyStrength() == MapMakerInternalMap.Strength.WEAK && var0.getValueStrength() == MapMakerInternalMap.Strength.STRONG) {
         return (MapMakerInternalMap<K, V, ? extends MapMakerInternalMap.InternalEntry<K, V, ?>, ?>)(new MapMakerInternalMap<>(
            var0, MapMakerInternalMap.WeakKeyStrongValueEntry.Helper.instance()
         ));
      } else if (var0.getKeyStrength() == MapMakerInternalMap.Strength.WEAK && var0.getValueStrength() == MapMakerInternalMap.Strength.WEAK) {
         return (MapMakerInternalMap<K, V, ? extends MapMakerInternalMap.InternalEntry<K, V, ?>, ?>)(new MapMakerInternalMap<>(
            var0, MapMakerInternalMap.WeakKeyWeakValueEntry.Helper.instance()
         ));
      } else {
         throw new AssertionError();
      }
   }

   static <K> MapMakerInternalMap<K, MapMaker.Dummy, ? extends MapMakerInternalMap.InternalEntry<K, MapMaker.Dummy, ?>, ?> createWithDummyValues(MapMaker var0) {
      if (var0.getKeyStrength() == MapMakerInternalMap.Strength.STRONG && var0.getValueStrength() == MapMakerInternalMap.Strength.STRONG) {
         return (MapMakerInternalMap<K, MapMaker.Dummy, ? extends MapMakerInternalMap.InternalEntry<K, MapMaker.Dummy, ?>, ?>)(new MapMakerInternalMap<>(
            var0, MapMakerInternalMap.StrongKeyDummyValueEntry.Helper.instance()
         ));
      } else if (var0.getKeyStrength() == MapMakerInternalMap.Strength.WEAK && var0.getValueStrength() == MapMakerInternalMap.Strength.STRONG) {
         return (MapMakerInternalMap<K, MapMaker.Dummy, ? extends MapMakerInternalMap.InternalEntry<K, MapMaker.Dummy, ?>, ?>)(new MapMakerInternalMap<>(
            var0, MapMakerInternalMap.WeakKeyDummyValueEntry.Helper.instance()
         ));
      } else if (var0.getValueStrength() == MapMakerInternalMap.Strength.WEAK) {
         throw new IllegalArgumentException("Map cannot have both weak and dummy values");
      } else {
         throw new AssertionError();
      }
   }

   static int rehash(int var0) {
      var0 += var0 << 15 ^ -12931;
      var0 ^= var0 >>> 10;
      var0 += var0 << 3;
      var0 ^= var0 >>> 6;
      var0 += (var0 << 2) + (var0 << 14);
      return var0 ^ var0 >>> 16;
   }

   private static <E> ArrayList<E> toArrayList(Collection<E> var0) {
      ArrayList var1 = new ArrayList(var0.size());
      Iterators.addAll(var1, var0.iterator());
      return var1;
   }

   static <K, V, E extends MapMakerInternalMap.InternalEntry<K, V, E>> MapMakerInternalMap.WeakValueReference<K, V, E> unsetWeakValueReference() {
      return (MapMakerInternalMap.WeakValueReference<K, V, E>)UNSET_WEAK_VALUE_REFERENCE;
   }

   @Override
   public void clear() {
      MapMakerInternalMap.Segment[] var3 = this.segments;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].clear();
      }
   }

   @Override
   public boolean containsKey(@NullableDecl Object var1) {
      if (var1 == null) {
         return false;
      } else {
         int var2 = this.hash(var1);
         return this.segmentFor(var2).containsKey(var1, var2);
      }
   }

   @Override
   public boolean containsValue(@NullableDecl Object var1) {
      if (var1 == null) {
         return false;
      } else {
         MapMakerInternalMap.Segment[] var12 = this.segments;
         long var8 = -1L;
         int var2 = 0;

         while (var2 < 3) {
            long var6 = 0L;

            for (MapMakerInternalMap.Segment var11 : var12) {
               int var4 = var11.count;
               AtomicReferenceArray var13 = var11.table;

               for (int var15 = 0; var15 < var13.length(); var15++) {
                  for (MapMakerInternalMap.InternalEntry var10 = (MapMakerInternalMap.InternalEntry)var13.get(var15); var10 != null; var10 = var10.getNext()) {
                     Object var14 = var11.getLiveValue((E)var10);
                     if (var14 != null && this.valueEquivalence().equivalent(var1, var14)) {
                        return true;
                     }
                  }
               }

               var6 += (long)var11.modCount;
            }

            if (var6 == var8) {
               break;
            }

            var2++;
            var8 = var6;
         }

         return false;
      }
   }

   E copyEntry(E var1, E var2) {
      return this.segmentFor(var1.getHash()).copyEntry((E)var1, (E)var2);
   }

   MapMakerInternalMap.Segment<K, V, E, S> createSegment(int var1, int var2) {
      return this.entryHelper.newSegment(this, var1, var2);
   }

   @Override
   public Set<Entry<K, V>> entrySet() {
      Object var1 = this.entrySet;
      if (var1 == null) {
         var1 = new MapMakerInternalMap.EntrySet(this);
         this.entrySet = (Set<Entry<K, V>>)var1;
      }

      return (Set<Entry<K, V>>)var1;
   }

   @Override
   public V get(@NullableDecl Object var1) {
      if (var1 == null) {
         return null;
      } else {
         int var2 = this.hash(var1);
         return this.segmentFor(var2).get(var1, var2);
      }
   }

   E getEntry(@NullableDecl Object var1) {
      if (var1 == null) {
         return null;
      } else {
         int var2 = this.hash(var1);
         return this.segmentFor(var2).getEntry(var1, var2);
      }
   }

   V getLiveValue(E var1) {
      return (V)(var1.getKey() == null ? null : var1.getValue());
   }

   int hash(Object var1) {
      return rehash(this.keyEquivalence.hash(var1));
   }

   @Override
   public boolean isEmpty() {
      MapMakerInternalMap.Segment[] var5 = this.segments;
      boolean var4 = false;
      long var2 = 0L;

      for (int var1 = 0; var1 < var5.length; var1++) {
         if (var5[var1].count != 0) {
            return false;
         }

         var2 += (long)var5[var1].modCount;
      }

      if (var2 != 0L) {
         for (int var6 = 0; var6 < var5.length; var6++) {
            if (var5[var6].count != 0) {
               return false;
            }

            var2 -= (long)var5[var6].modCount;
         }

         if (var2 == 0L) {
            var4 = true;
         }

         return var4;
      } else {
         return true;
      }
   }

   boolean isLiveForTesting(MapMakerInternalMap.InternalEntry<K, V, ?> var1) {
      boolean var2;
      if (this.segmentFor(var1.getHash()).getLiveValueForTesting(var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public Set<K> keySet() {
      Object var1 = this.keySet;
      if (var1 == null) {
         var1 = new MapMakerInternalMap.KeySet(this);
         this.keySet = (Set<K>)var1;
      }

      return (Set<K>)var1;
   }

   MapMakerInternalMap.Strength keyStrength() {
      return this.entryHelper.keyStrength();
   }

   final MapMakerInternalMap.Segment<K, V, E, S>[] newSegmentArray(int var1) {
      return new MapMakerInternalMap.Segment[var1];
   }

   @Override
   public V put(K var1, V var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      int var3 = this.hash(var1);
      return this.segmentFor(var3).put((K)var1, var3, (V)var2, false);
   }

   @Override
   public void putAll(Map<? extends K, ? extends V> var1) {
      for (Entry var3 : var1.entrySet()) {
         this.put((K)var3.getKey(), (V)var3.getValue());
      }
   }

   @Override
   public V putIfAbsent(K var1, V var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      int var3 = this.hash(var1);
      return this.segmentFor(var3).put((K)var1, var3, (V)var2, true);
   }

   void reclaimKey(E var1) {
      int var2 = var1.getHash();
      this.segmentFor(var2).reclaimKey((E)var1, var2);
   }

   void reclaimValue(MapMakerInternalMap.WeakValueReference<K, V, E> var1) {
      MapMakerInternalMap.InternalEntry var3 = var1.getEntry();
      int var2 = var3.getHash();
      this.segmentFor(var2).reclaimValue((K)var3.getKey(), var2, var1);
   }

   @Override
   public V remove(@NullableDecl Object var1) {
      if (var1 == null) {
         return null;
      } else {
         int var2 = this.hash(var1);
         return this.segmentFor(var2).remove(var1, var2);
      }
   }

   @Override
   public boolean remove(@NullableDecl Object var1, @NullableDecl Object var2) {
      if (var1 != null && var2 != null) {
         int var3 = this.hash(var1);
         return this.segmentFor(var3).remove(var1, var3, var2);
      } else {
         return false;
      }
   }

   @Override
   public V replace(K var1, V var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      int var3 = this.hash(var1);
      return this.segmentFor(var3).replace((K)var1, var3, (V)var2);
   }

   @Override
   public boolean replace(K var1, @NullableDecl V var2, V var3) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var3);
      if (var2 == null) {
         return false;
      } else {
         int var4 = this.hash(var1);
         return this.segmentFor(var4).replace((K)var1, var4, (V)var2, (V)var3);
      }
   }

   MapMakerInternalMap.Segment<K, V, E, S> segmentFor(int var1) {
      return this.segments[var1 >>> this.segmentShift & this.segmentMask];
   }

   @Override
   public int size() {
      MapMakerInternalMap.Segment[] var4 = this.segments;
      long var2 = 0L;

      for (int var1 = 0; var1 < var4.length; var1++) {
         var2 += (long)var4[var1].count;
      }

      return Ints.saturatedCast(var2);
   }

   Equivalence<Object> valueEquivalence() {
      return this.entryHelper.valueStrength().defaultEquivalence();
   }

   MapMakerInternalMap.Strength valueStrength() {
      return this.entryHelper.valueStrength();
   }

   @Override
   public Collection<V> values() {
      Object var1 = this.values;
      if (var1 == null) {
         var1 = new MapMakerInternalMap.Values(this);
         this.values = (Collection<V>)var1;
      }

      return (Collection<V>)var1;
   }

   Object writeReplace() {
      return new MapMakerInternalMap.SerializationProxy<>(
         this.entryHelper.keyStrength(),
         this.entryHelper.valueStrength(),
         this.keyEquivalence,
         this.entryHelper.valueStrength().defaultEquivalence(),
         this.concurrencyLevel,
         this
      );
   }

   abstract static class AbstractSerializationProxy<K, V> extends ForwardingConcurrentMap<K, V> implements Serializable {
      private static final long serialVersionUID = 3L;
      final int concurrencyLevel;
      transient ConcurrentMap<K, V> delegate;
      final Equivalence<Object> keyEquivalence;
      final MapMakerInternalMap.Strength keyStrength;
      final Equivalence<Object> valueEquivalence;
      final MapMakerInternalMap.Strength valueStrength;

      AbstractSerializationProxy(
         MapMakerInternalMap.Strength var1,
         MapMakerInternalMap.Strength var2,
         Equivalence<Object> var3,
         Equivalence<Object> var4,
         int var5,
         ConcurrentMap<K, V> var6
      ) {
         this.keyStrength = var1;
         this.valueStrength = var2;
         this.keyEquivalence = var3;
         this.valueEquivalence = var4;
         this.concurrencyLevel = var5;
         this.delegate = var6;
      }

      @Override
      protected ConcurrentMap<K, V> delegate() {
         return this.delegate;
      }

      void readEntries(ObjectInputStream var1) throws IOException, ClassNotFoundException {
         while (true) {
            Object var3 = var1.readObject();
            if (var3 == null) {
               return;
            }

            Object var2 = var1.readObject();
            this.delegate.put((K)var3, (V)var2);
         }
      }

      MapMaker readMapMaker(ObjectInputStream var1) throws IOException {
         int var2 = var1.readInt();
         return new MapMaker()
            .initialCapacity(var2)
            .setKeyStrength(this.keyStrength)
            .setValueStrength(this.valueStrength)
            .keyEquivalence(this.keyEquivalence)
            .concurrencyLevel(this.concurrencyLevel);
      }

      void writeMapTo(ObjectOutputStream var1) throws IOException {
         var1.writeInt(this.delegate.size());

         for (Entry var2 : this.delegate.entrySet()) {
            var1.writeObject(var2.getKey());
            var1.writeObject(var2.getValue());
         }

         var1.writeObject(null);
      }
   }

   abstract static class AbstractStrongKeyEntry<K, V, E extends MapMakerInternalMap.InternalEntry<K, V, E>>
      implements MapMakerInternalMap.InternalEntry<K, V, E> {
      final int hash;
      final K key;
      @NullableDecl
      final E next;

      AbstractStrongKeyEntry(K var1, int var2, @NullableDecl E var3) {
         this.key = (K)var1;
         this.hash = var2;
         this.next = (E)var3;
      }

      @Override
      public int getHash() {
         return this.hash;
      }

      @Override
      public K getKey() {
         return this.key;
      }

      @Override
      public E getNext() {
         return this.next;
      }
   }

   abstract static class AbstractWeakKeyEntry<K, V, E extends MapMakerInternalMap.InternalEntry<K, V, E>>
      extends WeakReference<K>
      implements MapMakerInternalMap.InternalEntry<K, V, E> {
      final int hash;
      @NullableDecl
      final E next;

      AbstractWeakKeyEntry(ReferenceQueue<K> var1, K var2, int var3, @NullableDecl E var4) {
         super((K)var2, var1);
         this.hash = var3;
         this.next = (E)var4;
      }

      @Override
      public int getHash() {
         return this.hash;
      }

      @Override
      public K getKey() {
         return this.get();
      }

      @Override
      public E getNext() {
         return this.next;
      }
   }

   static final class CleanupMapTask implements Runnable {
      final WeakReference<MapMakerInternalMap<?, ?, ?, ?>> mapReference;

      public CleanupMapTask(MapMakerInternalMap<?, ?, ?, ?> var1) {
         this.mapReference = new WeakReference<>(var1);
      }

      @Override
      public void run() {
         MapMakerInternalMap var3 = this.mapReference.get();
         if (var3 == null) {
            throw new CancellationException();
         } else {
            MapMakerInternalMap.Segment[] var4 = var3.segments;
            int var2 = var4.length;

            for (int var1 = 0; var1 < var2; var1++) {
               var4[var1].runCleanup();
            }
         }
      }
   }

   static final class DummyInternalEntry implements MapMakerInternalMap.InternalEntry<Object, Object, MapMakerInternalMap.DummyInternalEntry> {
      private DummyInternalEntry() {
         throw new AssertionError();
      }

      @Override
      public int getHash() {
         throw new AssertionError();
      }

      @Override
      public Object getKey() {
         throw new AssertionError();
      }

      public MapMakerInternalMap.DummyInternalEntry getNext() {
         throw new AssertionError();
      }

      @Override
      public Object getValue() {
         throw new AssertionError();
      }
   }

   final class EntryIterator extends MapMakerInternalMap<K, V, E, S>.HashIterator<Entry<K, V>> {
      EntryIterator(MapMakerInternalMap var1) {
         super(var1);
      }

      public Entry<K, V> next() {
         return this.nextEntry();
      }
   }

   final class EntrySet extends MapMakerInternalMap.SafeToArraySet<Entry<K, V>> {
      final MapMakerInternalMap this$0;

      EntrySet(MapMakerInternalMap var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public boolean contains(Object var1) {
         boolean var2 = var1 instanceof Entry;
         boolean var3 = false;
         if (!var2) {
            return false;
         } else {
            var1 = var1;
            Object var4 = var1.getKey();
            if (var4 == null) {
               return false;
            } else {
               var4 = this.this$0.get(var4);
               var2 = var3;
               if (var4 != null) {
                  var2 = var3;
                  if (this.this$0.valueEquivalence().equivalent(var1.getValue(), var4)) {
                     var2 = true;
                  }
               }

               return var2;
            }
         }
      }

      @Override
      public boolean isEmpty() {
         return this.this$0.isEmpty();
      }

      @Override
      public Iterator<Entry<K, V>> iterator() {
         return this.this$0.new EntryIterator(this.this$0);
      }

      @Override
      public boolean remove(Object var1) {
         boolean var2 = var1 instanceof Entry;
         boolean var3 = false;
         if (!var2) {
            return false;
         } else {
            var1 = var1;
            Object var4 = var1.getKey();
            var2 = var3;
            if (var4 != null) {
               var2 = var3;
               if (this.this$0.remove(var4, var1.getValue())) {
                  var2 = true;
               }
            }

            return var2;
         }
      }

      @Override
      public int size() {
         return this.this$0.size();
      }
   }

   abstract class HashIterator<T> implements Iterator<T> {
      @NullableDecl
      MapMakerInternalMap.Segment<K, V, E, S> currentSegment;
      @NullableDecl
      AtomicReferenceArray<E> currentTable;
      @NullableDecl
      MapMakerInternalMap<K, V, E, S>.WriteThroughEntry lastReturned;
      @NullableDecl
      E nextEntry;
      @NullableDecl
      MapMakerInternalMap<K, V, E, S>.WriteThroughEntry nextExternal;
      int nextSegmentIndex;
      int nextTableIndex;
      final MapMakerInternalMap this$0;

      HashIterator(MapMakerInternalMap var1) {
         this.this$0 = var1;
         this.nextSegmentIndex = var1.segments.length - 1;
         this.nextTableIndex = -1;
         this.advance();
      }

      final void advance() {
         this.nextExternal = null;
         if (!this.nextInChain()) {
            if (!this.nextInTable()) {
               while (this.nextSegmentIndex >= 0) {
                  MapMakerInternalMap.Segment[] var2 = this.this$0.segments;
                  int var1 = this.nextSegmentIndex--;
                  MapMakerInternalMap.Segment var3 = var2[var1];
                  this.currentSegment = var3;
                  if (var3.count != 0) {
                     AtomicReferenceArray var4 = this.currentSegment.table;
                     this.currentTable = var4;
                     this.nextTableIndex = var4.length() - 1;
                     if (this.nextInTable()) {
                        break;
                     }
                  }
               }
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean advanceTo(E var1) {
         boolean var2;
         label55: {
            Throwable var10000;
            label57: {
               Object var3;
               Object var4;
               try {
                  var3 = var1.getKey();
                  var4 = this.this$0.getLiveValue((E)var1);
               } catch (Throwable var10) {
                  var10000 = var10;
                  boolean var10001 = false;
                  break label57;
               }

               if (var4 == null) {
                  var2 = false;
                  break label55;
               }

               try {
                  MapMakerInternalMap.WriteThroughEntry var12 = this.this$0.new WriteThroughEntry(this.this$0, var3, var4);
                  this.nextExternal = var12;
               } catch (Throwable var9) {
                  var10000 = var9;
                  boolean var13 = false;
                  break label57;
               }

               var2 = true;
               break label55;
            }

            Throwable var11 = var10000;
            this.currentSegment.postReadCleanup();
            throw var11;
         }

         this.currentSegment.postReadCleanup();
         return var2;
      }

      @Override
      public boolean hasNext() {
         boolean var1;
         if (this.nextExternal != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public abstract T next();

      MapMakerInternalMap<K, V, E, S>.WriteThroughEntry nextEntry() {
         MapMakerInternalMap.WriteThroughEntry var1 = this.nextExternal;
         if (var1 != null) {
            this.lastReturned = var1;
            this.advance();
            return this.lastReturned;
         } else {
            throw new NoSuchElementException();
         }
      }

      boolean nextInChain() {
         MapMakerInternalMap.InternalEntry var1 = this.nextEntry;
         if (var1 != null) {
            while (true) {
               this.nextEntry = (E)var1.getNext();
               var1 = this.nextEntry;
               if (var1 == null) {
                  break;
               }

               if (this.advanceTo((E)var1)) {
                  return true;
               }

               var1 = this.nextEntry;
            }
         }

         return false;
      }

      boolean nextInTable() {
         while (true) {
            int var1 = this.nextTableIndex;
            if (var1 >= 0) {
               AtomicReferenceArray var2 = this.currentTable;
               this.nextTableIndex = var1 - 1;
               MapMakerInternalMap.InternalEntry var3 = (MapMakerInternalMap.InternalEntry)var2.get(var1);
               this.nextEntry = (E)var3;
               if (var3 == null || !this.advanceTo((E)var3) && !this.nextInChain()) {
                  continue;
               }

               return true;
            }

            return false;
         }
      }

      @Override
      public void remove() {
         boolean var1;
         if (this.lastReturned != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         CollectPreconditions.checkRemove(var1);
         this.this$0.remove(this.lastReturned.getKey());
         this.lastReturned = null;
      }
   }

   interface InternalEntry<K, V, E extends MapMakerInternalMap.InternalEntry<K, V, E>> {
      int getHash();

      K getKey();

      E getNext();

      V getValue();
   }

   interface InternalEntryHelper<K, V, E extends MapMakerInternalMap.InternalEntry<K, V, E>, S extends MapMakerInternalMap.Segment<K, V, E, S>> {
      E copy(S var1, E var2, @NullableDecl E var3);

      MapMakerInternalMap.Strength keyStrength();

      E newEntry(S var1, K var2, int var3, @NullableDecl E var4);

      S newSegment(MapMakerInternalMap<K, V, E, S> var1, int var2, int var3);

      void setValue(S var1, E var2, V var3);

      MapMakerInternalMap.Strength valueStrength();
   }

   final class KeyIterator extends MapMakerInternalMap<K, V, E, S>.HashIterator<K> {
      KeyIterator(MapMakerInternalMap var1) {
         super(var1);
      }

      @Override
      public K next() {
         return this.nextEntry().getKey();
      }
   }

   final class KeySet extends MapMakerInternalMap.SafeToArraySet<K> {
      final MapMakerInternalMap this$0;

      KeySet(MapMakerInternalMap var1) {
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
      public boolean isEmpty() {
         return this.this$0.isEmpty();
      }

      @Override
      public Iterator<K> iterator() {
         return this.this$0.new KeyIterator(this.this$0);
      }

      @Override
      public boolean remove(Object var1) {
         boolean var2;
         if (this.this$0.remove(var1) != null) {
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

   private abstract static class SafeToArraySet<E> extends AbstractSet<E> {
      private SafeToArraySet() {
      }

      @Override
      public Object[] toArray() {
         return MapMakerInternalMap.toArrayList(this).toArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])MapMakerInternalMap.toArrayList(this).toArray(var1);
      }
   }

   abstract static class Segment<K, V, E extends MapMakerInternalMap.InternalEntry<K, V, E>, S extends MapMakerInternalMap.Segment<K, V, E, S>>
      extends ReentrantLock {
      volatile int count;
      final MapMakerInternalMap<K, V, E, S> map;
      final int maxSegmentSize;
      int modCount;
      final AtomicInteger readCount = new AtomicInteger();
      @NullableDecl
      volatile AtomicReferenceArray<E> table;
      int threshold;

      Segment(MapMakerInternalMap<K, V, E, S> var1, int var2, int var3) {
         this.map = var1;
         this.maxSegmentSize = var3;
         this.initTable(this.newEntryArray(var2));
      }

      static <K, V, E extends MapMakerInternalMap.InternalEntry<K, V, E>> boolean isCollected(E var0) {
         boolean var1;
         if (var0.getValue() == null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      abstract E castForTesting(MapMakerInternalMap.InternalEntry<K, V, ?> var1);

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void clear() {
         if (this.count != 0) {
            this.lock();

            label125: {
               Throwable var10000;
               label130: {
                  AtomicReferenceArray var2;
                  try {
                     var2 = this.table;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var10001 = false;
                     break label130;
                  }

                  int var1 = 0;

                  while (true) {
                     try {
                        if (var1 >= var2.length()) {
                           break;
                        }

                        var2.set(var1, null);
                     } catch (Throwable var13) {
                        var10000 = var13;
                        boolean var16 = false;
                        break label130;
                     }

                     var1++;
                  }

                  label112:
                  try {
                     this.maybeClearReferenceQueues();
                     this.readCount.set(0);
                     this.modCount++;
                     this.count = 0;
                     break label125;
                  } catch (Throwable var12) {
                     var10000 = var12;
                     boolean var17 = false;
                     break label112;
                  }
               }

               Throwable var15 = var10000;
               this.unlock();
               throw var15;
            }

            this.unlock();
         }
      }

      <T> void clearReferenceQueue(ReferenceQueue<T> var1) {
         while (var1.poll() != null) {
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean clearValueForTesting(K var1, int var2, MapMakerInternalMap.WeakValueReference<K, V, ? extends MapMakerInternalMap.InternalEntry<K, V, ?>> var3) {
         this.lock();

         Throwable var10000;
         label193: {
            int var4;
            MapMakerInternalMap.InternalEntry var6;
            AtomicReferenceArray var7;
            try {
               var7 = this.table;
               var4 = var7.length() - 1 & var2;
               var6 = (MapMakerInternalMap.InternalEntry)var7.get(var4);
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var10001 = false;
               break label193;
            }

            MapMakerInternalMap.InternalEntry var5 = var6;

            while (true) {
               if (var5 == null) {
                  this.unlock();
                  return false;
               }

               label182: {
                  label181: {
                     label180: {
                        Object var8;
                        try {
                           var8 = var5.getKey();
                           if (var5.getHash() != var2) {
                              break label180;
                           }
                        } catch (Throwable var27) {
                           var10000 = var27;
                           boolean var30 = false;
                           break;
                        }

                        if (var8 != null) {
                           try {
                              if (this.map.keyEquivalence.equivalent(var1, var8)) {
                                 if (((MapMakerInternalMap.WeakValueEntry)var5).getValueReference() == var3) {
                                    var7.set(var4, this.removeFromChain((E)var6, (E)var5));
                                    break label182;
                                 }
                                 break label181;
                              }
                           } catch (Throwable var26) {
                              var10000 = var26;
                              boolean var31 = false;
                              break;
                           }
                        }
                     }

                     try {
                        var5 = var5.getNext();
                        continue;
                     } catch (Throwable var25) {
                        var10000 = var25;
                        boolean var32 = false;
                        break;
                     }
                  }

                  this.unlock();
                  return false;
               }

               this.unlock();
               return true;
            }
         }

         var1 = var10000;
         this.unlock();
         throw var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean containsKey(Object var1, int var2) {
         Throwable var10000;
         label93: {
            int var3;
            try {
               var3 = this.count;
            } catch (Throwable var17) {
               var10000 = var17;
               boolean var10001 = false;
               break label93;
            }

            boolean var5 = false;
            if (var3 == 0) {
               this.postReadCleanup();
               return false;
            }

            try {
               var1 = this.getLiveEntry(var1, var2);
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var21 = false;
               break label93;
            }

            boolean var4 = var5;
            if (var1 != null) {
               try {
                  var1 = var1.getValue();
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var22 = false;
                  break label93;
               }

               var4 = var5;
               if (var1 != null) {
                  var4 = true;
               }
            }

            this.postReadCleanup();
            return var4;
         }

         var1 = var10000;
         this.postReadCleanup();
         throw var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean containsValue(Object var1) {
         label222: {
            Throwable var10000;
            label224: {
               int var3;
               AtomicReferenceArray var6;
               try {
                  if (this.count == 0) {
                     break label222;
                  }

                  var6 = this.table;
                  var3 = var6.length();
               } catch (Throwable var37) {
                  var10000 = var37;
                  boolean var10001 = false;
                  break label224;
               }

               int var2 = 0;

               label217:
               while (true) {
                  if (var2 >= var3) {
                     break label222;
                  }

                  MapMakerInternalMap.InternalEntry var5;
                  try {
                     var5 = (MapMakerInternalMap.InternalEntry)var6.get(var2);
                  } catch (Throwable var36) {
                     var10000 = var36;
                     boolean var39 = false;
                     break;
                  }

                  while (var5 != null) {
                     Object var7;
                     try {
                        var7 = this.getLiveValue((E)var5);
                     } catch (Throwable var35) {
                        var10000 = var35;
                        boolean var40 = false;
                        break label217;
                     }

                     if (var7 != null) {
                        boolean var4;
                        try {
                           var4 = this.map.valueEquivalence().equivalent(var1, var7);
                        } catch (Throwable var34) {
                           var10000 = var34;
                           boolean var41 = false;
                           break label217;
                        }

                        if (var4) {
                           this.postReadCleanup();
                           return true;
                        }
                     }

                     try {
                        var5 = var5.getNext();
                     } catch (Throwable var33) {
                        var10000 = var33;
                        boolean var42 = false;
                        break label217;
                     }
                  }

                  var2++;
               }
            }

            var1 = var10000;
            this.postReadCleanup();
            throw var1;
         }

         this.postReadCleanup();
         return false;
      }

      E copyEntry(E var1, E var2) {
         return this.map.entryHelper.copy(this.self(), (E)var1, (E)var2);
      }

      E copyForTesting(MapMakerInternalMap.InternalEntry<K, V, ?> var1, @NullableDecl MapMakerInternalMap.InternalEntry<K, V, ?> var2) {
         return this.map.entryHelper.copy(this.self(), this.castForTesting(var1), this.castForTesting(var2));
      }

      void drainKeyReferenceQueue(ReferenceQueue<K> var1) {
         int var2 = 0;

         int var3;
         do {
            Reference var4 = var1.poll();
            if (var4 == null) {
               break;
            }

            MapMakerInternalMap.InternalEntry var5 = (MapMakerInternalMap.InternalEntry)var4;
            this.map.reclaimKey((E)var5);
            var3 = var2 + 1;
            var2 = var3;
         } while (var3 != 16);
      }

      void drainValueReferenceQueue(ReferenceQueue<V> var1) {
         int var2 = 0;

         int var3;
         do {
            Reference var4 = var1.poll();
            if (var4 == null) {
               break;
            }

            MapMakerInternalMap.WeakValueReference var5 = (MapMakerInternalMap.WeakValueReference)var4;
            this.map.reclaimValue(var5);
            var3 = var2 + 1;
            var2 = var3;
         } while (var3 != 16);
      }

      void expand() {
         AtomicReferenceArray var12 = this.table;
         int var7 = var12.length();
         if (var7 < 1073741824) {
            int var1 = this.count;
            AtomicReferenceArray var11 = this.newEntryArray(var7 << 1);
            this.threshold = var11.length() * 3 / 4;
            int var6 = var11.length() - 1;
            int var2 = 0;

            while (var2 < var7) {
               MapMakerInternalMap.InternalEntry var9 = (MapMakerInternalMap.InternalEntry)var12.get(var2);
               int var3 = var1;
               if (var9 != null) {
                  MapMakerInternalMap.InternalEntry var8 = var9.getNext();
                  int var4 = var9.getHash() & var6;
                  if (var8 == null) {
                     var11.set(var4, var9);
                     var3 = var1;
                  } else {
                     MapMakerInternalMap.InternalEntry var10 = var9;

                     while (var8 != null) {
                        int var5 = var8.getHash() & var6;
                        var3 = var4;
                        if (var5 != var4) {
                           var10 = var8;
                           var3 = var5;
                        }

                        var8 = var8.getNext();
                        var4 = var3;
                     }

                     var11.set(var4, var10);

                     while (true) {
                        var3 = var1;
                        if (var9 == var10) {
                           break;
                        }

                        var3 = var9.getHash() & var6;
                        var8 = this.copyEntry((E)var9, (E)var11.get(var3));
                        if (var8 != null) {
                           var11.set(var3, var8);
                        } else {
                           var1--;
                        }

                        var9 = var9.getNext();
                     }
                  }
               }

               var2++;
               var1 = var3;
            }

            this.table = var11;
            this.count = var1;
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      V get(Object var1, int var2) {
         Throwable var10000;
         label83: {
            try {
               var1 = this.getLiveEntry(var1, var2);
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label83;
            }

            if (var1 == null) {
               this.postReadCleanup();
               return null;
            }

            try {
               var1 = var1.getValue();
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               break label83;
            }

            if (var1 == null) {
               try {
                  this.tryDrainReferenceQueues();
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var19 = false;
                  break label83;
               }
            }

            this.postReadCleanup();
            return (V)var1;
         }

         var1 = var10000;
         this.postReadCleanup();
         throw var1;
      }

      E getEntry(Object var1, int var2) {
         if (this.count != 0) {
            for (MapMakerInternalMap.InternalEntry var3 = this.getFirst(var2); var3 != null; var3 = var3.getNext()) {
               if (var3.getHash() == var2) {
                  Object var4 = var3.getKey();
                  if (var4 == null) {
                     this.tryDrainReferenceQueues();
                  } else if (this.map.keyEquivalence.equivalent(var1, var4)) {
                     return (E)var3;
                  }
               }
            }
         }

         return null;
      }

      E getFirst(int var1) {
         AtomicReferenceArray var2 = this.table;
         return (E)var2.get(var1 & var2.length() - 1);
      }

      ReferenceQueue<K> getKeyReferenceQueueForTesting() {
         throw new AssertionError();
      }

      E getLiveEntry(Object var1, int var2) {
         return this.getEntry(var1, var2);
      }

      @NullableDecl
      V getLiveValue(E var1) {
         if (var1.getKey() == null) {
            this.tryDrainReferenceQueues();
            return null;
         } else {
            Object var2 = var1.getValue();
            if (var2 == null) {
               this.tryDrainReferenceQueues();
               return null;
            } else {
               return (V)var2;
            }
         }
      }

      @NullableDecl
      V getLiveValueForTesting(MapMakerInternalMap.InternalEntry<K, V, ?> var1) {
         return this.getLiveValue(this.castForTesting(var1));
      }

      ReferenceQueue<V> getValueReferenceQueueForTesting() {
         throw new AssertionError();
      }

      MapMakerInternalMap.WeakValueReference<K, V, E> getWeakValueReferenceForTesting(MapMakerInternalMap.InternalEntry<K, V, ?> var1) {
         throw new AssertionError();
      }

      void initTable(AtomicReferenceArray<E> var1) {
         int var2 = var1.length() * 3 / 4;
         this.threshold = var2;
         if (var2 == this.maxSegmentSize) {
            this.threshold = var2 + 1;
         }

         this.table = var1;
      }

      void maybeClearReferenceQueues() {
      }

      void maybeDrainReferenceQueues() {
      }

      AtomicReferenceArray<E> newEntryArray(int var1) {
         return new AtomicReferenceArray<>(var1);
      }

      E newEntryForTesting(K var1, int var2, @NullableDecl MapMakerInternalMap.InternalEntry<K, V, ?> var3) {
         return this.map.entryHelper.newEntry(this.self(), (K)var1, var2, this.castForTesting(var3));
      }

      MapMakerInternalMap.WeakValueReference<K, V, E> newWeakValueReferenceForTesting(MapMakerInternalMap.InternalEntry<K, V, ?> var1, V var2) {
         throw new AssertionError();
      }

      void postReadCleanup() {
         if ((this.readCount.incrementAndGet() & 63) == 0) {
            this.runCleanup();
         }
      }

      void preWriteCleanup() {
         this.runLockedCleanup();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      V put(K var1, int var2, V var3, boolean var4) {
         this.lock();

         Throwable var10000;
         label551: {
            int var6;
            try {
               this.preWriteCleanup();
               var6 = this.count + 1;
            } catch (Throwable var100) {
               var10000 = var100;
               boolean var10001 = false;
               break label551;
            }

            int var5 = var6;

            try {
               if (var6 > this.threshold) {
                  this.expand();
                  var5 = this.count + 1;
               }
            } catch (Throwable var99) {
               var10000 = var99;
               boolean var105 = false;
               break label551;
            }

            MapMakerInternalMap.InternalEntry var8;
            AtomicReferenceArray var9;
            try {
               var9 = this.table;
               var6 = var9.length() - 1 & var2;
               var8 = (MapMakerInternalMap.InternalEntry)var9.get(var6);
            } catch (Throwable var98) {
               var10000 = var98;
               boolean var106 = false;
               break label551;
            }

            MapMakerInternalMap.InternalEntry var7 = var8;

            while (true) {
               if (var7 == null) {
                  try {
                     this.modCount++;
                     var1 = this.map.entryHelper.newEntry(this.self(), (K)var1, var2, (E)var8);
                     this.setValue((E)var1, (V)var3);
                     var9.set(var6, var1);
                     this.count = var5;
                  } catch (Throwable var94) {
                     var10000 = var94;
                     boolean var112 = false;
                     break label551;
                  }

                  this.unlock();
                  return null;
               }

               label532: {
                  Object var10;
                  try {
                     var10 = var7.getKey();
                     if (var7.getHash() != var2) {
                        break label532;
                     }
                  } catch (Throwable var97) {
                     var10000 = var97;
                     boolean var107 = false;
                     break label551;
                  }

                  if (var10 != null) {
                     try {
                        if (this.map.keyEquivalence.equivalent(var1, var10)) {
                           var1 = var7.getValue();
                           break;
                        }
                     } catch (Throwable var96) {
                        var10000 = var96;
                        boolean var108 = false;
                        break label551;
                     }
                  }
               }

               try {
                  var7 = var7.getNext();
               } catch (Throwable var95) {
                  var10000 = var95;
                  boolean var111 = false;
                  break label551;
               }
            }

            label518:
            if (var1 == null) {
               try {
                  this.modCount++;
                  this.setValue((E)var7, (V)var3);
                  this.count = this.count;
               } catch (Throwable var92) {
                  var10000 = var92;
                  boolean var109 = false;
                  break label518;
               }

               this.unlock();
               return null;
            } else {
               label553: {
                  if (var4) {
                     this.unlock();
                     return (V)var1;
                  }

                  try {
                     this.modCount++;
                     this.setValue((E)var7, (V)var3);
                  } catch (Throwable var93) {
                     var10000 = var93;
                     boolean var110 = false;
                     break label553;
                  }

                  this.unlock();
                  return (V)var1;
               }
            }
         }

         Throwable var102 = var10000;
         this.unlock();
         throw var102;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean reclaimKey(E var1, int var2) {
         this.lock();

         label105: {
            Throwable var10000;
            label109: {
               MapMakerInternalMap.InternalEntry var5;
               AtomicReferenceArray var6;
               try {
                  var6 = this.table;
                  var2 &= var6.length() - 1;
                  var5 = (MapMakerInternalMap.InternalEntry)var6.get(var2);
               } catch (Throwable var18) {
                  var10000 = var18;
                  boolean var10001 = false;
                  break label109;
               }

               MapMakerInternalMap.InternalEntry var4 = var5;

               while (true) {
                  if (var4 == null) {
                     this.unlock();
                     return false;
                  }

                  if (var4 == var1) {
                     try {
                        this.modCount++;
                        var1 = this.removeFromChain((E)var5, (E)var4);
                        int var3 = this.count;
                        var6.set(var2, var1);
                        this.count = var3 - 1;
                        break label105;
                     } catch (Throwable var16) {
                        var10000 = var16;
                        boolean var23 = false;
                        break;
                     }
                  }

                  try {
                     var4 = var4.getNext();
                  } catch (Throwable var17) {
                     var10000 = var17;
                     boolean var22 = false;
                     break;
                  }
               }
            }

            Throwable var19 = var10000;
            this.unlock();
            throw var19;
         }

         this.unlock();
         return true;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean reclaimValue(K var1, int var2, MapMakerInternalMap.WeakValueReference<K, V, E> var3) {
         this.lock();

         Throwable var10000;
         label193: {
            int var4;
            MapMakerInternalMap.InternalEntry var6;
            AtomicReferenceArray var7;
            try {
               var7 = this.table;
               var4 = var7.length() - 1 & var2;
               var6 = (MapMakerInternalMap.InternalEntry)var7.get(var4);
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var10001 = false;
               break label193;
            }

            MapMakerInternalMap.InternalEntry var5 = var6;

            while (true) {
               if (var5 == null) {
                  this.unlock();
                  return false;
               }

               label182: {
                  label181: {
                     label180: {
                        Object var8;
                        try {
                           var8 = var5.getKey();
                           if (var5.getHash() != var2) {
                              break label180;
                           }
                        } catch (Throwable var27) {
                           var10000 = var27;
                           boolean var32 = false;
                           break;
                        }

                        if (var8 != null) {
                           try {
                              if (this.map.keyEquivalence.equivalent(var1, var8)) {
                                 if (((MapMakerInternalMap.WeakValueEntry)var5).getValueReference() == var3) {
                                    this.modCount++;
                                    var1 = this.removeFromChain((E)var6, (E)var5);
                                    var2 = this.count;
                                    var7.set(var4, var1);
                                    this.count = var2 - 1;
                                    break label182;
                                 }
                                 break label181;
                              }
                           } catch (Throwable var26) {
                              var10000 = var26;
                              boolean var33 = false;
                              break;
                           }
                        }
                     }

                     try {
                        var5 = var5.getNext();
                        continue;
                     } catch (Throwable var25) {
                        var10000 = var25;
                        boolean var34 = false;
                        break;
                     }
                  }

                  this.unlock();
                  return false;
               }

               this.unlock();
               return true;
            }
         }

         Throwable var30 = var10000;
         this.unlock();
         throw var30;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      V remove(Object var1, int var2) {
         this.lock();

         label292: {
            Throwable var10000;
            label296: {
               int var3;
               MapMakerInternalMap.InternalEntry var5;
               AtomicReferenceArray var6;
               try {
                  this.preWriteCleanup();
                  var6 = this.table;
                  var3 = var6.length() - 1 & var2;
                  var5 = (MapMakerInternalMap.InternalEntry)var6.get(var3);
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var10001 = false;
                  break label296;
               }

               MapMakerInternalMap.InternalEntry var4 = var5;

               while (true) {
                  if (var4 == null) {
                     this.unlock();
                     return null;
                  }

                  label287: {
                     label286: {
                        Object var7;
                        try {
                           var7 = var4.getKey();
                           if (var4.getHash() != var2) {
                              break label286;
                           }
                        } catch (Throwable var49) {
                           var10000 = var49;
                           boolean var54 = false;
                           break;
                        }

                        if (var7 != null) {
                           try {
                              if (this.map.keyEquivalence.equivalent(var1, var7)) {
                                 var1 = var4.getValue();
                                 break label287;
                              }
                           } catch (Throwable var48) {
                              var10000 = var48;
                              boolean var55 = false;
                              break;
                           }
                        }
                     }

                     try {
                        var4 = var4.getNext();
                        continue;
                     } catch (Throwable var46) {
                        var10000 = var46;
                        boolean var58 = false;
                        break;
                     }
                  }

                  if (var1 == null) {
                     try {
                        if (!isCollected((E)var4)) {
                           break label292;
                        }
                     } catch (Throwable var45) {
                        var10000 = var45;
                        boolean var56 = false;
                        break;
                     }
                  }

                  try {
                     this.modCount++;
                     var4 = this.removeFromChain((E)var5, (E)var4);
                     var2 = this.count;
                     var6.set(var3, var4);
                     this.count = var2 - 1;
                  } catch (Throwable var44) {
                     var10000 = var44;
                     boolean var57 = false;
                     break;
                  }

                  this.unlock();
                  return (V)var1;
               }
            }

            var1 = var10000;
            this.unlock();
            throw var1;
         }

         this.unlock();
         return null;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean remove(Object var1, int var2, Object var3) {
         this.lock();

         label332: {
            Throwable var10000;
            label336: {
               int var4;
               MapMakerInternalMap.InternalEntry var7;
               AtomicReferenceArray var8;
               try {
                  this.preWriteCleanup();
                  var8 = this.table;
                  var4 = var8.length() - 1 & var2;
                  var7 = (MapMakerInternalMap.InternalEntry)var8.get(var4);
               } catch (Throwable var49) {
                  var10000 = var49;
                  boolean var10001 = false;
                  break label336;
               }

               MapMakerInternalMap.InternalEntry var6 = var7;

               while (true) {
                  boolean var5 = false;
                  if (var6 == null) {
                     this.unlock();
                     return false;
                  }

                  label327: {
                     label338: {
                        Object var9;
                        try {
                           var9 = var6.getKey();
                           if (var6.getHash() != var2) {
                              break label338;
                           }
                        } catch (Throwable var50) {
                           var10000 = var50;
                           boolean var56 = false;
                           break;
                        }

                        label315:
                        if (var9 != null) {
                           label324: {
                              try {
                                 if (!this.map.keyEquivalence.equivalent(var1, var9)) {
                                    break label315;
                                 }

                                 var1 = var6.getValue();
                                 if (this.map.valueEquivalence().equivalent(var3, var1)) {
                                    break label324;
                                 }
                              } catch (Throwable var51) {
                                 var10000 = var51;
                                 boolean var57 = false;
                                 break;
                              }

                              try {
                                 if (!isCollected((E)var6)) {
                                    break label332;
                                 }
                                 break label327;
                              } catch (Throwable var47) {
                                 var10000 = var47;
                                 boolean var58 = false;
                                 break;
                              }
                           }

                           var5 = true;
                           break label327;
                        }
                     }

                     try {
                        var6 = var6.getNext();
                        continue;
                     } catch (Throwable var48) {
                        var10000 = var48;
                        boolean var60 = false;
                        break;
                     }
                  }

                  try {
                     this.modCount++;
                     var1 = this.removeFromChain((E)var7, (E)var6);
                     var2 = this.count;
                     var8.set(var4, var1);
                     this.count = var2 - 1;
                  } catch (Throwable var46) {
                     var10000 = var46;
                     boolean var59 = false;
                     break;
                  }

                  this.unlock();
                  return var5;
               }
            }

            Throwable var54 = var10000;
            this.unlock();
            throw var54;
         }

         this.unlock();
         return false;
      }

      boolean removeEntryForTesting(E var1) {
         int var2 = var1.getHash();
         AtomicReferenceArray var6 = this.table;
         var2 &= var6.length() - 1;
         MapMakerInternalMap.InternalEntry var5 = (MapMakerInternalMap.InternalEntry)var6.get(var2);

         for (MapMakerInternalMap.InternalEntry var4 = var5; var4 != null; var4 = var4.getNext()) {
            if (var4 == var1) {
               this.modCount++;
               var1 = this.removeFromChain((E)var5, (E)var4);
               int var3 = this.count;
               var6.set(var2, var1);
               this.count = var3 - 1;
               return true;
            }
         }

         return false;
      }

      E removeFromChain(E var1, E var2) {
         int var3 = this.count;
         MapMakerInternalMap.InternalEntry var4 = var2.getNext();

         while (var1 != var2) {
            MapMakerInternalMap.InternalEntry var5 = this.copyEntry((E)var1, (E)var4);
            if (var5 != null) {
               var4 = var5;
            } else {
               var3--;
            }

            var1 = var1.getNext();
         }

         this.count = var3;
         return (E)var4;
      }

      E removeFromChainForTesting(MapMakerInternalMap.InternalEntry<K, V, ?> var1, MapMakerInternalMap.InternalEntry<K, V, ?> var2) {
         return this.removeFromChain(this.castForTesting(var1), this.castForTesting(var2));
      }

      boolean removeTableEntryForTesting(MapMakerInternalMap.InternalEntry<K, V, ?> var1) {
         return this.removeEntryForTesting(this.castForTesting(var1));
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      V replace(K var1, int var2, V var3) {
         this.lock();

         Throwable var10000;
         label296: {
            int var4;
            MapMakerInternalMap.InternalEntry var6;
            AtomicReferenceArray var7;
            try {
               this.preWriteCleanup();
               var7 = this.table;
               var4 = var7.length() - 1 & var2;
               var6 = (MapMakerInternalMap.InternalEntry)var7.get(var4);
            } catch (Throwable var50) {
               var10000 = var50;
               boolean var10001 = false;
               break label296;
            }

            MapMakerInternalMap.InternalEntry var5 = var6;

            while (true) {
               if (var5 == null) {
                  this.unlock();
                  return null;
               }

               label284: {
                  Object var8;
                  try {
                     var8 = var5.getKey();
                     if (var5.getHash() != var2) {
                        break label284;
                     }
                  } catch (Throwable var49) {
                     var10000 = var49;
                     boolean var55 = false;
                     break label296;
                  }

                  if (var8 != null) {
                     try {
                        if (this.map.keyEquivalence.equivalent(var1, var8)) {
                           var1 = var5.getValue();
                           break;
                        }
                     } catch (Throwable var48) {
                        var10000 = var48;
                        boolean var56 = false;
                        break label296;
                     }
                  }
               }

               try {
                  var5 = var5.getNext();
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var59 = false;
                  break label296;
               }
            }

            label274:
            if (var1 == null) {
               try {
                  if (isCollected((E)var5)) {
                     this.modCount++;
                     var1 = this.removeFromChain((E)var6, (E)var5);
                     var2 = this.count;
                     var7.set(var4, var1);
                     this.count = var2 - 1;
                  }
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var57 = false;
                  break label274;
               }

               this.unlock();
               return null;
            } else {
               label273: {
                  try {
                     this.modCount++;
                     this.setValue((E)var5, (V)var3);
                  } catch (Throwable var46) {
                     var10000 = var46;
                     boolean var58 = false;
                     break label273;
                  }

                  this.unlock();
                  return (V)var1;
               }
            }
         }

         Throwable var53 = var10000;
         this.unlock();
         throw var53;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean replace(K var1, int var2, V var3, V var4) {
         this.lock();

         Throwable var10000;
         label333: {
            int var5;
            MapMakerInternalMap.InternalEntry var7;
            AtomicReferenceArray var8;
            try {
               this.preWriteCleanup();
               var8 = this.table;
               var5 = var8.length() - 1 & var2;
               var7 = (MapMakerInternalMap.InternalEntry)var8.get(var5);
            } catch (Throwable var51) {
               var10000 = var51;
               boolean var10001 = false;
               break label333;
            }

            MapMakerInternalMap.InternalEntry var6 = var7;

            while (true) {
               if (var6 == null) {
                  this.unlock();
                  return false;
               }

               label321: {
                  Object var9;
                  try {
                     var9 = var6.getKey();
                     if (var6.getHash() != var2) {
                        break label321;
                     }
                  } catch (Throwable var50) {
                     var10000 = var50;
                     boolean var56 = false;
                     break label333;
                  }

                  if (var9 != null) {
                     try {
                        if (this.map.keyEquivalence.equivalent(var1, var9)) {
                           var1 = var6.getValue();
                           break;
                        }
                     } catch (Throwable var49) {
                        var10000 = var49;
                        boolean var57 = false;
                        break label333;
                     }
                  }
               }

               try {
                  var6 = var6.getNext();
               } catch (Throwable var48) {
                  var10000 = var48;
                  boolean var60 = false;
                  break label333;
               }
            }

            label311:
            if (var1 == null) {
               try {
                  if (isCollected((E)var6)) {
                     this.modCount++;
                     var1 = this.removeFromChain((E)var7, (E)var6);
                     var2 = this.count;
                     var8.set(var5, var1);
                     this.count = var2 - 1;
                  }
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var58 = false;
                  break label311;
               }

               this.unlock();
               return false;
            } else {
               label310: {
                  label309: {
                     try {
                        if (this.map.valueEquivalence().equivalent(var3, var1)) {
                           this.modCount++;
                           this.setValue((E)var6, (V)var4);
                           break label309;
                        }
                     } catch (Throwable var47) {
                        var10000 = var47;
                        boolean var59 = false;
                        break label310;
                     }

                     this.unlock();
                     return false;
                  }

                  this.unlock();
                  return true;
               }
            }
         }

         Throwable var54 = var10000;
         this.unlock();
         throw var54;
      }

      void runCleanup() {
         this.runLockedCleanup();
      }

      void runLockedCleanup() {
         if (this.tryLock()) {
            try {
               this.maybeDrainReferenceQueues();
               this.readCount.set(0);
            } finally {
               this.unlock();
            }
         }
      }

      abstract S self();

      void setTableEntryForTesting(int var1, MapMakerInternalMap.InternalEntry<K, V, ?> var2) {
         this.table.set(var1, this.castForTesting(var2));
      }

      void setValue(E var1, V var2) {
         this.map.entryHelper.setValue(this.self(), (E)var1, (V)var2);
      }

      void setValueForTesting(MapMakerInternalMap.InternalEntry<K, V, ?> var1, V var2) {
         this.map.entryHelper.setValue(this.self(), this.castForTesting(var1), (V)var2);
      }

      void setWeakValueReferenceForTesting(
         MapMakerInternalMap.InternalEntry<K, V, ?> var1,
         MapMakerInternalMap.WeakValueReference<K, V, ? extends MapMakerInternalMap.InternalEntry<K, V, ?>> var2
      ) {
         throw new AssertionError();
      }

      void tryDrainReferenceQueues() {
         if (this.tryLock()) {
            try {
               this.maybeDrainReferenceQueues();
            } finally {
               this.unlock();
            }
         }
      }
   }

   private static final class SerializationProxy<K, V> extends MapMakerInternalMap.AbstractSerializationProxy<K, V> {
      private static final long serialVersionUID = 3L;

      SerializationProxy(
         MapMakerInternalMap.Strength var1,
         MapMakerInternalMap.Strength var2,
         Equivalence<Object> var3,
         Equivalence<Object> var4,
         int var5,
         ConcurrentMap<K, V> var6
      ) {
         super(var1, var2, var3, var4, var5, var6);
      }

      private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
         var1.defaultReadObject();
         this.delegate = this.readMapMaker(var1).makeMap();
         this.readEntries(var1);
      }

      private Object readResolve() {
         return this.delegate;
      }

      private void writeObject(ObjectOutputStream var1) throws IOException {
         var1.defaultWriteObject();
         this.writeMapTo(var1);
      }
   }

   static enum Strength {
      STRONG {
         @Override
         Equivalence<Object> defaultEquivalence() {
            return Equivalence.equals();
         }
      },
      WEAK {
         @Override
         Equivalence<Object> defaultEquivalence() {
            return Equivalence.identity();
         }
      };
      private static final MapMakerInternalMap.Strength[] $VALUES = $values();

      private Strength() {
      }

      abstract Equivalence<Object> defaultEquivalence();
   }

   static final class StrongKeyDummyValueEntry<K>
      extends MapMakerInternalMap.AbstractStrongKeyEntry<K, MapMaker.Dummy, MapMakerInternalMap.StrongKeyDummyValueEntry<K>>
      implements MapMakerInternalMap.StrongValueEntry<K, MapMaker.Dummy, MapMakerInternalMap.StrongKeyDummyValueEntry<K>> {
      StrongKeyDummyValueEntry(K var1, int var2, @NullableDecl MapMakerInternalMap.StrongKeyDummyValueEntry<K> var3) {
         super((K)var1, var2, var3);
      }

      MapMakerInternalMap.StrongKeyDummyValueEntry<K> copy(MapMakerInternalMap.StrongKeyDummyValueEntry<K> var1) {
         return new MapMakerInternalMap.StrongKeyDummyValueEntry<>(this.key, this.hash, var1);
      }

      public MapMaker.Dummy getValue() {
         return MapMaker.Dummy.VALUE;
      }

      void setValue(MapMaker.Dummy var1) {
      }

      static final class Helper<K>
         implements MapMakerInternalMap.InternalEntryHelper<K, MapMaker.Dummy, MapMakerInternalMap.StrongKeyDummyValueEntry<K>, MapMakerInternalMap.StrongKeyDummyValueSegment<K>> {
         private static final MapMakerInternalMap.StrongKeyDummyValueEntry.Helper<?> INSTANCE = new MapMakerInternalMap.StrongKeyDummyValueEntry.Helper();

         static <K> MapMakerInternalMap.StrongKeyDummyValueEntry.Helper<K> instance() {
            return (MapMakerInternalMap.StrongKeyDummyValueEntry.Helper<K>)INSTANCE;
         }

         public MapMakerInternalMap.StrongKeyDummyValueEntry<K> copy(
            MapMakerInternalMap.StrongKeyDummyValueSegment<K> var1,
            MapMakerInternalMap.StrongKeyDummyValueEntry<K> var2,
            @NullableDecl MapMakerInternalMap.StrongKeyDummyValueEntry<K> var3
         ) {
            return var2.copy(var3);
         }

         @Override
         public MapMakerInternalMap.Strength keyStrength() {
            return MapMakerInternalMap.Strength.STRONG;
         }

         public MapMakerInternalMap.StrongKeyDummyValueEntry<K> newEntry(
            MapMakerInternalMap.StrongKeyDummyValueSegment<K> var1, K var2, int var3, @NullableDecl MapMakerInternalMap.StrongKeyDummyValueEntry<K> var4
         ) {
            return new MapMakerInternalMap.StrongKeyDummyValueEntry<>((K)var2, var3, var4);
         }

         public MapMakerInternalMap.StrongKeyDummyValueSegment<K> newSegment(
            MapMakerInternalMap<K, MapMaker.Dummy, MapMakerInternalMap.StrongKeyDummyValueEntry<K>, MapMakerInternalMap.StrongKeyDummyValueSegment<K>> var1,
            int var2,
            int var3
         ) {
            return new MapMakerInternalMap.StrongKeyDummyValueSegment<>(var1, var2, var3);
         }

         public void setValue(MapMakerInternalMap.StrongKeyDummyValueSegment<K> var1, MapMakerInternalMap.StrongKeyDummyValueEntry<K> var2, MapMaker.Dummy var3) {
         }

         @Override
         public MapMakerInternalMap.Strength valueStrength() {
            return MapMakerInternalMap.Strength.STRONG;
         }
      }
   }

   static final class StrongKeyDummyValueSegment<K>
      extends MapMakerInternalMap.Segment<K, MapMaker.Dummy, MapMakerInternalMap.StrongKeyDummyValueEntry<K>, MapMakerInternalMap.StrongKeyDummyValueSegment<K>> {
      StrongKeyDummyValueSegment(
         MapMakerInternalMap<K, MapMaker.Dummy, MapMakerInternalMap.StrongKeyDummyValueEntry<K>, MapMakerInternalMap.StrongKeyDummyValueSegment<K>> var1,
         int var2,
         int var3
      ) {
         super(var1, var2, var3);
      }

      public MapMakerInternalMap.StrongKeyDummyValueEntry<K> castForTesting(MapMakerInternalMap.InternalEntry<K, MapMaker.Dummy, ?> var1) {
         return (MapMakerInternalMap.StrongKeyDummyValueEntry<K>)var1;
      }

      MapMakerInternalMap.StrongKeyDummyValueSegment<K> self() {
         return this;
      }
   }

   static final class StrongKeyStrongValueEntry<K, V>
      extends MapMakerInternalMap.AbstractStrongKeyEntry<K, V, MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>>
      implements MapMakerInternalMap.StrongValueEntry<K, V, MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>> {
      @NullableDecl
      private volatile V value = (V)null;

      StrongKeyStrongValueEntry(K var1, int var2, @NullableDecl MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> var3) {
         super((K)var1, var2, var3);
      }

      MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> copy(MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> var1) {
         var1 = new MapMakerInternalMap.StrongKeyStrongValueEntry(this.key, this.hash, var1);
         var1.value = this.value;
         return var1;
      }

      @NullableDecl
      @Override
      public V getValue() {
         return this.value;
      }

      void setValue(V var1) {
         this.value = (V)var1;
      }

      static final class Helper<K, V>
         implements MapMakerInternalMap.InternalEntryHelper<K, V, MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>, MapMakerInternalMap.StrongKeyStrongValueSegment<K, V>> {
         private static final MapMakerInternalMap.StrongKeyStrongValueEntry.Helper<?, ?> INSTANCE = new MapMakerInternalMap.StrongKeyStrongValueEntry.Helper();

         static <K, V> MapMakerInternalMap.StrongKeyStrongValueEntry.Helper<K, V> instance() {
            return (MapMakerInternalMap.StrongKeyStrongValueEntry.Helper<K, V>)INSTANCE;
         }

         public MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> copy(
            MapMakerInternalMap.StrongKeyStrongValueSegment<K, V> var1,
            MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> var2,
            @NullableDecl MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> var3
         ) {
            return var2.copy(var3);
         }

         @Override
         public MapMakerInternalMap.Strength keyStrength() {
            return MapMakerInternalMap.Strength.STRONG;
         }

         public MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> newEntry(
            MapMakerInternalMap.StrongKeyStrongValueSegment<K, V> var1,
            K var2,
            int var3,
            @NullableDecl MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> var4
         ) {
            return new MapMakerInternalMap.StrongKeyStrongValueEntry<>((K)var2, var3, var4);
         }

         public MapMakerInternalMap.StrongKeyStrongValueSegment<K, V> newSegment(
            MapMakerInternalMap<K, V, MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>, MapMakerInternalMap.StrongKeyStrongValueSegment<K, V>> var1,
            int var2,
            int var3
         ) {
            return new MapMakerInternalMap.StrongKeyStrongValueSegment<>(var1, var2, var3);
         }

         public void setValue(MapMakerInternalMap.StrongKeyStrongValueSegment<K, V> var1, MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> var2, V var3) {
            var2.setValue(var3);
         }

         @Override
         public MapMakerInternalMap.Strength valueStrength() {
            return MapMakerInternalMap.Strength.STRONG;
         }
      }
   }

   static final class StrongKeyStrongValueSegment<K, V>
      extends MapMakerInternalMap.Segment<K, V, MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>, MapMakerInternalMap.StrongKeyStrongValueSegment<K, V>> {
      StrongKeyStrongValueSegment(
         MapMakerInternalMap<K, V, MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>, MapMakerInternalMap.StrongKeyStrongValueSegment<K, V>> var1,
         int var2,
         int var3
      ) {
         super(var1, var2, var3);
      }

      public MapMakerInternalMap.StrongKeyStrongValueEntry<K, V> castForTesting(MapMakerInternalMap.InternalEntry<K, V, ?> var1) {
         return (MapMakerInternalMap.StrongKeyStrongValueEntry<K, V>)var1;
      }

      MapMakerInternalMap.StrongKeyStrongValueSegment<K, V> self() {
         return this;
      }
   }

   static final class StrongKeyWeakValueEntry<K, V>
      extends MapMakerInternalMap.AbstractStrongKeyEntry<K, V, MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>>
      implements MapMakerInternalMap.WeakValueEntry<K, V, MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>> {
      private volatile MapMakerInternalMap.WeakValueReference<K, V, MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>> valueReference = MapMakerInternalMap.unsetWeakValueReference();

      StrongKeyWeakValueEntry(K var1, int var2, @NullableDecl MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> var3) {
         super((K)var1, var2, var3);
      }

      @Override
      public void clearValue() {
         this.valueReference.clear();
      }

      MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> copy(ReferenceQueue<V> var1, MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> var2) {
         var2 = new MapMakerInternalMap.StrongKeyWeakValueEntry(this.key, this.hash, var2);
         var2.valueReference = this.valueReference.copyFor(var1, var2);
         return var2;
      }

      @Override
      public V getValue() {
         return this.valueReference.get();
      }

      @Override
      public MapMakerInternalMap.WeakValueReference<K, V, MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>> getValueReference() {
         return this.valueReference;
      }

      void setValue(V var1, ReferenceQueue<V> var2) {
         MapMakerInternalMap.WeakValueReference var3 = this.valueReference;
         this.valueReference = new MapMakerInternalMap.WeakValueReferenceImpl<>(var2, (V)var1, this);
         var3.clear();
      }

      static final class Helper<K, V>
         implements MapMakerInternalMap.InternalEntryHelper<K, V, MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>, MapMakerInternalMap.StrongKeyWeakValueSegment<K, V>> {
         private static final MapMakerInternalMap.StrongKeyWeakValueEntry.Helper<?, ?> INSTANCE = new MapMakerInternalMap.StrongKeyWeakValueEntry.Helper();

         static <K, V> MapMakerInternalMap.StrongKeyWeakValueEntry.Helper<K, V> instance() {
            return (MapMakerInternalMap.StrongKeyWeakValueEntry.Helper<K, V>)INSTANCE;
         }

         public MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> copy(
            MapMakerInternalMap.StrongKeyWeakValueSegment<K, V> var1,
            MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> var2,
            @NullableDecl MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> var3
         ) {
            return MapMakerInternalMap.Segment.isCollected(var2) ? null : var2.copy(var1.queueForValues, var3);
         }

         @Override
         public MapMakerInternalMap.Strength keyStrength() {
            return MapMakerInternalMap.Strength.STRONG;
         }

         public MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> newEntry(
            MapMakerInternalMap.StrongKeyWeakValueSegment<K, V> var1, K var2, int var3, @NullableDecl MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> var4
         ) {
            return new MapMakerInternalMap.StrongKeyWeakValueEntry<>((K)var2, var3, var4);
         }

         public MapMakerInternalMap.StrongKeyWeakValueSegment<K, V> newSegment(
            MapMakerInternalMap<K, V, MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>, MapMakerInternalMap.StrongKeyWeakValueSegment<K, V>> var1,
            int var2,
            int var3
         ) {
            return new MapMakerInternalMap.StrongKeyWeakValueSegment<>(var1, var2, var3);
         }

         public void setValue(MapMakerInternalMap.StrongKeyWeakValueSegment<K, V> var1, MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> var2, V var3) {
            var2.setValue(var3, var1.queueForValues);
         }

         @Override
         public MapMakerInternalMap.Strength valueStrength() {
            return MapMakerInternalMap.Strength.WEAK;
         }
      }
   }

   static final class StrongKeyWeakValueSegment<K, V>
      extends MapMakerInternalMap.Segment<K, V, MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>, MapMakerInternalMap.StrongKeyWeakValueSegment<K, V>> {
      private final ReferenceQueue<V> queueForValues = new ReferenceQueue<>();

      StrongKeyWeakValueSegment(
         MapMakerInternalMap<K, V, MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>, MapMakerInternalMap.StrongKeyWeakValueSegment<K, V>> var1,
         int var2,
         int var3
      ) {
         super(var1, var2, var3);
      }

      public MapMakerInternalMap.StrongKeyWeakValueEntry<K, V> castForTesting(MapMakerInternalMap.InternalEntry<K, V, ?> var1) {
         return (MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>)var1;
      }

      @Override
      ReferenceQueue<V> getValueReferenceQueueForTesting() {
         return this.queueForValues;
      }

      @Override
      public MapMakerInternalMap.WeakValueReference<K, V, MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>> getWeakValueReferenceForTesting(
         MapMakerInternalMap.InternalEntry<K, V, ?> var1
      ) {
         return this.castForTesting(var1).getValueReference();
      }

      @Override
      void maybeClearReferenceQueues() {
         this.clearReferenceQueue(this.queueForValues);
      }

      @Override
      void maybeDrainReferenceQueues() {
         this.drainValueReferenceQueue(this.queueForValues);
      }

      @Override
      public MapMakerInternalMap.WeakValueReference<K, V, MapMakerInternalMap.StrongKeyWeakValueEntry<K, V>> newWeakValueReferenceForTesting(
         MapMakerInternalMap.InternalEntry<K, V, ?> var1, V var2
      ) {
         return new MapMakerInternalMap.WeakValueReferenceImpl<>(this.queueForValues, (V)var2, this.castForTesting(var1));
      }

      MapMakerInternalMap.StrongKeyWeakValueSegment<K, V> self() {
         return this;
      }

      @Override
      public void setWeakValueReferenceForTesting(
         MapMakerInternalMap.InternalEntry<K, V, ?> var1,
         MapMakerInternalMap.WeakValueReference<K, V, ? extends MapMakerInternalMap.InternalEntry<K, V, ?>> var2
      ) {
         MapMakerInternalMap.StrongKeyWeakValueEntry var4 = this.castForTesting(var1);
         MapMakerInternalMap.WeakValueReference var3 = var4.valueReference;
         var4.valueReference = var2;
         var3.clear();
      }
   }

   interface StrongValueEntry<K, V, E extends MapMakerInternalMap.InternalEntry<K, V, E>> extends MapMakerInternalMap.InternalEntry<K, V, E> {
   }

   final class ValueIterator extends MapMakerInternalMap<K, V, E, S>.HashIterator<V> {
      ValueIterator(MapMakerInternalMap var1) {
         super(var1);
      }

      @Override
      public V next() {
         return this.nextEntry().getValue();
      }
   }

   final class Values extends AbstractCollection<V> {
      final MapMakerInternalMap this$0;

      Values(MapMakerInternalMap var1) {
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
      public boolean isEmpty() {
         return this.this$0.isEmpty();
      }

      @Override
      public Iterator<V> iterator() {
         return this.this$0.new ValueIterator(this.this$0);
      }

      @Override
      public int size() {
         return this.this$0.size();
      }

      @Override
      public Object[] toArray() {
         return MapMakerInternalMap.toArrayList(this).toArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])MapMakerInternalMap.toArrayList(this).toArray(var1);
      }
   }

   static final class WeakKeyDummyValueEntry<K>
      extends MapMakerInternalMap.AbstractWeakKeyEntry<K, MapMaker.Dummy, MapMakerInternalMap.WeakKeyDummyValueEntry<K>>
      implements MapMakerInternalMap.StrongValueEntry<K, MapMaker.Dummy, MapMakerInternalMap.WeakKeyDummyValueEntry<K>> {
      WeakKeyDummyValueEntry(ReferenceQueue<K> var1, K var2, int var3, @NullableDecl MapMakerInternalMap.WeakKeyDummyValueEntry<K> var4) {
         super(var1, (K)var2, var3, var4);
      }

      MapMakerInternalMap.WeakKeyDummyValueEntry<K> copy(ReferenceQueue<K> var1, MapMakerInternalMap.WeakKeyDummyValueEntry<K> var2) {
         return new MapMakerInternalMap.WeakKeyDummyValueEntry<>(var1, this.getKey(), this.hash, var2);
      }

      public MapMaker.Dummy getValue() {
         return MapMaker.Dummy.VALUE;
      }

      void setValue(MapMaker.Dummy var1) {
      }

      static final class Helper<K>
         implements MapMakerInternalMap.InternalEntryHelper<K, MapMaker.Dummy, MapMakerInternalMap.WeakKeyDummyValueEntry<K>, MapMakerInternalMap.WeakKeyDummyValueSegment<K>> {
         private static final MapMakerInternalMap.WeakKeyDummyValueEntry.Helper<?> INSTANCE = new MapMakerInternalMap.WeakKeyDummyValueEntry.Helper();

         static <K> MapMakerInternalMap.WeakKeyDummyValueEntry.Helper<K> instance() {
            return (MapMakerInternalMap.WeakKeyDummyValueEntry.Helper<K>)INSTANCE;
         }

         public MapMakerInternalMap.WeakKeyDummyValueEntry<K> copy(
            MapMakerInternalMap.WeakKeyDummyValueSegment<K> var1,
            MapMakerInternalMap.WeakKeyDummyValueEntry<K> var2,
            @NullableDecl MapMakerInternalMap.WeakKeyDummyValueEntry<K> var3
         ) {
            return var2.getKey() == null ? null : var2.copy(var1.queueForKeys, var3);
         }

         @Override
         public MapMakerInternalMap.Strength keyStrength() {
            return MapMakerInternalMap.Strength.WEAK;
         }

         public MapMakerInternalMap.WeakKeyDummyValueEntry<K> newEntry(
            MapMakerInternalMap.WeakKeyDummyValueSegment<K> var1, K var2, int var3, @NullableDecl MapMakerInternalMap.WeakKeyDummyValueEntry<K> var4
         ) {
            return new MapMakerInternalMap.WeakKeyDummyValueEntry<>(var1.queueForKeys, (K)var2, var3, var4);
         }

         public MapMakerInternalMap.WeakKeyDummyValueSegment<K> newSegment(
            MapMakerInternalMap<K, MapMaker.Dummy, MapMakerInternalMap.WeakKeyDummyValueEntry<K>, MapMakerInternalMap.WeakKeyDummyValueSegment<K>> var1,
            int var2,
            int var3
         ) {
            return new MapMakerInternalMap.WeakKeyDummyValueSegment<>(var1, var2, var3);
         }

         public void setValue(MapMakerInternalMap.WeakKeyDummyValueSegment<K> var1, MapMakerInternalMap.WeakKeyDummyValueEntry<K> var2, MapMaker.Dummy var3) {
         }

         @Override
         public MapMakerInternalMap.Strength valueStrength() {
            return MapMakerInternalMap.Strength.STRONG;
         }
      }
   }

   static final class WeakKeyDummyValueSegment<K>
      extends MapMakerInternalMap.Segment<K, MapMaker.Dummy, MapMakerInternalMap.WeakKeyDummyValueEntry<K>, MapMakerInternalMap.WeakKeyDummyValueSegment<K>> {
      private final ReferenceQueue<K> queueForKeys = new ReferenceQueue<>();

      WeakKeyDummyValueSegment(
         MapMakerInternalMap<K, MapMaker.Dummy, MapMakerInternalMap.WeakKeyDummyValueEntry<K>, MapMakerInternalMap.WeakKeyDummyValueSegment<K>> var1,
         int var2,
         int var3
      ) {
         super(var1, var2, var3);
      }

      public MapMakerInternalMap.WeakKeyDummyValueEntry<K> castForTesting(MapMakerInternalMap.InternalEntry<K, MapMaker.Dummy, ?> var1) {
         return (MapMakerInternalMap.WeakKeyDummyValueEntry<K>)var1;
      }

      @Override
      ReferenceQueue<K> getKeyReferenceQueueForTesting() {
         return this.queueForKeys;
      }

      @Override
      void maybeClearReferenceQueues() {
         this.clearReferenceQueue(this.queueForKeys);
      }

      @Override
      void maybeDrainReferenceQueues() {
         this.drainKeyReferenceQueue(this.queueForKeys);
      }

      MapMakerInternalMap.WeakKeyDummyValueSegment<K> self() {
         return this;
      }
   }

   static final class WeakKeyStrongValueEntry<K, V>
      extends MapMakerInternalMap.AbstractWeakKeyEntry<K, V, MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>>
      implements MapMakerInternalMap.StrongValueEntry<K, V, MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>> {
      @NullableDecl
      private volatile V value = (V)null;

      WeakKeyStrongValueEntry(ReferenceQueue<K> var1, K var2, int var3, @NullableDecl MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> var4) {
         super(var1, (K)var2, var3, var4);
      }

      MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> copy(ReferenceQueue<K> var1, MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> var2) {
         MapMakerInternalMap.WeakKeyStrongValueEntry var3 = new MapMakerInternalMap.WeakKeyStrongValueEntry(var1, this.getKey(), this.hash, var2);
         var3.setValue(this.value);
         return var3;
      }

      @NullableDecl
      @Override
      public V getValue() {
         return this.value;
      }

      void setValue(V var1) {
         this.value = (V)var1;
      }

      static final class Helper<K, V>
         implements MapMakerInternalMap.InternalEntryHelper<K, V, MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>, MapMakerInternalMap.WeakKeyStrongValueSegment<K, V>> {
         private static final MapMakerInternalMap.WeakKeyStrongValueEntry.Helper<?, ?> INSTANCE = new MapMakerInternalMap.WeakKeyStrongValueEntry.Helper();

         static <K, V> MapMakerInternalMap.WeakKeyStrongValueEntry.Helper<K, V> instance() {
            return (MapMakerInternalMap.WeakKeyStrongValueEntry.Helper<K, V>)INSTANCE;
         }

         public MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> copy(
            MapMakerInternalMap.WeakKeyStrongValueSegment<K, V> var1,
            MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> var2,
            @NullableDecl MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> var3
         ) {
            return var2.getKey() == null ? null : var2.copy(var1.queueForKeys, var3);
         }

         @Override
         public MapMakerInternalMap.Strength keyStrength() {
            return MapMakerInternalMap.Strength.WEAK;
         }

         public MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> newEntry(
            MapMakerInternalMap.WeakKeyStrongValueSegment<K, V> var1, K var2, int var3, @NullableDecl MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> var4
         ) {
            return new MapMakerInternalMap.WeakKeyStrongValueEntry<>(var1.queueForKeys, (K)var2, var3, var4);
         }

         public MapMakerInternalMap.WeakKeyStrongValueSegment<K, V> newSegment(
            MapMakerInternalMap<K, V, MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>, MapMakerInternalMap.WeakKeyStrongValueSegment<K, V>> var1,
            int var2,
            int var3
         ) {
            return new MapMakerInternalMap.WeakKeyStrongValueSegment<>(var1, var2, var3);
         }

         public void setValue(MapMakerInternalMap.WeakKeyStrongValueSegment<K, V> var1, MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> var2, V var3) {
            var2.setValue(var3);
         }

         @Override
         public MapMakerInternalMap.Strength valueStrength() {
            return MapMakerInternalMap.Strength.STRONG;
         }
      }
   }

   static final class WeakKeyStrongValueSegment<K, V>
      extends MapMakerInternalMap.Segment<K, V, MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>, MapMakerInternalMap.WeakKeyStrongValueSegment<K, V>> {
      private final ReferenceQueue<K> queueForKeys = new ReferenceQueue<>();

      WeakKeyStrongValueSegment(
         MapMakerInternalMap<K, V, MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>, MapMakerInternalMap.WeakKeyStrongValueSegment<K, V>> var1,
         int var2,
         int var3
      ) {
         super(var1, var2, var3);
      }

      public MapMakerInternalMap.WeakKeyStrongValueEntry<K, V> castForTesting(MapMakerInternalMap.InternalEntry<K, V, ?> var1) {
         return (MapMakerInternalMap.WeakKeyStrongValueEntry<K, V>)var1;
      }

      @Override
      ReferenceQueue<K> getKeyReferenceQueueForTesting() {
         return this.queueForKeys;
      }

      @Override
      void maybeClearReferenceQueues() {
         this.clearReferenceQueue(this.queueForKeys);
      }

      @Override
      void maybeDrainReferenceQueues() {
         this.drainKeyReferenceQueue(this.queueForKeys);
      }

      MapMakerInternalMap.WeakKeyStrongValueSegment<K, V> self() {
         return this;
      }
   }

   static final class WeakKeyWeakValueEntry<K, V>
      extends MapMakerInternalMap.AbstractWeakKeyEntry<K, V, MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>>
      implements MapMakerInternalMap.WeakValueEntry<K, V, MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>> {
      private volatile MapMakerInternalMap.WeakValueReference<K, V, MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>> valueReference = MapMakerInternalMap.unsetWeakValueReference();

      WeakKeyWeakValueEntry(ReferenceQueue<K> var1, K var2, int var3, @NullableDecl MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> var4) {
         super(var1, (K)var2, var3, var4);
      }

      @Override
      public void clearValue() {
         this.valueReference.clear();
      }

      MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> copy(ReferenceQueue<K> var1, ReferenceQueue<V> var2, MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> var3) {
         MapMakerInternalMap.WeakKeyWeakValueEntry var4 = new MapMakerInternalMap.WeakKeyWeakValueEntry(var1, this.getKey(), this.hash, var3);
         var4.valueReference = this.valueReference.copyFor(var2, var4);
         return var4;
      }

      @Override
      public V getValue() {
         return this.valueReference.get();
      }

      @Override
      public MapMakerInternalMap.WeakValueReference<K, V, MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>> getValueReference() {
         return this.valueReference;
      }

      void setValue(V var1, ReferenceQueue<V> var2) {
         MapMakerInternalMap.WeakValueReference var3 = this.valueReference;
         this.valueReference = new MapMakerInternalMap.WeakValueReferenceImpl<>(var2, (V)var1, this);
         var3.clear();
      }

      static final class Helper<K, V>
         implements MapMakerInternalMap.InternalEntryHelper<K, V, MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>, MapMakerInternalMap.WeakKeyWeakValueSegment<K, V>> {
         private static final MapMakerInternalMap.WeakKeyWeakValueEntry.Helper<?, ?> INSTANCE = new MapMakerInternalMap.WeakKeyWeakValueEntry.Helper();

         static <K, V> MapMakerInternalMap.WeakKeyWeakValueEntry.Helper<K, V> instance() {
            return (MapMakerInternalMap.WeakKeyWeakValueEntry.Helper<K, V>)INSTANCE;
         }

         public MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> copy(
            MapMakerInternalMap.WeakKeyWeakValueSegment<K, V> var1,
            MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> var2,
            @NullableDecl MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> var3
         ) {
            if (var2.getKey() == null) {
               return null;
            } else {
               return MapMakerInternalMap.Segment.isCollected(var2) ? null : var2.copy(var1.queueForKeys, var1.queueForValues, var3);
            }
         }

         @Override
         public MapMakerInternalMap.Strength keyStrength() {
            return MapMakerInternalMap.Strength.WEAK;
         }

         public MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> newEntry(
            MapMakerInternalMap.WeakKeyWeakValueSegment<K, V> var1, K var2, int var3, @NullableDecl MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> var4
         ) {
            return new MapMakerInternalMap.WeakKeyWeakValueEntry<>(var1.queueForKeys, (K)var2, var3, var4);
         }

         public MapMakerInternalMap.WeakKeyWeakValueSegment<K, V> newSegment(
            MapMakerInternalMap<K, V, MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>, MapMakerInternalMap.WeakKeyWeakValueSegment<K, V>> var1,
            int var2,
            int var3
         ) {
            return new MapMakerInternalMap.WeakKeyWeakValueSegment<>(var1, var2, var3);
         }

         public void setValue(MapMakerInternalMap.WeakKeyWeakValueSegment<K, V> var1, MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> var2, V var3) {
            var2.setValue(var3, var1.queueForValues);
         }

         @Override
         public MapMakerInternalMap.Strength valueStrength() {
            return MapMakerInternalMap.Strength.WEAK;
         }
      }
   }

   static final class WeakKeyWeakValueSegment<K, V>
      extends MapMakerInternalMap.Segment<K, V, MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>, MapMakerInternalMap.WeakKeyWeakValueSegment<K, V>> {
      private final ReferenceQueue<K> queueForKeys = new ReferenceQueue<>();
      private final ReferenceQueue<V> queueForValues = new ReferenceQueue<>();

      WeakKeyWeakValueSegment(
         MapMakerInternalMap<K, V, MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>, MapMakerInternalMap.WeakKeyWeakValueSegment<K, V>> var1, int var2, int var3
      ) {
         super(var1, var2, var3);
      }

      public MapMakerInternalMap.WeakKeyWeakValueEntry<K, V> castForTesting(MapMakerInternalMap.InternalEntry<K, V, ?> var1) {
         return (MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>)var1;
      }

      @Override
      ReferenceQueue<K> getKeyReferenceQueueForTesting() {
         return this.queueForKeys;
      }

      @Override
      ReferenceQueue<V> getValueReferenceQueueForTesting() {
         return this.queueForValues;
      }

      @Override
      public MapMakerInternalMap.WeakValueReference<K, V, MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>> getWeakValueReferenceForTesting(
         MapMakerInternalMap.InternalEntry<K, V, ?> var1
      ) {
         return this.castForTesting(var1).getValueReference();
      }

      @Override
      void maybeClearReferenceQueues() {
         this.clearReferenceQueue(this.queueForKeys);
      }

      @Override
      void maybeDrainReferenceQueues() {
         this.drainKeyReferenceQueue(this.queueForKeys);
         this.drainValueReferenceQueue(this.queueForValues);
      }

      @Override
      public MapMakerInternalMap.WeakValueReference<K, V, MapMakerInternalMap.WeakKeyWeakValueEntry<K, V>> newWeakValueReferenceForTesting(
         MapMakerInternalMap.InternalEntry<K, V, ?> var1, V var2
      ) {
         return new MapMakerInternalMap.WeakValueReferenceImpl<>(this.queueForValues, (V)var2, this.castForTesting(var1));
      }

      MapMakerInternalMap.WeakKeyWeakValueSegment<K, V> self() {
         return this;
      }

      @Override
      public void setWeakValueReferenceForTesting(
         MapMakerInternalMap.InternalEntry<K, V, ?> var1,
         MapMakerInternalMap.WeakValueReference<K, V, ? extends MapMakerInternalMap.InternalEntry<K, V, ?>> var2
      ) {
         MapMakerInternalMap.WeakKeyWeakValueEntry var3 = this.castForTesting(var1);
         MapMakerInternalMap.WeakValueReference var4 = var3.valueReference;
         var3.valueReference = var2;
         var4.clear();
      }
   }

   interface WeakValueEntry<K, V, E extends MapMakerInternalMap.InternalEntry<K, V, E>> extends MapMakerInternalMap.InternalEntry<K, V, E> {
      void clearValue();

      MapMakerInternalMap.WeakValueReference<K, V, E> getValueReference();
   }

   interface WeakValueReference<K, V, E extends MapMakerInternalMap.InternalEntry<K, V, E>> {
      void clear();

      MapMakerInternalMap.WeakValueReference<K, V, E> copyFor(ReferenceQueue<V> var1, E var2);

      @NullableDecl
      V get();

      E getEntry();
   }

   static final class WeakValueReferenceImpl<K, V, E extends MapMakerInternalMap.InternalEntry<K, V, E>>
      extends WeakReference<V>
      implements MapMakerInternalMap.WeakValueReference<K, V, E> {
      final E entry;

      WeakValueReferenceImpl(ReferenceQueue<V> var1, V var2, E var3) {
         super((V)var2, var1);
         this.entry = (E)var3;
      }

      @Override
      public MapMakerInternalMap.WeakValueReference<K, V, E> copyFor(ReferenceQueue<V> var1, E var2) {
         return new MapMakerInternalMap.WeakValueReferenceImpl<>(var1, this.get(), (E)var2);
      }

      @Override
      public E getEntry() {
         return this.entry;
      }
   }

   final class WriteThroughEntry extends AbstractMapEntry<K, V> {
      final K key;
      final MapMakerInternalMap this$0;
      V value;

      WriteThroughEntry(K var1, V var2, Object var3) {
         this.this$0 = var1;
         this.key = (K)var2;
         this.value = (V)var3;
      }

      @Override
      public boolean equals(@NullableDecl Object var1) {
         boolean var4 = var1 instanceof Entry;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.key.equals(var1.getKey())) {
               var2 = var3;
               if (this.value.equals(var1.getValue())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public K getKey() {
         return this.key;
      }

      @Override
      public V getValue() {
         return this.value;
      }

      @Override
      public int hashCode() {
         return this.key.hashCode() ^ this.value.hashCode();
      }

      @Override
      public V setValue(V var1) {
         Object var2 = this.this$0.put(this.key, var1);
         this.value = (V)var1;
         return (V)var2;
      }
   }
}
