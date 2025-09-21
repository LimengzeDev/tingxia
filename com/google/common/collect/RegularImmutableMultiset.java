package com.google.common.collect;

import com.google.common.primitives.Ints;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.io.Serializable;
import java.util.Iterator;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
class RegularImmutableMultiset<E> extends ImmutableMultiset<E> {
   static final RegularImmutableMultiset<Object> EMPTY = new RegularImmutableMultiset<>(ObjectCountHashMap.create());
   final transient ObjectCountHashMap<E> contents;
   @LazyInit
   @CheckForNull
   private transient ImmutableSet<E> elementSet;
   private final transient int size;

   RegularImmutableMultiset(ObjectCountHashMap<E> var1) {
      this.contents = var1;
      long var3 = 0L;

      for (int var2 = 0; var2 < var1.size(); var2++) {
         var3 += (long)var1.getValue(var2);
      }

      this.size = Ints.saturatedCast(var3);
   }

   @Override
   public int count(@CheckForNull Object var1) {
      return this.contents.get(var1);
   }

   @Override
   public ImmutableSet<E> elementSet() {
      ImmutableSet var2 = this.elementSet;
      Object var1 = var2;
      if (var2 == null) {
         var1 = new RegularImmutableMultiset.ElementSet(this);
         this.elementSet = (ImmutableSet<E>)var1;
      }

      return (ImmutableSet<E>)var1;
   }

   @Override
   Multiset.Entry<E> getEntry(int var1) {
      return this.contents.getEntry(var1);
   }

   @Override
   boolean isPartialView() {
      return false;
   }

   @Override
   public int size() {
      return this.size;
   }

   @Override
   Object writeReplace() {
      return new RegularImmutableMultiset.SerializedForm(this);
   }

   private final class ElementSet extends IndexedImmutableSet<E> {
      final RegularImmutableMultiset this$0;

      private ElementSet(RegularImmutableMultiset var1) {
         this.this$0 = var1;
      }

      @Override
      public boolean contains(@CheckForNull Object var1) {
         return this.this$0.contains(var1);
      }

      @Override
      E get(int var1) {
         return this.this$0.contents.getKey(var1);
      }

      @Override
      boolean isPartialView() {
         return true;
      }

      @Override
      public int size() {
         return this.this$0.contents.size();
      }
   }

   private static class SerializedForm implements Serializable {
      private static final long serialVersionUID = 0L;
      final int[] counts;
      final Object[] elements;

      SerializedForm(Multiset<? extends Object> var1) {
         int var2 = var1.entrySet().size();
         this.elements = new Object[var2];
         this.counts = new int[var2];
         Iterator var3 = var1.entrySet().iterator();

         for (int var5 = 0; var3.hasNext(); var5++) {
            Multiset.Entry var4 = (Multiset.Entry)var3.next();
            this.elements[var5] = var4.getElement();
            this.counts[var5] = var4.getCount();
         }
      }

      Object readResolve() {
         ImmutableMultiset.Builder var2 = new ImmutableMultiset.Builder(this.elements.length);
         int var1 = 0;

         while (true) {
            Object[] var3 = this.elements;
            if (var1 >= var3.length) {
               return var2.build();
            }

            var2.addCopies(var3[var1], this.counts[var1]);
            var1++;
         }
      }
   }
}
