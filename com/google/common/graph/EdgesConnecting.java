package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.UnmodifiableIterator;
import java.util.AbstractSet;
import java.util.Map;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class EdgesConnecting<E> extends AbstractSet<E> {
   private final Map<?, E> nodeToOutEdge;
   private final Object targetNode;

   EdgesConnecting(Map<?, E> var1, Object var2) {
      this.nodeToOutEdge = Preconditions.checkNotNull(var1);
      this.targetNode = Preconditions.checkNotNull(var2);
   }

   @CheckForNull
   private E getConnectingEdge() {
      return this.nodeToOutEdge.get(this.targetNode);
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      Object var3 = this.getConnectingEdge();
      boolean var2;
      if (var3 != null && var3.equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public UnmodifiableIterator<E> iterator() {
      UnmodifiableIterator var1 = this.getConnectingEdge();
      if (var1 == null) {
         var1 = ImmutableSet.of().iterator();
      } else {
         var1 = Iterators.singletonIterator(var1);
      }

      return var1;
   }

   @Override
   public int size() {
      byte var1;
      if (this.getConnectingEdge() == null) {
         var1 = 0;
      } else {
         var1 = 1;
      }

      return var1;
   }
}
