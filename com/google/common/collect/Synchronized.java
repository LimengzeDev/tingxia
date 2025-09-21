package com.google.common.collect;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class Synchronized {
   private Synchronized() {
   }

   static <K, V> BiMap<K, V> biMap(BiMap<K, V> var0, @CheckForNull Object var1) {
      return (BiMap<K, V>)(!(var0 instanceof Synchronized.SynchronizedBiMap) && !(var0 instanceof ImmutableBiMap)
         ? new Synchronized.SynchronizedBiMap<>(var0, var1, null)
         : var0);
   }

   private static <E> Collection<E> collection(Collection<E> var0, @CheckForNull Object var1) {
      return new Synchronized.SynchronizedCollection<>(var0, var1);
   }

   static <E> Deque<E> deque(Deque<E> var0, @CheckForNull Object var1) {
      return new Synchronized.SynchronizedDeque<>(var0, var1);
   }

   private static <E> List<E> list(List<E> var0, @CheckForNull Object var1) {
      if (var0 instanceof RandomAccess) {
         var0 = new Synchronized.SynchronizedRandomAccessList(var0, var1);
      } else {
         var0 = new Synchronized.SynchronizedList(var0, var1);
      }

      return var0;
   }

   static <K, V> ListMultimap<K, V> listMultimap(ListMultimap<K, V> var0, @CheckForNull Object var1) {
      return (ListMultimap<K, V>)(!(var0 instanceof Synchronized.SynchronizedListMultimap) && !(var0 instanceof BaseImmutableMultimap)
         ? new Synchronized.SynchronizedListMultimap<>(var0, var1)
         : var0);
   }

   static <K, V> Map<K, V> map(Map<K, V> var0, @CheckForNull Object var1) {
      return new Synchronized.SynchronizedMap<>(var0, var1);
   }

   static <K, V> Multimap<K, V> multimap(Multimap<K, V> var0, @CheckForNull Object var1) {
      return (Multimap<K, V>)(!(var0 instanceof Synchronized.SynchronizedMultimap) && !(var0 instanceof BaseImmutableMultimap)
         ? new Synchronized.SynchronizedMultimap<>(var0, var1)
         : var0);
   }

   static <E> Multiset<E> multiset(Multiset<E> var0, @CheckForNull Object var1) {
      return (Multiset<E>)(!(var0 instanceof Synchronized.SynchronizedMultiset) && !(var0 instanceof ImmutableMultiset)
         ? new Synchronized.SynchronizedMultiset<>(var0, var1)
         : var0);
   }

   static <K, V> NavigableMap<K, V> navigableMap(NavigableMap<K, V> var0) {
      return navigableMap(var0, null);
   }

   static <K, V> NavigableMap<K, V> navigableMap(NavigableMap<K, V> var0, @CheckForNull Object var1) {
      return new Synchronized.SynchronizedNavigableMap<>(var0, var1);
   }

   static <E> NavigableSet<E> navigableSet(NavigableSet<E> var0) {
      return navigableSet(var0, null);
   }

   static <E> NavigableSet<E> navigableSet(NavigableSet<E> var0, @CheckForNull Object var1) {
      return new Synchronized.SynchronizedNavigableSet<>(var0, var1);
   }

   @CheckForNull
   private static <K, V> Entry<K, V> nullableSynchronizedEntry(@CheckForNull Entry<K, V> var0, @CheckForNull Object var1) {
      return var0 == null ? null : new Synchronized.SynchronizedEntry<>(var0, var1);
   }

   static <E> Queue<E> queue(Queue<E> var0, @CheckForNull Object var1) {
      if (!(var0 instanceof Synchronized.SynchronizedQueue)) {
         var0 = new Synchronized.SynchronizedQueue((Queue<E>)var0, var1);
      }

      return (Queue<E>)var0;
   }

   static <E> Set<E> set(Set<E> var0, @CheckForNull Object var1) {
      return new Synchronized.SynchronizedSet<>(var0, var1);
   }

   static <K, V> SetMultimap<K, V> setMultimap(SetMultimap<K, V> var0, @CheckForNull Object var1) {
      return (SetMultimap<K, V>)(!(var0 instanceof Synchronized.SynchronizedSetMultimap) && !(var0 instanceof BaseImmutableMultimap)
         ? new Synchronized.SynchronizedSetMultimap<>(var0, var1)
         : var0);
   }

   static <K, V> SortedMap<K, V> sortedMap(SortedMap<K, V> var0, @CheckForNull Object var1) {
      return new Synchronized.SynchronizedSortedMap<>(var0, var1);
   }

   private static <E> SortedSet<E> sortedSet(SortedSet<E> var0, @CheckForNull Object var1) {
      return new Synchronized.SynchronizedSortedSet<>(var0, var1);
   }

   static <K, V> SortedSetMultimap<K, V> sortedSetMultimap(SortedSetMultimap<K, V> var0, @CheckForNull Object var1) {
      return (SortedSetMultimap<K, V>)(var0 instanceof Synchronized.SynchronizedSortedSetMultimap
         ? var0
         : new Synchronized.SynchronizedSortedSetMultimap<>(var0, var1));
   }

   static <R, C, V> Table<R, C, V> table(Table<R, C, V> var0, @CheckForNull Object var1) {
      return new Synchronized.SynchronizedTable<>(var0, var1);
   }

   private static <E> Collection<E> typePreservingCollection(Collection<E> var0, @CheckForNull Object var1) {
      if (var0 instanceof SortedSet) {
         return sortedSet((SortedSet<E>)var0, var1);
      } else if (var0 instanceof Set) {
         return set((Set<E>)var0, var1);
      } else {
         return (Collection<E>)(var0 instanceof List ? list((List<E>)var0, var1) : collection(var0, var1));
      }
   }

   private static <E> Set<E> typePreservingSet(Set<E> var0, @CheckForNull Object var1) {
      return (Set<E>)(var0 instanceof SortedSet ? sortedSet((SortedSet<E>)var0, var1) : set(var0, var1));
   }

   private static class SynchronizedAsMap<K, V> extends Synchronized.SynchronizedMap<K, Collection<V>> {
      private static final long serialVersionUID = 0L;
      @CheckForNull
      transient Set<Entry<K, Collection<V>>> asMapEntrySet;
      @CheckForNull
      transient Collection<Collection<V>> asMapValues;

      SynchronizedAsMap(Map<K, Collection<V>> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      @Override
      public boolean containsValue(@CheckForNull Object var1) {
         return this.values().contains(var1);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Set<Entry<K, Collection<V>>> entrySet() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            try {
               if (this.asMapEntrySet == null) {
                  Synchronized.SynchronizedAsMapEntries var2 = new Synchronized.SynchronizedAsMapEntries<>(this.delegate().entrySet(), this.mutex);
                  this.asMapEntrySet = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               Set var16 = this.asMapEntrySet;
               // $VF: monitorexit
               return var16;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var18 = false;
               continue;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @CheckForNull
      public Collection<V> get(@CheckForNull Object var1) {
         Object var2 = this.mutex;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label129: {
            try {
               var1 = (Collection)super.get(var1);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label129;
            }

            if (var1 == null) {
               var1 = null;
            } else {
               try {
                  var1 = Synchronized.typePreservingCollection(var1, this.mutex);
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var26 = false;
                  break label129;
               }
            }

            label118:
            try {
               // $VF: monitorexit
               return var1;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var27 = false;
               break label118;
            }
         }

         while (true) {
            Throwable var25 = var10000;

            try {
               // $VF: monitorexit
               throw var25;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var28 = false;
               continue;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Collection<Collection<V>> values() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            try {
               if (this.asMapValues == null) {
                  Synchronized.SynchronizedAsMapValues var2 = new Synchronized.SynchronizedAsMapValues<>(this.delegate().values(), this.mutex);
                  this.asMapValues = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               Collection var16 = this.asMapValues;
               // $VF: monitorexit
               return var16;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var18 = false;
               continue;
            }
         }
      }
   }

   private static class SynchronizedAsMapEntries<K, V> extends Synchronized.SynchronizedSet<Entry<K, Collection<V>>> {
      private static final long serialVersionUID = 0L;

      SynchronizedAsMapEntries(Set<Entry<K, Collection<V>>> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      @Override
      public boolean contains(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedAsMapEntries.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedAsMapEntries.delegate ()Ljava/util/Set;
         // 0b: aload 1
         // 0c: invokestatic com/google/common/collect/Maps.containsEntryImpl (Ljava/util/Collection;Ljava/lang/Object;)Z
         // 0f: istore 2
         // 10: aload 3
         // 11: monitorexit
         // 12: iload 2
         // 13: ireturn
         // 14: astore 1
         // 15: aload 3
         // 16: monitorexit
         // 17: aload 1
         // 18: athrow
      }

      @Override
      public boolean containsAll(Collection<?> param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedAsMapEntries.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedAsMapEntries.delegate ()Ljava/util/Set;
         // 0b: aload 1
         // 0c: invokestatic com/google/common/collect/Collections2.containsAllImpl (Ljava/util/Collection;Ljava/util/Collection;)Z
         // 0f: istore 2
         // 10: aload 3
         // 11: monitorexit
         // 12: iload 2
         // 13: ireturn
         // 14: astore 1
         // 15: aload 3
         // 16: monitorexit
         // 17: aload 1
         // 18: athrow
      }

      @Override
      public boolean equals(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 1
         // 01: aload 0
         // 02: if_acmpne 07
         // 05: bipush 1
         // 06: ireturn
         // 07: aload 0
         // 08: getfield com/google/common/collect/Synchronized$SynchronizedAsMapEntries.mutex Ljava/lang/Object;
         // 0b: astore 3
         // 0c: aload 3
         // 0d: monitorenter
         // 0e: aload 0
         // 0f: invokevirtual com/google/common/collect/Synchronized$SynchronizedAsMapEntries.delegate ()Ljava/util/Set;
         // 12: aload 1
         // 13: invokestatic com/google/common/collect/Sets.equalsImpl (Ljava/util/Set;Ljava/lang/Object;)Z
         // 16: istore 2
         // 17: aload 3
         // 18: monitorexit
         // 19: iload 2
         // 1a: ireturn
         // 1b: astore 1
         // 1c: aload 3
         // 1d: monitorexit
         // 1e: aload 1
         // 1f: athrow
      }

      @Override
      public Iterator<Entry<K, Collection<V>>> iterator() {
         return new TransformedIterator<Entry<K, Collection<V>>, Entry<K, Collection<V>>>(this, super.iterator()) {
            final Synchronized.SynchronizedAsMapEntries this$0;

            {
               this.this$0 = var1;
            }

            Entry<K, Collection<V>> transform(Entry<K, Collection<V>> var1) {
               return new ForwardingMapEntry<K, Collection<V>>(this, var1) {
                  final <unrepresentable> this$1;
                  final Entry val$entry;

                  {
                     this.this$1 = var1;
                     this.val$entry = var2;
                  }

                  @Override
                  protected Entry<K, Collection<V>> delegate() {
                     return this.val$entry;
                  }

                  public Collection<V> getValue() {
                     return Synchronized.typePreservingCollection((Collection<V>)this.val$entry.getValue(), this.this$1.this$0.mutex);
                  }
               };
            }
         };
      }

      @Override
      public boolean remove(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedAsMapEntries.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedAsMapEntries.delegate ()Ljava/util/Set;
         // 0b: aload 1
         // 0c: invokestatic com/google/common/collect/Maps.removeEntryImpl (Ljava/util/Collection;Ljava/lang/Object;)Z
         // 0f: istore 2
         // 10: aload 3
         // 11: monitorexit
         // 12: iload 2
         // 13: ireturn
         // 14: astore 1
         // 15: aload 3
         // 16: monitorexit
         // 17: aload 1
         // 18: athrow
      }

      @Override
      public boolean removeAll(Collection<?> param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedAsMapEntries.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedAsMapEntries.delegate ()Ljava/util/Set;
         // 0b: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
         // 10: aload 1
         // 11: invokestatic com/google/common/collect/Iterators.removeAll (Ljava/util/Iterator;Ljava/util/Collection;)Z
         // 14: istore 2
         // 15: aload 3
         // 16: monitorexit
         // 17: iload 2
         // 18: ireturn
         // 19: astore 1
         // 1a: aload 3
         // 1b: monitorexit
         // 1c: aload 1
         // 1d: athrow
      }

      @Override
      public boolean retainAll(Collection<?> param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedAsMapEntries.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedAsMapEntries.delegate ()Ljava/util/Set;
         // 0b: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
         // 10: aload 1
         // 11: invokestatic com/google/common/collect/Iterators.retainAll (Ljava/util/Iterator;Ljava/util/Collection;)Z
         // 14: istore 2
         // 15: aload 3
         // 16: monitorexit
         // 17: iload 2
         // 18: ireturn
         // 19: astore 1
         // 1a: aload 3
         // 1b: monitorexit
         // 1c: aload 1
         // 1d: athrow
      }

      @Override
      public Object[] toArray() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedAsMapEntries.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedAsMapEntries.delegate ()Ljava/util/Set;
         // 0b: invokestatic com/google/common/collect/ObjectArrays.toArrayImpl (Ljava/util/Collection;)[Ljava/lang/Object;
         // 0e: astore 2
         // 0f: aload 1
         // 10: monitorexit
         // 11: aload 2
         // 12: areturn
         // 13: astore 2
         // 14: aload 1
         // 15: monitorexit
         // 16: aload 2
         // 17: athrow
      }

      @Override
      public <T> T[] toArray(T[] param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedAsMapEntries.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedAsMapEntries.delegate ()Ljava/util/Set;
         // 0b: aload 1
         // 0c: invokestatic com/google/common/collect/ObjectArrays.toArrayImpl (Ljava/util/Collection;[Ljava/lang/Object;)[Ljava/lang/Object;
         // 0f: astore 1
         // 10: aload 2
         // 11: monitorexit
         // 12: aload 1
         // 13: areturn
         // 14: astore 1
         // 15: aload 2
         // 16: monitorexit
         // 17: aload 1
         // 18: athrow
      }
   }

   private static class SynchronizedAsMapValues<V> extends Synchronized.SynchronizedCollection<Collection<V>> {
      private static final long serialVersionUID = 0L;

      SynchronizedAsMapValues(Collection<Collection<V>> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      @Override
      public Iterator<Collection<V>> iterator() {
         return new TransformedIterator<Collection<V>, Collection<V>>(this, super.iterator()) {
            final Synchronized.SynchronizedAsMapValues this$0;

            {
               this.this$0 = var1;
            }

            Collection<V> transform(Collection<V> var1) {
               return Synchronized.typePreservingCollection(var1, this.this$0.mutex);
            }
         };
      }
   }

   static class SynchronizedBiMap<K, V> extends Synchronized.SynchronizedMap<K, V> implements BiMap<K, V>, Serializable {
      private static final long serialVersionUID = 0L;
      @CheckForNull
      private transient BiMap<V, K> inverse;
      @CheckForNull
      private transient Set<V> valueSet;

      private SynchronizedBiMap(BiMap<K, V> var1, @CheckForNull Object var2, @CheckForNull BiMap<V, K> var3) {
         super(var1, var2);
         this.inverse = var3;
      }

      BiMap<K, V> delegate() {
         return (BiMap<K, V>)super.delegate();
      }

      @CheckForNull
      @Override
      public V forcePut(K param1, V param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedBiMap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedBiMap.delegate ()Lcom/google/common/collect/BiMap;
         // 0b: aload 1
         // 0c: aload 2
         // 0d: invokeinterface com/google/common/collect/BiMap.forcePut (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
         // 12: astore 1
         // 13: aload 3
         // 14: monitorexit
         // 15: aload 1
         // 16: areturn
         // 17: astore 1
         // 18: aload 3
         // 19: monitorexit
         // 1a: aload 1
         // 1b: athrow
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public BiMap<V, K> inverse() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            BiMap var15;
            try {
               if (this.inverse == null) {
                  Synchronized.SynchronizedBiMap var2 = new Synchronized.SynchronizedBiMap<>(this.delegate().inverse(), this.mutex, this);
                  this.inverse = var2;
               }

               var15 = this.inverse;
               // $VF: monitorexit
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var16 = var10000;

            try {
               // $VF: monitorexit
               throw var16;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var18 = false;
               continue;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Set<V> values() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            Set var2;
            try {
               if (this.valueSet == null) {
                  this.valueSet = Synchronized.set(this.delegate().values(), this.mutex);
               }

               var2 = this.valueSet;
               // $VF: monitorexit
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               return var2;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }
   }

   static class SynchronizedCollection<E> extends Synchronized.SynchronizedObject implements Collection<E> {
      private static final long serialVersionUID = 0L;

      private SynchronizedCollection(Collection<E> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      @Override
      public boolean add(E param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
         //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
         //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedCollection.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedCollection.delegate ()Ljava/util/Collection;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Collection.add (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public boolean addAll(Collection<? extends E> param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedCollection.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedCollection.delegate ()Ljava/util/Collection;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Collection.addAll (Ljava/util/Collection;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public void clear() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedCollection.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedCollection.delegate ()Ljava/util/Collection;
         // 0b: invokeinterface java/util/Collection.clear ()V 1
         // 10: aload 2
         // 11: monitorexit
         // 12: return
         // 13: astore 1
         // 14: aload 2
         // 15: monitorexit
         // 16: aload 1
         // 17: athrow
      }

      @Override
      public boolean contains(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedCollection.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedCollection.delegate ()Ljava/util/Collection;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Collection.contains (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public boolean containsAll(Collection<?> param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedCollection.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedCollection.delegate ()Ljava/util/Collection;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Collection.containsAll (Ljava/util/Collection;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      Collection<E> delegate() {
         return (Collection<E>)super.delegate();
      }

      @Override
      public boolean isEmpty() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedCollection.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedCollection.delegate ()Ljava/util/Collection;
         // 0b: invokeinterface java/util/Collection.isEmpty ()Z 1
         // 10: istore 1
         // 11: aload 2
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 3
         // 16: aload 2
         // 17: monitorexit
         // 18: aload 3
         // 19: athrow
      }

      @Override
      public Iterator<E> iterator() {
         return this.delegate().iterator();
      }

      @Override
      public boolean remove(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedCollection.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedCollection.delegate ()Ljava/util/Collection;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Collection.remove (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public boolean removeAll(Collection<?> param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedCollection.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedCollection.delegate ()Ljava/util/Collection;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Collection.removeAll (Ljava/util/Collection;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public boolean retainAll(Collection<?> param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedCollection.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedCollection.delegate ()Ljava/util/Collection;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Collection.retainAll (Ljava/util/Collection;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public int size() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedCollection.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedCollection.delegate ()Ljava/util/Collection;
         // 0b: invokeinterface java/util/Collection.size ()I 1
         // 10: istore 1
         // 11: aload 3
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 2
         // 16: aload 3
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public Object[] toArray() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedCollection.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedCollection.delegate ()Ljava/util/Collection;
         // 0b: invokeinterface java/util/Collection.toArray ()[Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public <T> T[] toArray(T[] param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedCollection.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedCollection.delegate ()Ljava/util/Collection;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Collection.toArray ([Ljava/lang/Object;)[Ljava/lang/Object; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }
   }

   private static final class SynchronizedDeque<E> extends Synchronized.SynchronizedQueue<E> implements Deque<E> {
      private static final long serialVersionUID = 0L;

      SynchronizedDeque(Deque<E> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      @Override
      public void addFirst(E param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Deque.addFirst (Ljava/lang/Object;)V 2
         // 11: aload 2
         // 12: monitorexit
         // 13: return
         // 14: astore 1
         // 15: aload 2
         // 16: monitorexit
         // 17: aload 1
         // 18: athrow
      }

      @Override
      public void addLast(E param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Deque.addLast (Ljava/lang/Object;)V 2
         // 11: aload 2
         // 12: monitorexit
         // 13: return
         // 14: astore 1
         // 15: aload 2
         // 16: monitorexit
         // 17: aload 1
         // 18: athrow
      }

      Deque<E> delegate() {
         return (Deque<E>)super.delegate();
      }

      @Override
      public Iterator<E> descendingIterator() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: invokeinterface java/util/Deque.descendingIterator ()Ljava/util/Iterator; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public E getFirst() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: invokeinterface java/util/Deque.getFirst ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public E getLast() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: invokeinterface java/util/Deque.getLast ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public boolean offerFirst(E param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Deque.offerFirst (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public boolean offerLast(E param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Deque.offerLast (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @CheckForNull
      @Override
      public E peekFirst() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: invokeinterface java/util/Deque.peekFirst ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @CheckForNull
      @Override
      public E peekLast() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: invokeinterface java/util/Deque.peekLast ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @CheckForNull
      @Override
      public E pollFirst() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: invokeinterface java/util/Deque.pollFirst ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @CheckForNull
      @Override
      public E pollLast() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: invokeinterface java/util/Deque.pollLast ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public E pop() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: invokeinterface java/util/Deque.pop ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public void push(E param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Deque.push (Ljava/lang/Object;)V 2
         // 11: aload 2
         // 12: monitorexit
         // 13: return
         // 14: astore 1
         // 15: aload 2
         // 16: monitorexit
         // 17: aload 1
         // 18: athrow
      }

      @Override
      public E removeFirst() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: invokeinterface java/util/Deque.removeFirst ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public boolean removeFirstOccurrence(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Deque.removeFirstOccurrence (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public E removeLast() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: invokeinterface java/util/Deque.removeLast ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public boolean removeLastOccurrence(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedDeque.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedDeque.delegate ()Ljava/util/Deque;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Deque.removeLastOccurrence (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }
   }

   private static class SynchronizedEntry<K, V> extends Synchronized.SynchronizedObject implements Entry<K, V> {
      private static final long serialVersionUID = 0L;

      SynchronizedEntry(Entry<K, V> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      Entry<K, V> delegate() {
         return (Entry<K, V>)super.delegate();
      }

      @Override
      public boolean equals(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedEntry.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedEntry.delegate ()Ljava/util/Map$Entry;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Map$Entry.equals (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public K getKey() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedEntry.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedEntry.delegate ()Ljava/util/Map$Entry;
         // 0b: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public V getValue() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedEntry.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedEntry.delegate ()Ljava/util/Map$Entry;
         // 0b: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public int hashCode() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedEntry.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedEntry.delegate ()Ljava/util/Map$Entry;
         // 0b: invokeinterface java/util/Map$Entry.hashCode ()I 1
         // 10: istore 1
         // 11: aload 3
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 2
         // 16: aload 3
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public V setValue(V param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedEntry.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedEntry.delegate ()Ljava/util/Map$Entry;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Map$Entry.setValue (Ljava/lang/Object;)Ljava/lang/Object; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }
   }

   private static class SynchronizedList<E> extends Synchronized.SynchronizedCollection<E> implements List<E> {
      private static final long serialVersionUID = 0L;

      SynchronizedList(List<E> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      @Override
      public void add(int param1, E param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedList.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedList.delegate ()Ljava/util/List;
         // 0b: iload 1
         // 0c: aload 2
         // 0d: invokeinterface java/util/List.add (ILjava/lang/Object;)V 3
         // 12: aload 3
         // 13: monitorexit
         // 14: return
         // 15: astore 2
         // 16: aload 3
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public boolean addAll(int param1, Collection<? extends E> param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedList.mutex Ljava/lang/Object;
         // 04: astore 4
         // 06: aload 4
         // 08: monitorenter
         // 09: aload 0
         // 0a: invokevirtual com/google/common/collect/Synchronized$SynchronizedList.delegate ()Ljava/util/List;
         // 0d: iload 1
         // 0e: aload 2
         // 0f: invokeinterface java/util/List.addAll (ILjava/util/Collection;)Z 3
         // 14: istore 3
         // 15: aload 4
         // 17: monitorexit
         // 18: iload 3
         // 19: ireturn
         // 1a: astore 2
         // 1b: aload 4
         // 1d: monitorexit
         // 1e: aload 2
         // 1f: athrow
      }

      List<E> delegate() {
         return (List<E>)super.delegate();
      }

      @Override
      public boolean equals(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 1
         // 01: aload 0
         // 02: if_acmpne 07
         // 05: bipush 1
         // 06: ireturn
         // 07: aload 0
         // 08: getfield com/google/common/collect/Synchronized$SynchronizedList.mutex Ljava/lang/Object;
         // 0b: astore 3
         // 0c: aload 3
         // 0d: monitorenter
         // 0e: aload 0
         // 0f: invokevirtual com/google/common/collect/Synchronized$SynchronizedList.delegate ()Ljava/util/List;
         // 12: aload 1
         // 13: invokeinterface java/util/List.equals (Ljava/lang/Object;)Z 2
         // 18: istore 2
         // 19: aload 3
         // 1a: monitorexit
         // 1b: iload 2
         // 1c: ireturn
         // 1d: astore 1
         // 1e: aload 3
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @Override
      public E get(int param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedList.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedList.delegate ()Ljava/util/List;
         // 0b: iload 1
         // 0c: invokeinterface java/util/List.get (I)Ljava/lang/Object; 2
         // 11: astore 3
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 3
         // 15: areturn
         // 16: astore 3
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 3
         // 1a: athrow
      }

      @Override
      public int hashCode() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedList.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedList.delegate ()Ljava/util/List;
         // 0b: invokeinterface java/util/List.hashCode ()I 1
         // 10: istore 1
         // 11: aload 2
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 3
         // 16: aload 2
         // 17: monitorexit
         // 18: aload 3
         // 19: athrow
      }

      @Override
      public int indexOf(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedList.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedList.delegate ()Ljava/util/List;
         // 0b: aload 1
         // 0c: invokeinterface java/util/List.indexOf (Ljava/lang/Object;)I 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public int lastIndexOf(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedList.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedList.delegate ()Ljava/util/List;
         // 0b: aload 1
         // 0c: invokeinterface java/util/List.lastIndexOf (Ljava/lang/Object;)I 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public ListIterator<E> listIterator() {
         return this.delegate().listIterator();
      }

      @Override
      public ListIterator<E> listIterator(int var1) {
         return this.delegate().listIterator(var1);
      }

      @Override
      public E remove(int param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedList.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedList.delegate ()Ljava/util/List;
         // 0b: iload 1
         // 0c: invokeinterface java/util/List.remove (I)Ljava/lang/Object; 2
         // 11: astore 3
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 3
         // 15: areturn
         // 16: astore 3
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 3
         // 1a: athrow
      }

      @Override
      public E set(int param1, E param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedList.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedList.delegate ()Ljava/util/List;
         // 0b: iload 1
         // 0c: aload 2
         // 0d: invokeinterface java/util/List.set (ILjava/lang/Object;)Ljava/lang/Object; 3
         // 12: astore 2
         // 13: aload 3
         // 14: monitorexit
         // 15: aload 2
         // 16: areturn
         // 17: astore 2
         // 18: aload 3
         // 19: monitorexit
         // 1a: aload 2
         // 1b: athrow
      }

      @Override
      public List<E> subList(int param1, int param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedList.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedList.delegate ()Ljava/util/List;
         // 0b: iload 1
         // 0c: iload 2
         // 0d: invokeinterface java/util/List.subList (II)Ljava/util/List; 3
         // 12: aload 0
         // 13: getfield com/google/common/collect/Synchronized$SynchronizedList.mutex Ljava/lang/Object;
         // 16: invokestatic com/google/common/collect/Synchronized.access$200 (Ljava/util/List;Ljava/lang/Object;)Ljava/util/List;
         // 19: astore 4
         // 1b: aload 3
         // 1c: monitorexit
         // 1d: aload 4
         // 1f: areturn
         // 20: astore 4
         // 22: aload 3
         // 23: monitorexit
         // 24: aload 4
         // 26: athrow
      }
   }

   private static class SynchronizedListMultimap<K, V> extends Synchronized.SynchronizedMultimap<K, V> implements ListMultimap<K, V> {
      private static final long serialVersionUID = 0L;

      SynchronizedListMultimap(ListMultimap<K, V> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      ListMultimap<K, V> delegate() {
         return (ListMultimap<K, V>)super.delegate();
      }

      @Override
      public List<V> get(K param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedListMultimap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedListMultimap.delegate ()Lcom/google/common/collect/ListMultimap;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/ListMultimap.get (Ljava/lang/Object;)Ljava/util/List; 2
         // 11: aload 0
         // 12: getfield com/google/common/collect/Synchronized$SynchronizedListMultimap.mutex Ljava/lang/Object;
         // 15: invokestatic com/google/common/collect/Synchronized.access$200 (Ljava/util/List;Ljava/lang/Object;)Ljava/util/List;
         // 18: astore 1
         // 19: aload 2
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: areturn
         // 1d: astore 1
         // 1e: aload 2
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @Override
      public List<V> removeAll(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedListMultimap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedListMultimap.delegate ()Lcom/google/common/collect/ListMultimap;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/ListMultimap.removeAll (Ljava/lang/Object;)Ljava/util/List; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public List<V> replaceValues(K param1, Iterable<? extends V> param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedListMultimap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedListMultimap.delegate ()Lcom/google/common/collect/ListMultimap;
         // 0b: aload 1
         // 0c: aload 2
         // 0d: invokeinterface com/google/common/collect/ListMultimap.replaceValues (Ljava/lang/Object;Ljava/lang/Iterable;)Ljava/util/List; 3
         // 12: astore 1
         // 13: aload 3
         // 14: monitorexit
         // 15: aload 1
         // 16: areturn
         // 17: astore 1
         // 18: aload 3
         // 19: monitorexit
         // 1a: aload 1
         // 1b: athrow
      }
   }

   private static class SynchronizedMap<K, V> extends Synchronized.SynchronizedObject implements Map<K, V> {
      private static final long serialVersionUID = 0L;
      @CheckForNull
      transient Set<Entry<K, V>> entrySet;
      @CheckForNull
      transient Set<K> keySet;
      @CheckForNull
      transient Collection<V> values;

      SynchronizedMap(Map<K, V> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      @Override
      public void clear() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMap.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMap.delegate ()Ljava/util/Map;
         // 0b: invokeinterface java/util/Map.clear ()V 1
         // 10: aload 1
         // 11: monitorexit
         // 12: return
         // 13: astore 2
         // 14: aload 1
         // 15: monitorexit
         // 16: aload 2
         // 17: athrow
      }

      @Override
      public boolean containsKey(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMap.delegate ()Ljava/util/Map;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Map.containsKey (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public boolean containsValue(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMap.delegate ()Ljava/util/Map;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Map.containsValue (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      Map<K, V> delegate() {
         return (Map<K, V>)super.delegate();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Set<Entry<K, V>> entrySet() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            Set var2;
            try {
               if (this.entrySet == null) {
                  this.entrySet = Synchronized.set(this.delegate().entrySet(), this.mutex);
               }

               var2 = this.entrySet;
               // $VF: monitorexit
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               return var2;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }

      @Override
      public boolean equals(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 1
         // 01: aload 0
         // 02: if_acmpne 07
         // 05: bipush 1
         // 06: ireturn
         // 07: aload 0
         // 08: getfield com/google/common/collect/Synchronized$SynchronizedMap.mutex Ljava/lang/Object;
         // 0b: astore 3
         // 0c: aload 3
         // 0d: monitorenter
         // 0e: aload 0
         // 0f: invokevirtual com/google/common/collect/Synchronized$SynchronizedMap.delegate ()Ljava/util/Map;
         // 12: aload 1
         // 13: invokeinterface java/util/Map.equals (Ljava/lang/Object;)Z 2
         // 18: istore 2
         // 19: aload 3
         // 1a: monitorexit
         // 1b: iload 2
         // 1c: ireturn
         // 1d: astore 1
         // 1e: aload 3
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @CheckForNull
      @Override
      public V get(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMap.delegate ()Ljava/util/Map;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Map.get (Ljava/lang/Object;)Ljava/lang/Object; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public int hashCode() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMap.delegate ()Ljava/util/Map;
         // 0b: invokeinterface java/util/Map.hashCode ()I 1
         // 10: istore 1
         // 11: aload 3
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 2
         // 16: aload 3
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public boolean isEmpty() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMap.delegate ()Ljava/util/Map;
         // 0b: invokeinterface java/util/Map.isEmpty ()Z 1
         // 10: istore 1
         // 11: aload 2
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 3
         // 16: aload 2
         // 17: monitorexit
         // 18: aload 3
         // 19: athrow
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Set<K> keySet() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            try {
               if (this.keySet == null) {
                  this.keySet = Synchronized.set(this.delegate().keySet(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               Set var15 = this.keySet;
               // $VF: monitorexit
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var2 = var10000;

            try {
               // $VF: monitorexit
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }

      @CheckForNull
      @Override
      public V put(K param1, V param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMap.delegate ()Ljava/util/Map;
         // 0b: aload 1
         // 0c: aload 2
         // 0d: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
         // 12: astore 1
         // 13: aload 3
         // 14: monitorexit
         // 15: aload 1
         // 16: areturn
         // 17: astore 1
         // 18: aload 3
         // 19: monitorexit
         // 1a: aload 1
         // 1b: athrow
      }

      @Override
      public void putAll(Map<? extends K, ? extends V> param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMap.delegate ()Ljava/util/Map;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Map.putAll (Ljava/util/Map;)V 2
         // 11: aload 2
         // 12: monitorexit
         // 13: return
         // 14: astore 1
         // 15: aload 2
         // 16: monitorexit
         // 17: aload 1
         // 18: athrow
      }

      @CheckForNull
      @Override
      public V remove(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMap.delegate ()Ljava/util/Map;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public int size() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMap.delegate ()Ljava/util/Map;
         // 0b: invokeinterface java/util/Map.size ()I 1
         // 10: istore 1
         // 11: aload 2
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 3
         // 16: aload 2
         // 17: monitorexit
         // 18: aload 3
         // 19: athrow
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Collection<V> values() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            Collection var2;
            try {
               if (this.values == null) {
                  this.values = Synchronized.collection(this.delegate().values(), this.mutex);
               }

               var2 = this.values;
               // $VF: monitorexit
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               return var2;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }
   }

   private static class SynchronizedMultimap<K, V> extends Synchronized.SynchronizedObject implements Multimap<K, V> {
      private static final long serialVersionUID = 0L;
      @CheckForNull
      transient Map<K, Collection<V>> asMap;
      @CheckForNull
      transient Collection<Entry<K, V>> entries;
      @CheckForNull
      transient Set<K> keySet;
      @CheckForNull
      transient Multiset<K> keys;
      @CheckForNull
      transient Collection<V> valuesCollection;

      SynchronizedMultimap(Multimap<K, V> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Map<K, Collection<V>> asMap() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            Map var15;
            try {
               if (this.asMap == null) {
                  Synchronized.SynchronizedAsMap var2 = new Synchronized.SynchronizedAsMap<>(this.delegate().asMap(), this.mutex);
                  this.asMap = var2;
               }

               var15 = this.asMap;
               // $VF: monitorexit
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var16 = var10000;

            try {
               // $VF: monitorexit
               throw var16;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var18 = false;
               continue;
            }
         }
      }

      @Override
      public void clear() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 0b: invokeinterface com/google/common/collect/Multimap.clear ()V 1
         // 10: aload 1
         // 11: monitorexit
         // 12: return
         // 13: astore 2
         // 14: aload 1
         // 15: monitorexit
         // 16: aload 2
         // 17: athrow
      }

      @Override
      public boolean containsEntry(@CheckForNull Object param1, @CheckForNull Object param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 04: astore 4
         // 06: aload 4
         // 08: monitorenter
         // 09: aload 0
         // 0a: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 0d: aload 1
         // 0e: aload 2
         // 0f: invokeinterface com/google/common/collect/Multimap.containsEntry (Ljava/lang/Object;Ljava/lang/Object;)Z 3
         // 14: istore 3
         // 15: aload 4
         // 17: monitorexit
         // 18: iload 3
         // 19: ireturn
         // 1a: astore 1
         // 1b: aload 4
         // 1d: monitorexit
         // 1e: aload 1
         // 1f: athrow
      }

      @Override
      public boolean containsKey(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/Multimap.containsKey (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public boolean containsValue(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/Multimap.containsValue (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      Multimap<K, V> delegate() {
         return (Multimap<K, V>)super.delegate();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Collection<Entry<K, V>> entries() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            try {
               if (this.entries == null) {
                  this.entries = Synchronized.typePreservingCollection(this.delegate().entries(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               Collection var15 = this.entries;
               // $VF: monitorexit
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var2 = var10000;

            try {
               // $VF: monitorexit
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }

      @Override
      public boolean equals(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 1
         // 01: aload 0
         // 02: if_acmpne 07
         // 05: bipush 1
         // 06: ireturn
         // 07: aload 0
         // 08: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 0b: astore 3
         // 0c: aload 3
         // 0d: monitorenter
         // 0e: aload 0
         // 0f: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 12: aload 1
         // 13: invokeinterface com/google/common/collect/Multimap.equals (Ljava/lang/Object;)Z 2
         // 18: istore 2
         // 19: aload 3
         // 1a: monitorexit
         // 1b: iload 2
         // 1c: ireturn
         // 1d: astore 1
         // 1e: aload 3
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @Override
      public Collection<V> get(K param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/Multimap.get (Ljava/lang/Object;)Ljava/util/Collection; 2
         // 11: aload 0
         // 12: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 15: invokestatic com/google/common/collect/Synchronized.access$400 (Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/Collection;
         // 18: astore 1
         // 19: aload 2
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: areturn
         // 1d: astore 1
         // 1e: aload 2
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @Override
      public int hashCode() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 0b: invokeinterface com/google/common/collect/Multimap.hashCode ()I 1
         // 10: istore 1
         // 11: aload 2
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 3
         // 16: aload 2
         // 17: monitorexit
         // 18: aload 3
         // 19: athrow
      }

      @Override
      public boolean isEmpty() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 0b: invokeinterface com/google/common/collect/Multimap.isEmpty ()Z 1
         // 10: istore 1
         // 11: aload 3
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 2
         // 16: aload 3
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Set<K> keySet() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            try {
               if (this.keySet == null) {
                  this.keySet = Synchronized.typePreservingSet(this.delegate().keySet(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               Set var15 = this.keySet;
               // $VF: monitorexit
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var2 = var10000;

            try {
               // $VF: monitorexit
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Multiset<K> keys() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            Multiset var2;
            try {
               if (this.keys == null) {
                  this.keys = Synchronized.multiset(this.delegate().keys(), this.mutex);
               }

               var2 = this.keys;
               // $VF: monitorexit
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               return var2;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }

      @Override
      public boolean put(K param1, V param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 04: astore 4
         // 06: aload 4
         // 08: monitorenter
         // 09: aload 0
         // 0a: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 0d: aload 1
         // 0e: aload 2
         // 0f: invokeinterface com/google/common/collect/Multimap.put (Ljava/lang/Object;Ljava/lang/Object;)Z 3
         // 14: istore 3
         // 15: aload 4
         // 17: monitorexit
         // 18: iload 3
         // 19: ireturn
         // 1a: astore 1
         // 1b: aload 4
         // 1d: monitorexit
         // 1e: aload 1
         // 1f: athrow
      }

      @Override
      public boolean putAll(Multimap<? extends K, ? extends V> param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/Multimap.putAll (Lcom/google/common/collect/Multimap;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public boolean putAll(K param1, Iterable<? extends V> param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 04: astore 4
         // 06: aload 4
         // 08: monitorenter
         // 09: aload 0
         // 0a: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 0d: aload 1
         // 0e: aload 2
         // 0f: invokeinterface com/google/common/collect/Multimap.putAll (Ljava/lang/Object;Ljava/lang/Iterable;)Z 3
         // 14: istore 3
         // 15: aload 4
         // 17: monitorexit
         // 18: iload 3
         // 19: ireturn
         // 1a: astore 1
         // 1b: aload 4
         // 1d: monitorexit
         // 1e: aload 1
         // 1f: athrow
      }

      @Override
      public boolean remove(@CheckForNull Object param1, @CheckForNull Object param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 04: astore 4
         // 06: aload 4
         // 08: monitorenter
         // 09: aload 0
         // 0a: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 0d: aload 1
         // 0e: aload 2
         // 0f: invokeinterface com/google/common/collect/Multimap.remove (Ljava/lang/Object;Ljava/lang/Object;)Z 3
         // 14: istore 3
         // 15: aload 4
         // 17: monitorexit
         // 18: iload 3
         // 19: ireturn
         // 1a: astore 1
         // 1b: aload 4
         // 1d: monitorexit
         // 1e: aload 1
         // 1f: athrow
      }

      @Override
      public Collection<V> removeAll(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/Multimap.removeAll (Ljava/lang/Object;)Ljava/util/Collection; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public Collection<V> replaceValues(K param1, Iterable<? extends V> param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 0b: aload 1
         // 0c: aload 2
         // 0d: invokeinterface com/google/common/collect/Multimap.replaceValues (Ljava/lang/Object;Ljava/lang/Iterable;)Ljava/util/Collection; 3
         // 12: astore 1
         // 13: aload 3
         // 14: monitorexit
         // 15: aload 1
         // 16: areturn
         // 17: astore 1
         // 18: aload 3
         // 19: monitorexit
         // 1a: aload 1
         // 1b: athrow
      }

      @Override
      public int size() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultimap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultimap.delegate ()Lcom/google/common/collect/Multimap;
         // 0b: invokeinterface com/google/common/collect/Multimap.size ()I 1
         // 10: istore 1
         // 11: aload 2
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 3
         // 16: aload 2
         // 17: monitorexit
         // 18: aload 3
         // 19: athrow
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Collection<V> values() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            Collection var2;
            try {
               if (this.valuesCollection == null) {
                  this.valuesCollection = Synchronized.collection(this.delegate().values(), this.mutex);
               }

               var2 = this.valuesCollection;
               // $VF: monitorexit
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               return var2;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }
   }

   private static class SynchronizedMultiset<E> extends Synchronized.SynchronizedCollection<E> implements Multiset<E> {
      private static final long serialVersionUID = 0L;
      @CheckForNull
      transient Set<E> elementSet;
      @CheckForNull
      transient Set<Multiset.Entry<E>> entrySet;

      SynchronizedMultiset(Multiset<E> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      @Override
      public int add(E param1, int param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultiset.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultiset.delegate ()Lcom/google/common/collect/Multiset;
         // 0b: aload 1
         // 0c: iload 2
         // 0d: invokeinterface com/google/common/collect/Multiset.add (Ljava/lang/Object;I)I 3
         // 12: istore 2
         // 13: aload 3
         // 14: monitorexit
         // 15: iload 2
         // 16: ireturn
         // 17: astore 1
         // 18: aload 3
         // 19: monitorexit
         // 1a: aload 1
         // 1b: athrow
      }

      @Override
      public int count(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultiset.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultiset.delegate ()Lcom/google/common/collect/Multiset;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/Multiset.count (Ljava/lang/Object;)I 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      Multiset<E> delegate() {
         return (Multiset<E>)super.delegate();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Set<E> elementSet() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            try {
               if (this.elementSet == null) {
                  this.elementSet = Synchronized.typePreservingSet(this.delegate().elementSet(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               Set var15 = this.elementSet;
               // $VF: monitorexit
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var2 = var10000;

            try {
               // $VF: monitorexit
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Set<Multiset.Entry<E>> entrySet() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            Set var2;
            try {
               if (this.entrySet == null) {
                  this.entrySet = Synchronized.typePreservingSet(this.delegate().entrySet(), this.mutex);
               }

               var2 = this.entrySet;
               // $VF: monitorexit
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               return var2;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }

      @Override
      public boolean equals(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 1
         // 01: aload 0
         // 02: if_acmpne 07
         // 05: bipush 1
         // 06: ireturn
         // 07: aload 0
         // 08: getfield com/google/common/collect/Synchronized$SynchronizedMultiset.mutex Ljava/lang/Object;
         // 0b: astore 3
         // 0c: aload 3
         // 0d: monitorenter
         // 0e: aload 0
         // 0f: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultiset.delegate ()Lcom/google/common/collect/Multiset;
         // 12: aload 1
         // 13: invokeinterface com/google/common/collect/Multiset.equals (Ljava/lang/Object;)Z 2
         // 18: istore 2
         // 19: aload 3
         // 1a: monitorexit
         // 1b: iload 2
         // 1c: ireturn
         // 1d: astore 1
         // 1e: aload 3
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @Override
      public int hashCode() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultiset.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultiset.delegate ()Lcom/google/common/collect/Multiset;
         // 0b: invokeinterface com/google/common/collect/Multiset.hashCode ()I 1
         // 10: istore 1
         // 11: aload 2
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 3
         // 16: aload 2
         // 17: monitorexit
         // 18: aload 3
         // 19: athrow
      }

      @Override
      public int remove(@CheckForNull Object param1, int param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultiset.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultiset.delegate ()Lcom/google/common/collect/Multiset;
         // 0b: aload 1
         // 0c: iload 2
         // 0d: invokeinterface com/google/common/collect/Multiset.remove (Ljava/lang/Object;I)I 3
         // 12: istore 2
         // 13: aload 3
         // 14: monitorexit
         // 15: iload 2
         // 16: ireturn
         // 17: astore 1
         // 18: aload 3
         // 19: monitorexit
         // 1a: aload 1
         // 1b: athrow
      }

      @Override
      public int setCount(E param1, int param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultiset.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultiset.delegate ()Lcom/google/common/collect/Multiset;
         // 0b: aload 1
         // 0c: iload 2
         // 0d: invokeinterface com/google/common/collect/Multiset.setCount (Ljava/lang/Object;I)I 3
         // 12: istore 2
         // 13: aload 3
         // 14: monitorexit
         // 15: iload 2
         // 16: ireturn
         // 17: astore 1
         // 18: aload 3
         // 19: monitorexit
         // 1a: aload 1
         // 1b: athrow
      }

      @Override
      public boolean setCount(E param1, int param2, int param3) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedMultiset.mutex Ljava/lang/Object;
         // 04: astore 5
         // 06: aload 5
         // 08: monitorenter
         // 09: aload 0
         // 0a: invokevirtual com/google/common/collect/Synchronized$SynchronizedMultiset.delegate ()Lcom/google/common/collect/Multiset;
         // 0d: aload 1
         // 0e: iload 2
         // 0f: iload 3
         // 10: invokeinterface com/google/common/collect/Multiset.setCount (Ljava/lang/Object;II)Z 4
         // 15: istore 4
         // 17: aload 5
         // 19: monitorexit
         // 1a: iload 4
         // 1c: ireturn
         // 1d: astore 1
         // 1e: aload 5
         // 20: monitorexit
         // 21: aload 1
         // 22: athrow
      }
   }

   static class SynchronizedNavigableMap<K, V> extends Synchronized.SynchronizedSortedMap<K, V> implements NavigableMap<K, V> {
      private static final long serialVersionUID = 0L;
      @CheckForNull
      transient NavigableSet<K> descendingKeySet;
      @CheckForNull
      transient NavigableMap<K, V> descendingMap;
      @CheckForNull
      transient NavigableSet<K> navigableKeySet;

      SynchronizedNavigableMap(NavigableMap<K, V> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      @CheckForNull
      @Override
      public Entry<K, V> ceilingEntry(K param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0b: aload 1
         // 0c: invokeinterface java/util/NavigableMap.ceilingEntry (Ljava/lang/Object;)Ljava/util/Map$Entry; 2
         // 11: aload 0
         // 12: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 15: invokestatic com/google/common/collect/Synchronized.access$700 (Ljava/util/Map$Entry;Ljava/lang/Object;)Ljava/util/Map$Entry;
         // 18: astore 1
         // 19: aload 2
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: areturn
         // 1d: astore 1
         // 1e: aload 2
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @CheckForNull
      @Override
      public K ceilingKey(K param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0b: aload 1
         // 0c: invokeinterface java/util/NavigableMap.ceilingKey (Ljava/lang/Object;)Ljava/lang/Object; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      NavigableMap<K, V> delegate() {
         return (NavigableMap<K, V>)super.delegate();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public NavigableSet<K> descendingKeySet() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label116: {
            NavigableSet var2;
            try {
               var2 = this.descendingKeySet;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label116;
            }

            if (var2 == null) {
               label110:
               try {
                  var2 = Synchronized.navigableSet(this.delegate().descendingKeySet(), this.mutex);
                  this.descendingKeySet = var2;
                  // $VF: monitorexit
                  return var2;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var25 = false;
                  break label110;
               }
            } else {
               label112:
               try {
                  // $VF: monitorexit
                  return var2;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var26 = false;
                  break label112;
               }
            }
         }

         while (true) {
            Throwable var24 = var10000;

            try {
               // $VF: monitorexit
               throw var24;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var27 = false;
               continue;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public NavigableMap<K, V> descendingMap() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label116: {
            NavigableMap var2;
            try {
               var2 = this.descendingMap;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label116;
            }

            if (var2 == null) {
               label110:
               try {
                  var2 = Synchronized.navigableMap(this.delegate().descendingMap(), this.mutex);
                  this.descendingMap = var2;
                  // $VF: monitorexit
                  return var2;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var25 = false;
                  break label110;
               }
            } else {
               label112:
               try {
                  // $VF: monitorexit
                  return var2;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var26 = false;
                  break label112;
               }
            }
         }

         while (true) {
            Throwable var24 = var10000;

            try {
               // $VF: monitorexit
               throw var24;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var27 = false;
               continue;
            }
         }
      }

      @CheckForNull
      @Override
      public Entry<K, V> firstEntry() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0b: invokeinterface java/util/NavigableMap.firstEntry ()Ljava/util/Map$Entry; 1
         // 10: aload 0
         // 11: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 14: invokestatic com/google/common/collect/Synchronized.access$700 (Ljava/util/Map$Entry;Ljava/lang/Object;)Ljava/util/Map$Entry;
         // 17: astore 2
         // 18: aload 1
         // 19: monitorexit
         // 1a: aload 2
         // 1b: areturn
         // 1c: astore 2
         // 1d: aload 1
         // 1e: monitorexit
         // 1f: aload 2
         // 20: athrow
      }

      @CheckForNull
      @Override
      public Entry<K, V> floorEntry(K param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0b: aload 1
         // 0c: invokeinterface java/util/NavigableMap.floorEntry (Ljava/lang/Object;)Ljava/util/Map$Entry; 2
         // 11: aload 0
         // 12: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 15: invokestatic com/google/common/collect/Synchronized.access$700 (Ljava/util/Map$Entry;Ljava/lang/Object;)Ljava/util/Map$Entry;
         // 18: astore 1
         // 19: aload 2
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: areturn
         // 1d: astore 1
         // 1e: aload 2
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @CheckForNull
      @Override
      public K floorKey(K param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0b: aload 1
         // 0c: invokeinterface java/util/NavigableMap.floorKey (Ljava/lang/Object;)Ljava/lang/Object; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public NavigableMap<K, V> headMap(K param1, boolean param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0b: aload 1
         // 0c: iload 2
         // 0d: invokeinterface java/util/NavigableMap.headMap (Ljava/lang/Object;Z)Ljava/util/NavigableMap; 3
         // 12: aload 0
         // 13: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 16: invokestatic com/google/common/collect/Synchronized.navigableMap (Ljava/util/NavigableMap;Ljava/lang/Object;)Ljava/util/NavigableMap;
         // 19: astore 1
         // 1a: aload 3
         // 1b: monitorexit
         // 1c: aload 1
         // 1d: areturn
         // 1e: astore 1
         // 1f: aload 3
         // 20: monitorexit
         // 21: aload 1
         // 22: athrow
      }

      @Override
      public SortedMap<K, V> headMap(K var1) {
         return this.headMap((K)var1, false);
      }

      @CheckForNull
      @Override
      public Entry<K, V> higherEntry(K param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0b: aload 1
         // 0c: invokeinterface java/util/NavigableMap.higherEntry (Ljava/lang/Object;)Ljava/util/Map$Entry; 2
         // 11: aload 0
         // 12: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 15: invokestatic com/google/common/collect/Synchronized.access$700 (Ljava/util/Map$Entry;Ljava/lang/Object;)Ljava/util/Map$Entry;
         // 18: astore 1
         // 19: aload 2
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: areturn
         // 1d: astore 1
         // 1e: aload 2
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @CheckForNull
      @Override
      public K higherKey(K param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0b: aload 1
         // 0c: invokeinterface java/util/NavigableMap.higherKey (Ljava/lang/Object;)Ljava/lang/Object; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public Set<K> keySet() {
         return this.navigableKeySet();
      }

      @CheckForNull
      @Override
      public Entry<K, V> lastEntry() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0b: invokeinterface java/util/NavigableMap.lastEntry ()Ljava/util/Map$Entry; 1
         // 10: aload 0
         // 11: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 14: invokestatic com/google/common/collect/Synchronized.access$700 (Ljava/util/Map$Entry;Ljava/lang/Object;)Ljava/util/Map$Entry;
         // 17: astore 2
         // 18: aload 1
         // 19: monitorexit
         // 1a: aload 2
         // 1b: areturn
         // 1c: astore 2
         // 1d: aload 1
         // 1e: monitorexit
         // 1f: aload 2
         // 20: athrow
      }

      @CheckForNull
      @Override
      public Entry<K, V> lowerEntry(K param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0b: aload 1
         // 0c: invokeinterface java/util/NavigableMap.lowerEntry (Ljava/lang/Object;)Ljava/util/Map$Entry; 2
         // 11: aload 0
         // 12: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 15: invokestatic com/google/common/collect/Synchronized.access$700 (Ljava/util/Map$Entry;Ljava/lang/Object;)Ljava/util/Map$Entry;
         // 18: astore 1
         // 19: aload 2
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: areturn
         // 1d: astore 1
         // 1e: aload 2
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @CheckForNull
      @Override
      public K lowerKey(K param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0b: aload 1
         // 0c: invokeinterface java/util/NavigableMap.lowerKey (Ljava/lang/Object;)Ljava/lang/Object; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public NavigableSet<K> navigableKeySet() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label116: {
            NavigableSet var2;
            try {
               var2 = this.navigableKeySet;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label116;
            }

            if (var2 == null) {
               label110:
               try {
                  var2 = Synchronized.navigableSet(this.delegate().navigableKeySet(), this.mutex);
                  this.navigableKeySet = var2;
                  // $VF: monitorexit
                  return var2;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var25 = false;
                  break label110;
               }
            } else {
               label112:
               try {
                  // $VF: monitorexit
                  return var2;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var26 = false;
                  break label112;
               }
            }
         }

         while (true) {
            Throwable var24 = var10000;

            try {
               // $VF: monitorexit
               throw var24;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var27 = false;
               continue;
            }
         }
      }

      @CheckForNull
      @Override
      public Entry<K, V> pollFirstEntry() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0b: invokeinterface java/util/NavigableMap.pollFirstEntry ()Ljava/util/Map$Entry; 1
         // 10: aload 0
         // 11: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 14: invokestatic com/google/common/collect/Synchronized.access$700 (Ljava/util/Map$Entry;Ljava/lang/Object;)Ljava/util/Map$Entry;
         // 17: astore 2
         // 18: aload 1
         // 19: monitorexit
         // 1a: aload 2
         // 1b: areturn
         // 1c: astore 2
         // 1d: aload 1
         // 1e: monitorexit
         // 1f: aload 2
         // 20: athrow
      }

      @CheckForNull
      @Override
      public Entry<K, V> pollLastEntry() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0b: invokeinterface java/util/NavigableMap.pollLastEntry ()Ljava/util/Map$Entry; 1
         // 10: aload 0
         // 11: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 14: invokestatic com/google/common/collect/Synchronized.access$700 (Ljava/util/Map$Entry;Ljava/lang/Object;)Ljava/util/Map$Entry;
         // 17: astore 2
         // 18: aload 1
         // 19: monitorexit
         // 1a: aload 2
         // 1b: areturn
         // 1c: astore 2
         // 1d: aload 1
         // 1e: monitorexit
         // 1f: aload 2
         // 20: athrow
      }

      @Override
      public NavigableMap<K, V> subMap(K param1, boolean param2, K param3, boolean param4) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 5
         // 06: aload 5
         // 08: monitorenter
         // 09: aload 0
         // 0a: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0d: aload 1
         // 0e: iload 2
         // 0f: aload 3
         // 10: iload 4
         // 12: invokeinterface java/util/NavigableMap.subMap (Ljava/lang/Object;ZLjava/lang/Object;Z)Ljava/util/NavigableMap; 5
         // 17: aload 0
         // 18: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 1b: invokestatic com/google/common/collect/Synchronized.navigableMap (Ljava/util/NavigableMap;Ljava/lang/Object;)Ljava/util/NavigableMap;
         // 1e: astore 1
         // 1f: aload 5
         // 21: monitorexit
         // 22: aload 1
         // 23: areturn
         // 24: astore 1
         // 25: aload 5
         // 27: monitorexit
         // 28: aload 1
         // 29: athrow
      }

      @Override
      public SortedMap<K, V> subMap(K var1, K var2) {
         return this.subMap((K)var1, true, (K)var2, false);
      }

      @Override
      public NavigableMap<K, V> tailMap(K param1, boolean param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableMap.delegate ()Ljava/util/NavigableMap;
         // 0b: aload 1
         // 0c: iload 2
         // 0d: invokeinterface java/util/NavigableMap.tailMap (Ljava/lang/Object;Z)Ljava/util/NavigableMap; 3
         // 12: aload 0
         // 13: getfield com/google/common/collect/Synchronized$SynchronizedNavigableMap.mutex Ljava/lang/Object;
         // 16: invokestatic com/google/common/collect/Synchronized.navigableMap (Ljava/util/NavigableMap;Ljava/lang/Object;)Ljava/util/NavigableMap;
         // 19: astore 1
         // 1a: aload 3
         // 1b: monitorexit
         // 1c: aload 1
         // 1d: areturn
         // 1e: astore 1
         // 1f: aload 3
         // 20: monitorexit
         // 21: aload 1
         // 22: athrow
      }

      @Override
      public SortedMap<K, V> tailMap(K var1) {
         return this.tailMap((K)var1, true);
      }
   }

   static class SynchronizedNavigableSet<E> extends Synchronized.SynchronizedSortedSet<E> implements NavigableSet<E> {
      private static final long serialVersionUID = 0L;
      @CheckForNull
      transient NavigableSet<E> descendingSet;

      SynchronizedNavigableSet(NavigableSet<E> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      @CheckForNull
      @Override
      public E ceiling(E param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableSet.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableSet.delegate ()Ljava/util/NavigableSet;
         // 0b: aload 1
         // 0c: invokeinterface java/util/NavigableSet.ceiling (Ljava/lang/Object;)Ljava/lang/Object; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      NavigableSet<E> delegate() {
         return (NavigableSet<E>)super.delegate();
      }

      @Override
      public Iterator<E> descendingIterator() {
         return this.delegate().descendingIterator();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public NavigableSet<E> descendingSet() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label116: {
            NavigableSet var2;
            try {
               var2 = this.descendingSet;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label116;
            }

            if (var2 == null) {
               label110:
               try {
                  var2 = Synchronized.navigableSet(this.delegate().descendingSet(), this.mutex);
                  this.descendingSet = var2;
                  // $VF: monitorexit
                  return var2;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var25 = false;
                  break label110;
               }
            } else {
               label112:
               try {
                  // $VF: monitorexit
                  return var2;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var26 = false;
                  break label112;
               }
            }
         }

         while (true) {
            Throwable var24 = var10000;

            try {
               // $VF: monitorexit
               throw var24;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var27 = false;
               continue;
            }
         }
      }

      @CheckForNull
      @Override
      public E floor(E param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableSet.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableSet.delegate ()Ljava/util/NavigableSet;
         // 0b: aload 1
         // 0c: invokeinterface java/util/NavigableSet.floor (Ljava/lang/Object;)Ljava/lang/Object; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public NavigableSet<E> headSet(E param1, boolean param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableSet.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableSet.delegate ()Ljava/util/NavigableSet;
         // 0b: aload 1
         // 0c: iload 2
         // 0d: invokeinterface java/util/NavigableSet.headSet (Ljava/lang/Object;Z)Ljava/util/NavigableSet; 3
         // 12: aload 0
         // 13: getfield com/google/common/collect/Synchronized$SynchronizedNavigableSet.mutex Ljava/lang/Object;
         // 16: invokestatic com/google/common/collect/Synchronized.navigableSet (Ljava/util/NavigableSet;Ljava/lang/Object;)Ljava/util/NavigableSet;
         // 19: astore 1
         // 1a: aload 3
         // 1b: monitorexit
         // 1c: aload 1
         // 1d: areturn
         // 1e: astore 1
         // 1f: aload 3
         // 20: monitorexit
         // 21: aload 1
         // 22: athrow
      }

      @Override
      public SortedSet<E> headSet(E var1) {
         return this.headSet((E)var1, false);
      }

      @CheckForNull
      @Override
      public E higher(E param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableSet.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableSet.delegate ()Ljava/util/NavigableSet;
         // 0b: aload 1
         // 0c: invokeinterface java/util/NavigableSet.higher (Ljava/lang/Object;)Ljava/lang/Object; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @CheckForNull
      @Override
      public E lower(E param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableSet.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableSet.delegate ()Ljava/util/NavigableSet;
         // 0b: aload 1
         // 0c: invokeinterface java/util/NavigableSet.lower (Ljava/lang/Object;)Ljava/lang/Object; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @CheckForNull
      @Override
      public E pollFirst() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableSet.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableSet.delegate ()Ljava/util/NavigableSet;
         // 0b: invokeinterface java/util/NavigableSet.pollFirst ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @CheckForNull
      @Override
      public E pollLast() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableSet.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableSet.delegate ()Ljava/util/NavigableSet;
         // 0b: invokeinterface java/util/NavigableSet.pollLast ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public NavigableSet<E> subSet(E param1, boolean param2, E param3, boolean param4) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableSet.mutex Ljava/lang/Object;
         // 04: astore 5
         // 06: aload 5
         // 08: monitorenter
         // 09: aload 0
         // 0a: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableSet.delegate ()Ljava/util/NavigableSet;
         // 0d: aload 1
         // 0e: iload 2
         // 0f: aload 3
         // 10: iload 4
         // 12: invokeinterface java/util/NavigableSet.subSet (Ljava/lang/Object;ZLjava/lang/Object;Z)Ljava/util/NavigableSet; 5
         // 17: aload 0
         // 18: getfield com/google/common/collect/Synchronized$SynchronizedNavigableSet.mutex Ljava/lang/Object;
         // 1b: invokestatic com/google/common/collect/Synchronized.navigableSet (Ljava/util/NavigableSet;Ljava/lang/Object;)Ljava/util/NavigableSet;
         // 1e: astore 1
         // 1f: aload 5
         // 21: monitorexit
         // 22: aload 1
         // 23: areturn
         // 24: astore 1
         // 25: aload 5
         // 27: monitorexit
         // 28: aload 1
         // 29: athrow
      }

      @Override
      public SortedSet<E> subSet(E var1, E var2) {
         return this.subSet((E)var1, true, (E)var2, false);
      }

      @Override
      public NavigableSet<E> tailSet(E param1, boolean param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedNavigableSet.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedNavigableSet.delegate ()Ljava/util/NavigableSet;
         // 0b: aload 1
         // 0c: iload 2
         // 0d: invokeinterface java/util/NavigableSet.tailSet (Ljava/lang/Object;Z)Ljava/util/NavigableSet; 3
         // 12: aload 0
         // 13: getfield com/google/common/collect/Synchronized$SynchronizedNavigableSet.mutex Ljava/lang/Object;
         // 16: invokestatic com/google/common/collect/Synchronized.navigableSet (Ljava/util/NavigableSet;Ljava/lang/Object;)Ljava/util/NavigableSet;
         // 19: astore 1
         // 1a: aload 3
         // 1b: monitorexit
         // 1c: aload 1
         // 1d: areturn
         // 1e: astore 1
         // 1f: aload 3
         // 20: monitorexit
         // 21: aload 1
         // 22: athrow
      }

      @Override
      public SortedSet<E> tailSet(E var1) {
         return this.tailSet((E)var1, true);
      }
   }

   static class SynchronizedObject implements Serializable {
      private static final long serialVersionUID = 0L;
      final Object delegate;
      final Object mutex;

      SynchronizedObject(Object var1, @CheckForNull Object var2) {
         this.delegate = Preconditions.checkNotNull(var1);
         var1 = var2;
         if (var2 == null) {
            var1 = this;
         }

         this.mutex = var1;
      }

      private void writeObject(ObjectOutputStream param1) throws IOException {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedObject.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 1
         // 08: invokevirtual java/io/ObjectOutputStream.defaultWriteObject ()V
         // 0b: aload 2
         // 0c: monitorexit
         // 0d: return
         // 0e: astore 1
         // 0f: aload 2
         // 10: monitorexit
         // 11: aload 1
         // 12: athrow
      }

      Object delegate() {
         return this.delegate;
      }

      @Override
      public String toString() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedObject.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: getfield com/google/common/collect/Synchronized$SynchronizedObject.delegate Ljava/lang/Object;
         // 0b: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
         // 0e: astore 2
         // 0f: aload 1
         // 10: monitorexit
         // 11: aload 2
         // 12: areturn
         // 13: astore 2
         // 14: aload 1
         // 15: monitorexit
         // 16: aload 2
         // 17: athrow
      }
   }

   private static class SynchronizedQueue<E> extends Synchronized.SynchronizedCollection<E> implements Queue<E> {
      private static final long serialVersionUID = 0L;

      SynchronizedQueue(Queue<E> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      Queue<E> delegate() {
         return (Queue<E>)super.delegate();
      }

      @Override
      public E element() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedQueue.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedQueue.delegate ()Ljava/util/Queue;
         // 0b: invokeinterface java/util/Queue.element ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public boolean offer(E param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedQueue.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedQueue.delegate ()Ljava/util/Queue;
         // 0b: aload 1
         // 0c: invokeinterface java/util/Queue.offer (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @CheckForNull
      @Override
      public E peek() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedQueue.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedQueue.delegate ()Ljava/util/Queue;
         // 0b: invokeinterface java/util/Queue.peek ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @CheckForNull
      @Override
      public E poll() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedQueue.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedQueue.delegate ()Ljava/util/Queue;
         // 0b: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public E remove() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedQueue.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedQueue.delegate ()Ljava/util/Queue;
         // 0b: invokeinterface java/util/Queue.remove ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }
   }

   private static class SynchronizedRandomAccessList<E> extends Synchronized.SynchronizedList<E> implements RandomAccess {
      private static final long serialVersionUID = 0L;

      SynchronizedRandomAccessList(List<E> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }
   }

   static class SynchronizedSet<E> extends Synchronized.SynchronizedCollection<E> implements Set<E> {
      private static final long serialVersionUID = 0L;

      SynchronizedSet(Set<E> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      Set<E> delegate() {
         return (Set<E>)super.delegate();
      }

      @Override
      public boolean equals(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 1
         // 01: aload 0
         // 02: if_acmpne 07
         // 05: bipush 1
         // 06: ireturn
         // 07: aload 0
         // 08: getfield com/google/common/collect/Synchronized$SynchronizedSet.mutex Ljava/lang/Object;
         // 0b: astore 3
         // 0c: aload 3
         // 0d: monitorenter
         // 0e: aload 0
         // 0f: invokevirtual com/google/common/collect/Synchronized$SynchronizedSet.delegate ()Ljava/util/Set;
         // 12: aload 1
         // 13: invokeinterface java/util/Set.equals (Ljava/lang/Object;)Z 2
         // 18: istore 2
         // 19: aload 3
         // 1a: monitorexit
         // 1b: iload 2
         // 1c: ireturn
         // 1d: astore 1
         // 1e: aload 3
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @Override
      public int hashCode() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSet.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSet.delegate ()Ljava/util/Set;
         // 0b: invokeinterface java/util/Set.hashCode ()I 1
         // 10: istore 1
         // 11: aload 3
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 2
         // 16: aload 3
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }
   }

   private static class SynchronizedSetMultimap<K, V> extends Synchronized.SynchronizedMultimap<K, V> implements SetMultimap<K, V> {
      private static final long serialVersionUID = 0L;
      @CheckForNull
      transient Set<Entry<K, V>> entrySet;

      SynchronizedSetMultimap(SetMultimap<K, V> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      SetMultimap<K, V> delegate() {
         return (SetMultimap<K, V>)super.delegate();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public Set<Entry<K, V>> entries() {
         Object var1 = this.mutex;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label96: {
            try {
               if (this.entrySet == null) {
                  this.entrySet = Synchronized.set(this.delegate().entries(), this.mutex);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label96;
            }

            label93:
            try {
               Set var15 = this.entrySet;
               // $VF: monitorexit
               return var15;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label93;
            }
         }

         while (true) {
            Throwable var2 = var10000;

            try {
               // $VF: monitorexit
               throw var2;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }

      @Override
      public Set<V> get(K param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSetMultimap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSetMultimap.delegate ()Lcom/google/common/collect/SetMultimap;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/SetMultimap.get (Ljava/lang/Object;)Ljava/util/Set; 2
         // 11: aload 0
         // 12: getfield com/google/common/collect/Synchronized$SynchronizedSetMultimap.mutex Ljava/lang/Object;
         // 15: invokestatic com/google/common/collect/Synchronized.set (Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
         // 18: astore 1
         // 19: aload 2
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: areturn
         // 1d: astore 1
         // 1e: aload 2
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @Override
      public Set<V> removeAll(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSetMultimap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSetMultimap.delegate ()Lcom/google/common/collect/SetMultimap;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/SetMultimap.removeAll (Ljava/lang/Object;)Ljava/util/Set; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public Set<V> replaceValues(K param1, Iterable<? extends V> param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSetMultimap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSetMultimap.delegate ()Lcom/google/common/collect/SetMultimap;
         // 0b: aload 1
         // 0c: aload 2
         // 0d: invokeinterface com/google/common/collect/SetMultimap.replaceValues (Ljava/lang/Object;Ljava/lang/Iterable;)Ljava/util/Set; 3
         // 12: astore 1
         // 13: aload 3
         // 14: monitorexit
         // 15: aload 1
         // 16: areturn
         // 17: astore 1
         // 18: aload 3
         // 19: monitorexit
         // 1a: aload 1
         // 1b: athrow
      }
   }

   static class SynchronizedSortedMap<K, V> extends Synchronized.SynchronizedMap<K, V> implements SortedMap<K, V> {
      private static final long serialVersionUID = 0L;

      SynchronizedSortedMap(SortedMap<K, V> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      @CheckForNull
      @Override
      public Comparator<? super K> comparator() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedMap.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedMap.delegate ()Ljava/util/SortedMap;
         // 0b: invokeinterface java/util/SortedMap.comparator ()Ljava/util/Comparator; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      SortedMap<K, V> delegate() {
         return (SortedMap<K, V>)super.delegate();
      }

      @Override
      public K firstKey() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedMap.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedMap.delegate ()Ljava/util/SortedMap;
         // 0b: invokeinterface java/util/SortedMap.firstKey ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public SortedMap<K, V> headMap(K param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedMap.delegate ()Ljava/util/SortedMap;
         // 0b: aload 1
         // 0c: invokeinterface java/util/SortedMap.headMap (Ljava/lang/Object;)Ljava/util/SortedMap; 2
         // 11: aload 0
         // 12: getfield com/google/common/collect/Synchronized$SynchronizedSortedMap.mutex Ljava/lang/Object;
         // 15: invokestatic com/google/common/collect/Synchronized.sortedMap (Ljava/util/SortedMap;Ljava/lang/Object;)Ljava/util/SortedMap;
         // 18: astore 1
         // 19: aload 2
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: areturn
         // 1d: astore 1
         // 1e: aload 2
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @Override
      public K lastKey() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedMap.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedMap.delegate ()Ljava/util/SortedMap;
         // 0b: invokeinterface java/util/SortedMap.lastKey ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public SortedMap<K, V> subMap(K param1, K param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedMap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedMap.delegate ()Ljava/util/SortedMap;
         // 0b: aload 1
         // 0c: aload 2
         // 0d: invokeinterface java/util/SortedMap.subMap (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/SortedMap; 3
         // 12: aload 0
         // 13: getfield com/google/common/collect/Synchronized$SynchronizedSortedMap.mutex Ljava/lang/Object;
         // 16: invokestatic com/google/common/collect/Synchronized.sortedMap (Ljava/util/SortedMap;Ljava/lang/Object;)Ljava/util/SortedMap;
         // 19: astore 1
         // 1a: aload 3
         // 1b: monitorexit
         // 1c: aload 1
         // 1d: areturn
         // 1e: astore 1
         // 1f: aload 3
         // 20: monitorexit
         // 21: aload 1
         // 22: athrow
      }

      @Override
      public SortedMap<K, V> tailMap(K param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedMap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedMap.delegate ()Ljava/util/SortedMap;
         // 0b: aload 1
         // 0c: invokeinterface java/util/SortedMap.tailMap (Ljava/lang/Object;)Ljava/util/SortedMap; 2
         // 11: aload 0
         // 12: getfield com/google/common/collect/Synchronized$SynchronizedSortedMap.mutex Ljava/lang/Object;
         // 15: invokestatic com/google/common/collect/Synchronized.sortedMap (Ljava/util/SortedMap;Ljava/lang/Object;)Ljava/util/SortedMap;
         // 18: astore 1
         // 19: aload 2
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: areturn
         // 1d: astore 1
         // 1e: aload 2
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }
   }

   static class SynchronizedSortedSet<E> extends Synchronized.SynchronizedSet<E> implements SortedSet<E> {
      private static final long serialVersionUID = 0L;

      SynchronizedSortedSet(SortedSet<E> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      @CheckForNull
      @Override
      public Comparator<? super E> comparator() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedSet.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedSet.delegate ()Ljava/util/SortedSet;
         // 0b: invokeinterface java/util/SortedSet.comparator ()Ljava/util/Comparator; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      SortedSet<E> delegate() {
         return (SortedSet<E>)super.delegate();
      }

      @Override
      public E first() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedSet.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedSet.delegate ()Ljava/util/SortedSet;
         // 0b: invokeinterface java/util/SortedSet.first ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public SortedSet<E> headSet(E param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedSet.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedSet.delegate ()Ljava/util/SortedSet;
         // 0b: aload 1
         // 0c: invokeinterface java/util/SortedSet.headSet (Ljava/lang/Object;)Ljava/util/SortedSet; 2
         // 11: aload 0
         // 12: getfield com/google/common/collect/Synchronized$SynchronizedSortedSet.mutex Ljava/lang/Object;
         // 15: invokestatic com/google/common/collect/Synchronized.access$100 (Ljava/util/SortedSet;Ljava/lang/Object;)Ljava/util/SortedSet;
         // 18: astore 1
         // 19: aload 2
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: areturn
         // 1d: astore 1
         // 1e: aload 2
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @Override
      public E last() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedSet.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedSet.delegate ()Ljava/util/SortedSet;
         // 0b: invokeinterface java/util/SortedSet.last ()Ljava/lang/Object; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @Override
      public SortedSet<E> subSet(E param1, E param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedSet.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedSet.delegate ()Ljava/util/SortedSet;
         // 0b: aload 1
         // 0c: aload 2
         // 0d: invokeinterface java/util/SortedSet.subSet (Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/SortedSet; 3
         // 12: aload 0
         // 13: getfield com/google/common/collect/Synchronized$SynchronizedSortedSet.mutex Ljava/lang/Object;
         // 16: invokestatic com/google/common/collect/Synchronized.access$100 (Ljava/util/SortedSet;Ljava/lang/Object;)Ljava/util/SortedSet;
         // 19: astore 1
         // 1a: aload 3
         // 1b: monitorexit
         // 1c: aload 1
         // 1d: areturn
         // 1e: astore 1
         // 1f: aload 3
         // 20: monitorexit
         // 21: aload 1
         // 22: athrow
      }

      @Override
      public SortedSet<E> tailSet(E param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedSet.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedSet.delegate ()Ljava/util/SortedSet;
         // 0b: aload 1
         // 0c: invokeinterface java/util/SortedSet.tailSet (Ljava/lang/Object;)Ljava/util/SortedSet; 2
         // 11: aload 0
         // 12: getfield com/google/common/collect/Synchronized$SynchronizedSortedSet.mutex Ljava/lang/Object;
         // 15: invokestatic com/google/common/collect/Synchronized.access$100 (Ljava/util/SortedSet;Ljava/lang/Object;)Ljava/util/SortedSet;
         // 18: astore 1
         // 19: aload 2
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: areturn
         // 1d: astore 1
         // 1e: aload 2
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }
   }

   private static class SynchronizedSortedSetMultimap<K, V> extends Synchronized.SynchronizedSetMultimap<K, V> implements SortedSetMultimap<K, V> {
      private static final long serialVersionUID = 0L;

      SynchronizedSortedSetMultimap(SortedSetMultimap<K, V> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      SortedSetMultimap<K, V> delegate() {
         return (SortedSetMultimap<K, V>)super.delegate();
      }

      @Override
      public SortedSet<V> get(K param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedSetMultimap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedSetMultimap.delegate ()Lcom/google/common/collect/SortedSetMultimap;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/SortedSetMultimap.get (Ljava/lang/Object;)Ljava/util/SortedSet; 2
         // 11: aload 0
         // 12: getfield com/google/common/collect/Synchronized$SynchronizedSortedSetMultimap.mutex Ljava/lang/Object;
         // 15: invokestatic com/google/common/collect/Synchronized.access$100 (Ljava/util/SortedSet;Ljava/lang/Object;)Ljava/util/SortedSet;
         // 18: astore 1
         // 19: aload 2
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: areturn
         // 1d: astore 1
         // 1e: aload 2
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @Override
      public SortedSet<V> removeAll(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedSetMultimap.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedSetMultimap.delegate ()Lcom/google/common/collect/SortedSetMultimap;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/SortedSetMultimap.removeAll (Ljava/lang/Object;)Ljava/util/SortedSet; 2
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: areturn
         // 16: astore 1
         // 17: aload 2
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public SortedSet<V> replaceValues(K param1, Iterable<? extends V> param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedSetMultimap.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedSetMultimap.delegate ()Lcom/google/common/collect/SortedSetMultimap;
         // 0b: aload 1
         // 0c: aload 2
         // 0d: invokeinterface com/google/common/collect/SortedSetMultimap.replaceValues (Ljava/lang/Object;Ljava/lang/Iterable;)Ljava/util/SortedSet; 3
         // 12: astore 1
         // 13: aload 3
         // 14: monitorexit
         // 15: aload 1
         // 16: areturn
         // 17: astore 1
         // 18: aload 3
         // 19: monitorexit
         // 1a: aload 1
         // 1b: athrow
      }

      @CheckForNull
      @Override
      public Comparator<? super V> valueComparator() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedSortedSetMultimap.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedSortedSetMultimap.delegate ()Lcom/google/common/collect/SortedSetMultimap;
         // 0b: invokeinterface com/google/common/collect/SortedSetMultimap.valueComparator ()Ljava/util/Comparator; 1
         // 10: astore 2
         // 11: aload 1
         // 12: monitorexit
         // 13: aload 2
         // 14: areturn
         // 15: astore 2
         // 16: aload 1
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }
   }

   private static final class SynchronizedTable<R, C, V> extends Synchronized.SynchronizedObject implements Table<R, C, V> {
      SynchronizedTable(Table<R, C, V> var1, @CheckForNull Object var2) {
         super(var1, var2);
      }

      @Override
      public Set<Table.Cell<R, C, V>> cellSet() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: invokeinterface com/google/common/collect/Table.cellSet ()Ljava/util/Set; 1
         // 10: aload 0
         // 11: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 14: invokestatic com/google/common/collect/Synchronized.set (Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
         // 17: astore 2
         // 18: aload 1
         // 19: monitorexit
         // 1a: aload 2
         // 1b: areturn
         // 1c: astore 2
         // 1d: aload 1
         // 1e: monitorexit
         // 1f: aload 2
         // 20: athrow
      }

      @Override
      public void clear() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: invokeinterface com/google/common/collect/Table.clear ()V 1
         // 10: aload 1
         // 11: monitorexit
         // 12: return
         // 13: astore 2
         // 14: aload 1
         // 15: monitorexit
         // 16: aload 2
         // 17: athrow
      }

      @Override
      public Map<R, V> column(C param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/Table.column (Ljava/lang/Object;)Ljava/util/Map; 2
         // 11: aload 0
         // 12: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 15: invokestatic com/google/common/collect/Synchronized.map (Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;
         // 18: astore 1
         // 19: aload 2
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: areturn
         // 1d: astore 1
         // 1e: aload 2
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @Override
      public Set<C> columnKeySet() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: invokeinterface com/google/common/collect/Table.columnKeySet ()Ljava/util/Set; 1
         // 10: aload 0
         // 11: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 14: invokestatic com/google/common/collect/Synchronized.set (Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
         // 17: astore 2
         // 18: aload 1
         // 19: monitorexit
         // 1a: aload 2
         // 1b: areturn
         // 1c: astore 2
         // 1d: aload 1
         // 1e: monitorexit
         // 1f: aload 2
         // 20: athrow
      }

      @Override
      public Map<C, Map<R, V>> columnMap() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: invokeinterface com/google/common/collect/Table.columnMap ()Ljava/util/Map; 1
         // 10: astore 2
         // 11: new com/google/common/collect/Synchronized$SynchronizedTable$2
         // 14: astore 3
         // 15: aload 3
         // 16: aload 0
         // 17: invokespecial com/google/common/collect/Synchronized$SynchronizedTable$2.<init> (Lcom/google/common/collect/Synchronized$SynchronizedTable;)V
         // 1a: aload 2
         // 1b: aload 3
         // 1c: invokestatic com/google/common/collect/Maps.transformValues (Ljava/util/Map;Lcom/google/common/base/Function;)Ljava/util/Map;
         // 1f: aload 0
         // 20: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 23: invokestatic com/google/common/collect/Synchronized.map (Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;
         // 26: astore 2
         // 27: aload 1
         // 28: monitorexit
         // 29: aload 2
         // 2a: areturn
         // 2b: astore 2
         // 2c: aload 1
         // 2d: monitorexit
         // 2e: aload 2
         // 2f: athrow
      }

      @Override
      public boolean contains(@CheckForNull Object param1, @CheckForNull Object param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 4
         // 06: aload 4
         // 08: monitorenter
         // 09: aload 0
         // 0a: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0d: aload 1
         // 0e: aload 2
         // 0f: invokeinterface com/google/common/collect/Table.contains (Ljava/lang/Object;Ljava/lang/Object;)Z 3
         // 14: istore 3
         // 15: aload 4
         // 17: monitorexit
         // 18: iload 3
         // 19: ireturn
         // 1a: astore 1
         // 1b: aload 4
         // 1d: monitorexit
         // 1e: aload 1
         // 1f: athrow
      }

      @Override
      public boolean containsColumn(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/Table.containsColumn (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public boolean containsRow(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/Table.containsRow (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      @Override
      public boolean containsValue(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/Table.containsValue (Ljava/lang/Object;)Z 2
         // 11: istore 2
         // 12: aload 3
         // 13: monitorexit
         // 14: iload 2
         // 15: ireturn
         // 16: astore 1
         // 17: aload 3
         // 18: monitorexit
         // 19: aload 1
         // 1a: athrow
      }

      Table<R, C, V> delegate() {
         return (Table<R, C, V>)super.delegate();
      }

      @Override
      public boolean equals(@CheckForNull Object param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: aload 1
         // 02: if_acmpne 07
         // 05: bipush 1
         // 06: ireturn
         // 07: aload 0
         // 08: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 0b: astore 3
         // 0c: aload 3
         // 0d: monitorenter
         // 0e: aload 0
         // 0f: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 12: aload 1
         // 13: invokeinterface com/google/common/collect/Table.equals (Ljava/lang/Object;)Z 2
         // 18: istore 2
         // 19: aload 3
         // 1a: monitorexit
         // 1b: iload 2
         // 1c: ireturn
         // 1d: astore 1
         // 1e: aload 3
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @CheckForNull
      @Override
      public V get(@CheckForNull Object param1, @CheckForNull Object param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: aload 1
         // 0c: aload 2
         // 0d: invokeinterface com/google/common/collect/Table.get (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
         // 12: astore 1
         // 13: aload 3
         // 14: monitorexit
         // 15: aload 1
         // 16: areturn
         // 17: astore 1
         // 18: aload 3
         // 19: monitorexit
         // 1a: aload 1
         // 1b: athrow
      }

      @Override
      public int hashCode() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: invokeinterface com/google/common/collect/Table.hashCode ()I 1
         // 10: istore 1
         // 11: aload 2
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 3
         // 16: aload 2
         // 17: monitorexit
         // 18: aload 3
         // 19: athrow
      }

      @Override
      public boolean isEmpty() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: invokeinterface com/google/common/collect/Table.isEmpty ()Z 1
         // 10: istore 1
         // 11: aload 3
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 2
         // 16: aload 3
         // 17: monitorexit
         // 18: aload 2
         // 19: athrow
      }

      @CheckForNull
      @Override
      public V put(R param1, C param2, V param3) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 4
         // 06: aload 4
         // 08: monitorenter
         // 09: aload 0
         // 0a: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0d: aload 1
         // 0e: aload 2
         // 0f: aload 3
         // 10: invokeinterface com/google/common/collect/Table.put (Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 4
         // 15: astore 1
         // 16: aload 4
         // 18: monitorexit
         // 19: aload 1
         // 1a: areturn
         // 1b: astore 1
         // 1c: aload 4
         // 1e: monitorexit
         // 1f: aload 1
         // 20: athrow
      }

      @Override
      public void putAll(Table<? extends R, ? extends C, ? extends V> param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/Table.putAll (Lcom/google/common/collect/Table;)V 2
         // 11: aload 2
         // 12: monitorexit
         // 13: return
         // 14: astore 1
         // 15: aload 2
         // 16: monitorexit
         // 17: aload 1
         // 18: athrow
      }

      @CheckForNull
      @Override
      public V remove(@CheckForNull Object param1, @CheckForNull Object param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 3
         // 05: aload 3
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: aload 1
         // 0c: aload 2
         // 0d: invokeinterface com/google/common/collect/Table.remove (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
         // 12: astore 1
         // 13: aload 3
         // 14: monitorexit
         // 15: aload 1
         // 16: areturn
         // 17: astore 1
         // 18: aload 3
         // 19: monitorexit
         // 1a: aload 1
         // 1b: athrow
      }

      @Override
      public Map<C, V> row(R param1) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: aload 1
         // 0c: invokeinterface com/google/common/collect/Table.row (Ljava/lang/Object;)Ljava/util/Map; 2
         // 11: aload 0
         // 12: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 15: invokestatic com/google/common/collect/Synchronized.map (Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;
         // 18: astore 1
         // 19: aload 2
         // 1a: monitorexit
         // 1b: aload 1
         // 1c: areturn
         // 1d: astore 1
         // 1e: aload 2
         // 1f: monitorexit
         // 20: aload 1
         // 21: athrow
      }

      @Override
      public Set<R> rowKeySet() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: invokeinterface com/google/common/collect/Table.rowKeySet ()Ljava/util/Set; 1
         // 10: aload 0
         // 11: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 14: invokestatic com/google/common/collect/Synchronized.set (Ljava/util/Set;Ljava/lang/Object;)Ljava/util/Set;
         // 17: astore 2
         // 18: aload 1
         // 19: monitorexit
         // 1a: aload 2
         // 1b: areturn
         // 1c: astore 2
         // 1d: aload 1
         // 1e: monitorexit
         // 1f: aload 2
         // 20: athrow
      }

      @Override
      public Map<R, Map<C, V>> rowMap() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: invokeinterface com/google/common/collect/Table.rowMap ()Ljava/util/Map; 1
         // 10: astore 2
         // 11: new com/google/common/collect/Synchronized$SynchronizedTable$1
         // 14: astore 3
         // 15: aload 3
         // 16: aload 0
         // 17: invokespecial com/google/common/collect/Synchronized$SynchronizedTable$1.<init> (Lcom/google/common/collect/Synchronized$SynchronizedTable;)V
         // 1a: aload 2
         // 1b: aload 3
         // 1c: invokestatic com/google/common/collect/Maps.transformValues (Ljava/util/Map;Lcom/google/common/base/Function;)Ljava/util/Map;
         // 1f: aload 0
         // 20: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 23: invokestatic com/google/common/collect/Synchronized.map (Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;
         // 26: astore 2
         // 27: aload 1
         // 28: monitorexit
         // 29: aload 2
         // 2a: areturn
         // 2b: astore 2
         // 2c: aload 1
         // 2d: monitorexit
         // 2e: aload 2
         // 2f: athrow
      }

      @Override
      public int size() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 2
         // 05: aload 2
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: invokeinterface com/google/common/collect/Table.size ()I 1
         // 10: istore 1
         // 11: aload 2
         // 12: monitorexit
         // 13: iload 1
         // 14: ireturn
         // 15: astore 3
         // 16: aload 2
         // 17: monitorexit
         // 18: aload 3
         // 19: athrow
      }

      @Override
      public Collection<V> values() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: aload 0
         // 01: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 04: astore 1
         // 05: aload 1
         // 06: monitorenter
         // 07: aload 0
         // 08: invokevirtual com/google/common/collect/Synchronized$SynchronizedTable.delegate ()Lcom/google/common/collect/Table;
         // 0b: invokeinterface com/google/common/collect/Table.values ()Ljava/util/Collection; 1
         // 10: aload 0
         // 11: getfield com/google/common/collect/Synchronized$SynchronizedTable.mutex Ljava/lang/Object;
         // 14: invokestatic com/google/common/collect/Synchronized.access$500 (Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/Collection;
         // 17: astore 2
         // 18: aload 1
         // 19: monitorexit
         // 1a: aload 2
         // 1b: areturn
         // 1c: astore 2
         // 1d: aload 1
         // 1e: monitorexit
         // 1f: aload 2
         // 20: athrow
      }
   }
}
