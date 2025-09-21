package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Objects;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class StandardMutableValueGraph<N, V> extends StandardValueGraph<N, V> implements MutableValueGraph<N, V> {
   private final ElementOrder<N> incidentEdgeOrder;

   StandardMutableValueGraph(AbstractGraphBuilder<? super N> var1) {
      super(var1);
      this.incidentEdgeOrder = var1.incidentEdgeOrder.cast();
   }

   private GraphConnections<N, V> addNodeInternal(N var1) {
      GraphConnections var3 = this.newConnections();
      boolean var2;
      if (this.nodeConnections.put((N)var1, var3) == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkState(var2);
      return var3;
   }

   private GraphConnections<N, V> newConnections() {
      Object var1;
      if (this.isDirected()) {
         var1 = DirectedGraphConnections.of(this.incidentEdgeOrder);
      } else {
         var1 = UndirectedGraphConnections.of(this.incidentEdgeOrder);
      }

      return (GraphConnections<N, V>)var1;
   }

   @Override
   public boolean addNode(N var1) {
      Preconditions.checkNotNull(var1, "node");
      if (this.containsNode((N)var1)) {
         return false;
      } else {
         this.addNodeInternal((N)var1);
         return true;
      }
   }

   @Override
   public ElementOrder<N> incidentEdgeOrder() {
      return this.incidentEdgeOrder;
   }

   @CheckForNull
   @Override
   public V putEdgeValue(EndpointPair<N> var1, V var2) {
      this.validateEndpoints(var1);
      return this.putEdgeValue((N)var1.nodeU(), (N)var1.nodeV(), (V)var2);
   }

   @CheckForNull
   @Override
   public V putEdgeValue(N var1, N var2, V var3) {
      Preconditions.checkNotNull(var1, "nodeU");
      Preconditions.checkNotNull(var2, "nodeV");
      Preconditions.checkNotNull(var3, "value");
      if (!this.allowsSelfLoops()) {
         Preconditions.checkArgument(
            var1.equals(var2) ^ true,
            "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.",
            var1
         );
      }

      GraphConnections var7 = this.nodeConnections.get(var1);
      GraphConnections var6 = var7;
      if (var7 == null) {
         var6 = this.addNodeInternal((N)var1);
      }

      Object var8 = var6.addSuccessor(var2, var3);
      var7 = this.nodeConnections.get(var2);
      var6 = var7;
      if (var7 == null) {
         var6 = this.addNodeInternal((N)var2);
      }

      var6.addPredecessor(var1, var3);
      if (var8 == null) {
         long var4 = this.edgeCount + 1L;
         this.edgeCount = var4;
         Graphs.checkPositive(var4);
      }

      return (V)var8;
   }

   @CheckForNull
   @Override
   public V removeEdge(EndpointPair<N> var1) {
      this.validateEndpoints(var1);
      return this.removeEdge((N)var1.nodeU(), (N)var1.nodeV());
   }

   @CheckForNull
   @Override
   public V removeEdge(N var1, N var2) {
      Preconditions.checkNotNull(var1, "nodeU");
      Preconditions.checkNotNull(var2, "nodeV");
      GraphConnections var6 = this.nodeConnections.get(var1);
      GraphConnections var5 = this.nodeConnections.get(var2);
      if (var6 != null && var5 != null) {
         var2 = var6.removeSuccessor(var2);
         if (var2 != null) {
            var5.removePredecessor(var1);
            long var3 = this.edgeCount - 1L;
            this.edgeCount = var3;
            Graphs.checkNonNegative(var3);
         }

         return (V)var2;
      } else {
         return null;
      }
   }

   @Override
   public boolean removeNode(N var1) {
      Preconditions.checkNotNull(var1, "node");
      GraphConnections var3 = this.nodeConnections.get(var1);
      if (var3 == null) {
         return false;
      } else {
         if (this.allowsSelfLoops() && var3.removeSuccessor(var1) != null) {
            var3.removePredecessor(var1);
            this.edgeCount--;
         }

         for (Object var5 : var3.successors()) {
            var5 = this.nodeConnections.getWithoutCaching(var5);
            Objects.requireNonNull(var5);
            ((GraphConnections)var5).removePredecessor(var1);
            this.edgeCount--;
         }

         if (this.isDirected()) {
            for (Object var7 : var3.predecessors()) {
               var7 = this.nodeConnections.getWithoutCaching(var7);
               Objects.requireNonNull(var7);
               boolean var2;
               if (((GraphConnections)var7).removeSuccessor(var1) != null) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               Preconditions.checkState(var2);
               this.edgeCount--;
            }
         }

         this.nodeConnections.remove(var1);
         Graphs.checkNonNegative(this.edgeCount);
         return true;
      }
   }
}
