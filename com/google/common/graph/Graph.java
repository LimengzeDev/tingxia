package com.google.common.graph;

import com.google.errorprone.annotations.DoNotMock;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
@DoNotMock("Use GraphBuilder to create a real instance")
public interface Graph<N> extends BaseGraph<N> {
   @Override
   Set<N> adjacentNodes(N var1);

   @Override
   boolean allowsSelfLoops();

   @Override
   int degree(N var1);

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
