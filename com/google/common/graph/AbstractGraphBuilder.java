package com.google.common.graph;

import com.google.common.base.Optional;

@ElementTypesAreNonnullByDefault
abstract class AbstractGraphBuilder<N> {
   boolean allowsSelfLoops = false;
   final boolean directed;
   Optional<Integer> expectedNodeCount;
   ElementOrder<N> incidentEdgeOrder;
   ElementOrder<N> nodeOrder = ElementOrder.insertion();

   AbstractGraphBuilder(boolean var1) {
      this.incidentEdgeOrder = ElementOrder.unordered();
      this.expectedNodeCount = Optional.absent();
      this.directed = var1;
   }
}
