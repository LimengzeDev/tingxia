package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.HashMultiset;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Multiset;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class UndirectedMultiNetworkConnections<N, E> extends AbstractUndirectedNetworkConnections<N, E> {
   @LazyInit
   @CheckForNull
   private transient Reference<Multiset<N>> adjacentNodesReference;

   private UndirectedMultiNetworkConnections(Map<E, N> var1) {
      super(var1);
   }

   private Multiset<N> adjacentNodesMultiset() {
      Multiset var2 = getReference(this.adjacentNodesReference);
      Object var1 = var2;
      if (var2 == null) {
         var1 = HashMultiset.create(this.incidentEdgeMap.values());
         this.adjacentNodesReference = new SoftReference<>((Multiset<N>)var1);
      }

      return (Multiset<N>)var1;
   }

   @CheckForNull
   private static <T> T getReference(@CheckForNull Reference<T> var0) {
      Object var1;
      if (var0 == null) {
         var1 = null;
      } else {
         var1 = var0.get();
      }

      return (T)var1;
   }

   static <N, E> UndirectedMultiNetworkConnections<N, E> of() {
      return new UndirectedMultiNetworkConnections<>(new HashMap<>(2, 1.0F));
   }

   static <N, E> UndirectedMultiNetworkConnections<N, E> ofImmutable(Map<E, N> var0) {
      return new UndirectedMultiNetworkConnections<>(ImmutableMap.copyOf(var0));
   }

   @Override
   public void addInEdge(E var1, N var2, boolean var3) {
      if (!var3) {
         this.addOutEdge((E)var1, (N)var2);
      }
   }

   @Override
   public void addOutEdge(E var1, N var2) {
      super.addOutEdge((E)var1, (N)var2);
      var1 = getReference(this.adjacentNodesReference);
      if (var1 != null) {
         Preconditions.checkState(var1.add(var2));
      }
   }

   @Override
   public Set<N> adjacentNodes() {
      return Collections.unmodifiableSet(this.adjacentNodesMultiset().elementSet());
   }

   @Override
   public Set<E> edgesConnecting(N var1) {
      return new MultiEdgesConnecting<E>(this, this.incidentEdgeMap, var1, var1) {
         final UndirectedMultiNetworkConnections this$0;
         final Object val$node;

         {
            this.this$0 = var1;
            this.val$node = var4;
         }

         @Override
         public int size() {
            return this.this$0.adjacentNodesMultiset().count(this.val$node);
         }
      };
   }

   @CheckForNull
   @Override
   public N removeInEdge(E var1, boolean var2) {
      return !var2 ? this.removeOutEdge((E)var1) : null;
   }

   @Override
   public N removeOutEdge(E var1) {
      var1 = super.removeOutEdge((E)var1);
      Multiset var2 = getReference(this.adjacentNodesReference);
      if (var2 != null) {
         Preconditions.checkState(var2.remove(var1));
      }

      return (N)var1;
   }
}
