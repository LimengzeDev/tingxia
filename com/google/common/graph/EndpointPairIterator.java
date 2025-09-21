package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Sets;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class EndpointPairIterator<N> extends AbstractIterator<EndpointPair<N>> {
   private final BaseGraph<N> graph;
   @CheckForNull
   N node = (N)null;
   private final Iterator<N> nodeIterator;
   Iterator<N> successorIterator = ImmutableSet.<N>of().iterator();

   private EndpointPairIterator(BaseGraph<N> var1) {
      this.graph = var1;
      this.nodeIterator = var1.nodes().iterator();
   }

   static <N> EndpointPairIterator<N> of(BaseGraph<N> var0) {
      Object var1;
      if (var0.isDirected()) {
         var1 = new EndpointPairIterator.Directed(var0);
      } else {
         var1 = new EndpointPairIterator.Undirected(var0);
      }

      return (EndpointPairIterator<N>)var1;
   }

   final boolean advance() {
      Preconditions.checkState(this.successorIterator.hasNext() ^ true);
      if (!this.nodeIterator.hasNext()) {
         return false;
      } else {
         Object var1 = this.nodeIterator.next();
         this.node = (N)var1;
         this.successorIterator = this.graph.successors((N)var1).iterator();
         return true;
      }
   }

   private static final class Directed<N> extends EndpointPairIterator<N> {
      private Directed(BaseGraph<N> var1) {
         super(var1);
      }

      @CheckForNull
      protected EndpointPair<N> computeNext() {
         while (!this.successorIterator.hasNext()) {
            if (!this.advance()) {
               return this.endOfData();
            }
         }

         Object var1 = this.node;
         Objects.requireNonNull(var1);
         return EndpointPair.ordered((N)var1, this.successorIterator.next());
      }
   }

   private static final class Undirected<N> extends EndpointPairIterator<N> {
      @CheckForNull
      private Set<N> visitedNodes;

      private Undirected(BaseGraph<N> var1) {
         super(var1);
         this.visitedNodes = Sets.newHashSetWithExpectedSize(var1.nodes().size() + 1);
      }

      @CheckForNull
      protected EndpointPair<N> computeNext() {
         do {
            Objects.requireNonNull(this.visitedNodes);

            while (this.successorIterator.hasNext()) {
               Object var1 = this.successorIterator.next();
               if (!this.visitedNodes.contains(var1)) {
                  Object var2 = this.node;
                  Objects.requireNonNull(var2);
                  return EndpointPair.unordered((N)var2, (N)var1);
               }
            }

            this.visitedNodes.add(this.node);
         } while (this.advance());

         this.visitedNodes = null;
         return this.endOfData();
      }
   }
}
