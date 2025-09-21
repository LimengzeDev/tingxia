package com.google.common.collect;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NavigableSet;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class ForwardingSortedMultiset<E> extends ForwardingMultiset<E> implements SortedMultiset<E> {
   protected ForwardingSortedMultiset() {
   }

   @Override
   public Comparator<? super E> comparator() {
      return this.delegate().comparator();
   }

   protected abstract SortedMultiset<E> delegate();

   @Override
   public SortedMultiset<E> descendingMultiset() {
      return this.delegate().descendingMultiset();
   }

   @Override
   public NavigableSet<E> elementSet() {
      return this.delegate().elementSet();
   }

   @CheckForNull
   @Override
   public Multiset.Entry<E> firstEntry() {
      return this.delegate().firstEntry();
   }

   @Override
   public SortedMultiset<E> headMultiset(@ParametricNullness E var1, BoundType var2) {
      return this.delegate().headMultiset((E)var1, var2);
   }

   @CheckForNull
   @Override
   public Multiset.Entry<E> lastEntry() {
      return this.delegate().lastEntry();
   }

   @CheckForNull
   @Override
   public Multiset.Entry<E> pollFirstEntry() {
      return this.delegate().pollFirstEntry();
   }

   @CheckForNull
   @Override
   public Multiset.Entry<E> pollLastEntry() {
      return this.delegate().pollLastEntry();
   }

   @CheckForNull
   protected Multiset.Entry<E> standardFirstEntry() {
      Iterator var1 = this.entrySet().iterator();
      if (!var1.hasNext()) {
         return null;
      } else {
         Multiset.Entry var2 = (Multiset.Entry)var1.next();
         return Multisets.immutableEntry((E)var2.getElement(), var2.getCount());
      }
   }

   @CheckForNull
   protected Multiset.Entry<E> standardLastEntry() {
      Iterator var1 = this.descendingMultiset().entrySet().iterator();
      if (!var1.hasNext()) {
         return null;
      } else {
         Multiset.Entry var2 = (Multiset.Entry)var1.next();
         return Multisets.immutableEntry((E)var2.getElement(), var2.getCount());
      }
   }

   @CheckForNull
   protected Multiset.Entry<E> standardPollFirstEntry() {
      Iterator var1 = this.entrySet().iterator();
      if (!var1.hasNext()) {
         return null;
      } else {
         Multiset.Entry var2 = (Multiset.Entry)var1.next();
         var2 = Multisets.immutableEntry(var2.getElement(), var2.getCount());
         var1.remove();
         return var2;
      }
   }

   @CheckForNull
   protected Multiset.Entry<E> standardPollLastEntry() {
      Iterator var1 = this.descendingMultiset().entrySet().iterator();
      if (!var1.hasNext()) {
         return null;
      } else {
         Multiset.Entry var2 = (Multiset.Entry)var1.next();
         var2 = Multisets.immutableEntry(var2.getElement(), var2.getCount());
         var1.remove();
         return var2;
      }
   }

   protected SortedMultiset<E> standardSubMultiset(@ParametricNullness E var1, BoundType var2, @ParametricNullness E var3, BoundType var4) {
      return this.tailMultiset((E)var1, var2).headMultiset((E)var3, var4);
   }

   @Override
   public SortedMultiset<E> subMultiset(@ParametricNullness E var1, BoundType var2, @ParametricNullness E var3, BoundType var4) {
      return this.delegate().subMultiset((E)var1, var2, (E)var3, var4);
   }

   @Override
   public SortedMultiset<E> tailMultiset(@ParametricNullness E var1, BoundType var2) {
      return this.delegate().tailMultiset((E)var1, var2);
   }

   protected abstract class StandardDescendingMultiset extends DescendingMultiset<E> {
      final ForwardingSortedMultiset this$0;

      public StandardDescendingMultiset(ForwardingSortedMultiset var1) {
         this.this$0 = var1;
      }

      @Override
      SortedMultiset<E> forwardMultiset() {
         return this.this$0;
      }
   }

   protected class StandardElementSet extends SortedMultisets.NavigableElementSet<E> {
      public StandardElementSet(ForwardingSortedMultiset var1) {
         super(var1);
      }
   }
}
