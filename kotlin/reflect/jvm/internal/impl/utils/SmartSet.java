package kotlin.reflect.jvm.internal.impl.utils;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

public final class SmartSet<T> extends AbstractSet<T> {
   public static final SmartSet.Companion Companion = new SmartSet.Companion(null);
   private Object data;
   private int size;

   private SmartSet() {
   }

   @JvmStatic
   public static final <T> SmartSet<T> create() {
      return Companion.create();
   }

   @Override
   public boolean add(T var1) {
      if (this.size() == 0) {
         this.data = var1;
      } else if (this.size() == 1) {
         if (Intrinsics.areEqual(this.data, var1)) {
            return false;
         }

         this.data = new Object[]{this.data, var1};
      } else if (this.size() < 5) {
         LinkedHashSet var2 = (LinkedHashSet)this.data;
         Objects.requireNonNull(var2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
         var2 = (Object[])var2;
         if (ArraysKt.contains((Unit[])var2, var1)) {
            return false;
         }

         if (this.size() == 4) {
            Object[] var3 = new Object[((Object[])var2).length];
            System.arraycopy(var2, 0, var3, 0, ((Object[])var2).length);
            var2 = SetsKt.linkedSetOf(var3);
            var2.add(var1);
            var1 = Unit.INSTANCE;
            var1 = var2;
         } else {
            Object[] var9 = Arrays.copyOf((Object[])var2, this.size() + 1);
            Intrinsics.checkNotNullExpressionValue(var9, "java.util.Arrays.copyOf(this, newSize)");
            var9[var9.length - 1] = var1;
            var1 = Unit.INSTANCE;
            var1 = var9;
         }

         this.data = var1;
      } else {
         Object var10 = this.data;
         Objects.requireNonNull(var10, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
         if (!TypeIntrinsics.asMutableSet(var10).add(var1)) {
            return false;
         }
      }

      this.setSize(this.size() + 1);
      return true;
   }

   @Override
   public void clear() {
      this.data = null;
      this.setSize(0);
   }

   @Override
   public boolean contains(Object var1) {
      boolean var2;
      if (this.size() == 0) {
         var2 = false;
      } else if (this.size() == 1) {
         var2 = Intrinsics.areEqual(this.data, var1);
      } else if (this.size() < 5) {
         Object var3 = this.data;
         Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
         var2 = ArraysKt.contains((Object[])var3, var1);
      } else {
         Object var4 = this.data;
         Objects.requireNonNull(var4, "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>");
         var2 = ((Set)var4).contains(var1);
      }

      return var2;
   }

   public int getSize() {
      return this.size;
   }

   @Override
   public Iterator<T> iterator() {
      Iterator var1;
      if (this.size() == 0) {
         var1 = Collections.emptySet().iterator();
      } else if (this.size() == 1) {
         var1 = new SmartSet.SingletonIterator<>(this.data);
      } else if (this.size() < 5) {
         Object var2 = this.data;
         Objects.requireNonNull(var2, "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>");
         var1 = new SmartSet.ArrayIterator((T[])((Object[])var2));
      } else {
         Object var3 = this.data;
         Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>");
         var1 = TypeIntrinsics.asMutableSet(var3).iterator();
      }

      return var1;
   }

   public void setSize(int var1) {
      this.size = var1;
   }

   private static final class ArrayIterator<T> implements Iterator<T>, KMutableIterator {
      private final Iterator<T> arrayIterator;

      public ArrayIterator(T[] var1) {
         Intrinsics.checkNotNullParameter(var1, "array");
         super();
         this.arrayIterator = ArrayIteratorKt.iterator((T[])var1);
      }

      @Override
      public boolean hasNext() {
         return this.arrayIterator.hasNext();
      }

      @Override
      public T next() {
         return this.arrayIterator.next();
      }

      public Void remove() {
         throw new UnsupportedOperationException();
      }
   }

   public static final class Companion {
      private Companion() {
      }

      @JvmStatic
      public final <T> SmartSet<T> create() {
         return new SmartSet<>(null);
      }

      @JvmStatic
      public final <T> SmartSet<T> create(Collection<? extends T> var1) {
         Intrinsics.checkNotNullParameter(var1, "set");
         SmartSet var2 = new SmartSet(null);
         var2.addAll(var1);
         return var2;
      }
   }

   private static final class SingletonIterator<T> implements Iterator<T>, KMutableIterator {
      private final T element;
      private boolean hasNext;

      public SingletonIterator(T var1) {
         this.element = (T)var1;
         this.hasNext = true;
      }

      @Override
      public boolean hasNext() {
         return this.hasNext;
      }

      @Override
      public T next() {
         if (this.hasNext) {
            this.hasNext = false;
            return this.element;
         } else {
            throw new NoSuchElementException();
         }
      }

      public Void remove() {
         throw new UnsupportedOperationException();
      }
   }
}
