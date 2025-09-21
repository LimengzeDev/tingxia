package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class ConcurrentHashMultiset<E> extends AbstractMultiset<E> implements Serializable {
   private static final long serialVersionUID = 1L;
   private final transient ConcurrentMap<E, AtomicInteger> countMap;

   ConcurrentHashMultiset(ConcurrentMap<E, AtomicInteger> var1) {
      Preconditions.checkArgument(var1.isEmpty(), "the backing map (%s) must be empty", var1);
      this.countMap = var1;
   }

   public static <E> ConcurrentHashMultiset<E> create() {
      return new ConcurrentHashMultiset<>(new ConcurrentHashMap<>());
   }

   public static <E> ConcurrentHashMultiset<E> create(Iterable<? extends E> var0) {
      ConcurrentHashMultiset var1 = create();
      Iterables.addAll(var1, var0);
      return var1;
   }

   public static <E> ConcurrentHashMultiset<E> create(ConcurrentMap<E, AtomicInteger> var0) {
      return new ConcurrentHashMultiset<>(var0);
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      ConcurrentMap var2 = (ConcurrentMap)var1.readObject();
      ConcurrentHashMultiset.FieldSettersHolder.COUNT_MAP_FIELD_SETTER.set(this, var2);
   }

   private List<E> snapshot() {
      ArrayList var3 = Lists.newArrayListWithExpectedSize(this.size());

      for (Multiset.Entry var2 : this.entrySet()) {
         Object var4 = var2.getElement();

         for (int var1 = var2.getCount(); var1 > 0; var1--) {
            var3.add(var4);
         }
      }

      return var3;
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      var1.writeObject(this.countMap);
   }

   @Override
   public int add(E var1, int var2) {
      Preconditions.checkNotNull(var1);
      if (var2 == 0) {
         return this.count(var1);
      } else {
         CollectPreconditions.checkPositive(var2, "occurrences");

         label37:
         while (true) {
            AtomicInteger var6 = Maps.safeGet(this.countMap, var1);
            AtomicInteger var5 = var6;
            if (var6 == null) {
               var6 = this.countMap.putIfAbsent((E)var1, new AtomicInteger(var2));
               var5 = var6;
               if (var6 == null) {
                  return 0;
               }
            }

            int var3;
            boolean var4;
            do {
               var3 = var5.get();
               if (var3 == 0) {
                  var6 = new AtomicInteger(var2);
                  if (this.countMap.putIfAbsent((E)var1, var6) == null || this.countMap.replace((E)var1, var5, var6)) {
                     return 0;
                  }
                  continue label37;
               }

               try {
                  var4 = var5.compareAndSet(var3, IntMath.checkedAdd(var3, var2));
               } catch (ArithmeticException var7) {
                  var1 = new StringBuilder(65);
                  var1.append("Overflow adding ");
                  var1.append(var2);
                  var1.append(" occurrences to a count of ");
                  var1.append(var3);
                  throw new IllegalArgumentException(var1.toString());
               }
            } while (!var4);

            return var3;
         }
      }
   }

   @Override
   public void clear() {
      this.countMap.clear();
   }

   @Override
   public int count(@CheckForNull Object var1) {
      var1 = Maps.safeGet(this.countMap, var1);
      int var2;
      if (var1 == null) {
         var2 = 0;
      } else {
         var2 = var1.get();
      }

      return var2;
   }

   @Override
   Set<E> createElementSet() {
      return new ForwardingSet<E>(this, this.countMap.keySet()) {
         final Set val$delegate;

         {
            this.val$delegate = var2;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            boolean var2;
            if (var1 != null && Collections2.safeContains(this.val$delegate, var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         @Override
         public boolean containsAll(Collection<?> var1) {
            return this.standardContainsAll(var1);
         }

         @Override
         protected Set<E> delegate() {
            return this.val$delegate;
         }

         @Override
         public boolean remove(@CheckForNull Object var1) {
            boolean var2;
            if (var1 != null && Collections2.safeRemove(this.val$delegate, var1)) {
               var2 = true;
            } else {
               var2 = false;
            }

            return var2;
         }

         @Override
         public boolean removeAll(Collection<?> var1) {
            return this.standardRemoveAll(var1);
         }
      };
   }

   @Deprecated
   @Override
   public Set<Multiset.Entry<E>> createEntrySet() {
      return new ConcurrentHashMultiset.EntrySet(this);
   }

   @Override
   int distinctElements() {
      return this.countMap.size();
   }

   @Override
   Iterator<E> elementIterator() {
      throw new AssertionError("should never be called");
   }

   @Override
   Iterator<Multiset.Entry<E>> entryIterator() {
      return new ForwardingIterator<Multiset.Entry<E>>(this, new AbstractIterator<Multiset.Entry<E>>(this) {
         private final Iterator<Map.Entry<E, AtomicInteger>> mapEntries;
         final ConcurrentHashMultiset this$0;

         {
            this.this$0 = var1;
            this.mapEntries = var1.countMap.entrySet().iterator();
         }

         @CheckForNull
         protected Multiset.Entry<E> computeNext() {
            while (this.mapEntries.hasNext()) {
               Map.Entry var2 = this.mapEntries.next();
               int var1 = ((AtomicInteger)var2.getValue()).get();
               if (var1 != 0) {
                  return Multisets.immutableEntry((E)var2.getKey(), var1);
               }
            }

            return this.endOfData();
         }
      }) {
         @CheckForNull
         private Multiset.Entry<E> last;
         final ConcurrentHashMultiset this$0;
         final Iterator val$readOnlyIterator;

         {
            this.this$0 = var1;
            this.val$readOnlyIterator = var2;
         }

         @Override
         protected Iterator<Multiset.Entry<E>> delegate() {
            return this.val$readOnlyIterator;
         }

         public Multiset.Entry<E> next() {
            Multiset.Entry var1 = (Multiset.Entry)super.next();
            this.last = var1;
            return var1;
         }

         @Override
         public void remove() {
            boolean var1;
            if (this.last != null) {
               var1 = true;
            } else {
               var1 = false;
            }

            Preconditions.checkState(var1, "no calls to next() since the last call to remove()");
            this.this$0.setCount(this.last.getElement(), 0);
            this.last = null;
         }
      };
   }

   @Override
   public boolean isEmpty() {
      return this.countMap.isEmpty();
   }

   @Override
   public Iterator<E> iterator() {
      return Multisets.iteratorImpl(this);
   }

   @Override
   public int remove(@CheckForNull Object var1, int var2) {
      if (var2 == 0) {
         return this.count(var1);
      } else {
         CollectPreconditions.checkPositive(var2, "occurrences");
         AtomicInteger var5 = Maps.safeGet(this.countMap, var1);
         if (var5 == null) {
            return 0;
         } else {
            int var3;
            int var4;
            do {
               var4 = var5.get();
               if (var4 == 0) {
                  return 0;
               }

               var3 = Math.max(0, var4 - var2);
            } while (!var5.compareAndSet(var4, var3));

            if (var3 == 0) {
               this.countMap.remove(var1, var5);
            }

            return var4;
         }
      }
   }

   public boolean removeExactly(@CheckForNull Object var1, int var2) {
      if (var2 == 0) {
         return true;
      } else {
         CollectPreconditions.checkPositive(var2, "occurrences");
         AtomicInteger var5 = Maps.safeGet(this.countMap, var1);
         if (var5 == null) {
            return false;
         } else {
            int var3;
            int var4;
            do {
               var4 = var5.get();
               if (var4 < var2) {
                  return false;
               }

               var3 = var4 - var2;
            } while (!var5.compareAndSet(var4, var3));

            if (var3 == 0) {
               this.countMap.remove(var1, var5);
            }

            return true;
         }
      }
   }

   @Override
   public int setCount(E var1, int var2) {
      Preconditions.checkNotNull(var1);
      CollectPreconditions.checkNonnegative(var2, "count");

      label39:
      while (true) {
         AtomicInteger var5 = Maps.safeGet(this.countMap, var1);
         AtomicInteger var4 = var5;
         if (var5 == null) {
            if (var2 == 0) {
               return 0;
            }

            var5 = this.countMap.putIfAbsent((E)var1, new AtomicInteger(var2));
            var4 = var5;
            if (var5 == null) {
               return 0;
            }
         }

         int var3;
         do {
            var3 = var4.get();
            if (var3 == 0) {
               if (var2 == 0) {
                  return 0;
               }

               var5 = new AtomicInteger(var2);
               if (this.countMap.putIfAbsent((E)var1, var5) == null || this.countMap.replace((E)var1, var4, var5)) {
                  return 0;
               }
               continue label39;
            }
         } while (!var4.compareAndSet(var3, var2));

         if (var2 == 0) {
            this.countMap.remove(var1, var4);
         }

         return var3;
      }
   }

   @Override
   public boolean setCount(E var1, int var2, int var3) {
      Preconditions.checkNotNull(var1);
      CollectPreconditions.checkNonnegative(var2, "oldCount");
      CollectPreconditions.checkNonnegative(var3, "newCount");
      AtomicInteger var8 = Maps.safeGet(this.countMap, var1);
      boolean var6 = false;
      boolean var5 = false;
      if (var8 == null) {
         if (var2 != 0) {
            return false;
         } else if (var3 == 0) {
            return true;
         } else {
            if (this.countMap.putIfAbsent((E)var1, new AtomicInteger(var3)) == null) {
               var5 = true;
            }

            return var5;
         }
      } else {
         int var4 = var8.get();
         if (var4 == var2) {
            if (var4 == 0) {
               if (var3 == 0) {
                  this.countMap.remove(var1, var8);
                  return true;
               }

               AtomicInteger var7 = new AtomicInteger(var3);
               if (this.countMap.putIfAbsent((E)var1, var7) != null && !this.countMap.replace((E)var1, var8, var7)) {
                  return var6;
               }

               return true;
            }

            if (var8.compareAndSet(var4, var3)) {
               if (var3 == 0) {
                  this.countMap.remove(var1, var8);
               }

               return true;
            }
         }

         return false;
      }
   }

   @Override
   public int size() {
      Iterator var3 = this.countMap.values().iterator();
      long var1 = 0L;

      while (var3.hasNext()) {
         var1 += (long)((AtomicInteger)var3.next()).get();
      }

      return Ints.saturatedCast(var1);
   }

   @Override
   public Object[] toArray() {
      return this.snapshot().toArray();
   }

   @Override
   public <T> T[] toArray(T[] var1) {
      return (T[])this.snapshot().toArray(var1);
   }

   private class EntrySet extends AbstractMultiset<E>.EntrySet {
      final ConcurrentHashMultiset this$0;

      private EntrySet(ConcurrentHashMultiset var1) {
         super(var1);
         this.this$0 = var1;
      }

      private List<Multiset.Entry<E>> snapshot() {
         ArrayList var1 = Lists.newArrayListWithExpectedSize(this.size());
         Iterators.addAll(var1, this.iterator());
         return var1;
      }

      ConcurrentHashMultiset<E> multiset() {
         return this.this$0;
      }

      @Override
      public Object[] toArray() {
         return this.snapshot().toArray();
      }

      @Override
      public <T> T[] toArray(T[] var1) {
         return (T[])this.snapshot().toArray(var1);
      }
   }

   private static class FieldSettersHolder {
      static final Serialization.FieldSetter<ConcurrentHashMultiset> COUNT_MAP_FIELD_SETTER = Serialization.getFieldSetter(
         ConcurrentHashMultiset.class, "countMap"
      );
   }
}
