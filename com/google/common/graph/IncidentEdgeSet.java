package com.google.common.graph;

import java.util.AbstractSet;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class IncidentEdgeSet<N> extends AbstractSet<EndpointPair<N>> {
   final BaseGraph<N> graph;
   final N node;

   IncidentEdgeSet(BaseGraph<N> var1, N var2) {
      this.graph = var1;
      this.node = (N)var2;
   }

   @Override
   public boolean contains(@CheckForNull Object var1) {
      boolean var2 = var1 instanceof EndpointPair;
      boolean var4 = false;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         var1 = (EndpointPair)var1;
         if (this.graph.isDirected()) {
            if (!var1.isOrdered()) {
               return false;
            } else {
               Object var12 = var1.source();
               var1 = var1.target();
               if (!this.node.equals(var12) || !this.graph.successors(this.node).contains(var1)) {
                  if (!this.node.equals(var1)) {
                     return var3;
                  }

                  if (!this.graph.predecessors(this.node).contains(var12)) {
                     return var3;
                  }
               }

               return true;
            }
         } else if (var1.isOrdered()) {
            return false;
         } else {
            Set var5 = this.graph.adjacentNodes(this.node);
            Object var6 = var1.nodeU();
            var1 = var1.nodeV();
            if (!this.node.equals(var1) || !var5.contains(var6)) {
               if (!this.node.equals(var6)) {
                  return var4;
               }

               if (!var5.contains(var1)) {
                  return var4;
               }
            }

            return true;
         }
      }
   }

   @Override
   public boolean remove(@CheckForNull Object var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public int size() {
      return this.graph.isDirected()
         ? this.graph.inDegree(this.node) + this.graph.outDegree(this.node) - this.graph.successors(this.node).contains(this.node)
         : this.graph.adjacentNodes(this.node).size();
   }
}
