package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Maps;
import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

@ElementTypesAreNonnullByDefault
@Immutable(
   containerOf = {"N", "V"}
)
public final class ImmutableValueGraph<N, V> extends StandardValueGraph<N, V> {
   private ImmutableValueGraph(ValueGraph<N, V> var1) {
      super(ValueGraphBuilder.from(var1), getNodeConnections(var1), (long)var1.edges().size());
   }

   private static <N, V> GraphConnections<N, V> connectionsOf(ValueGraph<N, V> var0, N var1) {
      Function var2 = new Function<N, V>(var0, var1) {
         final ValueGraph val$graph;
         final Object val$node;

         {
            this.val$graph = var1;
            this.val$node = var2;
         }

         @Override
         public V apply(N var1) {
            var1 = this.val$graph.edgeValueOrDefault(this.val$node, var1, null);
            Objects.requireNonNull(var1);
            return (V)var1;
         }
      };
      Object var3;
      if (var0.isDirected()) {
         var3 = DirectedGraphConnections.ofImmutable(var1, var0.incidentEdges(var1), var2);
      } else {
         var3 = UndirectedGraphConnections.ofImmutable(Maps.asMap(var0.adjacentNodes(var1), var2));
      }

      return (GraphConnections<N, V>)var3;
   }

   @Deprecated
   public static <N, V> ImmutableValueGraph<N, V> copyOf(ImmutableValueGraph<N, V> var0) {
      return Preconditions.checkNotNull(var0);
   }

   public static <N, V> ImmutableValueGraph<N, V> copyOf(ValueGraph<N, V> var0) {
      ImmutableValueGraph var1;
      if (var0 instanceof ImmutableValueGraph) {
         var1 = (ImmutableValueGraph)var0;
      } else {
         var1 = new ImmutableValueGraph(var0);
      }

      return var1;
   }

   private static <N, V> ImmutableMap<N, GraphConnections<N, V>> getNodeConnections(ValueGraph<N, V> var0) {
      ImmutableMap.Builder var2 = ImmutableMap.builder();

      for (Object var3 : var0.nodes()) {
         var2.put(var3, connectionsOf(var0, var3));
      }

      return var2.build();
   }

   public ImmutableGraph<N> asGraph() {
      return new ImmutableGraph<>(this);
   }

   @Override
   public ElementOrder<N> incidentEdgeOrder() {
      return ElementOrder.stable();
   }

   public static class Builder<N, V> {
      private final MutableValueGraph<N, V> mutableValueGraph;

      Builder(ValueGraphBuilder<N, V> var1) {
         this.mutableValueGraph = var1.copy().incidentEdgeOrder(ElementOrder.stable()).build();
      }

      public ImmutableValueGraph.Builder<N, V> addNode(N var1) {
         this.mutableValueGraph.addNode((N)var1);
         return this;
      }

      public ImmutableValueGraph<N, V> build() {
         return ImmutableValueGraph.copyOf(this.mutableValueGraph);
      }

      public ImmutableValueGraph.Builder<N, V> putEdgeValue(EndpointPair<N> var1, V var2) {
         this.mutableValueGraph.putEdgeValue(var1, (V)var2);
         return this;
      }

      public ImmutableValueGraph.Builder<N, V> putEdgeValue(N var1, N var2, V var3) {
         this.mutableValueGraph.putEdgeValue((N)var1, (N)var2, (V)var3);
         return this;
      }
   }
}
