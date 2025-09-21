package com.google.common.graph;

import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class ForwardingValueGraph<N, V> extends AbstractValueGraph<N, V> {
   @Override
   public Set<N> adjacentNodes(N var1) {
      return this.delegate().adjacentNodes((N)var1);
   }

   @Override
   public boolean allowsSelfLoops() {
      return this.delegate().allowsSelfLoops();
   }

   @Override
   public int degree(N var1) {
      return this.delegate().degree((N)var1);
   }

   abstract ValueGraph<N, V> delegate();

   @Override
   protected long edgeCount() {
      return (long)this.delegate().edges().size();
   }

   @CheckForNull
   @Override
   public V edgeValueOrDefault(EndpointPair<N> var1, @CheckForNull V var2) {
      return this.delegate().edgeValueOrDefault(var1, (V)var2);
   }

   @CheckForNull
   @Override
   public V edgeValueOrDefault(N var1, N var2, @CheckForNull V var3) {
      return this.delegate().edgeValueOrDefault((N)var1, (N)var2, (V)var3);
   }

   @Override
   public boolean hasEdgeConnecting(EndpointPair<N> var1) {
      return this.delegate().hasEdgeConnecting(var1);
   }

   @Override
   public boolean hasEdgeConnecting(N var1, N var2) {
      return this.delegate().hasEdgeConnecting((N)var1, (N)var2);
   }

   @Override
   public int inDegree(N var1) {
      return this.delegate().inDegree((N)var1);
   }

   @Override
   public ElementOrder<N> incidentEdgeOrder() {
      return this.delegate().incidentEdgeOrder();
   }

   @Override
   public boolean isDirected() {
      return this.delegate().isDirected();
   }

   @Override
   public ElementOrder<N> nodeOrder() {
      return this.delegate().nodeOrder();
   }

   @Override
   public Set<N> nodes() {
      return this.delegate().nodes();
   }

   @Override
   public int outDegree(N var1) {
      return this.delegate().outDegree((N)var1);
   }

   @Override
   public Set<N> predecessors(N var1) {
      return this.delegate().predecessors((N)var1);
   }

   @Override
   public Set<N> successors(N var1) {
      return this.delegate().successors((N)var1);
   }
}
