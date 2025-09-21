package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Sets;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.math.IntMath;
import com.google.common.primitives.Ints;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class AbstractBaseGraph<N> implements BaseGraph<N> {
   @Override
   public int degree(N var1) {
      if (this.isDirected()) {
         return IntMath.saturatedAdd(this.predecessors((N)var1).size(), this.successors((N)var1).size());
      } else {
         Set var3 = this.adjacentNodes((N)var1);
         byte var2;
         if (this.allowsSelfLoops() && var3.contains(var1)) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         return IntMath.saturatedAdd(var3.size(), var2);
      }
   }

   protected long edgeCount() {
      Iterator var4 = this.nodes().iterator();
      long var1 = 0L;

      while (var4.hasNext()) {
         var1 += (long)this.degree((N)var4.next());
      }

      boolean var3;
      if ((1L & var1) == 0L) {
         var3 = true;
      } else {
         var3 = false;
      }

      Preconditions.checkState(var3);
      return var1 >>> 1;
   }

   @Override
   public Set<EndpointPair<N>> edges() {
      return new AbstractSet<EndpointPair<N>>(this) {
         final AbstractBaseGraph this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            boolean var2 = var1 instanceof EndpointPair;
            boolean var3 = false;
            if (!var2) {
               return false;
            } else {
               var1 = var1;
               var2 = var3;
               if (this.this$0.isOrderingCompatible(var1)) {
                  var2 = var3;
                  if (this.this$0.nodes().contains(var1.nodeU())) {
                     var2 = var3;
                     if (this.this$0.successors(var1.nodeU()).contains(var1.nodeV())) {
                        var2 = true;
                     }
                  }
               }

               return var2;
            }
         }

         public UnmodifiableIterator<EndpointPair<N>> iterator() {
            return EndpointPairIterator.of(this.this$0);
         }

         @Override
         public boolean remove(@CheckForNull Object var1) {
            throw new UnsupportedOperationException();
         }

         @Override
         public int size() {
            return Ints.saturatedCast(this.this$0.edgeCount());
         }
      };
   }

   @Override
   public boolean hasEdgeConnecting(EndpointPair<N> var1) {
      Preconditions.checkNotNull(var1);
      boolean var2 = this.isOrderingCompatible(var1);
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Object var4 = var1.nodeU();
         Object var5 = var1.nodeV();
         var2 = var3;
         if (this.nodes().contains(var4)) {
            var2 = var3;
            if (this.successors((N)var4).contains(var5)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   @Override
   public boolean hasEdgeConnecting(N var1, N var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      boolean var3;
      if (this.nodes().contains(var1) && this.successors((N)var1).contains(var2)) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   @Override
   public int inDegree(N var1) {
      int var2;
      if (this.isDirected()) {
         var2 = this.predecessors((N)var1).size();
      } else {
         var2 = this.degree((N)var1);
      }

      return var2;
   }

   @Override
   public ElementOrder<N> incidentEdgeOrder() {
      return ElementOrder.unordered();
   }

   @Override
   public Set<EndpointPair<N>> incidentEdges(N var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(this.nodes().contains(var1), "Node %s is not an element of this graph.", var1);
      return new IncidentEdgeSet<N>(this, this, var1) {
         public UnmodifiableIterator<EndpointPair<N>> iterator() {
            return this.graph.isDirected()
               ? Iterators.unmodifiableIterator(
                  Iterators.concat(
                     Iterators.transform(this.graph.predecessors(this.node).iterator(), new Function<N, EndpointPair<N>>(this) {
                        final <unrepresentable> this$1;

                        {
                           this.this$1 = var1;
                        }

                        public EndpointPair<N> apply(N var1) {
                           return EndpointPair.ordered((N)var1, this.this$1.node);
                        }
                     }),
                     Iterators.transform(
                        Sets.difference(this.graph.successors(this.node), ImmutableSet.of(this.node)).iterator(), new Function<N, EndpointPair<N>>(this) {
                           final <unrepresentable> this$1;

                           {
                              this.this$1 = var1;
                           }

                           public EndpointPair<N> apply(N var1) {
                              return EndpointPair.ordered(this.this$1.node, (N)var1);
                           }
                        }
                     )
                  )
               )
               : Iterators.unmodifiableIterator(Iterators.transform(this.graph.adjacentNodes(this.node).iterator(), new Function<N, EndpointPair<N>>(this) {
                  final <unrepresentable> this$1;

                  {
                     this.this$1 = var1;
                  }

                  public EndpointPair<N> apply(N var1) {
                     return EndpointPair.unordered(this.this$1.node, (N)var1);
                  }
               }));
         }
      };
   }

   protected final boolean isOrderingCompatible(EndpointPair<?> var1) {
      boolean var2;
      if (!var1.isOrdered() && this.isDirected()) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   @Override
   public int outDegree(N var1) {
      int var2;
      if (this.isDirected()) {
         var2 = this.successors((N)var1).size();
      } else {
         var2 = this.degree((N)var1);
      }

      return var2;
   }

   protected final void validateEndpoints(EndpointPair<?> var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(this.isOrderingCompatible(var1), "Mismatch: unordered endpoints cannot be used with directed graphs");
   }
}
