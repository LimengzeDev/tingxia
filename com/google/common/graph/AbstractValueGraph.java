package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.collect.Maps;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class AbstractValueGraph<N, V> extends AbstractBaseGraph<N> implements ValueGraph<N, V> {
   private static <N, V> Map<EndpointPair<N>, V> edgeValueMap(ValueGraph<N, V> var0) {
      Function var1 = new Function<EndpointPair<N>, V>(var0) {
         final ValueGraph val$graph;

         {
            this.val$graph = var1;
         }

         public V apply(EndpointPair<N> var1) {
            Object var2 = this.val$graph.edgeValueOrDefault(var1.nodeU(), var1.nodeV(), null);
            Objects.requireNonNull(var2);
            return (V)var2;
         }
      };
      return Maps.asMap(var0.edges(), var1);
   }

   @Override
   public Graph<N> asGraph() {
      return new AbstractGraph<N>(this) {
         final AbstractValueGraph this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public Set<N> adjacentNodes(N var1) {
            return (Set<N>)this.this$0.adjacentNodes(var1);
         }

         @Override
         public boolean allowsSelfLoops() {
            return this.this$0.allowsSelfLoops();
         }

         @Override
         public int degree(N var1) {
            return this.this$0.degree(var1);
         }

         @Override
         public Set<EndpointPair<N>> edges() {
            return this.this$0.edges();
         }

         @Override
         public int inDegree(N var1) {
            return this.this$0.inDegree(var1);
         }

         @Override
         public ElementOrder<N> incidentEdgeOrder() {
            return this.this$0.incidentEdgeOrder();
         }

         @Override
         public boolean isDirected() {
            return this.this$0.isDirected();
         }

         @Override
         public ElementOrder<N> nodeOrder() {
            return this.this$0.nodeOrder();
         }

         @Override
         public Set<N> nodes() {
            return this.this$0.nodes();
         }

         @Override
         public int outDegree(N var1) {
            return this.this$0.outDegree(var1);
         }

         @Override
         public Set<N> predecessors(N var1) {
            return (Set<N>)this.this$0.predecessors(var1);
         }

         @Override
         public Set<N> successors(N var1) {
            return (Set<N>)this.this$0.successors(var1);
         }
      };
   }

   @Override
   public final boolean equals(@CheckForNull Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ValueGraph)) {
         return false;
      } else {
         var1 = var1;
         if (this.isDirected() != var1.isDirected() || !this.nodes().equals(var1.nodes()) || !edgeValueMap(this).equals(edgeValueMap(var1))) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public final int hashCode() {
      return edgeValueMap(this).hashCode();
   }

   @Override
   public String toString() {
      boolean var2 = this.isDirected();
      boolean var1 = this.allowsSelfLoops();
      String var3 = String.valueOf(this.nodes());
      String var5 = String.valueOf(edgeValueMap(this));
      StringBuilder var4 = new StringBuilder(String.valueOf(var3).length() + 59 + String.valueOf(var5).length());
      var4.append("isDirected: ");
      var4.append(var2);
      var4.append(", allowsSelfLoops: ");
      var4.append(var1);
      var4.append(", nodes: ");
      var4.append(var3);
      var4.append(", edges: ");
      var4.append(var5);
      return var4.toString();
   }
}
