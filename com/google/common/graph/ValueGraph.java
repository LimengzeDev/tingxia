package com.google.common.graph;

import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public interface ValueGraph<N, V> extends BaseGraph<N> {
   @Override
   Set<N> adjacentNodes(N var1);

   @Override
   boolean allowsSelfLoops();

   Graph<N> asGraph();

   @Override
   int degree(N var1);

   @CheckForNull
   V edgeValueOrDefault(EndpointPair<N> var1, @CheckForNull V var2);

   @CheckForNull
   V edgeValueOrDefault(N var1, N var2, @CheckForNull V var3);

   @Override
   Set<EndpointPair<N>> edges();

   @Override
   boolean equals(@CheckForNull Object var1);

   @Override
   boolean hasEdgeConnecting(EndpointPair<N> var1);

   @Override
   boolean hasEdgeConnecting(N var1, N var2);

   @Override
   int hashCode();

   @Override
   int inDegree(N var1);

   @Override
   ElementOrder<N> incidentEdgeOrder();

   @Override
   Set<EndpointPair<N>> incidentEdges(N var1);

   @Override
   boolean isDirected();

   @Override
   ElementOrder<N> nodeOrder();

   @Override
   Set<N> nodes();

   @Override
   int outDegree(N var1);

   @Override
   Set<N> predecessors(N var1);

   @Override
   Set<N> successors(N var1);
}
