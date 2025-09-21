package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Functions;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.errorprone.annotations.Immutable;

@ElementTypesAreNonnullByDefault
@Immutable(
   containerOf = {"N"}
)
public class ImmutableGraph<N> extends ForwardingGraph<N> {
   private final BaseGraph<N> backingGraph;

   ImmutableGraph(BaseGraph<N> var1) {
      this.backingGraph = var1;
   }

   private static <N> GraphConnections<N, GraphConstants.Presence> connectionsOf(Graph<N> var0, N var1) {
      Function var2 = Functions.constant(GraphConstants.Presence.EDGE_EXISTS);
      Object var3;
      if (var0.isDirected()) {
         var3 = DirectedGraphConnections.ofImmutable(var1, var0.incidentEdges(var1), var2);
      } else {
         var3 = UndirectedGraphConnections.ofImmutable(Maps.asMap(var0.adjacentNodes(var1), var2));
      }

      return (GraphConnections<N, GraphConstants.Presence>)var3;
   }

   public static <N> ImmutableGraph<N> copyOf(Graph<N> var0) {
      ImmutableGraph var1;
      if (var0 instanceof ImmutableGraph) {
         var1 = (ImmutableGraph)var0;
      } else {
         var1 = new ImmutableGraph<>(new StandardValueGraph<>(GraphBuilder.from(var0), getNodeConnections(var0), (long)var0.edges().size()));
      }

      return var1;
   }

   @Deprecated
   public static <N> ImmutableGraph<N> copyOf(ImmutableGraph<N> var0) {
      return Preconditions.checkNotNull(var0);
   }

   private static <N> ImmutableMap<N, GraphConnections<N, GraphConstants.Presence>> getNodeConnections(Graph<N> var0) {
      ImmutableMap.Builder var3 = ImmutableMap.builder();

      for (Object var1 : var0.nodes()) {
         var3.put(var1, connectionsOf(var0, var1));
      }

      return var3.build();
   }

   @Override
   BaseGraph<N> delegate() {
      return this.backingGraph;
   }

   @Override
   public ElementOrder<N> incidentEdgeOrder() {
      return ElementOrder.stable();
   }

   public static class Builder<N> {
      private final MutableGraph<N> mutableGraph;

      Builder(GraphBuilder<N> var1) {
         this.mutableGraph = var1.copy().incidentEdgeOrder(ElementOrder.stable()).build();
      }

      public ImmutableGraph.Builder<N> addNode(N var1) {
         this.mutableGraph.addNode((N)var1);
         return this;
      }

      public ImmutableGraph<N> build() {
         return ImmutableGraph.copyOf(this.mutableGraph);
      }

      public ImmutableGraph.Builder<N> putEdge(EndpointPair<N> var1) {
         this.mutableGraph.putEdge(var1);
         return this;
      }

      public ImmutableGraph.Builder<N> putEdge(N var1, N var2) {
         this.mutableGraph.putEdge((N)var1, (N)var2);
         return this;
      }
   }
}
