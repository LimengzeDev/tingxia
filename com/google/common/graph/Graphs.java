package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterables;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class Graphs {
   private Graphs() {
   }

   private static boolean canTraverseWithoutReusingEdge(Graph<?> var0, Object var1, @CheckForNull Object var2) {
      return var0.isDirected() || !Objects.equal(var2, var1);
   }

   static int checkNonNegative(int var0) {
      boolean var1;
      if (var0 >= 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkArgument(var1, "Not true that %s is non-negative.", var0);
      return var0;
   }

   static long checkNonNegative(long var0) {
      boolean var2;
      if (var0 >= 0L) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "Not true that %s is non-negative.", var0);
      return var0;
   }

   static int checkPositive(int var0) {
      boolean var1;
      if (var0 > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkArgument(var1, "Not true that %s is positive.", var0);
      return var0;
   }

   static long checkPositive(long var0) {
      boolean var2;
      if (var0 > 0L) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "Not true that %s is positive.", var0);
      return var0;
   }

   public static <N> MutableGraph<N> copyOf(Graph<N> var0) {
      MutableGraph var1 = GraphBuilder.from(var0).expectedNodeCount(var0.nodes().size()).build();
      Iterator var2 = var0.nodes().iterator();

      while (var2.hasNext()) {
         var1.addNode(var2.next());
      }

      for (EndpointPair var4 : var0.edges()) {
         var1.putEdge(var4.nodeU(), var4.nodeV());
      }

      return var1;
   }

   public static <N, E> MutableNetwork<N, E> copyOf(Network<N, E> var0) {
      MutableNetwork var1 = NetworkBuilder.from(var0).expectedNodeCount(var0.nodes().size()).expectedEdgeCount(var0.edges().size()).build();
      Iterator var2 = var0.nodes().iterator();

      while (var2.hasNext()) {
         var1.addNode(var2.next());
      }

      for (Object var3 : var0.edges()) {
         EndpointPair var4 = var0.incidentNodes(var3);
         var1.addEdge(var4.nodeU(), var4.nodeV(), var3);
      }

      return var1;
   }

   public static <N, V> MutableValueGraph<N, V> copyOf(ValueGraph<N, V> var0) {
      MutableValueGraph var1 = ValueGraphBuilder.from(var0).expectedNodeCount(var0.nodes().size()).build();
      Iterator var2 = var0.nodes().iterator();

      while (var2.hasNext()) {
         var1.addNode(var2.next());
      }

      for (EndpointPair var5 : var0.edges()) {
         Object var4 = var5.nodeU();
         var2 = (Iterator)var5.nodeV();
         Object var7 = var0.edgeValueOrDefault(var5.nodeU(), var5.nodeV(), null);
         java.util.Objects.requireNonNull(var7);
         var1.putEdgeValue(var4, var2, var7);
      }

      return var1;
   }

   public static <N> boolean hasCycle(Graph<N> var0) {
      int var1 = var0.edges().size();
      if (var1 == 0) {
         return false;
      } else if (!var0.isDirected() && var1 >= var0.nodes().size()) {
         return true;
      } else {
         HashMap var3 = Maps.newHashMapWithExpectedSize(var0.nodes().size());
         Iterator var2 = var0.nodes().iterator();

         while (var2.hasNext()) {
            if (subgraphHasCycle(var0, var3, var2.next(), null)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean hasCycle(Network<?, ?> var0) {
      return !var0.isDirected() && var0.allowsParallelEdges() && var0.edges().size() > var0.asGraph().edges().size() ? true : hasCycle(var0.asGraph());
   }

   public static <N> MutableGraph<N> inducedSubgraph(Graph<N> var0, Iterable<? extends N> var1) {
      MutableGraph var2;
      if (var1 instanceof Collection) {
         var2 = GraphBuilder.from(var0).expectedNodeCount(((Collection)var1).size()).build();
      } else {
         var2 = GraphBuilder.from(var0).build();
      }

      Iterator var6 = var1.iterator();

      while (var6.hasNext()) {
         var2.addNode(var6.next());
      }

      for (Object var7 : var2.nodes()) {
         for (Object var3 : var0.successors(var7)) {
            if (var2.nodes().contains(var3)) {
               var2.putEdge(var7, var3);
            }
         }
      }

      return var2;
   }

   public static <N, E> MutableNetwork<N, E> inducedSubgraph(Network<N, E> var0, Iterable<? extends N> var1) {
      MutableNetwork var2;
      if (var1 instanceof Collection) {
         var2 = NetworkBuilder.from(var0).expectedNodeCount(((Collection)var1).size()).build();
      } else {
         var2 = NetworkBuilder.from(var0).build();
      }

      Iterator var7 = var1.iterator();

      while (var7.hasNext()) {
         var2.addNode(var7.next());
      }

      for (Object var4 : var2.nodes()) {
         for (Object var3 : var0.outEdges(var4)) {
            Object var5 = var0.incidentNodes(var3).adjacentNode(var4);
            if (var2.nodes().contains(var5)) {
               var2.addEdge(var4, var5, var3);
            }
         }
      }

      return var2;
   }

   public static <N, V> MutableValueGraph<N, V> inducedSubgraph(ValueGraph<N, V> var0, Iterable<? extends N> var1) {
      MutableValueGraph var2;
      if (var1 instanceof Collection) {
         var2 = ValueGraphBuilder.from(var0).expectedNodeCount(((Collection)var1).size()).build();
      } else {
         var2 = ValueGraphBuilder.from(var0).build();
      }

      Iterator var7 = var1.iterator();

      while (var7.hasNext()) {
         var2.addNode(var7.next());
      }

      for (Object var4 : var2.nodes()) {
         for (Object var3 : var0.successors(var4)) {
            if (var2.nodes().contains(var3)) {
               Object var8 = var0.edgeValueOrDefault(var4, var3, null);
               java.util.Objects.requireNonNull(var8);
               var2.putEdgeValue(var4, var3, var8);
            }
         }
      }

      return var2;
   }

   public static <N> Set<N> reachableNodes(Graph<N> var0, N var1) {
      Preconditions.checkArgument(var0.nodes().contains(var1), "Node %s is not an element of this graph.", var1);
      return ImmutableSet.copyOf(Traverser.forGraph(var0).breadthFirst((N)var1));
   }

   private static <N> boolean subgraphHasCycle(Graph<N> var0, Map<Object, Graphs.NodeVisitState> var1, N var2, @CheckForNull N var3) {
      Graphs.NodeVisitState var4 = (Graphs.NodeVisitState)var1.get(var2);
      if (var4 == Graphs.NodeVisitState.COMPLETE) {
         return false;
      } else if (var4 == Graphs.NodeVisitState.PENDING) {
         return true;
      } else {
         var1.put(var2, Graphs.NodeVisitState.PENDING);

         for (Object var5 : var0.successors(var2)) {
            if (canTraverseWithoutReusingEdge(var0, var5, var3) && subgraphHasCycle(var0, var1, var5, var2)) {
               return true;
            }
         }

         var1.put(var2, Graphs.NodeVisitState.COMPLETE);
         return false;
      }
   }

   public static <N> Graph<N> transitiveClosure(Graph<N> var0) {
      MutableGraph var2 = GraphBuilder.from(var0).allowsSelfLoops(true).build();
      if (var0.isDirected()) {
         for (Object var3 : var0.nodes()) {
            Iterator var4 = reachableNodes(var0, var3).iterator();

            while (var4.hasNext()) {
               var2.putEdge(var3, var4.next());
            }
         }
      } else {
         HashSet var10 = new HashSet();

         for (Iterator var11 : var0.nodes()) {
            if (!var10.contains(var11)) {
               Set var7 = reachableNodes(var0, var11);
               var10.addAll(var7);
               var11 = var7.iterator();

               for (int var1 = 1; var11.hasNext(); var1++) {
                  Object var8 = var11.next();
                  Iterator var6 = Iterables.limit(var7, var1).iterator();

                  while (var6.hasNext()) {
                     var2.putEdge(var8, var6.next());
                  }
               }
            }
         }
      }

      return var2;
   }

   static <N> EndpointPair<N> transpose(EndpointPair<N> var0) {
      EndpointPair var1 = var0;
      if (var0.isOrdered()) {
         var1 = EndpointPair.ordered(var0.target(), var0.source());
      }

      return var1;
   }

   public static <N> Graph<N> transpose(Graph<N> var0) {
      if (!var0.isDirected()) {
         return var0;
      } else {
         return (Graph<N>)(var0 instanceof Graphs.TransposedGraph ? ((Graphs.TransposedGraph)var0).graph : new Graphs.TransposedGraph<>(var0));
      }
   }

   public static <N, E> Network<N, E> transpose(Network<N, E> var0) {
      if (!var0.isDirected()) {
         return var0;
      } else {
         return (Network<N, E>)(var0 instanceof Graphs.TransposedNetwork ? ((Graphs.TransposedNetwork)var0).network : new Graphs.TransposedNetwork<>(var0));
      }
   }

   public static <N, V> ValueGraph<N, V> transpose(ValueGraph<N, V> var0) {
      if (!var0.isDirected()) {
         return var0;
      } else {
         return (ValueGraph<N, V>)(var0 instanceof Graphs.TransposedValueGraph
            ? ((Graphs.TransposedValueGraph)var0).graph
            : new Graphs.TransposedValueGraph<>(var0));
      }
   }

   private static enum NodeVisitState {
      COMPLETE,
      PENDING;
      private static final Graphs.NodeVisitState[] $VALUES = $values();
   }

   private static class TransposedGraph<N> extends ForwardingGraph<N> {
      private final Graph<N> graph;

      TransposedGraph(Graph<N> var1) {
         this.graph = var1;
      }

      Graph<N> delegate() {
         return this.graph;
      }

      @Override
      public boolean hasEdgeConnecting(EndpointPair<N> var1) {
         return this.delegate().hasEdgeConnecting(Graphs.transpose(var1));
      }

      @Override
      public boolean hasEdgeConnecting(N var1, N var2) {
         return this.delegate().hasEdgeConnecting((N)var2, (N)var1);
      }

      @Override
      public int inDegree(N var1) {
         return this.delegate().outDegree((N)var1);
      }

      @Override
      public Set<EndpointPair<N>> incidentEdges(N var1) {
         return new IncidentEdgeSet<N>(this, this, var1) {
            final Graphs.TransposedGraph this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public Iterator<EndpointPair<N>> iterator() {
               return Iterators.transform(this.this$0.delegate().incidentEdges(this.node).iterator(), new Function<EndpointPair<N>, EndpointPair<N>>(this) {
                  final <unrepresentable> this$1;

                  {
                     this.this$1 = var1;
                  }

                  public EndpointPair<N> apply(EndpointPair<N> var1) {
                     return EndpointPair.of(this.this$1.this$0.delegate(), (N)var1.nodeV(), (N)var1.nodeU());
                  }
               });
            }
         };
      }

      @Override
      public int outDegree(N var1) {
         return this.delegate().inDegree((N)var1);
      }

      @Override
      public Set<N> predecessors(N var1) {
         return this.delegate().successors((N)var1);
      }

      @Override
      public Set<N> successors(N var1) {
         return this.delegate().predecessors((N)var1);
      }
   }

   private static class TransposedNetwork<N, E> extends ForwardingNetwork<N, E> {
      private final Network<N, E> network;

      TransposedNetwork(Network<N, E> var1) {
         this.network = var1;
      }

      @Override
      Network<N, E> delegate() {
         return this.network;
      }

      @CheckForNull
      @Override
      public E edgeConnectingOrNull(EndpointPair<N> var1) {
         return this.delegate().edgeConnectingOrNull(Graphs.transpose(var1));
      }

      @CheckForNull
      @Override
      public E edgeConnectingOrNull(N var1, N var2) {
         return this.delegate().edgeConnectingOrNull((N)var2, (N)var1);
      }

      @Override
      public Set<E> edgesConnecting(EndpointPair<N> var1) {
         return this.delegate().edgesConnecting(Graphs.transpose(var1));
      }

      @Override
      public Set<E> edgesConnecting(N var1, N var2) {
         return this.delegate().edgesConnecting((N)var2, (N)var1);
      }

      @Override
      public boolean hasEdgeConnecting(EndpointPair<N> var1) {
         return this.delegate().hasEdgeConnecting(Graphs.transpose(var1));
      }

      @Override
      public boolean hasEdgeConnecting(N var1, N var2) {
         return this.delegate().hasEdgeConnecting((N)var2, (N)var1);
      }

      @Override
      public int inDegree(N var1) {
         return this.delegate().outDegree((N)var1);
      }

      @Override
      public Set<E> inEdges(N var1) {
         return this.delegate().outEdges((N)var1);
      }

      @Override
      public EndpointPair<N> incidentNodes(E var1) {
         var1 = this.delegate().incidentNodes((E)var1);
         return EndpointPair.of(this.network, (N)var1.nodeV(), (N)var1.nodeU());
      }

      @Override
      public int outDegree(N var1) {
         return this.delegate().inDegree((N)var1);
      }

      @Override
      public Set<E> outEdges(N var1) {
         return this.delegate().inEdges((N)var1);
      }

      @Override
      public Set<N> predecessors(N var1) {
         return this.delegate().successors((N)var1);
      }

      @Override
      public Set<N> successors(N var1) {
         return this.delegate().predecessors((N)var1);
      }
   }

   private static class TransposedValueGraph<N, V> extends ForwardingValueGraph<N, V> {
      private final ValueGraph<N, V> graph;

      TransposedValueGraph(ValueGraph<N, V> var1) {
         this.graph = var1;
      }

      @Override
      ValueGraph<N, V> delegate() {
         return this.graph;
      }

      @CheckForNull
      @Override
      public V edgeValueOrDefault(EndpointPair<N> var1, @CheckForNull V var2) {
         return this.delegate().edgeValueOrDefault(Graphs.transpose(var1), (V)var2);
      }

      @CheckForNull
      @Override
      public V edgeValueOrDefault(N var1, N var2, @CheckForNull V var3) {
         return this.delegate().edgeValueOrDefault((N)var2, (N)var1, (V)var3);
      }

      @Override
      public boolean hasEdgeConnecting(EndpointPair<N> var1) {
         return this.delegate().hasEdgeConnecting(Graphs.transpose(var1));
      }

      @Override
      public boolean hasEdgeConnecting(N var1, N var2) {
         return this.delegate().hasEdgeConnecting((N)var2, (N)var1);
      }

      @Override
      public int inDegree(N var1) {
         return this.delegate().outDegree((N)var1);
      }

      @Override
      public int outDegree(N var1) {
         return this.delegate().inDegree((N)var1);
      }

      @Override
      public Set<N> predecessors(N var1) {
         return this.delegate().successors((N)var1);
      }

      @Override
      public Set<N> successors(N var1) {
         return this.delegate().predecessors((N)var1);
      }
   }
}
