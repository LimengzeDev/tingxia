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
final class DirectedMultiNetworkConnections<N, E> extends AbstractDirectedNetworkConnections<N, E> {
   @LazyInit
   @CheckForNull
   private transient Reference<Multiset<N>> predecessorsReference;
   @LazyInit
   @CheckForNull
   private transient Reference<Multiset<N>> successorsReference;

   private DirectedMultiNetworkConnections(Map<E, N> var1, Map<E, N> var2, int var3) {
      super(var1, var2, var3);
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

   static <N, E> DirectedMultiNetworkConnections<N, E> of() {
      return new DirectedMultiNetworkConnections<>(new HashMap<>(2, 1.0F), new HashMap<>(2, 1.0F), 0);
   }

   static <N, E> DirectedMultiNetworkConnections<N, E> ofImmutable(Map<E, N> var0, Map<E, N> var1, int var2) {
      return new DirectedMultiNetworkConnections<>(ImmutableMap.copyOf(var0), ImmutableMap.copyOf(var1), var2);
   }

   private Multiset<N> predecessorsMultiset() {
      Multiset var2 = getReference(this.predecessorsReference);
      Object var1 = var2;
      if (var2 == null) {
         var1 = HashMultiset.create(this.inEdgeMap.values());
         this.predecessorsReference = new SoftReference<>((Multiset<N>)var1);
      }

      return (Multiset<N>)var1;
   }

   private Multiset<N> successorsMultiset() {
      Multiset var2 = getReference(this.successorsReference);
      Object var1 = var2;
      if (var2 == null) {
         var1 = HashMultiset.create(this.outEdgeMap.values());
         this.successorsReference = new SoftReference<>((Multiset<N>)var1);
      }

      return (Multiset<N>)var1;
   }

   @Override
   public void addInEdge(E var1, N var2, boolean var3) {
      super.addInEdge((E)var1, (N)var2, var3);
      var1 = getReference(this.predecessorsReference);
      if (var1 != null) {
         Preconditions.checkState(var1.add(var2));
      }
   }

   @Override
   public void addOutEdge(E var1, N var2) {
      super.addOutEdge((E)var1, (N)var2);
      var1 = getReference(this.successorsReference);
      if (var1 != null) {
         Preconditions.checkState(var1.add(var2));
      }
   }

   @Override
   public Set<E> edgesConnecting(N var1) {
      return new MultiEdgesConnecting<E>(this, this.outEdgeMap, var1, var1) {
         final DirectedMultiNetworkConnections this$0;
         final Object val$node;

         {
            this.this$0 = var1;
            this.val$node = var4;
         }

         @Override
         public int size() {
            return this.this$0.successorsMultiset().count(this.val$node);
         }
      };
   }

   @Override
   public Set<N> predecessors() {
      return Collections.unmodifiableSet(this.predecessorsMultiset().elementSet());
   }

   @Override
   public N removeInEdge(E var1, boolean var2) {
      var1 = super.removeInEdge((E)var1, var2);
      Multiset var3 = getReference(this.predecessorsReference);
      if (var3 != null) {
         Preconditions.checkState(var3.remove(var1));
      }

      return (N)var1;
   }

   @Override
   public N removeOutEdge(E var1) {
      Object var2 = super.removeOutEdge((E)var1);
      var1 = getReference(this.successorsReference);
      if (var1 != null) {
         Preconditions.checkState(var1.remove(var2));
      }

      return (N)var2;
   }

   @Override
   public Set<N> successors() {
      return Collections.unmodifiableSet(this.successorsMultiset().elementSet());
   }
}
