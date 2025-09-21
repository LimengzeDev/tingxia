package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Objects;

@ElementTypesAreNonnullByDefault
final class StandardMutableNetwork<N, E> extends StandardNetwork<N, E> implements MutableNetwork<N, E> {
   StandardMutableNetwork(NetworkBuilder<? super N, ? super E> var1) {
      super(var1);
   }

   private NetworkConnections<N, E> addNodeInternal(N var1) {
      NetworkConnections var3 = this.newConnections();
      boolean var2;
      if (this.nodeConnections.put((N)var1, var3) == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkState(var2);
      return var3;
   }

   private NetworkConnections<N, E> newConnections() {
      Object var1;
      if (this.isDirected()) {
         if (this.allowsParallelEdges()) {
            var1 = DirectedMultiNetworkConnections.of();
         } else {
            var1 = DirectedNetworkConnections.of();
         }
      } else if (this.allowsParallelEdges()) {
         var1 = UndirectedMultiNetworkConnections.of();
      } else {
         var1 = UndirectedNetworkConnections.of();
      }

      return (NetworkConnections<N, E>)var1;
   }

   @Override
   public boolean addEdge(EndpointPair<N> var1, E var2) {
      this.validateEndpoints(var1);
      return this.addEdge((N)var1.nodeU(), (N)var1.nodeV(), (E)var2);
   }

   @Override
   public boolean addEdge(N var1, N var2, E var3) {
      Preconditions.checkNotNull(var1, "nodeU");
      Preconditions.checkNotNull(var2, "nodeV");
      Preconditions.checkNotNull(var3, "edge");
      boolean var5 = this.containsEdge((E)var3);
      boolean var4 = false;
      if (var5) {
         EndpointPair var11 = this.incidentNodes((E)var3);
         var1 = EndpointPair.of(this, var1, (EndpointPair)var2);
         Preconditions.checkArgument(
            var11.equals(var1),
            "Edge %s already exists between the following nodes: %s, so it cannot be reused to connect the following nodes: %s.",
            var3,
            var11,
            var1
         );
         return false;
      } else {
         NetworkConnections var7 = this.nodeConnections.get(var1);
         if (!this.allowsParallelEdges()) {
            if (var7 == null || !var7.successors().contains(var2)) {
               var4 = true;
            }

            Preconditions.checkArgument(
               var4,
               "Nodes %s and %s are already connected by a different edge. To construct a graph that allows parallel edges, call allowsParallelEdges(true) on the Builder.",
               var1,
               var2
            );
         }

         var4 = var1.equals(var2);
         if (!this.allowsSelfLoops()) {
            Preconditions.checkArgument(
               var4 ^ true,
               "Cannot add self-loop edge on node %s, as self-loops are not allowed. To construct a graph that allows self-loops, call allowsSelfLoops(true) on the Builder.",
               var1
            );
         }

         NetworkConnections var6 = var7;
         if (var7 == null) {
            var6 = this.addNodeInternal((N)var1);
         }

         var6.addOutEdge(var3, var2);
         var7 = this.nodeConnections.get(var2);
         var6 = var7;
         if (var7 == null) {
            var6 = this.addNodeInternal((N)var2);
         }

         var6.addInEdge(var3, var1, var4);
         this.edgeToReferenceNode.put((E)var3, (N)var1);
         return true;
      }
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
   public boolean removeEdge(E var1) {
      Preconditions.checkNotNull(var1, "edge");
      Object var4 = this.edgeToReferenceNode.get(var1);
      boolean var3 = false;
      if (var4 == null) {
         return false;
      } else {
         NetworkConnections var5 = this.nodeConnections.get(var4);
         Objects.requireNonNull(var5);
         NetworkConnections var6 = var5;
         var5 = (NetworkConnections)var6.adjacentNode(var1);
         NetworkConnections var7 = this.nodeConnections.get(var5);
         Objects.requireNonNull(var7);
         var7 = var7;
         var6.removeOutEdge(var1);
         boolean var2 = var3;
         if (this.allowsSelfLoops()) {
            var2 = var3;
            if (var4.equals(var5)) {
               var2 = true;
            }
         }

         var7.removeInEdge(var1, var2);
         this.edgeToReferenceNode.remove(var1);
         return true;
      }
   }

   @Override
   public boolean removeNode(N var1) {
      Preconditions.checkNotNull(var1, "node");
      NetworkConnections var2 = this.nodeConnections.get(var1);
      if (var2 == null) {
         return false;
      } else {
         UnmodifiableIterator var3 = ImmutableList.copyOf(var2.incidentEdges()).iterator();

         while (var3.hasNext()) {
            this.removeEdge((E)var3.next());
         }

         this.nodeConnections.remove(var1);
         return true;
      }
   }
}
