package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterators;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class UndirectedGraphConnections<N, V> implements GraphConnections<N, V> {
   private final Map<N, V> adjacentNodeValues;

   private UndirectedGraphConnections(Map<N, V> var1) {
      this.adjacentNodeValues = Preconditions.checkNotNull(var1);
   }

   static <N, V> UndirectedGraphConnections<N, V> of(ElementOrder<N> var0) {
      int var1 = <unrepresentable>.$SwitchMap$com$google$common$graph$ElementOrder$Type[var0.type().ordinal()];
      if (var1 != 1) {
         if (var1 == 2) {
            return new UndirectedGraphConnections<>(new LinkedHashMap<>(2, 1.0F));
         } else {
            throw new AssertionError(var0.type());
         }
      } else {
         return new UndirectedGraphConnections<>(new HashMap<>(2, 1.0F));
      }
   }

   static <N, V> UndirectedGraphConnections<N, V> ofImmutable(Map<N, V> var0) {
      return new UndirectedGraphConnections<>(ImmutableMap.copyOf(var0));
   }

   @Override
   public void addPredecessor(N var1, V var2) {
      this.addSuccessor((N)var1, (V)var2);
   }

   @CheckForNull
   @Override
   public V addSuccessor(N var1, V var2) {
      return this.adjacentNodeValues.put((N)var1, (V)var2);
   }

   @Override
   public Set<N> adjacentNodes() {
      return Collections.unmodifiableSet(this.adjacentNodeValues.keySet());
   }

   @Override
   public Iterator<EndpointPair<N>> incidentEdgeIterator(N var1) {
      return Iterators.transform(this.adjacentNodeValues.keySet().iterator(), new Function<N, EndpointPair<N>>(this, var1) {
         final Object val$thisNode;

         {
            this.val$thisNode = var2;
         }

         public EndpointPair<N> apply(N var1) {
            return EndpointPair.unordered((N)this.val$thisNode, (N)var1);
         }
      });
   }

   @Override
   public Set<N> predecessors() {
      return this.adjacentNodes();
   }

   @Override
   public void removePredecessor(N var1) {
      this.removeSuccessor((N)var1);
   }

   @CheckForNull
   @Override
   public V removeSuccessor(N var1) {
      return this.adjacentNodeValues.remove(var1);
   }

   @Override
   public Set<N> successors() {
      return this.adjacentNodes();
   }

   @CheckForNull
   @Override
   public V value(N var1) {
      return this.adjacentNodeValues.get(var1);
   }
}
