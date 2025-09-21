package com.google.common.cache;

import com.google.common.base.Equivalence;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Ticker;
import com.google.common.collect.AbstractSequentialIterator;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import com.google.common.primitives.Ints;
import com.google.common.util.concurrent.ExecutionError;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import com.google.common.util.concurrent.UncheckedExecutionException;
import com.google.common.util.concurrent.Uninterruptibles;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.AbstractQueue;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

class LocalCache<K, V> extends AbstractMap<K, V> implements ConcurrentMap<K, V> {
   static final int CONTAINS_VALUE_RETRIES = 3;
   static final Queue<?> DISCARDING_QUEUE = new AbstractQueue<Object>() {
      @Override
      public Iterator<Object> iterator() {
         return ImmutableSet.<Object>of().iterator();
      }

      @Override
      public boolean offer(Object var1) {
         return true;
      }

      @Override
      public Object peek() {
         return null;
      }

      @Override
      public Object poll() {
         return null;
      }

      @Override
      public int size() {
         return 0;
      }
   };
   static final int DRAIN_MAX = 16;
   static final int DRAIN_THRESHOLD = 63;
   static final int MAXIMUM_CAPACITY = 1073741824;
   static final int MAX_SEGMENTS = 65536;
   static final LocalCache.ValueReference<Object, Object> UNSET = new LocalCache.ValueReference<Object, Object>() {
      @Override
      public LocalCache.ValueReference<Object, Object> copyFor(ReferenceQueue<Object> var1, @NullableDecl Object var2, ReferenceEntry<Object, Object> var3) {
         return this;
      }

      @Override
      public Object get() {
         return null;
      }

      @Override
      public ReferenceEntry<Object, Object> getEntry() {
         return null;
      }

      @Override
      public int getWeight() {
         return 0;
      }

      @Override
      public boolean isActive() {
         return false;
      }

      @Override
      public boolean isLoading() {
         return false;
      }

      @Override
      public void notifyNewValue(Object var1) {
      }

      @Override
      public Object waitForValue() {
         return null;
      }
   };
   static final Logger logger = Logger.getLogger(LocalCache.class.getName());
   final int concurrencyLevel;
   @NullableDecl
   final CacheLoader<? super K, V> defaultLoader;
   final LocalCache.EntryFactory entryFactory;
   @NullableDecl
   Set<Entry<K, V>> entrySet;
   final long expireAfterAccessNanos;
   final long expireAfterWriteNanos;
   final AbstractCache.StatsCounter globalStatsCounter;
   final Equivalence<Object> keyEquivalence;
   @NullableDecl
   Set<K> keySet;
   final LocalCache.Strength keyStrength;
   final long maxWeight;
   final long refreshNanos;
   final RemovalListener<K, V> removalListener;
   final Queue<RemovalNotification<K, V>> removalNotificationQueue;
   final int segmentMask;
   final int segmentShift;
   final LocalCache.Segment<K, V>[] segments;
   final Ticker ticker;
   final Equivalence<Object> valueEquivalence;
   final LocalCache.Strength valueStrength;
   @NullableDecl
   Collection<V> values;
   final Weigher<K, V> weigher;

   LocalCache(CacheBuilder<? super K, ? super V> var1, @NullableDecl CacheLoader<? super K, V> var2) {
      this.concurrencyLevel = Math.min(var1.getConcurrencyLevel(), 65536);
      LocalCache.Strength var20 = var1.getKeyStrength();
      this.keyStrength = var20;
      this.valueStrength = var1.getValueStrength();
      this.keyEquivalence = var1.getKeyEquivalence();
      this.valueEquivalence = var1.getValueEquivalence();
      long var11 = var1.getMaximumWeight();
      this.maxWeight = var11;
      this.weigher = var1.getWeigher();
      this.expireAfterAccessNanos = var1.getExpireAfterAccessNanos();
      this.expireAfterWriteNanos = var1.getExpireAfterWriteNanos();
      this.refreshNanos = var1.getRefreshNanos();
      RemovalListener var19 = var1.getRemovalListener();
      this.removalListener = var19;
      if (var19 == CacheBuilder.NullListener.INSTANCE) {
         var19 = discardingQueue();
      } else {
         var19 = new ConcurrentLinkedQueue();
      }

      this.removalNotificationQueue = var19;
      this.ticker = var1.getTicker(this.recordsTime());
      this.entryFactory = LocalCache.EntryFactory.getFactory(var20, this.usesAccessEntries(), this.usesWriteEntries());
      this.globalStatsCounter = var1.getStatsCounterSupplier().get();
      this.defaultLoader = var2;
      int var4 = Math.min(var1.getInitialCapacity(), 1073741824);
      int var3 = var4;
      if (this.evictsBySize()) {
         var3 = var4;
         if (!this.customWeigher()) {
            var3 = (int)Math.min((long)var4, var11);
         }
      }

      byte var8 = 0;
      byte var7 = 0;
      byte var9 = 1;
      byte var25 = 1;

      int var5;
      for (var5 = 0; var25 < this.concurrencyLevel && (!this.evictsBySize() || (long)(var25 * 20) <= this.maxWeight); var25 <<= 1) {
         var5++;
      }

      this.segmentShift = 32 - var5;
      this.segmentMask = var25 - 1;
      this.segments = this.newSegmentArray(var25);
      int var10 = var3 / var25;
      byte var26 = var9;
      int var6 = var10;
      if (var10 * var25 < var3) {
         var6 = var10 + 1;
         var26 = var9;
      }

      while (var26 < var6) {
         var26 <<= 1;
      }

      var3 = var8;
      if (this.evictsBySize()) {
         long var17 = this.maxWeight;
         long var15 = (long)var25;
         var11 = var17 / var15 + 1L;
         var3 = var7;

         while (true) {
            LocalCache.Segment[] var22 = this.segments;
            if (var3 >= var22.length) {
               break;
            }

            long var13 = var11;
            if ((long)var3 == var17 % var15) {
               var13 = var11 - 1L;
            }

            var22[var3] = this.createSegment(var26, var13, var1.getStatsCounterSupplier().get());
            var3++;
            var11 = var13;
         }
      } else {
         while (true) {
            LocalCache.Segment[] var21 = this.segments;
            if (var3 >= var21.length) {
               break;
            }

            var21[var3] = this.createSegment(var26, -1L, var1.getStatsCounterSupplier().get());
            var3++;
         }
      }
   }

   static <K, V> void connectAccessOrder(ReferenceEntry<K, V> var0, ReferenceEntry<K, V> var1) {
      var0.setNextInAccessQueue(var1);
      var1.setPreviousInAccessQueue(var0);
   }

   static <K, V> void connectWriteOrder(ReferenceEntry<K, V> var0, ReferenceEntry<K, V> var1) {
      var0.setNextInWriteQueue(var1);
      var1.setPreviousInWriteQueue(var0);
   }

   static <E> Queue<E> discardingQueue() {
      return (Queue<E>)DISCARDING_QUEUE;
   }

   static <K, V> ReferenceEntry<K, V> nullEntry() {
      return LocalCache.NullEntry.INSTANCE;
   }

   static <K, V> void nullifyAccessOrder(ReferenceEntry<K, V> var0) {
      ReferenceEntry var1 = nullEntry();
      var0.setNextInAccessQueue(var1);
      var0.setPreviousInAccessQueue(var1);
   }

