package com.google.common.graph;

import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public interface MutableValueGraph<N, V> extends ValueGraph<N, V> {
   boolean addNode(N var1);

   @CheckForNull
   V putEdgeValue(EndpointPair<N> var1, V var2);

   @CheckForNull
   V putEdgeValue(N var1, N var2, V var3);

   @CheckForNull
   V removeEdge(EndpointPair<N> var1);

   @CheckForNull
   V removeEdge(N var1, N var2);

   boolean removeNode(N var1);
}
