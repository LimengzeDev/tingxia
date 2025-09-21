package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import com.google.common.collect.Sets;
import com.google.common.math.IntMath;
import java.util.AbstractSet;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class AbstractNetwork<N, E> implements Network<N, E> {
   private Predicate<E> connectedPredicate(N var1, N var2) {
      return new Predicate<E>(this, var1, var2) {
         final AbstractNetwork this$0;
         final Object val$nodePresent;
         final Object val$nodeToCheck;

         {
            this.this$0 = var1;
            this.val$nodePresent = var2;
            this.val$nodeToCheck = var3;
         }

         @Override
         public boolean apply(E var1) {
            return this.this$0.incidentNodes(var1).adjacentNode((N)this.val$nodePresent).equals(this.val$nodeToCheck);
         }
      };
   }

   private static <N, E> Map<E, EndpointPair<N>> edgeIncidentNodesMap(Network<N, E> var0) {
      Function var1 = new Function<E, EndpointPair<N>>(var0) {
         final Network val$network;

         {
            this.val$network = var1;
         }

         public EndpointPair<N> apply(E var1) {
            return this.val$network.incidentNodes(var1);
         }
      };
      return Maps.asMap(var0.edges(), var1);
   }

   @Override
   public Set<E> adjacentEdges(E var1) {
      EndpointPair var2 = this.incidentNodes((E)var1);
      return Sets.difference(Sets.union(this.incidentEdges((N)var2.nodeU()), this.incidentEdges((N)var2.nodeV())), ImmutableSet.of(var1));
   }

   @Override
   public Graph<N> asGraph() {
      return new AbstractGraph<N>(this) {
         final AbstractNetwork this$0;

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
         public Set<EndpointPair<N>> edges() {
            return (Set<EndpointPair<N>>)(this.this$0.allowsParallelEdges() ? super.edges() : new AbstractSet<EndpointPair<N>>(this) {
               final <unrepresentable> this$1;

               {
                  this.this$1 = var1;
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
                     if (this.this$1.isOrderingCompatible(var1)) {
                        var2 = var3;
                        if (this.this$1.nodes().contains(var1.nodeU())) {
                           var2 = var3;
                           if (this.this$1.successors((N)var1.nodeU()).contains(var1.nodeV())) {
                              var2 = true;
                           }
                        }
                     }

                     return var2;
                  }
               }

               @Override
               public Iterator<EndpointPair<N>> iterator() {
                  return Iterators.transform(this.this$1.this$0.edges().iterator(), new Function<E, EndpointPair<N>>(this) {
                     final <unrepresentable> this$2;

                     {
                        this.this$2 = var1;
                     }

                     public EndpointPair<N> apply(E var1) {
                        return this.this$2.this$1.this$0.incidentNodes(var1);
                     }
                  });
               }

               @Override
               public int size() {
                  return this.this$1.this$0.edges().size();
               }
            });
         }

         @Override
         public ElementOrder<N> incidentEdgeOrder() {
            return ElementOrder.unordered();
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
   public int degree(N var1) {
      return this.isDirected()
         ? IntMath.saturatedAdd(this.inEdges((N)var1).size(), this.outEdges((N)var1).size())
         : IntMath.saturatedAdd(this.incidentEdges((N)var1).size(), this.edgesConnecting((N)var1, (N)var1).size());
   }

   @CheckForNull
   @Override
   public E edgeConnectingOrNull(EndpointPair<N> var1) {
      this.validateEndpoints(var1);
      return this.edgeConnectingOrNull((N)var1.nodeU(), (N)var1.nodeV());
   }

   @CheckForNull
   @Override
   public E edgeConnectingOrNull(N var1, N var2) {
      Set var4 = this.edgesConnecting((N)var1, (N)var2);
      int var3 = var4.size();
      if (var3 != 0) {
         if (var3 == 1) {
            return (E)var4.iterator().next();
         } else {
            throw new IllegalArgumentException(
               String.format(
                  "Cannot call edgeConnecting() when parallel edges exist between %s and %s. Consider calling edgesConnecting() instead.", var1, var2
               )
            );
         }
      } else {
         return null;
      }
   }

   @Override
   public Set<E> edgesConnecting(EndpointPair<N> var1) {
      this.validateEndpoints(var1);
      return this.edgesConnecting((N)var1.nodeU(), (N)var1.nodeV());
   }

   @Override
   public Set<E> edgesConnecting(N var1, N var2) {
      Set var4 = this.outEdges((N)var1);
      Set var3 = this.inEdges((N)var2);
      if (var4.size() <= var3.size()) {
         var1 = Collections.unmodifiableSet(Sets.filter(var4, this.connectedPredicate((N)var1, (N)var2)));
      } else {
         var1 = Collections.unmodifiableSet(Sets.filter(var3, this.connectedPredicate((N)var2, (N)var1)));
      }

      return var1;
   }

   @Override
   public final boolean equals(@CheckForNull Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Network)) {
         return false;
      } else {
         var1 = var1;
         if (this.isDirected() != var1.isDirected() || !this.nodes().equals(var1.nodes()) || !edgeIncidentNodesMap(this).equals(edgeIncidentNodesMap(var1))) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public boolean hasEdgeConnecting(EndpointPair<N> var1) {
      Preconditions.checkNotNull(var1);
      return !this.isOrderingCompatible(var1) ? false : this.hasEdgeConnecting((N)var1.nodeU(), (N)var1.nodeV());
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
   public final int hashCode() {
      return edgeIncidentNodesMap(this).hashCode();
   }

   @Override
   public int inDegree(N var1) {
      int var2;
      if (this.isDirected()) {
         var2 = this.inEdges((N)var1).size();
      } else {
         var2 = this.degree((N)var1);
      }

      return var2;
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
         var2 = this.outEdges((N)var1).size();
      } else {
         var2 = this.degree((N)var1);
      }

      return var2;
   }

   @Override
   public String toString() {
      boolean var1 = this.isDirected();
      boolean var2 = this.allowsParallelEdges();
      boolean var3 = this.allowsSelfLoops();
      String var4 = String.valueOf(this.nodes());
      String var5 = String.valueOf(edgeIncidentNodesMap(this));
      StringBuilder var6 = new StringBuilder(String.valueOf(var4).length() + 87 + String.valueOf(var5).length());
      var6.append("isDirected: ");
      var6.append(var1);
      var6.append(", allowsParallelEdges: ");
      var6.append(var2);
      var6.append(", allowsSelfLoops: ");
      var6.append(var3);
      var6.append(", nodes: ");
      var6.append(var4);
      var6.append(", edges: ");
      var6.append(var5);
      return var6.toString();
   }

   protected final void validateEndpoints(EndpointPair<?> var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(this.isOrderingCompatible(var1), "Mismatch: unordered endpoints cannot be used with directed graphs");
   }
}