   static <K, V> void nullifyWriteOrder(ReferenceEntry<K, V> var0) {
      ReferenceEntry var1 = nullEntry();
      var0.setNextInWriteQueue(var1);
      var0.setPreviousInWriteQueue(var1);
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

   static <K, V> LocalCache.ValueReference<K, V> unset() {
      return (LocalCache.ValueReference<K, V>)UNSET;
   }

   public void cleanUp() {
      LocalCache.Segment[] var3 = this.segments;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].cleanUp();
      }
   }

   @Override
   public void clear() {
      LocalCache.Segment[] var3 = this.segments;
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
         long var6 = this.ticker.read();
         LocalCache.Segment[] var12 = this.segments;
         long var10 = -1L;
         int var2 = 0;

         while (var2 < 3) {
            long var8 = 0L;

            for (LocalCache.Segment var14 : var12) {
               int var4 = var14.count;
               AtomicReferenceArray var15 = var14.table;

               for (int var17 = 0; var17 < var15.length(); var17++) {
                  for (ReferenceEntry var13 = (ReferenceEntry)var15.get(var17); var13 != null; var13 = var13.getNext()) {
                     Object var16 = var14.getLiveValue(var13, var6);
                     if (var16 != null && this.valueEquivalence.equivalent(var1, var16)) {
                        return true;
                     }
                  }
               }

               var8 += (long)var14.modCount;
            }

            if (var8 == var10) {
               break;
            }

            var2++;
            var10 = var8;
         }

         return false;
      }
   }

   ReferenceEntry<K, V> copyEntry(ReferenceEntry<K, V> var1, ReferenceEntry<K, V> var2) {
      return this.segmentFor(var1.getHash()).copyEntry(var1, var2);
   }

   LocalCache.Segment<K, V> createSegment(int var1, long var2, AbstractCache.StatsCounter var4) {
      return new LocalCache.Segment<>(this, var1, var2, var4);
   }

   boolean customWeigher() {
      boolean var1;
      if (this.weigher != CacheBuilder.OneWeigher.INSTANCE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Set<Entry<K, V>> entrySet() {
      Object var1 = this.entrySet;
      if (var1 == null) {
         var1 = new LocalCache.EntrySet(this);
         this.entrySet = (Set<Entry<K, V>>)var1;
      }

      return (Set<Entry<K, V>>)var1;
   }

   boolean evictsBySize() {
      boolean var1;
      if (this.maxWeight >= 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   boolean expires() {
      boolean var1;
      if (!this.expiresAfterWrite() && !this.expiresAfterAccess()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   boolean expiresAfterAccess() {
      boolean var1;
      if (this.expireAfterAccessNanos > 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   boolean expiresAfterWrite() {
      boolean var1;
      if (this.expireAfterWriteNanos > 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @NullableDecl
   @Override
   public V get(@NullableDecl Object var1) {
      if (var1 == null) {
         return null;
      } else {
         int var2 = this.hash(var1);
         return this.segmentFor(var2).get(var1, var2);
      }
   }

   V get(K var1, CacheLoader<? super K, V> var2) throws ExecutionException {
      int var3 = this.hash(Preconditions.checkNotNull(var1));
      return this.segmentFor(var3).get((K)var1, var3, var2);
   }

   ImmutableMap<K, V> getAll(Iterable<? extends K> param1) throws ExecutionException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: invokestatic com/google/common/collect/Maps.newLinkedHashMap ()Ljava/util/LinkedHashMap;
      // 003: astore 7
      // 005: invokestatic com/google/common/collect/Sets.newLinkedHashSet ()Ljava/util/LinkedHashSet;
      // 008: astore 8
      // 00a: aload 1
      // 00b: invokeinterface java/lang/Iterable.iterator ()Ljava/util/Iterator; 1
      // 010: astore 10
      // 012: bipush 0
      // 013: istore 5
      // 015: bipush 0
      // 016: istore 2
      // 017: aload 10
      // 019: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 01e: ifeq 060
      // 021: aload 10
      // 023: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 028: astore 1
      // 029: aload 0
      // 02a: aload 1
      // 02b: invokevirtual com/google/common/cache/LocalCache.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 02e: astore 9
      // 030: aload 7
      // 032: aload 1
      // 033: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
      // 038: ifne 017
      // 03b: aload 7
      // 03d: aload 1
      // 03e: aload 9
      // 040: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 045: pop
      // 046: aload 9
      // 048: ifnonnull 05a
      // 04b: iinc 2 1
      // 04e: aload 8
      // 050: aload 1
      // 051: invokeinterface java/util/Set.add (Ljava/lang/Object;)Z 2
      // 056: pop
      // 057: goto 017
      // 05a: iinc 5 1
      // 05d: goto 017
      // 060: iload 2
      // 061: istore 3
      // 062: aload 8
      // 064: invokeinterface java/util/Set.isEmpty ()Z 1
      // 069: istore 6
      // 06b: iload 2
      // 06c: istore 4
      // 06e: iload 6
      // 070: ifne 156
      // 073: iload 2
      // 074: istore 3
      // 075: aload 0
      // 076: aload 8
      // 078: aload 0
      // 079: getfield com/google/common/cache/LocalCache.defaultLoader Lcom/google/common/cache/CacheLoader;
      // 07c: invokevirtual com/google/common/cache/LocalCache.loadAll (Ljava/util/Set;Lcom/google/common/cache/CacheLoader;)Ljava/util/Map;
      // 07f: astore 9
      // 081: iload 2
      // 082: istore 3
      // 083: aload 8
      // 085: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 08a: astore 10
      // 08c: iload 2
      // 08d: istore 4
      // 08f: iload 2
      // 090: istore 3
      // 091: aload 10
      // 093: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 098: ifeq 156
      // 09b: iload 2
      // 09c: istore 3
      // 09d: aload 10
      // 09f: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 0a4: astore 1
      // 0a5: iload 2
      // 0a6: istore 3
      // 0a7: aload 9
      // 0a9: aload 1
      // 0aa: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 0af: astore 11
      // 0b1: aload 11
      // 0b3: ifnull 0c6
      // 0b6: iload 2
      // 0b7: istore 3
      // 0b8: aload 7
      // 0ba: aload 1
      // 0bb: aload 11
      // 0bd: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 0c2: pop
      // 0c3: goto 08c
      // 0c6: iload 2
      // 0c7: istore 3
      // 0c8: new com/google/common/cache/CacheLoader$InvalidCacheLoadException
      // 0cb: astore 9
      // 0cd: iload 2
      // 0ce: istore 3
      // 0cf: aload 1
      // 0d0: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0d3: astore 1
      // 0d4: iload 2
      // 0d5: istore 3
      // 0d6: aload 1
      // 0d7: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0da: invokevirtual java/lang/String.length ()I
      // 0dd: istore 4
      // 0df: iload 2
      // 0e0: istore 3
      // 0e1: new java/lang/StringBuilder
      // 0e4: astore 10
      // 0e6: iload 2
      // 0e7: istore 3
      // 0e8: aload 10
      // 0ea: iload 4
      // 0ec: bipush 37
      // 0ee: iadd
      // 0ef: invokespecial java/lang/StringBuilder.<init> (I)V
      // 0f2: iload 2
      // 0f3: istore 3
      // 0f4: aload 10
      // 0f6: ldc_w "loadAll failed to return a value for "
      // 0f9: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 0fc: pop
      // 0fd: iload 2
      // 0fe: istore 3
      // 0ff: aload 10
      // 101: aload 1
      // 102: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 105: pop
      // 106: iload 2
      // 107: istore 3
      // 108: aload 9
      // 10a: aload 10
      // 10c: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 10f: invokespecial com/google/common/cache/CacheLoader$InvalidCacheLoadException.<init> (Ljava/lang/String;)V
      // 112: iload 2
      // 113: istore 3
      // 114: aload 9
      // 116: athrow
      // 117: astore 1
      // 118: iload 2
      // 119: istore 3
      // 11a: aload 8
      // 11c: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 121: astore 8
      // 123: iload 2
      // 124: istore 4
      // 126: iload 2
      // 127: istore 3
      // 128: aload 8
      // 12a: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 12f: ifeq 156
      // 132: iload 2
      // 133: istore 3
      // 134: aload 8
      // 136: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 13b: astore 1
      // 13c: iinc 2 -1
      // 13f: iload 2
      // 140: istore 3
      // 141: aload 7
      // 143: aload 1
      // 144: aload 0
      // 145: aload 1
      // 146: aload 0
      // 147: getfield com/google/common/cache/LocalCache.defaultLoader Lcom/google/common/cache/CacheLoader;
      // 14a: invokevirtual com/google/common/cache/LocalCache.get (Ljava/lang/Object;Lcom/google/common/cache/CacheLoader;)Ljava/lang/Object;
      // 14d: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 152: pop
      // 153: goto 123
      // 156: iload 4
      // 158: istore 3
      // 159: aload 7
      // 15b: invokestatic com/google/common/collect/ImmutableMap.copyOf (Ljava/util/Map;)Lcom/google/common/collect/ImmutableMap;
      // 15e: astore 1
      // 15f: aload 0
      // 160: getfield com/google/common/cache/LocalCache.globalStatsCounter Lcom/google/common/cache/AbstractCache$StatsCounter;
      // 163: iload 5
      // 165: invokeinterface com/google/common/cache/AbstractCache$StatsCounter.recordHits (I)V 2
      // 16a: aload 0
      // 16b: getfield com/google/common/cache/LocalCache.globalStatsCounter Lcom/google/common/cache/AbstractCache$StatsCounter;
      // 16e: iload 4
      // 170: invokeinterface com/google/common/cache/AbstractCache$StatsCounter.recordMisses (I)V 2
      // 175: aload 1
      // 176: areturn
      // 177: astore 1
      // 178: aload 0
      // 179: getfield com/google/common/cache/LocalCache.globalStatsCounter Lcom/google/common/cache/AbstractCache$StatsCounter;
      // 17c: iload 5
      // 17e: invokeinterface com/google/common/cache/AbstractCache$StatsCounter.recordHits (I)V 2
      // 183: aload 0
      // 184: getfield com/google/common/cache/LocalCache.globalStatsCounter Lcom/google/common/cache/AbstractCache$StatsCounter;
      // 187: iload 3
      // 188: invokeinterface com/google/common/cache/AbstractCache$StatsCounter.recordMisses (I)V 2
      // 18d: aload 1
      // 18e: athrow
   }

   ImmutableMap<K, V> getAllPresent(Iterable<?> var1) {
      LinkedHashMap var4 = Maps.newLinkedHashMap();
      Iterator var6 = var1.iterator();
      int var3 = 0;
      int var2 = 0;

      while (var6.hasNext()) {
         Object var5 = var6.next();
         Object var7 = this.get(var5);
         if (var7 == null) {
            var2++;
         } else {
            var4.put(var5, var7);
            var3++;
         }
      }

      this.globalStatsCounter.recordHits(var3);
      this.globalStatsCounter.recordMisses(var2);
      return ImmutableMap.copyOf(var4);
   }

   ReferenceEntry<K, V> getEntry(@NullableDecl Object var1) {
      if (var1 == null) {
         return null;
      } else {
         int var2 = this.hash(var1);
         return this.segmentFor(var2).getEntry(var1, var2);
      }
   }

   @NullableDecl
   public V getIfPresent(Object var1) {
      int var2 = this.hash(Preconditions.checkNotNull(var1));
      var1 = this.segmentFor(var2).get(var1, var2);
      if (var1 == null) {
         this.globalStatsCounter.recordMisses(1);
      } else {
         this.globalStatsCounter.recordHits(1);
      }

      return (V)var1;
   }

   @NullableDecl
   V getLiveValue(ReferenceEntry<K, V> var1, long var2) {
      if (var1.getKey() == null) {
         return null;
      } else {
         Object var4 = var1.getValueReference().get();
         if (var4 == null) {
            return null;
         } else {
            return (V)(this.isExpired(var1, var2) ? null : var4);
         }
      }
   }

   @NullableDecl
   @Override
   public V getOrDefault(@NullableDecl Object var1, @NullableDecl V var2) {
      var1 = this.get(var1);
      if (var1 != null) {
         var2 = var1;
      }

      return (V)var2;
   }

   V getOrLoad(K var1) throws ExecutionException {
      return this.get((K)var1, this.defaultLoader);
   }

   int hash(@NullableDecl Object var1) {
      return rehash(this.keyEquivalence.hash(var1));
   }

   void invalidateAll(Iterable<?> var1) {
      Iterator var2 = var1.iterator();

      while (var2.hasNext()) {
         this.remove(var2.next());
      }
   }

   @Override
   public boolean isEmpty() {
      LocalCache.Segment[] var5 = this.segments;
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

   boolean isExpired(ReferenceEntry<K, V> var1, long var2) {
      Preconditions.checkNotNull(var1);
      return this.expiresAfterAccess() && var2 - var1.getAccessTime() >= this.expireAfterAccessNanos
         ? true
         : this.expiresAfterWrite() && var2 - var1.getWriteTime() >= this.expireAfterWriteNanos;
   }

   boolean isLive(ReferenceEntry<K, V> var1, long var2) {
      boolean var4;
      if (this.segmentFor(var1.getHash()).getLiveValue(var1, var2) != null) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   @Override
   public Set<K> keySet() {
      Object var1 = this.keySet;
      if (var1 == null) {
         var1 = new LocalCache.KeySet(this);
         this.keySet = (Set<K>)var1;
      }

      return (Set<K>)var1;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @NullableDecl
   Map<K, V> loadAll(Set<? extends K> var1, CacheLoader<? super K, V> var2) throws ExecutionException {
      Preconditions.checkNotNull(var2);
      Preconditions.checkNotNull(var1);
      Stopwatch var5 = Stopwatch.createStarted();
      boolean var4 = true;
      boolean var3 = false;
      boolean var23 = false /* VF: Semaphore variable */;

      Map var6;
      label137: {
         try {
            var23 = true;
            var6 = var2.loadAll(var1);
            var23 = false;
            break label137;
         } catch (CacheLoader.UnsupportedLoadingOperationException var25) {
            var34 = var25;
            var23 = false;
         } catch (InterruptedException var26) {
            Thread.currentThread().interrupt();
            ExecutionException var38 = new ExecutionException(var26);
            throw var38;
         } catch (RuntimeException var27) {
            UncheckedExecutionException var33 = new UncheckedExecutionException(var27);
            throw var33;
         } catch (Exception var28) {
            ExecutionException var32 = new ExecutionException(var28);
            throw var32;
         } catch (Error var29) {
            ExecutionError var31 = new ExecutionError(var29);
            throw var31;
         } finally {
            if (var23) {
               var3 = false;
               if (!var3) {
                  this.globalStatsCounter.recordLoadException(var5.elapsed(TimeUnit.NANOSECONDS));
               }
            }
         }

         try {
            throw var34;
         } finally {
            ;
         }
      }

      if (var6 == null) {
         this.globalStatsCounter.recordLoadException(var5.elapsed(TimeUnit.NANOSECONDS));
         String var40 = String.valueOf(var2);
         StringBuilder var37 = new StringBuilder(String.valueOf(var40).length() + 31);
         var37.append(var40);
         var37.append(" returned null map from loadAll");
         throw new CacheLoader.InvalidCacheLoadException(var37.toString());
      } else {
         var5.stop();

         for (Entry var8 : var6.entrySet()) {
            Object var35 = var8.getKey();
            Object var42 = var8.getValue();
            if (var35 != null && var42 != null) {
               this.put((K)var35, (V)var42);
            } else {
               var3 = true;
            }
         }

         if (!var3) {
            this.globalStatsCounter.recordLoadSuccess(var5.elapsed(TimeUnit.NANOSECONDS));
            return var6;
         } else {
            this.globalStatsCounter.recordLoadException(var5.elapsed(TimeUnit.NANOSECONDS));
            String var36 = String.valueOf(var2);
            StringBuilder var39 = new StringBuilder(String.valueOf(var36).length() + 42);
            var39.append(var36);
            var39.append(" returned null keys or values from loadAll");
            throw new CacheLoader.InvalidCacheLoadException(var39.toString());
         }
      }
   }

   long longSize() {
      LocalCache.Segment[] var4 = this.segments;
      long var2 = 0L;

      for (int var1 = 0; var1 < var4.length; var1++) {
         var2 += (long)Math.max(0, var4[var1].count);
      }

      return var2;
   }

   ReferenceEntry<K, V> newEntry(K var1, int var2, @NullableDecl ReferenceEntry<K, V> var3) {
      LocalCache.Segment var4 = this.segmentFor(var2);
      var4.lock();

      try {
         var1 = var4.newEntry(var1, var2, var3);
      } finally {
         var4.unlock();
      }

      return var1;
   }

   final LocalCache.Segment<K, V>[] newSegmentArray(int var1) {
      return new LocalCache.Segment[var1];
   }

   LocalCache.ValueReference<K, V> newValueReference(ReferenceEntry<K, V> var1, V var2, int var3) {
      int var4 = var1.getHash();
      return this.valueStrength.referenceValue(this.segmentFor(var4), var1, Preconditions.checkNotNull((V)var2), var3);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void processPendingNotifications() {
      while (true) {
         RemovalNotification var1 = this.removalNotificationQueue.poll();
         if (var1 == null) {
            return;
         }

         try {
            this.removalListener.onRemoval(var1);
         } catch (Throwable var3) {
            logger.log(Level.WARNING, "Exception thrown by removal listener", var3);
            continue;
         }
      }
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

   void reclaimKey(ReferenceEntry<K, V> var1) {
      int var2 = var1.getHash();
      this.segmentFor(var2).reclaimKey(var1, var2);
   }

   void reclaimValue(LocalCache.ValueReference<K, V> var1) {
      ReferenceEntry var3 = var1.getEntry();
      int var2 = var3.getHash();
      this.segmentFor(var2).reclaimValue((K)var3.getKey(), var2, var1);
   }

   boolean recordsAccess() {
      return this.expiresAfterAccess();
   }

   boolean recordsTime() {
      boolean var1;
      if (!this.recordsWrite() && !this.recordsAccess()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   boolean recordsWrite() {
      boolean var1;
      if (!this.expiresAfterWrite() && !this.refreshes()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   void refresh(K var1) {
      int var2 = this.hash(Preconditions.checkNotNull(var1));
      this.segmentFor(var2).refresh((K)var1, var2, this.defaultLoader, false);
   }

   boolean refreshes() {
      boolean var1;
      if (this.refreshNanos > 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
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

   LocalCache.Segment<K, V> segmentFor(int var1) {
      return this.segments[var1 >>> this.segmentShift & this.segmentMask];
   }

   @Override
   public int size() {
      return Ints.saturatedCast(this.longSize());
   }

   boolean usesAccessEntries() {
      boolean var1;
      if (!this.usesAccessQueue() && !this.recordsAccess()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   boolean usesAccessQueue() {
      boolean var1;
      if (!this.expiresAfterAccess() && !this.evictsBySize()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   boolean usesKeyReferences() {
      boolean var1;
      if (this.keyStrength != LocalCache.Strength.STRONG) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   boolean usesValueReferences() {
      boolean var1;
      if (this.valueStrength != LocalCache.Strength.STRONG) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   boolean usesWriteEntries() {
      boolean var1;
      if (!this.usesWriteQueue() && !this.recordsWrite()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   boolean usesWriteQueue() {
      return this.expiresAfterWrite();
   }

   @Override
   public Collection<V> values() {
      Object var1 = this.values;
      if (var1 == null) {
         var1 = new LocalCache.Values(this);
         this.values = (Collection<V>)var1;
      }

      return (Collection<V>)var1;
   }

   abstract class AbstractCacheSet<T> extends AbstractSet<T> {
      final LocalCache this$0;

      AbstractCacheSet(LocalCache var1) {
         this.this$0 = var1;
      }

      @Override
      public void clear() {
         this.this$0.clear();
      }

      @Override
      public boolean isEmpty() {
         return this.this$0.isEmpty();
      }

      @Override
      public int size() {
         return this.this$0.size();
      }

      @Override
      public Object[] toArray() {
         return LocalCache.toArrayList(this).toArray();
      }

      @Override
      public <E> E[] toArray(E[] var1) {
         return (E[])LocalCache.toArrayList(this).toArray(var1);
      }
   }

   abstract static class AbstractReferenceEntry<K, V> implements ReferenceEntry<K, V> {
      @Override
      public long getAccessTime() {
         throw new UnsupportedOperationException();
      }

      @Override
      public int getHash() {
         throw new UnsupportedOperationException();
      }

      @Override
      public K getKey() {
         throw new UnsupportedOperationException();
      }

      @Override
      public ReferenceEntry<K, V> getNext() {
         throw new UnsupportedOperationException();
      }

      @Override
      public ReferenceEntry<K, V> getNextInAccessQueue() {
         throw new UnsupportedOperationException();
      }

      @Override
      public ReferenceEntry<K, V> getNextInWriteQueue() {
         throw new UnsupportedOperationException();
      }

      @Override
      public ReferenceEntry<K, V> getPreviousInAccessQueue() {
         throw new UnsupportedOperationException();
      }

      @Override
      public ReferenceEntry<K, V> getPreviousInWriteQueue() {
         throw new UnsupportedOperationException();
      }

      @Override
      public LocalCache.ValueReference<K, V> getValueReference() {
         throw new UnsupportedOperationException();
      }

      @Override
      public long getWriteTime() {
         throw new UnsupportedOperationException();
      }

      @Override
      public void setAccessTime(long var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void setNextInAccessQueue(ReferenceEntry<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void setNextInWriteQueue(ReferenceEntry<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void setPreviousInAccessQueue(ReferenceEntry<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void setPreviousInWriteQueue(ReferenceEntry<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void setValueReference(LocalCache.ValueReference<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void setWriteTime(long var1) {
         throw new UnsupportedOperationException();
      }
   }

   static final class AccessQueue<K, V> extends AbstractQueue<ReferenceEntry<K, V>> {
      final ReferenceEntry<K, V> head = new LocalCache.AbstractReferenceEntry<K, V>(this) {
         ReferenceEntry<K, V> nextAccess = this;
         ReferenceEntry<K, V> previousAccess = this;

         @Override
         public long getAccessTime() {
            return Long.MAX_VALUE;
         }

         @Override
         public ReferenceEntry<K, V> getNextInAccessQueue() {
            return this.nextAccess;
         }

         @Override
         public ReferenceEntry<K, V> getPreviousInAccessQueue() {
            return this.previousAccess;
         }

         @Override
         public void setAccessTime(long var1) {
         }

         @Override
         public void setNextInAccessQueue(ReferenceEntry<K, V> var1) {
            this.nextAccess = var1;
         }

         @Override
         public void setPreviousInAccessQueue(ReferenceEntry<K, V> var1) {
            this.previousAccess = var1;
         }
      };

      @Override
      public void clear() {
         ReferenceEntry var1 = this.head.getNextInAccessQueue();

         while (true) {
            ReferenceEntry var2 = this.head;
            if (var1 == var2) {
               var2.setNextInAccessQueue(var2);
               var1 = this.head;
               var1.setPreviousInAccessQueue(var1);
               return;
            }

            var2 = var1.getNextInAccessQueue();
            LocalCache.nullifyAccessOrder(var1);
            var1 = var2;
         }
      }

      @Override
      public boolean contains(Object var1) {
         boolean var2;
         if (((ReferenceEntry)var1).getNextInAccessQueue() != LocalCache.NullEntry.INSTANCE) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public boolean isEmpty() {
         boolean var1;
         if (this.head.getNextInAccessQueue() == this.head) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public Iterator<ReferenceEntry<K, V>> iterator() {
         return new AbstractSequentialIterator<ReferenceEntry<K, V>>(this, this.peek()) {
            final LocalCache.AccessQueue this$0;

            {
               this.this$0 = var1;
            }

            protected ReferenceEntry<K, V> computeNext(ReferenceEntry<K, V> var1) {
               ReferenceEntry var2 = var1.getNextInAccessQueue();
               var1 = var2;
               if (var2 == this.this$0.head) {
                  var1 = null;
               }

               return var1;
            }
         };
      }

      public boolean offer(ReferenceEntry<K, V> var1) {
         LocalCache.connectAccessOrder(var1.getPreviousInAccessQueue(), var1.getNextInAccessQueue());
         LocalCache.connectAccessOrder(this.head.getPreviousInAccessQueue(), var1);
         LocalCache.connectAccessOrder(var1, this.head);
         return true;
      }

      public ReferenceEntry<K, V> peek() {
         ReferenceEntry var2 = this.head.getNextInAccessQueue();
         ReferenceEntry var1 = var2;
         if (var2 == this.head) {
            var1 = null;
         }

         return var1;
      }

      public ReferenceEntry<K, V> poll() {
         ReferenceEntry var1 = this.head.getNextInAccessQueue();
         if (var1 == this.head) {
            return null;
         } else {
            this.remove(var1);
            return var1;
         }
      }

      @Override
      public boolean remove(Object var1) {
         var1 = var1;
         ReferenceEntry var3 = var1.getPreviousInAccessQueue();
         ReferenceEntry var4 = var1.getNextInAccessQueue();
         LocalCache.connectAccessOrder(var3, var4);
         LocalCache.nullifyAccessOrder(var1);
         boolean var2;
         if (var4 != LocalCache.NullEntry.INSTANCE) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public int size() {
         ReferenceEntry var2 = this.head.getNextInAccessQueue();

         int var1;
         for (var1 = 0; var2 != this.head; var2 = var2.getNextInAccessQueue()) {
            var1++;
         }

         return var1;
      }
   }

   static enum EntryFactory {
      STRONG,
      STRONG_ACCESS,
      STRONG_ACCESS_WRITE,
      STRONG_WRITE,
      WEAK,
      WEAK_ACCESS,
      WEAK_ACCESS_WRITE,
      WEAK_WRITE;

      private static final LocalCache.EntryFactory[] $VALUES = $values();
      static final int ACCESS_MASK = 1;
      static final int WEAK_MASK = 4;
      static final int WRITE_MASK = 2;
      static final LocalCache.EntryFactory[] factories;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         LocalCache.EntryFactory var3 = new LocalCache.EntryFactory() {
            @Override
            <K, V> ReferenceEntry<K, V> newEntry(LocalCache.Segment<K, V> var1, K var2, int var3, @NullableDecl ReferenceEntry<K, V> var4) {
               return new LocalCache.StrongEntry<>((K)var2, var3, var4);
            }
         };
         STRONG = var3;
         LocalCache.EntryFactory var7 = new LocalCache.EntryFactory() {
            @Override
            <K, V> ReferenceEntry<K, V> copyEntry(LocalCache.Segment<K, V> var1, ReferenceEntry<K, V> var2, ReferenceEntry<K, V> var3) {
               ReferenceEntry var4 = super.copyEntry(var1, var2, var3);
               this.copyAccessEntry(var2, var4);
               return var4;
            }

            @Override
            <K, V> ReferenceEntry<K, V> newEntry(LocalCache.Segment<K, V> var1, K var2, int var3, @NullableDecl ReferenceEntry<K, V> var4) {
               return new LocalCache.StrongAccessEntry<>((K)var2, var3, var4);
            }
         };
         STRONG_ACCESS = var7;
         LocalCache.EntryFactory var4 = new LocalCache.EntryFactory() {
            @Override
            <K, V> ReferenceEntry<K, V> copyEntry(LocalCache.Segment<K, V> var1, ReferenceEntry<K, V> var2, ReferenceEntry<K, V> var3) {
               ReferenceEntry var4 = super.copyEntry(var1, var2, var3);
               this.copyWriteEntry(var2, var4);
               return var4;
            }

            @Override
            <K, V> ReferenceEntry<K, V> newEntry(LocalCache.Segment<K, V> var1, K var2, int var3, @NullableDecl ReferenceEntry<K, V> var4) {
               return new LocalCache.StrongWriteEntry<>((K)var2, var3, var4);
            }
         };
         STRONG_WRITE = var4;
         LocalCache.EntryFactory var5 = new LocalCache.EntryFactory() {
            @Override
            <K, V> ReferenceEntry<K, V> copyEntry(LocalCache.Segment<K, V> var1, ReferenceEntry<K, V> var2, ReferenceEntry<K, V> var3) {
               ReferenceEntry var4 = super.copyEntry(var1, var2, var3);
               this.copyAccessEntry(var2, var4);
               this.copyWriteEntry(var2, var4);
               return var4;
            }

            @Override
            <K, V> ReferenceEntry<K, V> newEntry(LocalCache.Segment<K, V> var1, K var2, int var3, @NullableDecl ReferenceEntry<K, V> var4) {
               return new LocalCache.StrongAccessWriteEntry<>((K)var2, var3, var4);
            }
         };
         STRONG_ACCESS_WRITE = var5;
         LocalCache.EntryFactory var0 = new LocalCache.EntryFactory() {
            @Override
            <K, V> ReferenceEntry<K, V> newEntry(LocalCache.Segment<K, V> var1, K var2, int var3, @NullableDecl ReferenceEntry<K, V> var4) {
               return new LocalCache.WeakEntry<>(var1.keyReferenceQueue, (K)var2, var3, var4);
            }
         };
         WEAK = var0;
         LocalCache.EntryFactory var6 = new LocalCache.EntryFactory() {
            @Override
            <K, V> ReferenceEntry<K, V> copyEntry(LocalCache.Segment<K, V> var1, ReferenceEntry<K, V> var2, ReferenceEntry<K, V> var3) {
               ReferenceEntry var4 = super.copyEntry(var1, var2, var3);
               this.copyAccessEntry(var2, var4);
               return var4;
            }

            @Override
            <K, V> ReferenceEntry<K, V> newEntry(LocalCache.Segment<K, V> var1, K var2, int var3, @NullableDecl ReferenceEntry<K, V> var4) {
               return new LocalCache.WeakAccessEntry<>(var1.keyReferenceQueue, (K)var2, var3, var4);
            }
         };
         WEAK_ACCESS = var6;
         LocalCache.EntryFactory var1 = new LocalCache.EntryFactory() {
            @Override
            <K, V> ReferenceEntry<K, V> copyEntry(LocalCache.Segment<K, V> var1, ReferenceEntry<K, V> var2, ReferenceEntry<K, V> var3) {
               ReferenceEntry var4 = super.copyEntry(var1, var2, var3);
               this.copyWriteEntry(var2, var4);
               return var4;
            }

            @Override
            <K, V> ReferenceEntry<K, V> newEntry(LocalCache.Segment<K, V> var1, K var2, int var3, @NullableDecl ReferenceEntry<K, V> var4) {
               return new LocalCache.WeakWriteEntry<>(var1.keyReferenceQueue, (K)var2, var3, var4);
            }
         };
         WEAK_WRITE = var1;
         LocalCache.EntryFactory var2 = new LocalCache.EntryFactory() {
            @Override
            <K, V> ReferenceEntry<K, V> copyEntry(LocalCache.Segment<K, V> var1, ReferenceEntry<K, V> var2, ReferenceEntry<K, V> var3) {
               ReferenceEntry var4 = super.copyEntry(var1, var2, var3);
               this.copyAccessEntry(var2, var4);
               this.copyWriteEntry(var2, var4);
               return var4;
            }

            @Override
            <K, V> ReferenceEntry<K, V> newEntry(LocalCache.Segment<K, V> var1, K var2, int var3, @NullableDecl ReferenceEntry<K, V> var4) {
               return new LocalCache.WeakAccessWriteEntry<>(var1.keyReferenceQueue, (K)var2, var3, var4);
            }
         };
         WEAK_ACCESS_WRITE = var2;
         factories = new LocalCache.EntryFactory[]{var3, var7, var4, var5, var0, var6, var1, var2};
      }

      private EntryFactory() {
      }

      static LocalCache.EntryFactory getFactory(LocalCache.Strength var0, boolean var1, boolean var2) {
         LocalCache.Strength var5 = LocalCache.Strength.WEAK;
         byte var4 = 0;
         byte var3;
         if (var0 == var5) {
            var3 = 4;
         } else {
            var3 = 0;
         }

         if (var2) {
            var4 = 2;
         }

         return factories[var3 | var1 | var4];
      }

      <K, V> void copyAccessEntry(ReferenceEntry<K, V> var1, ReferenceEntry<K, V> var2) {
         var2.setAccessTime(var1.getAccessTime());
         LocalCache.connectAccessOrder(var1.getPreviousInAccessQueue(), var2);
         LocalCache.connectAccessOrder(var2, var1.getNextInAccessQueue());
         LocalCache.nullifyAccessOrder(var1);
      }

      <K, V> ReferenceEntry<K, V> copyEntry(LocalCache.Segment<K, V> var1, ReferenceEntry<K, V> var2, ReferenceEntry<K, V> var3) {
         return this.newEntry(var1, (K)var2.getKey(), var2.getHash(), var3);
      }

      <K, V> void copyWriteEntry(ReferenceEntry<K, V> var1, ReferenceEntry<K, V> var2) {
         var2.setWriteTime(var1.getWriteTime());
         LocalCache.connectWriteOrder(var1.getPreviousInWriteQueue(), var2);
         LocalCache.connectWriteOrder(var2, var1.getNextInWriteQueue());
         LocalCache.nullifyWriteOrder(var1);
      }

      abstract <K, V> ReferenceEntry<K, V> newEntry(LocalCache.Segment<K, V> var1, K var2, int var3, @NullableDecl ReferenceEntry<K, V> var4);
   }

   final class EntryIterator extends LocalCache<K, V>.HashIterator<Entry<K, V>> {
      EntryIterator(LocalCache var1) {
         super(var1);
      }

      public Entry<K, V> next() {
         return this.nextEntry();
      }
   }

   final class EntrySet extends LocalCache<K, V>.AbstractCacheSet<Entry<K, V>> {
      final LocalCache this$0;

      EntrySet(LocalCache var1) {
         super(var1);
         this.this$0 = var1;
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
                  if (this.this$0.valueEquivalence.equivalent(var1.getValue(), var4)) {
                     var2 = true;
                  }
               }

               return var2;
            }
         }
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
            Entry var4 = (Entry)var1;
            var1 = var4.getKey();
            var2 = var3;
            if (var1 != null) {
               var2 = var3;
               if (this.this$0.remove(var1, var4.getValue())) {
                  var2 = true;
               }
            }

            return var2;
         }
      }
   }

   abstract class HashIterator<T> implements Iterator<T> {
      @NullableDecl
      LocalCache.Segment<K, V> currentSegment;
      @NullableDecl
      AtomicReferenceArray<ReferenceEntry<K, V>> currentTable;
      @NullableDecl
      LocalCache<K, V>.WriteThroughEntry lastReturned;
      @NullableDecl
      ReferenceEntry<K, V> nextEntry;
      @NullableDecl
      LocalCache<K, V>.WriteThroughEntry nextExternal;
      int nextSegmentIndex;
      int nextTableIndex;
      final LocalCache this$0;

      HashIterator(LocalCache var1) {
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
                  LocalCache.Segment[] var2 = this.this$0.segments;
                  int var1 = this.nextSegmentIndex--;
                  LocalCache.Segment var3 = var2[var1];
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
      boolean advanceTo(ReferenceEntry<K, V> var1) {
         boolean var4;
         label55: {
            Throwable var10000;
            label57: {
               Object var5;
               Object var6;
               try {
                  long var2 = this.this$0.ticker.read();
                  var5 = var1.getKey();
                  var6 = this.this$0.getLiveValue(var1, var2);
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var10001 = false;
                  break label57;
               }

               if (var6 == null) {
                  var4 = false;
                  break label55;
               }

               try {
                  LocalCache.WriteThroughEntry var14 = this.this$0.new WriteThroughEntry(this.this$0, var5, var6);
                  this.nextExternal = var14;
               } catch (Throwable var11) {
                  var10000 = var11;
                  boolean var15 = false;
                  break label57;
               }

               var4 = true;
               break label55;
            }

            Throwable var13 = var10000;
            this.currentSegment.postReadCleanup();
            throw var13;
         }

         this.currentSegment.postReadCleanup();
         return var4;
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

      LocalCache<K, V>.WriteThroughEntry nextEntry() {
         LocalCache.WriteThroughEntry var1 = this.nextExternal;
         if (var1 != null) {
            this.lastReturned = var1;
            this.advance();
            return this.lastReturned;
         } else {
            throw new NoSuchElementException();
         }
      }

      boolean nextInChain() {
         ReferenceEntry var1 = this.nextEntry;
         if (var1 != null) {
            while (true) {
               this.nextEntry = var1.getNext();
               var1 = this.nextEntry;
               if (var1 == null) {
                  break;
               }

               if (this.advanceTo(var1)) {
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
               ReferenceEntry var3 = (ReferenceEntry)var2.get(var1);
               this.nextEntry = var3;
               if (var3 == null || !this.advanceTo(var3) && !this.nextInChain()) {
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

         Preconditions.checkState(var1);
         this.this$0.remove(this.lastReturned.getKey());
         this.lastReturned = null;
      }
   }

   final class KeyIterator extends LocalCache<K, V>.HashIterator<K> {
      KeyIterator(LocalCache var1) {
         super(var1);
      }

      @Override
      public K next() {
         return this.nextEntry().getKey();
      }
   }

   final class KeySet extends LocalCache<K, V>.AbstractCacheSet<K> {
      final LocalCache this$0;

      KeySet(LocalCache var1) {
         super(var1);
         this.this$0 = var1;
      }

      @Override
      public boolean contains(Object var1) {
         return this.this$0.containsKey(var1);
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
   }

   static final class LoadingSerializationProxy<K, V> extends LocalCache.ManualSerializationProxy<K, V> implements LoadingCache<K, V>, Serializable {
      private static final long serialVersionUID = 1L;
      @NullableDecl
      transient LoadingCache<K, V> autoDelegate;

      LoadingSerializationProxy(LocalCache<K, V> var1) {
         super(var1);
      }

      private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
         var1.defaultReadObject();
         this.autoDelegate = this.recreateCacheBuilder().build(this.loader);
      }

      private Object readResolve() {
         return this.autoDelegate;
      }

      @Override
      public final V apply(K var1) {
         return this.autoDelegate.apply((K)var1);
      }

      @Override
      public V get(K var1) throws ExecutionException {
         return this.autoDelegate.get((K)var1);
      }

      @Override
      public ImmutableMap<K, V> getAll(Iterable<? extends K> var1) throws ExecutionException {
         return this.autoDelegate.getAll(var1);
      }

      @Override
      public V getUnchecked(K var1) {
         return this.autoDelegate.getUnchecked((K)var1);
      }

      @Override
      public void refresh(K var1) {
         this.autoDelegate.refresh((K)var1);
      }
   }

   static class LoadingValueReference<K, V> implements LocalCache.ValueReference<K, V> {
      final SettableFuture<V> futureValue = SettableFuture.create();
      volatile LocalCache.ValueReference<K, V> oldValue;
      final Stopwatch stopwatch = Stopwatch.createUnstarted();

      public LoadingValueReference() {
         this(LocalCache.unset());
      }

      public LoadingValueReference(LocalCache.ValueReference<K, V> var1) {
         this.oldValue = var1;
      }

      private ListenableFuture<V> fullyFailedFuture(Throwable var1) {
         return Futures.immediateFailedFuture(var1);
      }

      @Override
      public LocalCache.ValueReference<K, V> copyFor(ReferenceQueue<V> var1, @NullableDecl V var2, ReferenceEntry<K, V> var3) {
         return this;
      }

      public long elapsedNanos() {
         return this.stopwatch.elapsed(TimeUnit.NANOSECONDS);
      }

      @Override
      public V get() {
         return this.oldValue.get();
      }

      @Override
      public ReferenceEntry<K, V> getEntry() {
         return null;
      }

      public LocalCache.ValueReference<K, V> getOldValue() {
         return this.oldValue;
      }

      @Override
      public int getWeight() {
         return this.oldValue.getWeight();
      }

      @Override
      public boolean isActive() {
         return this.oldValue.isActive();
      }

      @Override
      public boolean isLoading() {
         return true;
      }

      // $VF: Handled exception range with multiple entry points by splitting it
      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public ListenableFuture<V> loadFuture(K var1, CacheLoader<? super K, V> var2) {
         Throwable var10000;
         label286: {
            Object var3;
            try {
               this.stopwatch.start();
               var3 = this.oldValue.get();
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var10001 = false;
               break label286;
            }

            label283:
            if (var3 == null) {
               label273: {
                  try {
                     var1 = var2.load(var1);
                     if (this.set((V)var1)) {
                        var1 = this.futureValue;
                        break label273;
                     }
                  } catch (Throwable var55) {
                     var10000 = var55;
                     boolean var66 = false;
                     break label283;
                  }

                  try {
                     var1 = Futures.immediateFuture(var1);
                  } catch (Throwable var54) {
                     var10000 = var54;
                     boolean var67 = false;
                     break label283;
                  }
               }

               label265:
               try {
                  return (ListenableFuture<V>)var1;
               } catch (Throwable var53) {
                  var10000 = var53;
                  boolean var68 = false;
                  break label265;
               }
            } else {
               label282: {
                  try {
                     var1 = var2.reload(var1, var3);
                  } catch (Throwable var58) {
                     var10000 = var58;
                     boolean var69 = false;
                     break label282;
                  }

                  if (var1 == null) {
                     label276:
                     try {
                        return Futures.immediateFuture(null);
                     } catch (Throwable var56) {
                        var10000 = var56;
                        boolean var70 = false;
                        break label276;
                     }
                  } else {
                     label278:
                     try {
                        Function var65 = new Function<V, V>(this) {
                           final LocalCache.LoadingValueReference this$0;

                           {
                              this.this$0 = var1;
                           }

                           @Override
                           public V apply(V var1) {
                              this.this$0.set(var1);
                              return (V)var1;
                           }
                        };
                        return Futures.transform(var1, var65, MoreExecutors.directExecutor());
                     } catch (Throwable var57) {
                        var10000 = var57;
                        boolean var71 = false;
                        break label278;
                     }
                  }
               }
            }
         }

         Throwable var64 = var10000;
         if (this.setException(var64)) {
            var1 = this.futureValue;
         } else {
            var1 = this.fullyFailedFuture(var64);
         }

         if (var64 instanceof InterruptedException) {
            Thread.currentThread().interrupt();
         }

         return var1;
      }

      @Override
      public void notifyNewValue(@NullableDecl V var1) {
         if (var1 != null) {
            this.set((V)var1);
         } else {
            this.oldValue = LocalCache.unset();
         }
      }

      public boolean set(@NullableDecl V var1) {
         return this.futureValue.set((V)var1);
      }

      public boolean setException(Throwable var1) {
         return this.futureValue.setException(var1);
      }

      @Override
      public V waitForValue() throws ExecutionException {
         return Uninterruptibles.getUninterruptibly(this.futureValue);
      }
   }

   static class LocalLoadingCache<K, V> extends LocalCache.LocalManualCache<K, V> implements LoadingCache<K, V> {
      private static final long serialVersionUID = 1L;

      LocalLoadingCache(CacheBuilder<? super K, ? super V> var1, CacheLoader<? super K, V> var2) {
         super(new LocalCache(var1, Preconditions.checkNotNull(var2)));
      }

      @Override
      public final V apply(K var1) {
         return this.getUnchecked((K)var1);
      }

      @Override
      public V get(K var1) throws ExecutionException {
         return this.localCache.getOrLoad((K)var1);
      }

      @Override
      public ImmutableMap<K, V> getAll(Iterable<? extends K> var1) throws ExecutionException {
         return this.localCache.getAll(var1);
      }

      @Override
      public V getUnchecked(K var1) {
         try {
            return this.get((K)var1);
         } catch (ExecutionException var2) {
            throw new UncheckedExecutionException(var2.getCause());
         }
      }

      @Override
      public void refresh(K var1) {
         this.localCache.refresh((K)var1);
      }

      @Override
      Object writeReplace() {
         return new LocalCache.LoadingSerializationProxy<>(this.localCache);
      }
   }

   static class LocalManualCache<K, V> implements Cache<K, V>, Serializable {
      private static final long serialVersionUID = 1L;
      final LocalCache<K, V> localCache;

      LocalManualCache(CacheBuilder<? super K, ? super V> var1) {
         this(new LocalCache<>(var1, null));
      }

      private LocalManualCache(LocalCache<K, V> var1) {
         this.localCache = var1;
      }

      @Override
      public ConcurrentMap<K, V> asMap() {
         return this.localCache;
      }

      @Override
      public void cleanUp() {
         this.localCache.cleanUp();
      }

      @Override
      public V get(K var1, Callable<? extends V> var2) throws ExecutionException {
         Preconditions.checkNotNull(var2);
         return this.localCache.get((K)var1, new CacheLoader<Object, V>(this, var2) {
            final Callable val$valueLoader;

            {
               this.val$valueLoader = var2;
            }

            @Override
            public V load(Object var1) throws Exception {
               return (V)this.val$valueLoader.call();
            }
         });
      }

      @Override
      public ImmutableMap<K, V> getAllPresent(Iterable<?> var1) {
         return this.localCache.getAllPresent(var1);
      }

      @NullableDecl
      @Override
      public V getIfPresent(Object var1) {
         return this.localCache.getIfPresent(var1);
      }

      @Override
      public void invalidate(Object var1) {
         Preconditions.checkNotNull(var1);
         this.localCache.remove(var1);
      }

      @Override
      public void invalidateAll() {
         this.localCache.clear();
      }

      @Override
      public void invalidateAll(Iterable<?> var1) {
         this.localCache.invalidateAll(var1);
      }

      @Override
      public void put(K var1, V var2) {
         this.localCache.put((K)var1, (V)var2);
      }

      @Override
      public void putAll(Map<? extends K, ? extends V> var1) {
         this.localCache.putAll(var1);
      }

      @Override
      public long size() {
         return this.localCache.longSize();
      }

      @Override
      public CacheStats stats() {
         AbstractCache.SimpleStatsCounter var3 = new AbstractCache.SimpleStatsCounter();
         var3.incrementBy(this.localCache.globalStatsCounter);
         LocalCache.Segment[] var4 = this.localCache.segments;
         int var2 = var4.length;

         for (int var1 = 0; var1 < var2; var1++) {
            var3.incrementBy(var4[var1].statsCounter);
         }

         return var3.snapshot();
      }

      Object writeReplace() {
         return new LocalCache.ManualSerializationProxy<>(this.localCache);
      }
   }

   static class ManualSerializationProxy<K, V> extends ForwardingCache<K, V> implements Serializable {
      private static final long serialVersionUID = 1L;
      final int concurrencyLevel;
      @NullableDecl
      transient Cache<K, V> delegate;
      final long expireAfterAccessNanos;
      final long expireAfterWriteNanos;
      final Equivalence<Object> keyEquivalence;
      final LocalCache.Strength keyStrength;
      final CacheLoader<? super K, V> loader;
      final long maxWeight;
      final RemovalListener<? super K, ? super V> removalListener;
      @NullableDecl
      final Ticker ticker;
      final Equivalence<Object> valueEquivalence;
      final LocalCache.Strength valueStrength;
      final Weigher<K, V> weigher;

      private ManualSerializationProxy(
         LocalCache.Strength var1,
         LocalCache.Strength var2,
         Equivalence<Object> var3,
         Equivalence<Object> var4,
         long var5,
         long var7,
         long var9,
         Weigher<K, V> var11,
         int var12,
         RemovalListener<? super K, ? super V> var13,
         Ticker var14,
         CacheLoader<? super K, V> var15
      ) {
         label11: {
            super();
            this.keyStrength = var1;
            this.valueStrength = var2;
            this.keyEquivalence = var3;
            this.valueEquivalence = var4;
            this.expireAfterWriteNanos = var5;
            this.expireAfterAccessNanos = var7;
            this.maxWeight = var9;
            this.weigher = var11;
            this.concurrencyLevel = var12;
            this.removalListener = var13;
            if (var14 != Ticker.systemTicker()) {
               var16 = var14;
               if (var14 != CacheBuilder.NULL_TICKER) {
                  break label11;
               }
            }

            var16 = null;
         }

         this.ticker = var16;
         this.loader = var15;
      }

      ManualSerializationProxy(LocalCache<K, V> var1) {
         this(
            var1.keyStrength,
            var1.valueStrength,
            var1.keyEquivalence,
            var1.valueEquivalence,
            var1.expireAfterWriteNanos,
            var1.expireAfterAccessNanos,
            var1.maxWeight,
            var1.weigher,
            var1.concurrencyLevel,
            var1.removalListener,
            var1.ticker,
            var1.defaultLoader
         );
      }

      private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
         var1.defaultReadObject();
         this.delegate = this.recreateCacheBuilder().build();
      }

      private Object readResolve() {
         return this.delegate;
      }

      @Override
      protected Cache<K, V> delegate() {
         return this.delegate;
      }

      CacheBuilder<K, V> recreateCacheBuilder() {
         CacheBuilder var3 = CacheBuilder.newBuilder()
            .setKeyStrength(this.keyStrength)
            .setValueStrength(this.valueStrength)
            .keyEquivalence(this.keyEquivalence)
            .valueEquivalence(this.valueEquivalence)
            .concurrencyLevel(this.concurrencyLevel)
            .removalListener(this.removalListener);
         var3.strictParsing = false;
         long var1 = this.expireAfterWriteNanos;
         if (var1 > 0L) {
            var3.expireAfterWrite(var1, TimeUnit.NANOSECONDS);
         }

         var1 = this.expireAfterAccessNanos;
         if (var1 > 0L) {
            var3.expireAfterAccess(var1, TimeUnit.NANOSECONDS);
         }

         if (this.weigher != CacheBuilder.OneWeigher.INSTANCE) {
            var3.weigher(this.weigher);
            var1 = this.maxWeight;
            if (var1 != -1L) {
               var3.maximumWeight(var1);
            }
         } else {
            var1 = this.maxWeight;
            if (var1 != -1L) {
               var3.maximumSize(var1);
            }
         }

         Ticker var4 = this.ticker;
         if (var4 != null) {
            var3.ticker(var4);
         }

         return var3;
      }
   }

   private static enum NullEntry implements ReferenceEntry<Object, Object> {
      INSTANCE;
      private static final LocalCache.NullEntry[] $VALUES = $values();

      @Override
      public long getAccessTime() {
         return 0L;
      }

      @Override
      public int getHash() {
         return 0;
      }

      @Override
      public Object getKey() {
         return null;
      }

      @Override
      public ReferenceEntry<Object, Object> getNext() {
         return null;
      }

      @Override
      public ReferenceEntry<Object, Object> getNextInAccessQueue() {
         return this;
      }

      @Override
      public ReferenceEntry<Object, Object> getNextInWriteQueue() {
         return this;
      }

      @Override
      public ReferenceEntry<Object, Object> getPreviousInAccessQueue() {
         return this;
      }

      @Override
      public ReferenceEntry<Object, Object> getPreviousInWriteQueue() {
         return this;
      }

      @Override
      public LocalCache.ValueReference<Object, Object> getValueReference() {
         return null;
      }

      @Override
      public long getWriteTime() {
         return 0L;
      }

      @Override
      public void setAccessTime(long var1) {
      }

      @Override
      public void setNextInAccessQueue(ReferenceEntry<Object, Object> var1) {
      }

      @Override
      public void setNextInWriteQueue(ReferenceEntry<Object, Object> var1) {
      }

      @Override
      public void setPreviousInAccessQueue(ReferenceEntry<Object, Object> var1) {
      }

      @Override
      public void setPreviousInWriteQueue(ReferenceEntry<Object, Object> var1) {
      }

      @Override
      public void setValueReference(LocalCache.ValueReference<Object, Object> var1) {
      }

      @Override
      public void setWriteTime(long var1) {
      }
   }

   static class Segment<K, V> extends ReentrantLock {
      final Queue<ReferenceEntry<K, V>> accessQueue;
      volatile int count;
      @NullableDecl
      final ReferenceQueue<K> keyReferenceQueue;
      final LocalCache<K, V> map;
      final long maxSegmentWeight;
      int modCount;
      final AtomicInteger readCount = new AtomicInteger();
      final Queue<ReferenceEntry<K, V>> recencyQueue;
      final AbstractCache.StatsCounter statsCounter;
      @NullableDecl
      volatile AtomicReferenceArray<ReferenceEntry<K, V>> table;
      int threshold;
      long totalWeight;
      @NullableDecl
      final ReferenceQueue<V> valueReferenceQueue;
      final Queue<ReferenceEntry<K, V>> writeQueue;

      Segment(LocalCache<K, V> var1, int var2, long var3, AbstractCache.StatsCounter var5) {
         this.map = var1;
         this.maxSegmentWeight = var3;
         this.statsCounter = Preconditions.checkNotNull(var5);
         this.initTable(this.newEntryArray(var2));
         boolean var6 = var1.usesKeyReferences();
         Object var7 = null;
         ReferenceQueue var9;
         if (var6) {
            var9 = new ReferenceQueue();
         } else {
            var9 = null;
         }

         this.keyReferenceQueue = var9;
         ReferenceQueue var10 = (ReferenceQueue)var7;
         if (var1.usesValueReferences()) {
            var10 = new ReferenceQueue();
         }

         this.valueReferenceQueue = var10;
         Object var11;
         if (var1.usesAccessQueue()) {
            var11 = new ConcurrentLinkedQueue();
         } else {
            var11 = LocalCache.discardingQueue();
         }

         this.recencyQueue = (Queue<ReferenceEntry<K, V>>)var11;
         if (var1.usesWriteQueue()) {
            var11 = new LocalCache.WriteQueue();
         } else {
            var11 = LocalCache.discardingQueue();
         }

         this.writeQueue = (Queue<ReferenceEntry<K, V>>)var11;
         Object var8;
         if (var1.usesAccessQueue()) {
            var8 = new LocalCache.AccessQueue();
         } else {
            var8 = LocalCache.discardingQueue();
         }

         this.accessQueue = (Queue<ReferenceEntry<K, V>>)var8;
      }

      void cleanUp() {
         this.runLockedCleanup(this.map.ticker.read());
         this.runUnlockedCleanup();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void clear() {
         if (this.count != 0) {
            this.lock();

            label629: {
               Throwable var10000;
               label634: {
                  AtomicReferenceArray var4;
                  try {
                     this.preWriteCleanup(this.map.ticker.read());
                     var4 = this.table;
                  } catch (Throwable var96) {
                     var10000 = var96;
                     boolean var10001 = false;
                     break label634;
                  }

                  int var1 = 0;

                  while (true) {
                     ReferenceEntry var2;
                     try {
                        if (var1 >= var4.length()) {
                           break;
                        }

                        var2 = (ReferenceEntry)var4.get(var1);
                     } catch (Throwable var94) {
                        var10000 = var94;
                        boolean var99 = false;
                        break label634;
                     }

                     while (var2 != null) {
                        label639: {
                           Object var5;
                           Object var6;
                           try {
                              if (!var2.getValueReference().isActive()) {
                                 break label639;
                              }

                              var5 = var2.getKey();
                              var6 = var2.getValueReference().get();
                           } catch (Throwable var95) {
                              var10000 = var95;
                              boolean var100 = false;
                              break label634;
                           }

                           RemovalCause var3;
                           if (var5 != null && var6 != null) {
                              try {
                                 var3 = RemovalCause.EXPLICIT;
                              } catch (Throwable var93) {
                                 var10000 = var93;
                                 boolean var102 = false;
                                 break label634;
                              }
                           } else {
                              try {
                                 var3 = RemovalCause.COLLECTED;
                              } catch (Throwable var92) {
                                 var10000 = var92;
                                 boolean var101 = false;
                                 break label634;
                              }
                           }

                           try {
                              this.enqueueNotification((K)var5, var2.getHash(), (V)var6, var2.getValueReference().getWeight(), var3);
                           } catch (Throwable var91) {
                              var10000 = var91;
                              boolean var103 = false;
                              break label634;
                           }
                        }

                        try {
                           var2 = var2.getNext();
                        } catch (Throwable var90) {
                           var10000 = var90;
                           boolean var104 = false;
                           break label634;
                        }
                     }

                     var1++;
                  }

                  var1 = 0;

                  while (true) {
                     try {
                        if (var1 >= var4.length()) {
                           break;
                        }

                        var4.set(var1, null);
                     } catch (Throwable var89) {
                        var10000 = var89;
                        boolean var105 = false;
                        break label634;
                     }

                     var1++;
                  }

                  label587:
                  try {
                     this.clearReferenceQueues();
                     this.writeQueue.clear();
                     this.accessQueue.clear();
                     this.readCount.set(0);
                     this.modCount++;
                     this.count = 0;
                     break label629;
                  } catch (Throwable var88) {
                     var10000 = var88;
                     boolean var106 = false;
                     break label587;
                  }
               }

               Throwable var98 = var10000;
               this.unlock();
               this.postWriteCleanup();
               throw var98;
            }

            this.unlock();
            this.postWriteCleanup();
         }
      }

      void clearKeyReferenceQueue() {
         while (this.keyReferenceQueue.poll() != null) {
         }
      }

      void clearReferenceQueues() {
         if (this.map.usesKeyReferences()) {
            this.clearKeyReferenceQueue();
         }

         if (this.map.usesValueReferences()) {
            this.clearValueReferenceQueue();
         }
      }

      void clearValueReferenceQueue() {
         while (this.valueReferenceQueue.poll() != null) {
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean containsKey(Object var1, int var2) {
         Throwable var10000;
         label98: {
            int var3;
            try {
               var3 = this.count;
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var10001 = false;
               break label98;
            }

            boolean var4 = false;
            if (var3 == 0) {
               this.postReadCleanup();
               return false;
            }

            try {
               var1 = this.getLiveEntry(var1, var2, this.map.ticker.read());
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var20 = false;
               break label98;
            }

            if (var1 == null) {
               this.postReadCleanup();
               return false;
            }

            try {
               var1 = var1.getValueReference().get();
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var21 = false;
               break label98;
            }

            if (var1 != null) {
               var4 = true;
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
               long var4;
               AtomicReferenceArray var8;
               try {
                  if (this.count == 0) {
                     break label222;
                  }

                  var4 = this.map.ticker.read();
                  var8 = this.table;
                  var3 = var8.length();
               } catch (Throwable var39) {
                  var10000 = var39;
                  boolean var10001 = false;
                  break label224;
               }

               int var2 = 0;

               label217:
               while (true) {
                  if (var2 >= var3) {
                     break label222;
                  }

                  ReferenceEntry var7;
                  try {
                     var7 = (ReferenceEntry)var8.get(var2);
                  } catch (Throwable var38) {
                     var10000 = var38;
                     boolean var41 = false;
                     break;
                  }

                  while (var7 != null) {
                     Object var9;
                     try {
                        var9 = this.getLiveValue(var7, var4);
                     } catch (Throwable var37) {
                        var10000 = var37;
                        boolean var42 = false;
                        break label217;
                     }

                     if (var9 != null) {
                        boolean var6;
                        try {
                           var6 = this.map.valueEquivalence.equivalent(var1, var9);
                        } catch (Throwable var36) {
                           var10000 = var36;
                           boolean var43 = false;
                           break label217;
                        }

                        if (var6) {
                           this.postReadCleanup();
                           return true;
                        }
                     }

                     try {
                        var7 = var7.getNext();
                     } catch (Throwable var35) {
                        var10000 = var35;
                        boolean var44 = false;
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

      ReferenceEntry<K, V> copyEntry(ReferenceEntry<K, V> var1, ReferenceEntry<K, V> var2) {
         if (var1.getKey() == null) {
            return null;
         } else {
            LocalCache.ValueReference var4 = var1.getValueReference();
            Object var3 = var4.get();
            if (var3 == null && var4.isActive()) {
               return null;
            } else {
               var1 = this.map.entryFactory.copyEntry(this, var1, var2);
               var1.setValueReference(var4.copyFor(this.valueReferenceQueue, (V)var3, var1));
               return var1;
            }
         }
      }

      void drainKeyReferenceQueue() {
         int var1 = 0;

         int var2;
         do {
            Reference var3 = this.keyReferenceQueue.poll();
            if (var3 == null) {
               break;
            }

            ReferenceEntry var4 = (ReferenceEntry)var3;
            this.map.reclaimKey(var4);
            var2 = var1 + 1;
            var1 = var2;
         } while (var2 != 16);
      }

      void drainRecencyQueue() {
         while (true) {
            ReferenceEntry var1 = this.recencyQueue.poll();
            if (var1 == null) {
               return;
            }

            if (this.accessQueue.contains(var1)) {
               this.accessQueue.add(var1);
            }
         }
      }

      void drainReferenceQueues() {
         if (this.map.usesKeyReferences()) {
            this.drainKeyReferenceQueue();
         }

         if (this.map.usesValueReferences()) {
            this.drainValueReferenceQueue();
         }
      }

      void drainValueReferenceQueue() {
         int var1 = 0;

         int var2;
         do {
            Reference var3 = this.valueReferenceQueue.poll();
            if (var3 == null) {
               break;
            }

            LocalCache.ValueReference var4 = (LocalCache.ValueReference)var3;
            this.map.reclaimValue(var4);
            var2 = var1 + 1;
            var1 = var2;
         } while (var2 != 16);
      }

      void enqueueNotification(@NullableDecl K var1, int var2, @NullableDecl V var3, int var4, RemovalCause var5) {
         this.totalWeight -= (long)var4;
         if (var5.wasEvicted()) {
            this.statsCounter.recordEviction();
         }

         if (this.map.removalNotificationQueue != LocalCache.DISCARDING_QUEUE) {
            var1 = RemovalNotification.create(var1, var3, var5);
            this.map.removalNotificationQueue.offer(var1);
         }
      }

      void evictEntries(ReferenceEntry<K, V> var1) {
         if (this.map.evictsBySize()) {
            this.drainRecencyQueue();
            if ((long)var1.getValueReference().getWeight() > this.maxSegmentWeight && !this.removeEntry(var1, var1.getHash(), RemovalCause.SIZE)) {
               throw new AssertionError();
            } else {
               while (this.totalWeight > this.maxSegmentWeight) {
                  var1 = this.getNextEvictable();
                  if (!this.removeEntry(var1, var1.getHash(), RemovalCause.SIZE)) {
                     throw new AssertionError();
                  }
               }
            }
         }
      }

      void expand() {
         AtomicReferenceArray var12 = this.table;
         int var6 = var12.length();
         if (var6 < 1073741824) {
            int var1 = this.count;
            AtomicReferenceArray var11 = this.newEntryArray(var6 << 1);
            this.threshold = var11.length() * 3 / 4;
            int var7 = var11.length() - 1;
            int var2 = 0;

            while (var2 < var6) {
               ReferenceEntry var9 = (ReferenceEntry)var12.get(var2);
               int var3 = var1;
               if (var9 != null) {
                  ReferenceEntry var8 = var9.getNext();
                  int var4 = var9.getHash() & var7;
                  if (var8 == null) {
                     var11.set(var4, var9);
                     var3 = var1;
                  } else {
                     ReferenceEntry var10 = var9;

                     while (var8 != null) {
                        int var5 = var8.getHash() & var7;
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

                        var3 = var9.getHash() & var7;
                        var8 = this.copyEntry(var9, (ReferenceEntry<K, V>)var11.get(var3));
                        if (var8 != null) {
                           var11.set(var3, var8);
                        } else {
                           this.removeCollectedEntry(var9);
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

      void expireEntries(long var1) {
         this.drainRecencyQueue();

         ReferenceEntry var3;
         do {
            var3 = this.writeQueue.peek();
            if (var3 == null || !this.map.isExpired(var3, var1)) {
               do {
                  var3 = this.accessQueue.peek();
                  if (var3 == null || !this.map.isExpired(var3, var1)) {
                     return;
                  }
               } while (this.removeEntry(var3, var3.getHash(), RemovalCause.EXPIRED));

               throw new AssertionError();
            }
         } while (this.removeEntry(var3, var3.getHash(), RemovalCause.EXPIRED));

         throw new AssertionError();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @NullableDecl
      V get(Object var1, int var2) {
         label142: {
            Throwable var10000;
            label145: {
               long var3;
               ReferenceEntry var5;
               try {
                  if (this.count == 0) {
                     break label142;
                  }

                  var3 = this.map.ticker.read();
                  var5 = this.getLiveEntry(var1, var2, var3);
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var10001 = false;
                  break label145;
               }

               if (var5 == null) {
                  this.postReadCleanup();
                  return null;
               }

               try {
                  var1 = var5.getValueReference().get();
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var29 = false;
                  break label145;
               }

               label134:
               if (var1 != null) {
                  try {
                     this.recordRead(var5, var3);
                     var1 = this.scheduleRefresh(var5, (K)var5.getKey(), var2, (V)var1, var3, this.map.defaultLoader);
                  } catch (Throwable var22) {
                     var10000 = var22;
                     boolean var30 = false;
                     break label134;
                  }

                  this.postReadCleanup();
                  return (V)var1;
               } else {
                  label133:
                  try {
                     this.tryDrainReferenceQueues();
                     break label142;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var31 = false;
                     break label133;
                  }
               }
            }

            var1 = var10000;
            this.postReadCleanup();
            throw var1;
         }

         this.postReadCleanup();
         return null;
      }

      V get(K param1, int param2, CacheLoader<? super K, V> param3) throws ExecutionException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 00: aload 1
         // 01: invokestatic com/google/common/base/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
         // 04: pop
         // 05: aload 3
         // 06: invokestatic com/google/common/base/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
         // 09: pop
         // 0a: aload 0
         // 0b: getfield com/google/common/cache/LocalCache$Segment.count I
         // 0e: ifeq 82
         // 11: aload 0
         // 12: aload 1
         // 13: iload 2
         // 14: invokevirtual com/google/common/cache/LocalCache$Segment.getEntry (Ljava/lang/Object;I)Lcom/google/common/cache/ReferenceEntry;
         // 17: astore 6
         // 19: aload 6
         // 1b: ifnull 82
         // 1e: aload 0
         // 1f: getfield com/google/common/cache/LocalCache$Segment.map Lcom/google/common/cache/LocalCache;
         // 22: getfield com/google/common/cache/LocalCache.ticker Lcom/google/common/base/Ticker;
         // 25: invokevirtual com/google/common/base/Ticker.read ()J
         // 28: lstore 4
         // 2a: aload 0
         // 2b: aload 6
         // 2d: lload 4
         // 2f: invokevirtual com/google/common/cache/LocalCache$Segment.getLiveValue (Lcom/google/common/cache/ReferenceEntry;J)Ljava/lang/Object;
         // 32: astore 7
         // 34: aload 7
         // 36: ifnull 5f
         // 39: aload 0
         // 3a: aload 6
         // 3c: lload 4
         // 3e: invokevirtual com/google/common/cache/LocalCache$Segment.recordRead (Lcom/google/common/cache/ReferenceEntry;J)V
         // 41: aload 0
         // 42: getfield com/google/common/cache/LocalCache$Segment.statsCounter Lcom/google/common/cache/AbstractCache$StatsCounter;
         // 45: bipush 1
         // 46: invokeinterface com/google/common/cache/AbstractCache$StatsCounter.recordHits (I)V 2
         // 4b: aload 0
         // 4c: aload 6
         // 4e: aload 1
         // 4f: iload 2
         // 50: aload 7
         // 52: lload 4
         // 54: aload 3
         // 55: invokevirtual com/google/common/cache/LocalCache$Segment.scheduleRefresh (Lcom/google/common/cache/ReferenceEntry;Ljava/lang/Object;ILjava/lang/Object;JLcom/google/common/cache/CacheLoader;)Ljava/lang/Object;
         // 58: astore 1
         // 59: aload 0
         // 5a: invokevirtual com/google/common/cache/LocalCache$Segment.postReadCleanup ()V
         // 5d: aload 1
         // 5e: areturn
         // 5f: aload 6
         // 61: invokeinterface com/google/common/cache/ReferenceEntry.getValueReference ()Lcom/google/common/cache/LocalCache$ValueReference; 1
         // 66: astore 7
         // 68: aload 7
         // 6a: invokeinterface com/google/common/cache/LocalCache$ValueReference.isLoading ()Z 1
         // 6f: ifeq 82
         // 72: aload 0
         // 73: aload 6
         // 75: aload 1
         // 76: aload 7
         // 78: invokevirtual com/google/common/cache/LocalCache$Segment.waitForLoadingValue (Lcom/google/common/cache/ReferenceEntry;Ljava/lang/Object;Lcom/google/common/cache/LocalCache$ValueReference;)Ljava/lang/Object;
         // 7b: astore 1
         // 7c: aload 0
         // 7d: invokevirtual com/google/common/cache/LocalCache$Segment.postReadCleanup ()V
         // 80: aload 1
         // 81: areturn
         // 82: aload 0
         // 83: aload 1
         // 84: iload 2
         // 85: aload 3
         // 86: invokevirtual com/google/common/cache/LocalCache$Segment.lockedGetOrLoad (Ljava/lang/Object;ILcom/google/common/cache/CacheLoader;)Ljava/lang/Object;
         // 89: astore 1
         // 8a: aload 0
         // 8b: invokevirtual com/google/common/cache/LocalCache$Segment.postReadCleanup ()V
         // 8e: aload 1
         // 8f: areturn
         // 90: astore 1
         // 91: goto c3
         // 94: astore 3
         // 95: aload 3
         // 96: invokevirtual java/util/concurrent/ExecutionException.getCause ()Ljava/lang/Throwable;
         // 99: astore 1
         // 9a: aload 1
         // 9b: instanceof java/lang/Error
         // 9e: ifne b5
         // a1: aload 1
         // a2: instanceof java/lang/RuntimeException
         // a5: ifeq b3
         // a8: new com/google/common/util/concurrent/UncheckedExecutionException
         // ab: astore 3
         // ac: aload 3
         // ad: aload 1
         // ae: invokespecial com/google/common/util/concurrent/UncheckedExecutionException.<init> (Ljava/lang/Throwable;)V
         // b1: aload 3
         // b2: athrow
         // b3: aload 3
         // b4: athrow
         // b5: new com/google/common/util/concurrent/ExecutionError
         // b8: astore 3
         // b9: aload 3
         // ba: aload 1
         // bb: checkcast java/lang/Error
         // be: invokespecial com/google/common/util/concurrent/ExecutionError.<init> (Ljava/lang/Error;)V
         // c1: aload 3
         // c2: athrow
         // c3: aload 0
         // c4: invokevirtual com/google/common/cache/LocalCache$Segment.postReadCleanup ()V
         // c7: aload 1
         // c8: athrow
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      V getAndRecordStats(K var1, int var2, LocalCache.LoadingValueReference<K, V> var3, ListenableFuture<V> var4) throws ExecutionException {
         Object var6;
         try {
            var6 = Uninterruptibles.getUninterruptibly(var4);
         } finally {
            ;
         }

         Throwable var10000;
         label97:
         if (var6 != null) {
            try {
               this.statsCounter.recordLoadSuccess(var3.elapsedNanos());
               this.storeLoadedValue((K)var1, var2, var3, (V)var6);
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var10001 = false;
               break label97;
            }

            if (var6 == null) {
               this.statsCounter.recordLoadException(var3.elapsedNanos());
               this.removeLoadingValue((K)var1, var2, var3);
            }

            return (V)var6;
         } else {
            label96:
            try {
               String var8 = String.valueOf(var1);
               int var5 = String.valueOf(var8).length();
               StringBuilder var7 = new StringBuilder(var5 + 35);
               var7.append("CacheLoader returned null for key ");
               var7.append(var8);
               var7.append(".");
               CacheLoader.InvalidCacheLoadException var22 = new CacheLoader.InvalidCacheLoadException(var7.toString());
               throw var22;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var23 = false;
               break label96;
            }
         }

         Throwable var21 = var10000;
         if (var6 == null) {
            this.statsCounter.recordLoadException(var3.elapsedNanos());
            this.removeLoadingValue((K)var1, var2, var3);
         }

         throw var21;
      }

      @NullableDecl
      ReferenceEntry<K, V> getEntry(Object var1, int var2) {
         for (ReferenceEntry var3 = this.getFirst(var2); var3 != null; var3 = var3.getNext()) {
            if (var3.getHash() == var2) {
               Object var4 = var3.getKey();
               if (var4 == null) {
                  this.tryDrainReferenceQueues();
               } else if (this.map.keyEquivalence.equivalent(var1, var4)) {
                  return var3;
               }
            }
         }

         return null;
      }

      ReferenceEntry<K, V> getFirst(int var1) {
         AtomicReferenceArray var2 = this.table;
         return (ReferenceEntry<K, V>)var2.get(var1 & var2.length() - 1);
      }

      @NullableDecl
      ReferenceEntry<K, V> getLiveEntry(Object var1, int var2, long var3) {
         var1 = this.getEntry(var1, var2);
         if (var1 == null) {
            return null;
         } else if (this.map.isExpired(var1, var3)) {
            this.tryExpireEntries(var3);
            return null;
         } else {
            return var1;
         }
      }

      V getLiveValue(ReferenceEntry<K, V> var1, long var2) {
         if (var1.getKey() == null) {
            this.tryDrainReferenceQueues();
            return null;
         } else {
            Object var4 = var1.getValueReference().get();
            if (var4 == null) {
               this.tryDrainReferenceQueues();
               return null;
            } else if (this.map.isExpired(var1, var2)) {
               this.tryExpireEntries(var2);
               return null;
            } else {
               return (V)var4;
            }
         }
      }

      ReferenceEntry<K, V> getNextEvictable() {
         for (ReferenceEntry var1 : this.accessQueue) {
            if (var1.getValueReference().getWeight() > 0) {
               return var1;
            }
         }

         throw new AssertionError();
      }

      void initTable(AtomicReferenceArray<ReferenceEntry<K, V>> var1) {
         this.threshold = var1.length() * 3 / 4;
         if (!this.map.customWeigher()) {
            int var2 = this.threshold;
            if ((long)var2 == this.maxSegmentWeight) {
               this.threshold = var2 + 1;
            }
         }

         this.table = var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @NullableDecl
      LocalCache.LoadingValueReference<K, V> insertLoadingValueReference(K var1, int var2, boolean var3) {
         this.lock();

         label365: {
            Throwable var10000;
            label369: {
               int var4;
               long var5;
               ReferenceEntry var8;
               AtomicReferenceArray var9;
               try {
                  var5 = this.map.ticker.read();
                  this.preWriteCleanup(var5);
                  var9 = this.table;
                  var4 = var9.length() - 1 & var2;
                  var8 = (ReferenceEntry)var9.get(var4);
               } catch (Throwable var64) {
                  var10000 = var64;
                  boolean var10001 = false;
                  break label369;
               }

               ReferenceEntry var7 = var8;

               while (true) {
                  if (var7 == null) {
                     try {
                        this.modCount++;
                        var70 = new LocalCache.LoadingValueReference();
                        var1 = this.newEntry((K)var1, var2, var8);
                        var1.setValueReference(var70);
                        var9.set(var4, var1);
                     } catch (Throwable var61) {
                        var10000 = var61;
                        boolean var77 = false;
                        break;
                     }

                     this.unlock();
                     this.postWriteCleanup();
                     return var70;
                  }

                  label360: {
                     label359: {
                        Object var10;
                        try {
                           var10 = var7.getKey();
                           if (var7.getHash() != var2) {
                              break label359;
                           }
                        } catch (Throwable var66) {
                           var10000 = var66;
                           boolean var72 = false;
                           break;
                        }

                        if (var10 != null) {
                           try {
                              if (this.map.keyEquivalence.equivalent(var1, var10)) {
                                 var1 = var7.getValueReference();
                                 if (var1.isLoading()) {
                                    break label365;
                                 }
                                 break label360;
                              }
                           } catch (Throwable var65) {
                              var10000 = var65;
                              boolean var73 = false;
                              break;
                           }
                        }
                     }

                     try {
                        var7 = var7.getNext();
                        continue;
                     } catch (Throwable var63) {
                        var10000 = var63;
                        boolean var76 = false;
                        break;
                     }
                  }

                  if (var3) {
                     try {
                        if (var5 - var7.getWriteTime() < this.map.refreshNanos) {
                           break label365;
                        }
                     } catch (Throwable var62) {
                        var10000 = var62;
                        boolean var74 = false;
                        break;
                     }
                  }

                  try {
                     this.modCount++;
                     var71 = new LocalCache.LoadingValueReference(var1);
                     var7.setValueReference(var71);
                  } catch (Throwable var60) {
                     var10000 = var60;
                     boolean var75 = false;
                     break;
                  }

                  this.unlock();
                  this.postWriteCleanup();
                  return var71;
               }
            }

            Throwable var68 = var10000;
            this.unlock();
            this.postWriteCleanup();
            throw var68;
         }

         this.unlock();
         this.postWriteCleanup();
         return null;
      }

      ListenableFuture<V> loadAsync(K var1, int var2, LocalCache.LoadingValueReference<K, V> var3, CacheLoader<? super K, V> var4) {
         ListenableFuture var5 = var3.loadFuture(var1, var4);
         var5.addListener(
            new Runnable(this, var1, var2, var3, var5) {
               final LocalCache.Segment this$0;
               final int val$hash;
               final Object val$key;
               final ListenableFuture val$loadingFuture;
               final LocalCache.LoadingValueReference val$loadingValueReference;

               {
                  this.this$0 = var1;
                  this.val$key = var2;
                  this.val$hash = var3;
                  this.val$loadingValueReference = var4;
                  this.val$loadingFuture = var5;
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public void run() {
                  try {
                     this.this$0.getAndRecordStats(this.val$key, this.val$hash, this.val$loadingValueReference, this.val$loadingFuture);
                  } catch (Throwable var3) {
                     LocalCache.logger.log(Level.WARNING, "Exception thrown during refresh", var3);
                     this.val$loadingValueReference.setException(var3);
                     return;
                  }
               }
            },
            MoreExecutors.directExecutor()
         );
         return var5;
      }

      V loadSync(K var1, int var2, LocalCache.LoadingValueReference<K, V> var3, CacheLoader<? super K, V> var4) throws ExecutionException {
         return this.getAndRecordStats((K)var1, var2, var3, var3.loadFuture(var1, var4));
      }

      V lockedGetOrLoad(K param1, int param2, CacheLoader<? super K, V> param3) throws ExecutionException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.RuntimeException: parsing failure!
         //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
         //
         // Bytecode:
         // 000: aload 0
         // 001: invokevirtual com/google/common/cache/LocalCache$Segment.lock ()V
         // 004: aload 0
         // 005: getfield com/google/common/cache/LocalCache$Segment.map Lcom/google/common/cache/LocalCache;
         // 008: getfield com/google/common/cache/LocalCache.ticker Lcom/google/common/base/Ticker;
         // 00b: invokevirtual com/google/common/base/Ticker.read ()J
         // 00e: lstore 6
         // 010: aload 0
         // 011: lload 6
         // 013: invokevirtual com/google/common/cache/LocalCache$Segment.preWriteCleanup (J)V
         // 016: aload 0
         // 017: getfield com/google/common/cache/LocalCache$Segment.count I
         // 01a: istore 4
         // 01c: aload 0
         // 01d: getfield com/google/common/cache/LocalCache$Segment.table Ljava/util/concurrent/atomic/AtomicReferenceArray;
         // 020: astore 13
         // 022: iload 2
         // 023: aload 13
         // 025: invokevirtual java/util/concurrent/atomic/AtomicReferenceArray.length ()I
         // 028: bipush 1
         // 029: isub
         // 02a: iand
         // 02b: istore 5
         // 02d: aload 13
         // 02f: iload 5
         // 031: invokevirtual java/util/concurrent/atomic/AtomicReferenceArray.get (I)Ljava/lang/Object;
         // 034: checkcast com/google/common/cache/ReferenceEntry
         // 037: astore 12
         // 039: aload 12
         // 03b: astore 8
         // 03d: aconst_null
         // 03e: astore 11
         // 040: aload 8
         // 042: ifnull 11c
         // 045: aload 8
         // 047: invokeinterface com/google/common/cache/ReferenceEntry.getKey ()Ljava/lang/Object; 1
         // 04c: astore 14
         // 04e: aload 8
         // 050: invokeinterface com/google/common/cache/ReferenceEntry.getHash ()I 1
         // 055: iload 2
         // 056: if_icmpne 110
         // 059: aload 14
         // 05b: ifnull 110
         // 05e: aload 0
         // 05f: getfield com/google/common/cache/LocalCache$Segment.map Lcom/google/common/cache/LocalCache;
         // 062: getfield com/google/common/cache/LocalCache.keyEquivalence Lcom/google/common/base/Equivalence;
         // 065: aload 1
         // 066: aload 14
         // 068: invokevirtual com/google/common/base/Equivalence.equivalent (Ljava/lang/Object;Ljava/lang/Object;)Z
         // 06b: ifeq 110
         // 06e: aload 8
         // 070: invokeinterface com/google/common/cache/ReferenceEntry.getValueReference ()Lcom/google/common/cache/LocalCache$ValueReference; 1
         // 075: astore 9
         // 077: aload 9
         // 079: invokeinterface com/google/common/cache/LocalCache$ValueReference.isLoading ()Z 1
         // 07e: ifeq 08b
         // 081: bipush 0
         // 082: istore 4
         // 084: aload 9
         // 086: astore 10
         // 088: goto 126
         // 08b: aload 9
         // 08d: invokeinterface com/google/common/cache/LocalCache$ValueReference.get ()Ljava/lang/Object; 1
         // 092: astore 10
         // 094: aload 10
         // 096: ifnonnull 0af
         // 099: aload 0
         // 09a: aload 14
         // 09c: iload 2
         // 09d: aload 10
         // 09f: aload 9
         // 0a1: invokeinterface com/google/common/cache/LocalCache$ValueReference.getWeight ()I 1
         // 0a6: getstatic com/google/common/cache/RemovalCause.COLLECTED Lcom/google/common/cache/RemovalCause;
         // 0a9: invokevirtual com/google/common/cache/LocalCache$Segment.enqueueNotification (Ljava/lang/Object;ILjava/lang/Object;ILcom/google/common/cache/RemovalCause;)V
         // 0ac: goto 0d0
         // 0af: aload 0
         // 0b0: getfield com/google/common/cache/LocalCache$Segment.map Lcom/google/common/cache/LocalCache;
         // 0b3: aload 8
         // 0b5: lload 6
         // 0b7: invokevirtual com/google/common/cache/LocalCache.isExpired (Lcom/google/common/cache/ReferenceEntry;J)Z
         // 0ba: ifeq 0f3
         // 0bd: aload 0
         // 0be: aload 14
         // 0c0: iload 2
         // 0c1: aload 10
         // 0c3: aload 9
         // 0c5: invokeinterface com/google/common/cache/LocalCache$ValueReference.getWeight ()I 1
         // 0ca: getstatic com/google/common/cache/RemovalCause.EXPIRED Lcom/google/common/cache/RemovalCause;
         // 0cd: invokevirtual com/google/common/cache/LocalCache$Segment.enqueueNotification (Ljava/lang/Object;ILjava/lang/Object;ILcom/google/common/cache/RemovalCause;)V
         // 0d0: aload 0
         // 0d1: getfield com/google/common/cache/LocalCache$Segment.writeQueue Ljava/util/Queue;
         // 0d4: aload 8
         // 0d6: invokeinterface java/util/Queue.remove (Ljava/lang/Object;)Z 2
         // 0db: pop
         // 0dc: aload 0
         // 0dd: getfield com/google/common/cache/LocalCache$Segment.accessQueue Ljava/util/Queue;
         // 0e0: aload 8
         // 0e2: invokeinterface java/util/Queue.remove (Ljava/lang/Object;)Z 2
         // 0e7: pop
         // 0e8: aload 0
         // 0e9: iload 4
         // 0eb: bipush 1
         // 0ec: isub
         // 0ed: putfield com/google/common/cache/LocalCache$Segment.count I
         // 0f0: goto 11f
         // 0f3: aload 0
         // 0f4: aload 8
         // 0f6: lload 6
         // 0f8: invokevirtual com/google/common/cache/LocalCache$Segment.recordLockedRead (Lcom/google/common/cache/ReferenceEntry;J)V
         // 0fb: aload 0
         // 0fc: getfield com/google/common/cache/LocalCache$Segment.statsCounter Lcom/google/common/cache/AbstractCache$StatsCounter;
         // 0ff: bipush 1
         // 100: invokeinterface com/google/common/cache/AbstractCache$StatsCounter.recordHits (I)V 2
         // 105: aload 0
         // 106: invokevirtual com/google/common/cache/LocalCache$Segment.unlock ()V
         // 109: aload 0
         // 10a: invokevirtual com/google/common/cache/LocalCache$Segment.postWriteCleanup ()V
         // 10d: aload 10
         // 10f: areturn
         // 110: aload 8
         // 112: invokeinterface com/google/common/cache/ReferenceEntry.getNext ()Lcom/google/common/cache/ReferenceEntry; 1
         // 117: astore 8
         // 119: goto 03d
         // 11c: aconst_null
         // 11d: astore 9
         // 11f: bipush 1
         // 120: istore 4
         // 122: aload 9
         // 124: astore 10
         // 126: aload 8
         // 128: astore 9
         // 12a: iload 4
         // 12c: ifeq 16a
         // 12f: new com/google/common/cache/LocalCache$LoadingValueReference
         // 132: astore 11
         // 134: aload 11
         // 136: invokespecial com/google/common/cache/LocalCache$LoadingValueReference.<init> ()V
         // 139: aload 8
         // 13b: ifnonnull 15d
         // 13e: aload 0
         // 13f: aload 1
         // 140: iload 2
         // 141: aload 12
         // 143: invokevirtual com/google/common/cache/LocalCache$Segment.newEntry (Ljava/lang/Object;ILcom/google/common/cache/ReferenceEntry;)Lcom/google/common/cache/ReferenceEntry;
         // 146: astore 9
         // 148: aload 9
         // 14a: aload 11
         // 14c: invokeinterface com/google/common/cache/ReferenceEntry.setValueReference (Lcom/google/common/cache/LocalCache$ValueReference;)V 2
         // 151: aload 13
         // 153: iload 5
         // 155: aload 9
         // 157: invokevirtual java/util/concurrent/atomic/AtomicReferenceArray.set (ILjava/lang/Object;)V
         // 15a: goto 16a
         // 15d: aload 8
         // 15f: aload 11
         // 161: invokeinterface com/google/common/cache/ReferenceEntry.setValueReference (Lcom/google/common/cache/LocalCache$ValueReference;)V 2
         // 166: aload 8
         // 168: astore 9
         // 16a: aload 0
         // 16b: invokevirtual com/google/common/cache/LocalCache$Segment.unlock ()V
         // 16e: aload 0
         // 16f: invokevirtual com/google/common/cache/LocalCache$Segment.postWriteCleanup ()V
         // 172: iload 4
         // 174: ifeq 1a6
         // 177: aload 9
         // 179: monitorenter
         // 17a: aload 0
         // 17b: aload 1
         // 17c: iload 2
         // 17d: aload 11
         // 17f: aload 3
         // 180: invokevirtual com/google/common/cache/LocalCache$Segment.loadSync (Ljava/lang/Object;ILcom/google/common/cache/LocalCache$LoadingValueReference;Lcom/google/common/cache/CacheLoader;)Ljava/lang/Object;
         // 183: astore 1
         // 184: aload 9
         // 186: monitorexit
         // 187: aload 0
         // 188: getfield com/google/common/cache/LocalCache$Segment.statsCounter Lcom/google/common/cache/AbstractCache$StatsCounter;
         // 18b: bipush 1
         // 18c: invokeinterface com/google/common/cache/AbstractCache$StatsCounter.recordMisses (I)V 2
         // 191: aload 1
         // 192: areturn
         // 193: astore 1
         // 194: aload 9
         // 196: monitorexit
         // 197: aload 1
         // 198: athrow
         // 199: astore 1
         // 19a: aload 0
         // 19b: getfield com/google/common/cache/LocalCache$Segment.statsCounter Lcom/google/common/cache/AbstractCache$StatsCounter;
         // 19e: bipush 1
         // 19f: invokeinterface com/google/common/cache/AbstractCache$StatsCounter.recordMisses (I)V 2
         // 1a4: aload 1
         // 1a5: athrow
         // 1a6: aload 0
         // 1a7: aload 9
         // 1a9: aload 1
         // 1aa: aload 10
         // 1ac: invokevirtual com/google/common/cache/LocalCache$Segment.waitForLoadingValue (Lcom/google/common/cache/ReferenceEntry;Ljava/lang/Object;Lcom/google/common/cache/LocalCache$ValueReference;)Ljava/lang/Object;
         // 1af: areturn
         // 1b0: astore 1
         // 1b1: aload 0
         // 1b2: invokevirtual com/google/common/cache/LocalCache$Segment.unlock ()V
         // 1b5: aload 0
         // 1b6: invokevirtual com/google/common/cache/LocalCache$Segment.postWriteCleanup ()V
         // 1b9: aload 1
         // 1ba: athrow
      }

      ReferenceEntry<K, V> newEntry(K var1, int var2, @NullableDecl ReferenceEntry<K, V> var3) {
         return this.map.entryFactory.newEntry(this, Preconditions.checkNotNull((K)var1), var2, var3);
      }

      AtomicReferenceArray<ReferenceEntry<K, V>> newEntryArray(int var1) {
         return new AtomicReferenceArray<>(var1);
      }

      void postReadCleanup() {
         if ((this.readCount.incrementAndGet() & 63) == 0) {
            this.cleanUp();
         }
      }

      void postWriteCleanup() {
         this.runUnlockedCleanup();
      }

      void preWriteCleanup(long var1) {
         this.runLockedCleanup(var1);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @NullableDecl
      V put(K var1, int var2, V var3, boolean var4) {
         this.lock();

         label729: {
            Throwable var10000;
            label733: {
               long var6;
               try {
                  var6 = this.map.ticker.read();
                  this.preWriteCleanup(var6);
                  if (this.count + 1 > this.threshold) {
                     this.expand();
                  }
               } catch (Throwable var143) {
                  var10000 = var143;
                  boolean var10001 = false;
                  break label733;
               }

               int var5;
               ReferenceEntry var9;
               AtomicReferenceArray var10;
               try {
                  var10 = this.table;
                  var5 = var2 & var10.length() - 1;
                  var9 = (ReferenceEntry)var10.get(var5);
               } catch (Throwable var142) {
                  var10000 = var142;
                  boolean var149 = false;
                  break label733;
               }

               ReferenceEntry var8 = var9;

               while (true) {
                  if (var8 == null) {
                     try {
                        this.modCount++;
                        var8 = this.newEntry((K)var1, var2, var9);
                        this.setValue(var8, (K)var1, (V)var3, var6);
                        var10.set(var5, var8);
                        this.count++;
                        this.evictEntries(var8);
                        break label729;
                     } catch (Throwable var138) {
                        var10000 = var138;
                        boolean var158 = false;
                        break label733;
                     }
                  }

                  label717: {
                     Object var11;
                     try {
                        var11 = var8.getKey();
                        if (var8.getHash() != var2) {
                           break label717;
                        }
                     } catch (Throwable var141) {
                        var10000 = var141;
                        boolean var150 = false;
                        break label733;
                     }

                     if (var11 != null) {
                        try {
                           if (this.map.keyEquivalence.equivalent(var1, var11)) {
                              var148 = var8.getValueReference();
                              var9 = (ReferenceEntry)var148.get();
                              break;
                           }
                        } catch (Throwable var140) {
                           var10000 = var140;
                           boolean var151 = false;
                           break label733;
                        }
                     }
                  }

                  try {
                     var8 = var8.getNext();
                  } catch (Throwable var139) {
                     var10000 = var139;
                     boolean var157 = false;
                     break label733;
                  }
               }

               label704:
               if (var9 == null) {
                  label701: {
                     try {
                        this.modCount++;
                        if (var148.isActive()) {
                           this.enqueueNotification((K)var1, var2, (V)var9, var148.getWeight(), RemovalCause.COLLECTED);
                           this.setValue(var8, (K)var1, (V)var3, var6);
                           var2 = this.count;
                           break label701;
                        }
                     } catch (Throwable var137) {
                        var10000 = var137;
                        boolean var152 = false;
                        break label704;
                     }

                     try {
                        this.setValue(var8, (K)var1, (V)var3, var6);
                        var2 = this.count + 1;
                     } catch (Throwable var136) {
                        var10000 = var136;
                        boolean var153 = false;
                        break label704;
                     }
                  }

                  label692:
                  try {
                     this.count = var2;
                     this.evictEntries(var8);
                     break label729;
                  } catch (Throwable var135) {
                     var10000 = var135;
                     boolean var154 = false;
                     break label692;
                  }
               } else {
                  label689: {
                     if (var4) {
                        try {
                           this.recordLockedRead(var8, var6);
                        } catch (Throwable var134) {
                           var10000 = var134;
                           boolean var155 = false;
                           break label689;
                        }
                     } else {
                        try {
                           this.modCount++;
                           this.enqueueNotification((K)var1, var2, (V)var9, var148.getWeight(), RemovalCause.REPLACED);
                           this.setValue(var8, (K)var1, (V)var3, var6);
                           this.evictEntries(var8);
                        } catch (Throwable var133) {
                           var10000 = var133;
                           boolean var156 = false;
                           break label689;
                        }
                     }

                     this.unlock();
                     this.postWriteCleanup();
                     return (V)var9;
                  }
               }
            }

            var1 = var10000;
            this.unlock();
            this.postWriteCleanup();
            throw var1;
         }

         this.unlock();
         this.postWriteCleanup();
         return null;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean reclaimKey(ReferenceEntry<K, V> var1, int var2) {
         this.lock();

         label105: {
            Throwable var10000;
            label109: {
               int var3;
               ReferenceEntry var5;
               AtomicReferenceArray var6;
               try {
                  var6 = this.table;
                  var3 = var6.length() - 1 & var2;
                  var5 = (ReferenceEntry)var6.get(var3);
               } catch (Throwable var18) {
                  var10000 = var18;
                  boolean var10001 = false;
                  break label109;
               }

               ReferenceEntry var4 = var5;

               while (true) {
                  if (var4 == null) {
                     this.unlock();
                     this.postWriteCleanup();
                     return false;
                  }

                  if (var4 == var1) {
                     try {
                        this.modCount++;
                        var1 = this.removeValueFromChain(
                           var5, var4, (K)var4.getKey(), var2, (V)var4.getValueReference().get(), var4.getValueReference(), RemovalCause.COLLECTED
                        );
                        var2 = this.count;
                        var6.set(var3, var1);
                        this.count = var2 - 1;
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
            this.postWriteCleanup();
            throw var19;
         }

         this.unlock();
         this.postWriteCleanup();
         return true;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean reclaimValue(K var1, int var2, LocalCache.ValueReference<K, V> var3) {
         this.lock();

         Throwable var10000;
         label245: {
            int var4;
            ReferenceEntry var6;
            AtomicReferenceArray var7;
            try {
               var7 = this.table;
               var4 = var7.length() - 1 & var2;
               var6 = (ReferenceEntry)var7.get(var4);
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var10001 = false;
               break label245;
            }

            ReferenceEntry var5 = var6;

            while (true) {
               if (var5 == null) {
                  this.unlock();
                  if (!this.isHeldByCurrentThread()) {
                     this.postWriteCleanup();
                  }

                  return false;
               }

               label247: {
                  label233: {
                     label232: {
                        Object var8;
                        try {
                           var8 = var5.getKey();
                           if (var5.getHash() != var2) {
                              break label232;
                           }
                        } catch (Throwable var27) {
                           var10000 = var27;
                           boolean var32 = false;
                           break;
                        }

                        if (var8 != null) {
                           try {
                              if (this.map.keyEquivalence.equivalent(var1, var8)) {
                                 if (var5.getValueReference() == var3) {
                                    this.modCount++;
                                    var1 = this.removeValueFromChain(var6, var5, (K)var8, var2, (V)var3.get(), var3, RemovalCause.COLLECTED);
                                    var2 = this.count;
                                    var7.set(var4, var1);
                                    this.count = var2 - 1;
                                    break label247;
                                 }
                                 break label233;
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
                  if (!this.isHeldByCurrentThread()) {
                     this.postWriteCleanup();
                  }

                  return false;
               }

               this.unlock();
               if (!this.isHeldByCurrentThread()) {
                  this.postWriteCleanup();
               }

               return true;
            }
         }

         Throwable var30 = var10000;
         this.unlock();
         if (!this.isHeldByCurrentThread()) {
            this.postWriteCleanup();
         }

         throw var30;
      }

      void recordLockedRead(ReferenceEntry<K, V> var1, long var2) {
         if (this.map.recordsAccess()) {
            var1.setAccessTime(var2);
         }

         this.accessQueue.add(var1);
      }

      void recordRead(ReferenceEntry<K, V> var1, long var2) {
         if (this.map.recordsAccess()) {
            var1.setAccessTime(var2);
         }

         this.recencyQueue.add(var1);
      }

      void recordWrite(ReferenceEntry<K, V> var1, int var2, long var3) {
         this.drainRecencyQueue();
         this.totalWeight += (long)var2;
         if (this.map.recordsAccess()) {
            var1.setAccessTime(var3);
         }

         if (this.map.recordsWrite()) {
            var1.setWriteTime(var3);
         }

         this.accessQueue.add(var1);
         this.writeQueue.add(var1);
      }

      @NullableDecl
      V refresh(K var1, int var2, CacheLoader<? super K, V> var3, boolean var4) {
         LocalCache.LoadingValueReference var5 = this.insertLoadingValueReference((K)var1, var2, var4);
         if (var5 == null) {
            return null;
         } else {
            var1 = this.loadAsync((K)var1, var2, var5, var3);
            if (var1.isDone()) {
               try {
                  return Uninterruptibles.getUninterruptibly(var1);
               } finally {
                  return null;
               }
            } else {
               return null;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @NullableDecl
      V remove(Object var1, int var2) {
         this.lock();

         label358: {
            Throwable var10000;
            label362: {
               int var3;
               ReferenceEntry var5;
               AtomicReferenceArray var6;
               try {
                  this.preWriteCleanup(this.map.ticker.read());
                  var6 = this.table;
                  var3 = var6.length() - 1 & var2;
                  var5 = (ReferenceEntry)var6.get(var3);
               } catch (Throwable var65) {
                  var10000 = var65;
                  boolean var10001 = false;
                  break label362;
               }

               ReferenceEntry var4 = var5;

               Object var7;
               Object var8;
               LocalCache.ValueReference var9;
               while (true) {
                  if (var4 == null) {
                     break label358;
                  }

                  label349: {
                     try {
                        var8 = var4.getKey();
                        if (var4.getHash() != var2) {
                           break label349;
                        }
                     } catch (Throwable var64) {
                        var10000 = var64;
                        boolean var70 = false;
                        break label362;
                     }

                     if (var8 != null) {
                        try {
                           if (this.map.keyEquivalence.equivalent(var1, var8)) {
                              var9 = var4.getValueReference();
                              var7 = var9.get();
                              break;
                           }
                        } catch (Throwable var63) {
                           var10000 = var63;
                           boolean var71 = false;
                           break label362;
                        }
                     }
                  }

                  try {
                     var4 = var4.getNext();
                  } catch (Throwable var62) {
                     var10000 = var62;
                     boolean var75 = false;
                     break label362;
                  }
               }

               if (var7 != null) {
                  try {
                     var1 = RemovalCause.EXPLICIT;
                  } catch (Throwable var61) {
                     var10000 = var61;
                     boolean var72 = false;
                     break label362;
                  }
               } else {
                  try {
                     if (!var9.isActive()) {
                        break label358;
                     }

                     var1 = RemovalCause.COLLECTED;
                  } catch (Throwable var60) {
                     var10000 = var60;
                     boolean var73 = false;
                     break label362;
                  }
               }

               try {
                  this.modCount++;
                  ReferenceEntry var67 = this.removeValueFromChain(var5, var4, (K)var8, var2, (V)var7, var9, var1);
                  var2 = this.count;
                  var6.set(var3, var67);
                  this.count = var2 - 1;
               } catch (Throwable var59) {
                  var10000 = var59;
                  boolean var74 = false;
                  break label362;
               }

               this.unlock();
               this.postWriteCleanup();
               return (V)var7;
            }

            Throwable var68 = var10000;
            this.unlock();
            this.postWriteCleanup();
            throw var68;
         }

         this.unlock();
         this.postWriteCleanup();
         return null;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean remove(Object var1, int var2, Object var3) {
         this.lock();

         label479: {
            Throwable var10000;
            label483: {
               int var4;
               AtomicReferenceArray var8;
               try {
                  this.preWriteCleanup(this.map.ticker.read());
                  var8 = this.table;
                  var4 = var8.length();
               } catch (Throwable var65) {
                  var10000 = var65;
                  boolean var10001 = false;
                  break label483;
               }

               boolean var5 = true;
               var4 = var4 - 1 & var2;

               ReferenceEntry var7;
               try {
                  var7 = (ReferenceEntry)var8.get(var4);
               } catch (Throwable var64) {
                  var10000 = var64;
                  boolean var74 = false;
                  break label483;
               }

               ReferenceEntry var6 = var7;

               while (true) {
                  if (var6 == null) {
                     break label479;
                  }

                  Object var9;
                  LocalCache.ValueReference var10;
                  Object var11;
                  label474: {
                     label488: {
                        try {
                           var9 = var6.getKey();
                           if (var6.getHash() != var2) {
                              break label488;
                           }
                        } catch (Throwable var66) {
                           var10000 = var66;
                           boolean var75 = false;
                           break;
                        }

                        label460:
                        if (var9 != null) {
                           try {
                              if (!this.map.keyEquivalence.equivalent(var1, var9)) {
                                 break label460;
                              }

                              var10 = var6.getValueReference();
                              var11 = var10.get();
                              if (this.map.valueEquivalence.equivalent(var3, var11)) {
                                 var1 = RemovalCause.EXPLICIT;
                                 break label474;
                              }
                           } catch (Throwable var67) {
                              var10000 = var67;
                              boolean var76 = false;
                              break;
                           }

                           if (var11 != null) {
                              break label479;
                           }

                           try {
                              if (!var10.isActive()) {
                                 break label479;
                              }

                              var1 = RemovalCause.COLLECTED;
                              break label474;
                           } catch (Throwable var62) {
                              var10000 = var62;
                              boolean var77 = false;
                              break;
                           }
                        }
                     }

                     try {
                        var6 = var6.getNext();
                        continue;
                     } catch (Throwable var63) {
                        var10000 = var63;
                        boolean var79 = false;
                        break;
                     }
                  }

                  try {
                     this.modCount++;
                     ReferenceEntry var71 = this.removeValueFromChain(var7, var6, (K)var9, var2, (V)var11, var10, var1);
                     var2 = this.count;
                     var8.set(var4, var71);
                     this.count = var2 - 1;
                     var3 = RemovalCause.EXPLICIT;
                  } catch (Throwable var61) {
                     var10000 = var61;
                     boolean var78 = false;
                     break;
                  }

                  if (var1 != var3) {
                     var5 = false;
                  }

                  this.unlock();
                  this.postWriteCleanup();
                  return var5;
               }
            }

            Throwable var69 = var10000;
            this.unlock();
            this.postWriteCleanup();
            throw var69;
         }

         this.unlock();
         this.postWriteCleanup();
         return false;
      }

      void removeCollectedEntry(ReferenceEntry<K, V> var1) {
         this.enqueueNotification(
            (K)var1.getKey(), var1.getHash(), (V)var1.getValueReference().get(), var1.getValueReference().getWeight(), RemovalCause.COLLECTED
         );
         this.writeQueue.remove(var1);
         this.accessQueue.remove(var1);
      }

      boolean removeEntry(ReferenceEntry<K, V> var1, int var2, RemovalCause var3) {
         AtomicReferenceArray var7 = this.table;
         int var4 = var7.length() - 1 & var2;
         ReferenceEntry var6 = (ReferenceEntry)var7.get(var4);

         for (ReferenceEntry var5 = var6; var5 != null; var5 = var5.getNext()) {
            if (var5 == var1) {
               this.modCount++;
               var1 = this.removeValueFromChain(var6, var5, (K)var5.getKey(), var2, (V)var5.getValueReference().get(), var5.getValueReference(), var3);
               var2 = this.count;
               var7.set(var4, var1);
               this.count = var2 - 1;
               return true;
            }
         }

         return false;
      }

      @NullableDecl
      ReferenceEntry<K, V> removeEntryFromChain(ReferenceEntry<K, V> var1, ReferenceEntry<K, V> var2) {
         int var3 = this.count;
         ReferenceEntry var4 = var2.getNext();

         while (var1 != var2) {
            ReferenceEntry var5 = this.copyEntry(var1, var4);
            if (var5 != null) {
               var4 = var5;
            } else {
               this.removeCollectedEntry(var1);
               var3--;
            }

            var1 = var1.getNext();
         }

         this.count = var3;
         return var4;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean removeLoadingValue(K var1, int var2, LocalCache.LoadingValueReference<K, V> var3) {
         this.lock();

         Throwable var10000;
         label266: {
            int var4;
            ReferenceEntry var6;
            AtomicReferenceArray var7;
            try {
               var7 = this.table;
               var4 = var7.length() - 1 & var2;
               var6 = (ReferenceEntry)var7.get(var4);
            } catch (Throwable var38) {
               var10000 = var38;
               boolean var10001 = false;
               break label266;
            }

            ReferenceEntry var5 = var6;

            label257: {
               while (var5 != null) {
                  label253: {
                     label252: {
                        Object var8;
                        try {
                           var8 = var5.getKey();
                           if (var5.getHash() != var2) {
                              break label252;
                           }
                        } catch (Throwable var37) {
                           var10000 = var37;
                           boolean var40 = false;
                           break label266;
                        }

                        if (var8 != null) {
                           try {
                              if (this.map.keyEquivalence.equivalent(var1, var8)) {
                                 if (var5.getValueReference() != var3) {
                                    break;
                                 }

                                 if (var3.isActive()) {
                                    var5.setValueReference(var3.getOldValue());
                                    break label257;
                                 }
                                 break label253;
                              }
                           } catch (Throwable var36) {
                              var10000 = var36;
                              boolean var41 = false;
                              break label266;
                           }
                        }
                     }

                     try {
                        var5 = var5.getNext();
                        continue;
                     } catch (Throwable var35) {
                        var10000 = var35;
                        boolean var43 = false;
                        break label266;
                     }
                  }

                  try {
                     var7.set(var4, this.removeEntryFromChain(var6, var5));
                     break label257;
                  } catch (Throwable var34) {
                     var10000 = var34;
                     boolean var42 = false;
                     break label266;
                  }
               }

               this.unlock();
               this.postWriteCleanup();
               return false;
            }

            this.unlock();
            this.postWriteCleanup();
            return true;
         }

         var1 = var10000;
         this.unlock();
         this.postWriteCleanup();
         throw var1;
      }

      @NullableDecl
      ReferenceEntry<K, V> removeValueFromChain(
         ReferenceEntry<K, V> var1, ReferenceEntry<K, V> var2, @NullableDecl K var3, int var4, V var5, LocalCache.ValueReference<K, V> var6, RemovalCause var7
      ) {
         this.enqueueNotification((K)var3, var4, (V)var5, var6.getWeight(), var7);
         this.writeQueue.remove(var2);
         this.accessQueue.remove(var2);
         if (var6.isLoading()) {
            var6.notifyNewValue(null);
            return var1;
         } else {
            return this.removeEntryFromChain(var1, var2);
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @NullableDecl
      V replace(K var1, int var2, V var3) {
         this.lock();

         label284: {
            Throwable var10000;
            label288: {
               int var4;
               long var5;
               ReferenceEntry var8;
               AtomicReferenceArray var9;
               try {
                  var5 = this.map.ticker.read();
                  this.preWriteCleanup(var5);
                  var9 = this.table;
                  var4 = var2 & var9.length() - 1;
                  var8 = (ReferenceEntry)var9.get(var4);
               } catch (Throwable var54) {
                  var10000 = var54;
                  boolean var10001 = false;
                  break label288;
               }

               ReferenceEntry var7 = var8;

               Object var10;
               LocalCache.ValueReference var11;
               Object var12;
               while (true) {
                  if (var7 == null) {
                     break label284;
                  }

                  label275: {
                     try {
                        var10 = var7.getKey();
                        if (var7.getHash() != var2) {
                           break label275;
                        }
                     } catch (Throwable var53) {
                        var10000 = var53;
                        boolean var58 = false;
                        break label288;
                     }

                     if (var10 != null) {
                        try {
                           if (this.map.keyEquivalence.equivalent(var1, var10)) {
                              var11 = var7.getValueReference();
                              var12 = var11.get();
                              break;
                           }
                        } catch (Throwable var52) {
                           var10000 = var52;
                           boolean var59 = false;
                           break label288;
                        }
                     }
                  }

                  try {
                     var7 = var7.getNext();
                  } catch (Throwable var51) {
                     var10000 = var51;
                     boolean var62 = false;
                     break label288;
                  }
               }

               if (var12 == null) {
                  label264:
                  try {
                     if (var11.isActive()) {
                        this.modCount++;
                        var1 = this.removeValueFromChain(var8, var7, (K)var10, var2, (V)var12, var11, RemovalCause.COLLECTED);
                        var2 = this.count;
                        var9.set(var4, var1);
                        this.count = var2 - 1;
                     }
                     break label284;
                  } catch (Throwable var50) {
                     var10000 = var50;
                     boolean var60 = false;
                     break label264;
                  }
               } else {
                  label260: {
                     try {
                        this.modCount++;
                        this.enqueueNotification((K)var1, var2, (V)var12, var11.getWeight(), RemovalCause.REPLACED);
                        this.setValue(var7, (K)var1, (V)var3, var5);
                        this.evictEntries(var7);
                     } catch (Throwable var49) {
                        var10000 = var49;
                        boolean var61 = false;
                        break label260;
                     }

                     this.unlock();
                     this.postWriteCleanup();
                     return (V)var12;
                  }
               }
            }

            Throwable var56 = var10000;
            this.unlock();
            this.postWriteCleanup();
            throw var56;
         }

         this.unlock();
         this.postWriteCleanup();
         return null;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean replace(K var1, int var2, V var3, V var4) {
         this.lock();

         Throwable var10000;
         label401: {
            int var5;
            long var6;
            ReferenceEntry var9;
            AtomicReferenceArray var10;
            try {
               var6 = this.map.ticker.read();
               this.preWriteCleanup(var6);
               var10 = this.table;
               var5 = var2 & var10.length() - 1;
               var9 = (ReferenceEntry)var10.get(var5);
            } catch (Throwable var69) {
               var10000 = var69;
               boolean var10001 = false;
               break label401;
            }

            ReferenceEntry var8 = var9;

            while (var8 != null) {
               label403: {
                  Object var11;
                  try {
                     var11 = var8.getKey();
                     if (var8.getHash() != var2) {
                        break label403;
                     }
                  } catch (Throwable var68) {
                     var10000 = var68;
                     boolean var73 = false;
                     break label401;
                  }

                  label385:
                  if (var11 != null) {
                     LocalCache.ValueReference var12;
                     Object var13;
                     try {
                        if (!this.map.keyEquivalence.equivalent(var1, var11)) {
                           break label385;
                        }

                        var12 = var8.getValueReference();
                        var13 = var12.get();
                     } catch (Throwable var67) {
                        var10000 = var67;
                        boolean var74 = false;
                        break label401;
                     }

                     if (var13 == null) {
                        try {
                           if (var12.isActive()) {
                              this.modCount++;
                              var1 = this.removeValueFromChain(var9, var8, (K)var11, var2, (V)var13, var12, RemovalCause.COLLECTED);
                              var2 = this.count;
                              var10.set(var5, var1);
                              this.count = var2 - 1;
                           }
                           break;
                        } catch (Throwable var64) {
                           var10000 = var64;
                           boolean var77 = false;
                           break label401;
                        }
                     }

                     label376: {
                        try {
                           if (this.map.valueEquivalence.equivalent(var3, var13)) {
                              this.modCount++;
                              this.enqueueNotification((K)var1, var2, (V)var13, var12.getWeight(), RemovalCause.REPLACED);
                              this.setValue(var8, (K)var1, (V)var4, var6);
                              this.evictEntries(var8);
                              break label376;
                           }
                        } catch (Throwable var66) {
                           var10000 = var66;
                           boolean var75 = false;
                           break label401;
                        }

                        try {
                           this.recordLockedRead(var8, var6);
                           break;
                        } catch (Throwable var65) {
                           var10000 = var65;
                           boolean var76 = false;
                           break label401;
                        }
                     }

                     this.unlock();
                     this.postWriteCleanup();
                     return true;
                  }
               }

               try {
                  var8 = var8.getNext();
               } catch (Throwable var63) {
                  var10000 = var63;
                  boolean var78 = false;
                  break label401;
               }
            }

            this.unlock();
            this.postWriteCleanup();
            return false;
         }

         Throwable var71 = var10000;
         this.unlock();
         this.postWriteCleanup();
         throw var71;
      }

      void runLockedCleanup(long var1) {
         if (this.tryLock()) {
            try {
               this.drainReferenceQueues();
               this.expireEntries(var1);
               this.readCount.set(0);
            } finally {
               this.unlock();
            }
         }
      }

      void runUnlockedCleanup() {
         if (!this.isHeldByCurrentThread()) {
            this.map.processPendingNotifications();
         }
      }

      V scheduleRefresh(ReferenceEntry<K, V> var1, K var2, int var3, V var4, long var5, CacheLoader<? super K, V> var7) {
         if (this.map.refreshes() && var5 - var1.getWriteTime() > this.map.refreshNanos && !var1.getValueReference().isLoading()) {
            Object var8 = this.refresh((K)var2, var3, var7, true);
            if (var8 != null) {
               return (V)var8;
            }
         }

         return (V)var4;
      }

      void setValue(ReferenceEntry<K, V> var1, K var2, V var3, long var4) {
         LocalCache.ValueReference var8 = var1.getValueReference();
         int var6 = this.map.weigher.weigh((K)var2, (V)var3);
         boolean var7;
         if (var6 >= 0) {
            var7 = true;
         } else {
            var7 = false;
         }

         Preconditions.checkState(var7, "Weights must be non-negative");
         var1.setValueReference(this.map.valueStrength.referenceValue(this, var1, (V)var3, var6));
         this.recordWrite(var1, var6, var4);
         var8.notifyNewValue(var3);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      boolean storeLoadedValue(K var1, int var2, LocalCache.LoadingValueReference<K, V> var3, V var4) {
         this.lock();

         label1289: {
            Throwable var10000;
            label1293: {
               int var6;
               long var7;
               try {
                  var7 = this.map.ticker.read();
                  this.preWriteCleanup(var7);
                  var6 = this.count + 1;
               } catch (Throwable var252) {
                  var10000 = var252;
                  boolean var10001 = false;
                  break label1293;
               }

               int var5 = var6;

               try {
                  if (var6 > this.threshold) {
                     this.expand();
                     var5 = this.count + 1;
                  }
               } catch (Throwable var251) {
                  var10000 = var251;
                  boolean var260 = false;
                  break label1293;
               }

               ReferenceEntry var10;
               AtomicReferenceArray var11;
               try {
                  var11 = this.table;
                  var6 = var2 & var11.length() - 1;
                  var10 = (ReferenceEntry)var11.get(var6);
               } catch (Throwable var250) {
                  var10000 = var250;
                  boolean var261 = false;
                  break label1293;
               }

               ReferenceEntry var9 = var10;

               while (true) {
                  if (var9 == null) {
                     try {
                        this.modCount++;
                        ReferenceEntry var254 = this.newEntry((K)var1, var2, var10);
                        this.setValue(var254, (K)var1, (V)var4, var7);
                        var11.set(var6, var254);
                        this.count = var5;
                        this.evictEntries(var254);
                        break label1289;
                     } catch (Throwable var246) {
                        var10000 = var246;
                        boolean var273 = false;
                        break label1293;
                     }
                  }

                  label1273: {
                     Object var12;
                     try {
                        var12 = var9.getKey();
                        if (var9.getHash() != var2) {
                           break label1273;
                        }
                     } catch (Throwable var249) {
                        var10000 = var249;
                        boolean var262 = false;
                        break label1293;
                     }

                     if (var12 != null) {
                        try {
                           if (this.map.keyEquivalence.equivalent(var1, var12)) {
                              var257 = var9.getValueReference();
                              var259 = var257.get();
                              break;
                           }
                        } catch (Throwable var248) {
                           var10000 = var248;
                           boolean var263 = false;
                           break label1293;
                        }
                     }
                  }

                  try {
                     var9 = var9.getNext();
                  } catch (Throwable var247) {
                     var10000 = var247;
                     boolean var272 = false;
                     break label1293;
                  }
               }

               label1295: {
                  if (var3 != var257) {
                     if (var259 != null) {
                        break label1295;
                     }

                     try {
                        if (var257 == LocalCache.UNSET) {
                           break label1295;
                        }
                     } catch (Throwable var245) {
                        var10000 = var245;
                        boolean var264 = false;
                        break label1293;
                     }
                  }

                  try {
                     this.modCount++;
                  } catch (Throwable var244) {
                     var10000 = var244;
                     boolean var265 = false;
                     break label1293;
                  }

                  var6 = var5;

                  label1297: {
                     try {
                        if (!var3.isActive()) {
                           break label1297;
                        }
                     } catch (Throwable var243) {
                        var10000 = var243;
                        boolean var266 = false;
                        break label1293;
                     }

                     RemovalCause var258;
                     if (var259 == null) {
                        try {
                           var258 = RemovalCause.COLLECTED;
                        } catch (Throwable var242) {
                           var10000 = var242;
                           boolean var267 = false;
                           break label1293;
                        }
                     } else {
                        try {
                           var258 = RemovalCause.REPLACED;
                        } catch (Throwable var241) {
                           var10000 = var241;
                           boolean var268 = false;
                           break label1293;
                        }
                     }

                     try {
                        this.enqueueNotification((K)var1, var2, (V)var259, var3.getWeight(), var258);
                     } catch (Throwable var240) {
                        var10000 = var240;
                        boolean var269 = false;
                        break label1293;
                     }

                     var6 = var5 - 1;
                  }

                  try {
                     this.setValue(var9, (K)var1, (V)var4, var7);
                     this.count = var6;
                     this.evictEntries(var9);
                     break label1289;
                  } catch (Throwable var239) {
                     var10000 = var239;
                     boolean var270 = false;
                     break label1293;
                  }
               }

               try {
                  this.enqueueNotification((K)var1, var2, (V)var4, 0, RemovalCause.REPLACED);
               } catch (Throwable var238) {
                  var10000 = var238;
                  boolean var271 = false;
                  break label1293;
               }

               this.unlock();
               this.postWriteCleanup();
               return false;
            }

            var1 = var10000;
            this.unlock();
            this.postWriteCleanup();
            throw var1;
         }

         this.unlock();
         this.postWriteCleanup();
         return true;
      }

      void tryDrainReferenceQueues() {
         if (this.tryLock()) {
            try {
               this.drainReferenceQueues();
            } finally {
               this.unlock();
            }
         }
      }

      void tryExpireEntries(long var1) {
         if (this.tryLock()) {
            try {
               this.expireEntries(var1);
            } finally {
               this.unlock();
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      V waitForLoadingValue(ReferenceEntry<K, V> var1, K var2, LocalCache.ValueReference<K, V> var3) throws ExecutionException {
         if (var3.isLoading()) {
            Preconditions.checkState(Thread.holdsLock(var1) ^ true, "Recursive load of: %s", var2);

            Throwable var10000;
            label83: {
               try {
                  var20 = var3.waitForValue();
               } catch (Throwable var16) {
                  var10000 = var16;
                  boolean var10001 = false;
                  break label83;
               }

               label80:
               if (var20 != null) {
                  try {
                     this.recordRead(var1, this.map.ticker.read());
                  } catch (Throwable var14) {
                     var10000 = var14;
                     boolean var22 = false;
                     break label80;
                  }

                  this.statsCounter.recordMisses(1);
                  return (V)var20;
               } else {
                  label79:
                  try {
                     String var21 = String.valueOf(var2);
                     int var4 = String.valueOf(var21).length();
                     var2 = new StringBuilder(var4 + 35);
                     var2.append("CacheLoader returned null for key ");
                     var2.append(var21);
                     var2.append(".");
                     CacheLoader.InvalidCacheLoadException var18 = new CacheLoader.InvalidCacheLoadException(var2.toString());
                     throw var18;
                  } catch (Throwable var15) {
                     var10000 = var15;
                     boolean var23 = false;
                     break label79;
                  }
               }
            }

            Throwable var17 = var10000;
            this.statsCounter.recordMisses(1);
            throw var17;
         } else {
            throw new AssertionError();
         }
      }
   }

   static class SoftValueReference<K, V> extends SoftReference<V> implements LocalCache.ValueReference<K, V> {
      final ReferenceEntry<K, V> entry;

      SoftValueReference(ReferenceQueue<V> var1, V var2, ReferenceEntry<K, V> var3) {
         super((V)var2, var1);
         this.entry = var3;
      }

      @Override
      public LocalCache.ValueReference<K, V> copyFor(ReferenceQueue<V> var1, V var2, ReferenceEntry<K, V> var3) {
         return new LocalCache.SoftValueReference<>(var1, (V)var2, var3);
      }

      @Override
      public ReferenceEntry<K, V> getEntry() {
         return this.entry;
      }

      @Override
      public int getWeight() {
         return 1;
      }

      @Override
      public boolean isActive() {
         return true;
      }

      @Override
      public boolean isLoading() {
         return false;
      }

      @Override
      public void notifyNewValue(V var1) {
      }

      @Override
      public V waitForValue() {
         return this.get();
      }
   }

   static enum Strength {
      SOFT {
         @Override
         Equivalence<Object> defaultEquivalence() {
            return Equivalence.identity();
         }

         @Override
         <K, V> LocalCache.ValueReference<K, V> referenceValue(LocalCache.Segment<K, V> var1, ReferenceEntry<K, V> var2, V var3, int var4) {
            Object var5;
            if (var4 == 1) {
               var5 = new LocalCache.SoftValueReference<>(var1.valueReferenceQueue, (V)var3, var2);
            } else {
               var5 = new LocalCache.WeightedSoftValueReference<>(var1.valueReferenceQueue, (V)var3, var2, var4);
            }

            return (LocalCache.ValueReference<K, V>)var5;
         }
      },
      STRONG {
         @Override
         Equivalence<Object> defaultEquivalence() {
            return Equivalence.equals();
         }

         @Override
         <K, V> LocalCache.ValueReference<K, V> referenceValue(LocalCache.Segment<K, V> var1, ReferenceEntry<K, V> var2, V var3, int var4) {
            Object var5;
            if (var4 == 1) {
               var5 = new LocalCache.StrongValueReference<>(var3);
            } else {
               var5 = new LocalCache.WeightedStrongValueReference<>(var3, var4);
            }

            return (LocalCache.ValueReference<K, V>)var5;
         }
      },
      WEAK {
         @Override
         Equivalence<Object> defaultEquivalence() {
            return Equivalence.identity();
         }

         @Override
         <K, V> LocalCache.ValueReference<K, V> referenceValue(LocalCache.Segment<K, V> var1, ReferenceEntry<K, V> var2, V var3, int var4) {
            Object var5;
            if (var4 == 1) {
               var5 = new LocalCache.WeakValueReference<>(var1.valueReferenceQueue, (V)var3, var2);
            } else {
               var5 = new LocalCache.WeightedWeakValueReference<>(var1.valueReferenceQueue, (V)var3, var2, var4);
            }

            return (LocalCache.ValueReference<K, V>)var5;
         }
      };
      private static final LocalCache.Strength[] $VALUES = $values();

      private Strength() {
      }

      abstract Equivalence<Object> defaultEquivalence();

      abstract <K, V> LocalCache.ValueReference<K, V> referenceValue(LocalCache.Segment<K, V> var1, ReferenceEntry<K, V> var2, V var3, int var4);
   }

   static final class StrongAccessEntry<K, V> extends LocalCache.StrongEntry<K, V> {
      volatile long accessTime = Long.MAX_VALUE;
      ReferenceEntry<K, V> nextAccess = LocalCache.nullEntry();
      ReferenceEntry<K, V> previousAccess = LocalCache.nullEntry();

      StrongAccessEntry(K var1, int var2, @NullableDecl ReferenceEntry<K, V> var3) {
         super((K)var1, var2, var3);
      }

      @Override
      public long getAccessTime() {
         return this.accessTime;
      }

      @Override
      public ReferenceEntry<K, V> getNextInAccessQueue() {
         return this.nextAccess;
      }

      @Override
      public ReferenceEntry<K, V> getPreviousInAccessQueue() {
         return this.previousAccess;
      }

      @Override
      public void setAccessTime(long var1) {
         this.accessTime = var1;
      }

      @Override
      public void setNextInAccessQueue(ReferenceEntry<K, V> var1) {
         this.nextAccess = var1;
      }

      @Override
      public void setPreviousInAccessQueue(ReferenceEntry<K, V> var1) {
         this.previousAccess = var1;
      }
   }

   static final class StrongAccessWriteEntry<K, V> extends LocalCache.StrongEntry<K, V> {
      volatile long accessTime = Long.MAX_VALUE;
      ReferenceEntry<K, V> nextAccess = LocalCache.nullEntry();
      ReferenceEntry<K, V> nextWrite;
      ReferenceEntry<K, V> previousAccess = LocalCache.nullEntry();
      ReferenceEntry<K, V> previousWrite;
      volatile long writeTime = Long.MAX_VALUE;

      StrongAccessWriteEntry(K var1, int var2, @NullableDecl ReferenceEntry<K, V> var3) {
         super((K)var1, var2, var3);
         this.nextWrite = LocalCache.nullEntry();
         this.previousWrite = LocalCache.nullEntry();
      }

      @Override
      public long getAccessTime() {
         return this.accessTime;
      }

      @Override
      public ReferenceEntry<K, V> getNextInAccessQueue() {
         return this.nextAccess;
      }

      @Override
      public ReferenceEntry<K, V> getNextInWriteQueue() {
         return this.nextWrite;
      }

      @Override
      public ReferenceEntry<K, V> getPreviousInAccessQueue() {
         return this.previousAccess;
      }

      @Override
      public ReferenceEntry<K, V> getPreviousInWriteQueue() {
         return this.previousWrite;
      }

      @Override
      public long getWriteTime() {
         return this.writeTime;
      }

      @Override
      public void setAccessTime(long var1) {
         this.accessTime = var1;
      }

      @Override
      public void setNextInAccessQueue(ReferenceEntry<K, V> var1) {
         this.nextAccess = var1;
      }

      @Override
      public void setNextInWriteQueue(ReferenceEntry<K, V> var1) {
         this.nextWrite = var1;
      }

      @Override
      public void setPreviousInAccessQueue(ReferenceEntry<K, V> var1) {
         this.previousAccess = var1;
      }

      @Override
      public void setPreviousInWriteQueue(ReferenceEntry<K, V> var1) {
         this.previousWrite = var1;
      }

      @Override
      public void setWriteTime(long var1) {
         this.writeTime = var1;
      }
   }

   static class StrongEntry<K, V> extends LocalCache.AbstractReferenceEntry<K, V> {
      final int hash;
      final K key;
      @NullableDecl
      final ReferenceEntry<K, V> next;
      volatile LocalCache.ValueReference<K, V> valueReference = LocalCache.unset();

      StrongEntry(K var1, int var2, @NullableDecl ReferenceEntry<K, V> var3) {
         this.key = (K)var1;
         this.hash = var2;
         this.next = var3;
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
      public ReferenceEntry<K, V> getNext() {
         return this.next;
      }

      @Override
      public LocalCache.ValueReference<K, V> getValueReference() {
         return this.valueReference;
      }

      @Override
      public void setValueReference(LocalCache.ValueReference<K, V> var1) {
         this.valueReference = var1;
      }
   }

   static class StrongValueReference<K, V> implements LocalCache.ValueReference<K, V> {
      final V referent;

      StrongValueReference(V var1) {
         this.referent = (V)var1;
      }

      @Override
      public LocalCache.ValueReference<K, V> copyFor(ReferenceQueue<V> var1, V var2, ReferenceEntry<K, V> var3) {
         return this;
      }

      @Override
      public V get() {
         return this.referent;
      }

      @Override
      public ReferenceEntry<K, V> getEntry() {
         return null;
      }

      @Override
      public int getWeight() {
         return 1;
      }

      @Override
      public boolean isActive() {
         return true;
      }

      @Override
      public boolean isLoading() {
         return false;
      }

      @Override
      public void notifyNewValue(V var1) {
      }

      @Override
      public V waitForValue() {
         return this.get();
      }
   }

   static final class StrongWriteEntry<K, V> extends LocalCache.StrongEntry<K, V> {
      ReferenceEntry<K, V> nextWrite;
      ReferenceEntry<K, V> previousWrite;
      volatile long writeTime = Long.MAX_VALUE;

      StrongWriteEntry(K var1, int var2, @NullableDecl ReferenceEntry<K, V> var3) {
         super((K)var1, var2, var3);
         this.nextWrite = LocalCache.nullEntry();
         this.previousWrite = LocalCache.nullEntry();
      }

      @Override
      public ReferenceEntry<K, V> getNextInWriteQueue() {
         return this.nextWrite;
      }

      @Override
      public ReferenceEntry<K, V> getPreviousInWriteQueue() {
         return this.previousWrite;
      }

      @Override
      public long getWriteTime() {
         return this.writeTime;
      }

      @Override
      public void setNextInWriteQueue(ReferenceEntry<K, V> var1) {
         this.nextWrite = var1;
      }

      @Override
      public void setPreviousInWriteQueue(ReferenceEntry<K, V> var1) {
         this.previousWrite = var1;
      }

      @Override
      public void setWriteTime(long var1) {
         this.writeTime = var1;
      }
   }

   final class ValueIterator extends LocalCache<K, V>.HashIterator<V> {
      ValueIterator(LocalCache var1) {
         super(var1);
      }

      @Override
      public V next() {
         return this.nextEntry().getValue();
      }
   }

   interface ValueReference<K, V> {
      LocalCache.ValueReference<K, V> copyFor(ReferenceQueue<V> var1, @NullableDecl V var2, ReferenceEntry<K, V> var3);

      @NullableDecl
      V get();

      @NullableDecl
      ReferenceEntry<K, V> getEntry();

      int getWeight();

      boolean isActive();

      boolean isLoading();

      void notifyNewValue(@NullableDecl V var1);

      V waitForValue() throws ExecutionException;
   }

   final class Values extends AbstractCollection<V> {
      final LocalCache this$0;

      Values(LocalCache var1) {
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
         return LocalCache.toArrayList(this).toArray();
      }

      @Override
      public <E> E[] toArray(E[] var1) {
         return (E[])LocalCache.toArrayList(this).toArray(var1);
      }
   }

   static final class WeakAccessEntry<K, V> extends LocalCache.WeakEntry<K, V> {
      volatile long accessTime = Long.MAX_VALUE;
      ReferenceEntry<K, V> nextAccess = LocalCache.nullEntry();
      ReferenceEntry<K, V> previousAccess = LocalCache.nullEntry();

      WeakAccessEntry(ReferenceQueue<K> var1, K var2, int var3, @NullableDecl ReferenceEntry<K, V> var4) {
         super(var1, (K)var2, var3, var4);
      }

      @Override
      public long getAccessTime() {
         return this.accessTime;
      }

      @Override
      public ReferenceEntry<K, V> getNextInAccessQueue() {
         return this.nextAccess;
      }

      @Override
      public ReferenceEntry<K, V> getPreviousInAccessQueue() {
         return this.previousAccess;
      }

      @Override
      public void setAccessTime(long var1) {
         this.accessTime = var1;
      }

      @Override
      public void setNextInAccessQueue(ReferenceEntry<K, V> var1) {
         this.nextAccess = var1;
      }

      @Override
      public void setPreviousInAccessQueue(ReferenceEntry<K, V> var1) {
         this.previousAccess = var1;
      }
   }

   static final class WeakAccessWriteEntry<K, V> extends LocalCache.WeakEntry<K, V> {
      volatile long accessTime = Long.MAX_VALUE;
      ReferenceEntry<K, V> nextAccess = LocalCache.nullEntry();
      ReferenceEntry<K, V> nextWrite;
      ReferenceEntry<K, V> previousAccess = LocalCache.nullEntry();
      ReferenceEntry<K, V> previousWrite;
      volatile long writeTime = Long.MAX_VALUE;

      WeakAccessWriteEntry(ReferenceQueue<K> var1, K var2, int var3, @NullableDecl ReferenceEntry<K, V> var4) {
         super(var1, (K)var2, var3, var4);
         this.nextWrite = LocalCache.nullEntry();
         this.previousWrite = LocalCache.nullEntry();
      }

      @Override
      public long getAccessTime() {
         return this.accessTime;
      }

      @Override
      public ReferenceEntry<K, V> getNextInAccessQueue() {
         return this.nextAccess;
      }

      @Override
      public ReferenceEntry<K, V> getNextInWriteQueue() {
         return this.nextWrite;
      }

      @Override
      public ReferenceEntry<K, V> getPreviousInAccessQueue() {
         return this.previousAccess;
      }

      @Override
      public ReferenceEntry<K, V> getPreviousInWriteQueue() {
         return this.previousWrite;
      }

      @Override
      public long getWriteTime() {
         return this.writeTime;
      }

      @Override
      public void setAccessTime(long var1) {
         this.accessTime = var1;
      }

      @Override
      public void setNextInAccessQueue(ReferenceEntry<K, V> var1) {
         this.nextAccess = var1;
      }

      @Override
      public void setNextInWriteQueue(ReferenceEntry<K, V> var1) {
         this.nextWrite = var1;
      }

      @Override
      public void setPreviousInAccessQueue(ReferenceEntry<K, V> var1) {
         this.previousAccess = var1;
      }

      @Override
      public void setPreviousInWriteQueue(ReferenceEntry<K, V> var1) {
         this.previousWrite = var1;
      }

      @Override
      public void setWriteTime(long var1) {
         this.writeTime = var1;
      }
   }

   static class WeakEntry<K, V> extends WeakReference<K> implements ReferenceEntry<K, V> {
      final int hash;
      @NullableDecl
      final ReferenceEntry<K, V> next;
      volatile LocalCache.ValueReference<K, V> valueReference = LocalCache.unset();

      WeakEntry(ReferenceQueue<K> var1, K var2, int var3, @NullableDecl ReferenceEntry<K, V> var4) {
         super((K)var2, var1);
         this.hash = var3;
         this.next = var4;
      }

      @Override
      public long getAccessTime() {
         throw new UnsupportedOperationException();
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
      public ReferenceEntry<K, V> getNext() {
         return this.next;
      }

      @Override
      public ReferenceEntry<K, V> getNextInAccessQueue() {
         throw new UnsupportedOperationException();
      }

      @Override
      public ReferenceEntry<K, V> getNextInWriteQueue() {
         throw new UnsupportedOperationException();
      }

      @Override
      public ReferenceEntry<K, V> getPreviousInAccessQueue() {
         throw new UnsupportedOperationException();
      }

      @Override
      public ReferenceEntry<K, V> getPreviousInWriteQueue() {
         throw new UnsupportedOperationException();
      }

      @Override
      public LocalCache.ValueReference<K, V> getValueReference() {
         return this.valueReference;
      }

      @Override
      public long getWriteTime() {
         throw new UnsupportedOperationException();
      }

      @Override
      public void setAccessTime(long var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void setNextInAccessQueue(ReferenceEntry<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void setNextInWriteQueue(ReferenceEntry<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void setPreviousInAccessQueue(ReferenceEntry<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void setPreviousInWriteQueue(ReferenceEntry<K, V> var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public void setValueReference(LocalCache.ValueReference<K, V> var1) {
         this.valueReference = var1;
      }

      @Override
      public void setWriteTime(long var1) {
         throw new UnsupportedOperationException();
      }
   }

   static class WeakValueReference<K, V> extends WeakReference<V> implements LocalCache.ValueReference<K, V> {
      final ReferenceEntry<K, V> entry;

      WeakValueReference(ReferenceQueue<V> var1, V var2, ReferenceEntry<K, V> var3) {
         super((V)var2, var1);
         this.entry = var3;
      }

      @Override
      public LocalCache.ValueReference<K, V> copyFor(ReferenceQueue<V> var1, V var2, ReferenceEntry<K, V> var3) {
         return new LocalCache.WeakValueReference<>(var1, (V)var2, var3);
      }

      @Override
      public ReferenceEntry<K, V> getEntry() {
         return this.entry;
      }

      @Override
      public int getWeight() {
         return 1;
      }

      @Override
      public boolean isActive() {
         return true;
      }

      @Override
      public boolean isLoading() {
         return false;
      }

      @Override
      public void notifyNewValue(V var1) {
      }

      @Override
      public V waitForValue() {
         return this.get();
      }
   }

   static final class WeakWriteEntry<K, V> extends LocalCache.WeakEntry<K, V> {
      ReferenceEntry<K, V> nextWrite;
      ReferenceEntry<K, V> previousWrite;
      volatile long writeTime = Long.MAX_VALUE;

      WeakWriteEntry(ReferenceQueue<K> var1, K var2, int var3, @NullableDecl ReferenceEntry<K, V> var4) {
         super(var1, (K)var2, var3, var4);
         this.nextWrite = LocalCache.nullEntry();
         this.previousWrite = LocalCache.nullEntry();
      }

      @Override
      public ReferenceEntry<K, V> getNextInWriteQueue() {
         return this.nextWrite;
      }

      @Override
      public ReferenceEntry<K, V> getPreviousInWriteQueue() {
         return this.previousWrite;
      }

      @Override
      public long getWriteTime() {
         return this.writeTime;
      }

      @Override
      public void setNextInWriteQueue(ReferenceEntry<K, V> var1) {
         this.nextWrite = var1;
      }

      @Override
      public void setPreviousInWriteQueue(ReferenceEntry<K, V> var1) {
         this.previousWrite = var1;
      }

      @Override
      public void setWriteTime(long var1) {
         this.writeTime = var1;
      }
   }

   static final class WeightedSoftValueReference<K, V> extends LocalCache.SoftValueReference<K, V> {
      final int weight;

      WeightedSoftValueReference(ReferenceQueue<V> var1, V var2, ReferenceEntry<K, V> var3, int var4) {
         super(var1, (V)var2, var3);
         this.weight = var4;
      }

      @Override
      public LocalCache.ValueReference<K, V> copyFor(ReferenceQueue<V> var1, V var2, ReferenceEntry<K, V> var3) {
         return new LocalCache.WeightedSoftValueReference<>(var1, (V)var2, var3, this.weight);
      }

      @Override
      public int getWeight() {
         return this.weight;
      }
   }

   static final class WeightedStrongValueReference<K, V> extends LocalCache.StrongValueReference<K, V> {
      final int weight;

      WeightedStrongValueReference(V var1, int var2) {
         super((V)var1);
         this.weight = var2;
      }

      @Override
      public int getWeight() {
         return this.weight;
      }
   }

   static final class WeightedWeakValueReference<K, V> extends LocalCache.WeakValueReference<K, V> {
      final int weight;

      WeightedWeakValueReference(ReferenceQueue<V> var1, V var2, ReferenceEntry<K, V> var3, int var4) {
         super(var1, (V)var2, var3);
         this.weight = var4;
      }

      @Override
      public LocalCache.ValueReference<K, V> copyFor(ReferenceQueue<V> var1, V var2, ReferenceEntry<K, V> var3) {
         return new LocalCache.WeightedWeakValueReference<>(var1, (V)var2, var3, this.weight);
      }

      @Override
      public int getWeight() {
         return this.weight;
      }
   }

   static final class WriteQueue<K, V> extends AbstractQueue<ReferenceEntry<K, V>> {
      final ReferenceEntry<K, V> head = new LocalCache.AbstractReferenceEntry<K, V>(this) {
         ReferenceEntry<K, V> nextWrite = this;
         ReferenceEntry<K, V> previousWrite = this;

         @Override
         public ReferenceEntry<K, V> getNextInWriteQueue() {
            return this.nextWrite;
         }

         @Override
         public ReferenceEntry<K, V> getPreviousInWriteQueue() {
            return this.previousWrite;
         }

         @Override
         public long getWriteTime() {
            return Long.MAX_VALUE;
         }

         @Override
         public void setNextInWriteQueue(ReferenceEntry<K, V> var1) {
            this.nextWrite = var1;
         }

         @Override
         public void setPreviousInWriteQueue(ReferenceEntry<K, V> var1) {
            this.previousWrite = var1;
         }

         @Override
         public void setWriteTime(long var1) {
         }
      };

      @Override
      public void clear() {
         ReferenceEntry var1 = this.head.getNextInWriteQueue();

         while (true) {
            ReferenceEntry var2 = this.head;
            if (var1 == var2) {
               var2.setNextInWriteQueue(var2);
               var1 = this.head;
               var1.setPreviousInWriteQueue(var1);
               return;
            }

            var2 = var1.getNextInWriteQueue();
            LocalCache.nullifyWriteOrder(var1);
            var1 = var2;
         }
      }

      @Override
      public boolean contains(Object var1) {
         boolean var2;
         if (((ReferenceEntry)var1).getNextInWriteQueue() != LocalCache.NullEntry.INSTANCE) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public boolean isEmpty() {
         boolean var1;
         if (this.head.getNextInWriteQueue() == this.head) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public Iterator<ReferenceEntry<K, V>> iterator() {
         return new AbstractSequentialIterator<ReferenceEntry<K, V>>(this, this.peek()) {
            final LocalCache.WriteQueue this$0;

            {
               this.this$0 = var1;
            }

            protected ReferenceEntry<K, V> computeNext(ReferenceEntry<K, V> var1) {
               ReferenceEntry var2 = var1.getNextInWriteQueue();
               var1 = var2;
               if (var2 == this.this$0.head) {
                  var1 = null;
               }

               return var1;
            }
         };
      }

      public boolean offer(ReferenceEntry<K, V> var1) {
         LocalCache.connectWriteOrder(var1.getPreviousInWriteQueue(), var1.getNextInWriteQueue());
         LocalCache.connectWriteOrder(this.head.getPreviousInWriteQueue(), var1);
         LocalCache.connectWriteOrder(var1, this.head);
         return true;
      }

      public ReferenceEntry<K, V> peek() {
         ReferenceEntry var2 = this.head.getNextInWriteQueue();
         ReferenceEntry var1 = var2;
         if (var2 == this.head) {
            var1 = null;
         }

         return var1;
      }

      public ReferenceEntry<K, V> poll() {
         ReferenceEntry var1 = this.head.getNextInWriteQueue();
         if (var1 == this.head) {
            return null;
         } else {
            this.remove(var1);
            return var1;
         }
      }

      @Override
      public boolean remove(Object var1) {
         ReferenceEntry var3 = var1;
         var1 = var3.getPreviousInWriteQueue();
         ReferenceEntry var4 = var3.getNextInWriteQueue();
         LocalCache.connectWriteOrder(var1, var4);
         LocalCache.nullifyWriteOrder(var3);
         boolean var2;
         if (var4 != LocalCache.NullEntry.INSTANCE) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public int size() {
         ReferenceEntry var2 = this.head.getNextInWriteQueue();

         int var1;
         for (var1 = 0; var2 != this.head; var2 = var2.getNextInWriteQueue()) {
            var1++;
         }

         return var1;
      }
   }

   final class WriteThroughEntry implements Entry<K, V> {
      final K key;
      final LocalCache this$0;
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

      @Override
      public String toString() {
         String var1 = String.valueOf(this.getKey());
         String var2 = String.valueOf(this.getValue());
         StringBuilder var3 = new StringBuilder(String.valueOf(var1).length() + 1 + String.valueOf(var2).length());
         var3.append(var1);
         var3.append("=");
         var3.append(var2);
         return var3.toString();
      }
   }
}
