package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingSortedSet<E> extends ForwardingSet<E> implements SortedSet<E> {
   protected ForwardingSortedSet() {
   }

   @CheckForNull
   @Override
   public Comparator<? super E> comparator() {
      return this.delegate().comparator();
   }

   protected abstract SortedSet<E> delegate();

   @ParametricNullness
   @Override
   public E first() {
      return this.delegate().first();
   }

   @Override
   public SortedSet<E> headSet(@ParametricNullness E var1) {
      return this.delegate().headSet((E)var1);
   }

   @ParametricNullness
   @Override
   public E last() {
      return this.delegate().last();
   }

   @Override
   protected boolean standardContains(@CheckForNull Object var1) {
      boolean var3 = false;

      int var2;
      try {
         Object var4 = this.tailSet((E)var1).first();
         var2 = ForwardingSortedMap.unsafeCompare(this.comparator(), var4, var1);
      } catch (NoSuchElementException | NullPointerException | ClassCastException var5) {
         return var3;
      }

      if (var2 == 0) {
         var3 = true;
      }

      return var3;
   }

   @Override
   protected boolean standardRemove(@CheckForNull Object var1) {
      try {
         Iterator var2 = this.tailSet((E)var1).iterator();
         if (var2.hasNext()) {
            Object var3 = var2.next();
            if (ForwardingSortedMap.unsafeCompare(this.comparator(), var3, var1) == 0) {
               var2.remove();
               return true;
            }
         }
      } catch (NullPointerException | ClassCastException var4) {
      }

      return false;
   }

   protected SortedSet<E> standardSubSet(@ParametricNullness E var1, @ParametricNullness E var2) {
      return this.tailSet((E)var1).headSet((E)var2);
   }

   @Override
   public SortedSet<E> subSet(@ParametricNullness E var1, @ParametricNullness E var2) {
      return this.delegate().subSet((E)var1, (E)var2);
   }

   @Override
   public SortedSet<E> tailSet(@ParametricNullness E var1) {
      return this.delegate().tailSet((E)var1);
   }
}
