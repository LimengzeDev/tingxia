package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
class StandardValueGraph<N, V> extends AbstractValueGraph<N, V> {
   private final boolean allowsSelfLoops;
   long edgeCount;
   private final boolean isDirected;
   final MapIteratorCache<N, GraphConnections<N, V>> nodeConnections;
   private final ElementOrder<N> nodeOrder;

   StandardValueGraph(AbstractGraphBuilder<? super N> var1) {
      this(var1, var1.nodeOrder.createMap(var1.expectedNodeCount.or(10)), 0L);
   }

   StandardValueGraph(AbstractGraphBuilder<? super N> var1, Map<N, GraphConnections<N, V>> var2, long var3) {
      this.isDirected = var1.directed;
      this.allowsSelfLoops = var1.allowsSelfLoops;
      this.nodeOrder = var1.nodeOrder.cast();
      Object var5;
      if (var2 instanceof TreeMap) {
         var5 = new MapRetrievalCache(var2);
      } else {
         var5 = new MapIteratorCache(var2);
      }

      this.nodeConnections = (MapIteratorCache<N, GraphConnections<N, V>>)var5;
      this.edgeCount = Graphs.checkNonNegative(var3);
   }

   private final GraphConnections<N, V> checkedConnections(N var1) {
      GraphConnections var2 = this.nodeConnections.get(var1);
      if (var2 != null) {
         return var2;
      } else {
         Preconditions.checkNotNull(var1);
         var1 = String.valueOf(var1);
         StringBuilder var4 = new StringBuilder(String.valueOf(var1).length() + 38);
         var4.append("Node ");
         var4.append(var1);
         var4.append(" is not an element of this graph.");
         throw new IllegalArgumentException(var4.toString());
      }
   }

   @CheckForNull
   private final V edgeValueOrDefaultInternal(N var1, N var2, @CheckForNull V var3) {
      var1 = this.nodeConnections.get(var1);
      if (var1 == null) {
         var1 = null;
      } else {
         var1 = var1.value(var2);
      }

      return (V)(var1 == null ? var3 : var1);
   }

   private final boolean hasEdgeConnectingInternal(N var1, N var2) {
      var1 = this.nodeConnections.get(var1);
      boolean var3;
      if (var1 != null && var1.successors().contains(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   @Override
   public Set<N> adjacentNodes(N var1) {
      return this.checkedConnections((N)var1).adjacentNodes();
   }

   @Override
   public boolean allowsSelfLoops() {
      return this.allowsSelfLoops;
   }

   final boolean containsNode(@CheckForNull N var1) {
      return this.nodeConnections.containsKey(var1);
   }

   @Override
   protected long edgeCount() {
      return this.edgeCount;
   }

   @CheckForNull
   @Override
   public V edgeValueOrDefault(EndpointPair<N> var1, @CheckForNull V var2) {
      this.validateEndpoints(var1);
      return this.edgeValueOrDefaultInternal((N)var1.nodeU(), (N)var1.nodeV(), (V)var2);
   }

   @CheckForNull
   @Override
   public V edgeValueOrDefault(N var1, N var2, @CheckForNull V var3) {
      return this.edgeValueOrDefaultInternal(Preconditions.checkNotNull((N)var1), Preconditions.checkNotNull((N)var2), (V)var3);
   }

   @Override
   public boolean hasEdgeConnecting(EndpointPair<N> var1) {
      Preconditions.checkNotNull(var1);
      boolean var2;
      if (this.isOrderingCompatible(var1) && this.hasEdgeConnectingInternal((N)var1.nodeU(), (N)var1.nodeV())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean hasEdgeConnecting(N var1, N var2) {
      return this.hasEdgeConnectingInternal(Preconditions.checkNotNull((N)var1), Preconditions.checkNotNull((N)var2));
   }

   @Override
   public Set<EndpointPair<N>> incidentEdges(N var1) {
      return new IncidentEdgeSet<N>(this, this, var1, this.checkedConnections((N)var1)) {
         final GraphConnections val$connections;

         {
            this.val$connections = var4;
         }

         @Override
         public Iterator<EndpointPair<N>> iterator() {
            return this.val$connections.incidentEdgeIterator(this.node);
         }
      };
   }

   @Override
   public boolean isDirected() {
      return this.isDirected;
   }

   @Override
   public ElementOrder<N> nodeOrder() {
      return this.nodeOrder;
   }

   @Override
   public Set<N> nodes() {
      return this.nodeConnections.unmodifiableKeySet();
   }

   @Override
   public Set<N> predecessors(N var1) {
      return this.checkedConnections((N)var1).predecessors();
   }

   @Override
   public Set<N> successors(N var1) {
      return this.checkedConnections((N)var1).successors();
   }
}
