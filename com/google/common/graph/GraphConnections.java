package com.google.common.graph;

import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
interface GraphConnections<N, V> {
   void addPredecessor(N var1, V var2);

   @CheckForNull
   V addSuccessor(N var1, V var2);

   Set<N> adjacentNodes();

   Iterator<EndpointPair<N>> incidentEdgeIterator(N var1);

   Set<N> predecessors();

   void removePredecessor(N var1);

   @CheckForNull
   V removeSuccessor(N var1);

   Set<N> successors();

   @CheckForNull
   V value(N var1);
}
