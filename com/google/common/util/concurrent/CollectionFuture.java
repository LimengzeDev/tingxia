package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class CollectionFuture<V, C> extends AggregateFuture<V, C> {
   @CheckForNull
   private List<CollectionFuture.Present<V>> values;

   CollectionFuture(ImmutableCollection<? extends ListenableFuture<? extends V>> var1, boolean var2) {
      super(var1, var2, true);
      Object var4;
      if (var1.isEmpty()) {
         var4 = Collections.emptyList();
      } else {
         var4 = Lists.newArrayListWithCapacity(var1.size());
      }

      for (int var3 = 0; var3 < var1.size(); var3++) {
         var4.add(null);
      }

      this.values = (List<CollectionFuture.Present<V>>)var4;
   }

   @Override
   final void collectOneValue(int var1, @ParametricNullness V var2) {
      List var3 = this.values;
      if (var3 != null) {
         var3.set(var1, new CollectionFuture.Present<>(var2));
      }
   }

   abstract C combine(List<CollectionFuture.Present<V>> var1);

   @Override
   final void handleAllCompleted() {
      List var1 = this.values;
      if (var1 != null) {
         this.set(this.combine(var1));
      }
   }

   @Override
   void releaseResources(AggregateFuture.ReleaseResourcesReason var1) {
      super.releaseResources(var1);
      this.values = null;
   }

   static final class ListFuture<V> extends CollectionFuture<V, List<V>> {
      ListFuture(ImmutableCollection<? extends ListenableFuture<? extends V>> var1, boolean var2) {
         super(var1, var2);
         this.init();
      }

      public List<V> combine(List<CollectionFuture.Present<V>> var1) {
         ArrayList var2 = Lists.newArrayListWithCapacity(var1.size());

         for (CollectionFuture.Present var4 : var1) {
            Object var5;
            if (var4 != null) {
               var5 = var4.value;
            } else {
               var5 = null;
            }

            var2.add(var5);
         }

         return Collections.unmodifiableList(var2);
      }
   }

   private static final class Present<V> {
      V value;

      Present(V var1) {
         this.value = (V)var1;
      }
   }
}
