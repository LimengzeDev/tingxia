package com.google.common.graph;

import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterators;
import com.google.common.collect.UnmodifiableIterator;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class DirectedGraphConnections<N, V> implements GraphConnections<N, V> {
   private static final Object PRED = new Object();
   private final Map<N, Object> adjacentNodeValues;
   @CheckForNull
   private final List<DirectedGraphConnections.NodeConnection<N>> orderedNodeConnections;
   private int predecessorCount;
   private int successorCount;

   private DirectedGraphConnections(Map<N, Object> var1, @CheckForNull List<DirectedGraphConnections.NodeConnection<N>> var2, int var3, int var4) {
      this.adjacentNodeValues = Preconditions.checkNotNull(var1);
      this.orderedNodeConnections = var2;
      this.predecessorCount = Graphs.checkNonNegative(var3);
      this.successorCount = Graphs.checkNonNegative(var4);
      boolean var5;
      if (var3 <= var1.size() && var4 <= var1.size()) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkState(var5);
   }

   private static boolean isPredecessor(@CheckForNull Object var0) {
      boolean var1;
      if (var0 != PRED && !(var0 instanceof DirectedGraphConnections.PredAndSucc)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean isSuccessor(@CheckForNull Object var0) {
      boolean var1;
      if (var0 != PRED && var0 != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   static <N, V> DirectedGraphConnections<N, V> of(ElementOrder<N> var0) {
      int var1 = <unrepresentable>.$SwitchMap$com$google$common$graph$ElementOrder$Type[var0.type().ordinal()];
      ArrayList var2;
      if (var1 != 1) {
         if (var1 != 2) {
            throw new AssertionError(var0.type());
         }

         var2 = new ArrayList();
      } else {
         var2 = null;
      }

      return new DirectedGraphConnections<>(new HashMap<>(4, 1.0F), var2, 0, 0);
   }

   static <N, V> DirectedGraphConnections<N, V> ofImmutable(N var0, Iterable<EndpointPair<N>> var1, Function<N, V> var2) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var2);
      HashMap var7 = new HashMap();
      ImmutableList.Builder var6 = ImmutableList.builder();
      Iterator var11 = var1.iterator();
      int var3 = 0;
      int var4 = 0;

      while (var11.hasNext()) {
         EndpointPair var8 = (EndpointPair)var11.next();
         if (var8.nodeU().equals(var0) && var8.nodeV().equals(var0)) {
            var7.put(var0, new DirectedGraphConnections.PredAndSucc(var2.apply(var0)));
            var6.add(new DirectedGraphConnections.NodeConnection.Pred<>(var0));
            var6.add(new DirectedGraphConnections.NodeConnection.Succ<>(var0));
            var3++;
         } else {
            if (var8.nodeV().equals(var0)) {
               Object var13 = var8.nodeU();
               Object var14 = var7.put(var13, PRED);
               if (var14 != null) {
                  var7.put(var13, new DirectedGraphConnections.PredAndSucc(var14));
               }

               var6.add(new DirectedGraphConnections.NodeConnection.Pred<>(var13));
               var3++;
               continue;
            }

            Preconditions.checkArgument(var8.nodeU().equals(var0));
            Object var12 = var8.nodeV();
            Object var10 = var2.apply(var12);
            Object var9 = var7.put(var12, var10);
            if (var9 != null) {
               boolean var5;
               if (var9 == PRED) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               Preconditions.checkArgument(var5);
               var7.put(var12, new DirectedGraphConnections.PredAndSucc(var10));
            }

            var6.add(new DirectedGraphConnections.NodeConnection.Succ<>(var12));
         }

         var4++;
      }

      return new DirectedGraphConnections<>(var7, var6.build(), var3, var4);
   }

   @Override
   public void addPredecessor(N var1, V var2) {
      boolean var3;
      label23: {
         Map var4 = this.adjacentNodeValues;
         var2 = PRED;
         Object var8 = var4.put(var1, var2);
         var3 = 0;
         if (var8 != null) {
            if (var8 instanceof DirectedGraphConnections.PredAndSucc) {
               this.adjacentNodeValues.put((N)var1, var8);
               break label23;
            }

            if (var8 == var2) {
               break label23;
            }

            this.adjacentNodeValues.put((N)var1, new DirectedGraphConnections.PredAndSucc(var8));
         }

         var3 = 1;
      }

      if (var3) {
         var3 = this.predecessorCount + 1;
         this.predecessorCount = var3;
         Graphs.checkPositive(var3);
         var2 = this.orderedNodeConnections;
         if (var2 != null) {
            var2.add(new DirectedGraphConnections.NodeConnection.Pred<>(var1));
         }
      }
   }

   @CheckForNull
   @Override
   public V addSuccessor(N var1, V var2) {
      Object var4;
      Object var5;
      label27: {
         Object var6 = this.adjacentNodeValues.put((N)var1, var2);
         var5 = null;
         if (var6 != null) {
            if (var6 instanceof DirectedGraphConnections.PredAndSucc) {
               this.adjacentNodeValues.put((N)var1, new DirectedGraphConnections.PredAndSucc(var2));
               var4 = ((DirectedGraphConnections.PredAndSucc)var6).successorValue;
               break label27;
            }

            var4 = var6;
            if (var6 != PRED) {
               break label27;
            }

            this.adjacentNodeValues.put((N)var1, new DirectedGraphConnections.PredAndSucc(var2));
         }

         var4 = null;
      }

      if (var4 == null) {
         int var3 = this.successorCount + 1;
         this.successorCount = var3;
         Graphs.checkPositive(var3);
         var2 = this.orderedNodeConnections;
         if (var2 != null) {
            var2.add(new DirectedGraphConnections.NodeConnection.Succ<>(var1));
         }
      }

      if (var4 == null) {
         var4 = var5;
      }

      return (V)var4;
   }

   @Override
   public Set<N> adjacentNodes() {
      return (Set<N>)(this.orderedNodeConnections == null ? Collections.unmodifiableSet(this.adjacentNodeValues.keySet()) : new AbstractSet<N>(this) {
         final DirectedGraphConnections this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            return this.this$0.adjacentNodeValues.containsKey(var1);
         }

         public UnmodifiableIterator<N> iterator() {
            return new AbstractIterator<N>(this, this.this$0.orderedNodeConnections.iterator(), new HashSet()) {
               final Iterator val$nodeConnections;
               final Set val$seenNodes;

               {
                  this.val$nodeConnections = var2;
                  this.val$seenNodes = var3;
               }

               @CheckForNull
               @Override
               protected N computeNext() {
                  while (this.val$nodeConnections.hasNext()) {
                     DirectedGraphConnections.NodeConnection var1 = (DirectedGraphConnections.NodeConnection)this.val$nodeConnections.next();
                     if (this.val$seenNodes.add(var1.node)) {
                        return var1.node;
                     }
                  }

                  return (N)this.endOfData();
               }
            };
         }

         @Override
         public int size() {
            return this.this$0.adjacentNodeValues.size();
         }
      });
   }

   @Override
   public Iterator<EndpointPair<N>> incidentEdgeIterator(N var1) {
      Preconditions.checkNotNull(var1);
      List var2 = this.orderedNodeConnections;
      if (var2 == null) {
         var1 = Iterators.concat(Iterators.transform(this.predecessors().iterator(), new Function<N, EndpointPair<N>>(this, var1) {
            final Object val$thisNode;

            {
               this.val$thisNode = var2;
            }

            public EndpointPair<N> apply(N var1) {
               return EndpointPair.ordered((N)var1, (N)this.val$thisNode);
            }
         }), Iterators.transform(this.successors().iterator(), new Function<N, EndpointPair<N>>(this, var1) {
            final Object val$thisNode;

            {
               this.val$thisNode = var2;
            }

            public EndpointPair<N> apply(N var1) {
               return EndpointPair.ordered((N)this.val$thisNode, (N)var1);
            }
         }));
      } else {
         var1 = Iterators.transform(
            var2.iterator(),
            new Function<DirectedGraphConnections.NodeConnection<N>, EndpointPair<N>>(this, var1) {
               final Object val$thisNode;

               {
                  this.val$thisNode = var2;
               }

               public EndpointPair<N> apply(DirectedGraphConnections.NodeConnection<N> var1) {
                  return var1 instanceof DirectedGraphConnections.NodeConnection.Succ
                     ? EndpointPair.ordered((N)this.val$thisNode, var1.node)
                     : EndpointPair.ordered(var1.node, (N)this.val$thisNode);
               }
            }
         );
      }

      return new AbstractIterator<EndpointPair<N>>(this, var1, new AtomicBoolean(false)) {
         final AtomicBoolean val$alreadySeenSelfLoop;
         final Iterator val$resultWithDoubleSelfLoop;

         {
            this.val$resultWithDoubleSelfLoop = var2;
            this.val$alreadySeenSelfLoop = var3;
         }

         @CheckForNull
         protected EndpointPair<N> computeNext() {
            while (this.val$resultWithDoubleSelfLoop.hasNext()) {
               EndpointPair var1 = (EndpointPair)this.val$resultWithDoubleSelfLoop.next();
               if (!var1.nodeU().equals(var1.nodeV()) || !this.val$alreadySeenSelfLoop.getAndSet(true)) {
                  return var1;
               }
            }

            return this.endOfData();
         }
      };
   }

   @Override
   public Set<N> predecessors() {
      return new AbstractSet<N>(this) {
         final DirectedGraphConnections this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            return DirectedGraphConnections.isPredecessor(this.this$0.adjacentNodeValues.get(var1));
         }

         public UnmodifiableIterator<N> iterator() {
            return this.this$0.orderedNodeConnections == null ? new AbstractIterator<N>(this, this.this$0.adjacentNodeValues.entrySet().iterator()) {
               final Iterator val$entries;

               {
                  this.val$entries = var2;
               }

               @CheckForNull
               @Override
               protected N computeNext() {
                  while (this.val$entries.hasNext()) {
                     Entry var1 = (Entry)this.val$entries.next();
                     if (DirectedGraphConnections.isPredecessor(var1.getValue())) {
                        return (N)var1.getKey();
                     }
                  }

                  return (N)this.endOfData();
               }
            } : new AbstractIterator<N>(this, this.this$0.orderedNodeConnections.iterator()) {
               final Iterator val$nodeConnections;

               {
                  this.val$nodeConnections = var2;
               }

               @CheckForNull
               @Override
               protected N computeNext() {
                  while (this.val$nodeConnections.hasNext()) {
                     DirectedGraphConnections.NodeConnection var1 = (DirectedGraphConnections.NodeConnection)this.val$nodeConnections.next();
                     if (var1 instanceof DirectedGraphConnections.NodeConnection.Pred) {
                        return var1.node;
                     }
                  }

                  return (N)this.endOfData();
               }
            };
         }

         @Override
         public int size() {
            return this.this$0.predecessorCount;
         }
      };
   }

   @Override
   public void removePredecessor(N var1) {
      boolean var2;
      label21: {
         Preconditions.checkNotNull(var1);
         Object var3 = this.adjacentNodeValues.get(var1);
         if (var3 == PRED) {
            this.adjacentNodeValues.remove(var1);
         } else {
            if (!(var3 instanceof DirectedGraphConnections.PredAndSucc)) {
               var2 = 0;
               break label21;
            }

            this.adjacentNodeValues.put((N)var1, ((DirectedGraphConnections.PredAndSucc)var3).successorValue);
         }

         var2 = 1;
      }

      if (var2) {
         var2 = this.predecessorCount - 1;
         this.predecessorCount = var2;
         Graphs.checkNonNegative(var2);
         List var5 = this.orderedNodeConnections;
         if (var5 != null) {
            var5.remove(new DirectedGraphConnections.NodeConnection.Pred<>(var1));
         }
      }
   }

   @CheckForNull
   @Override
   public V removeSuccessor(Object var1) {
      Object var3;
      Object var4;
      label27: {
         Preconditions.checkNotNull(var1);
         var3 = this.adjacentNodeValues.get(var1);
         var4 = null;
         if (var3 != null) {
            Object var5 = PRED;
            if (var3 != var5) {
               if (var3 instanceof DirectedGraphConnections.PredAndSucc) {
                  this.adjacentNodeValues.put((N)var1, var5);
                  var3 = ((DirectedGraphConnections.PredAndSucc)var3).successorValue;
               } else {
                  this.adjacentNodeValues.remove(var1);
               }
               break label27;
            }
         }

         var3 = null;
      }

      if (var3 != null) {
         int var2 = this.successorCount - 1;
         this.successorCount = var2;
         Graphs.checkNonNegative(var2);
         List var7 = this.orderedNodeConnections;
         if (var7 != null) {
            var7.remove(new DirectedGraphConnections.NodeConnection.Succ<>(var1));
         }
      }

      if (var3 == null) {
         var1 = var4;
      } else {
         var1 = var3;
      }

      return (V)var1;
   }

   @Override
   public Set<N> successors() {
      return new AbstractSet<N>(this) {
         final DirectedGraphConnections this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public boolean contains(@CheckForNull Object var1) {
            return DirectedGraphConnections.isSuccessor(this.this$0.adjacentNodeValues.get(var1));
         }

         public UnmodifiableIterator<N> iterator() {
            return this.this$0.orderedNodeConnections == null ? new AbstractIterator<N>(this, this.this$0.adjacentNodeValues.entrySet().iterator()) {
               final Iterator val$entries;

               {
                  this.val$entries = var2;
               }

               @CheckForNull
               @Override
               protected N computeNext() {
                  while (this.val$entries.hasNext()) {
                     Entry var1 = (Entry)this.val$entries.next();
                     if (DirectedGraphConnections.isSuccessor(var1.getValue())) {
                        return (N)var1.getKey();
                     }
                  }

                  return (N)this.endOfData();
               }
            } : new AbstractIterator<N>(this, this.this$0.orderedNodeConnections.iterator()) {
               final Iterator val$nodeConnections;

               {
                  this.val$nodeConnections = var2;
               }

               @CheckForNull
               @Override
               protected N computeNext() {
                  while (this.val$nodeConnections.hasNext()) {
                     DirectedGraphConnections.NodeConnection var1 = (DirectedGraphConnections.NodeConnection)this.val$nodeConnections.next();
                     if (var1 instanceof DirectedGraphConnections.NodeConnection.Succ) {
                        return var1.node;
                     }
                  }

                  return (N)this.endOfData();
               }
            };
         }

         @Override
         public int size() {
            return this.this$0.successorCount;
         }
      };
   }

   @CheckForNull
   @Override
   public V value(N var1) {
      Preconditions.checkNotNull(var1);
      Object var2 = this.adjacentNodeValues.get(var1);
      if (var2 == PRED) {
         return null;
      } else {
         var1 = var2;
         if (var2 instanceof DirectedGraphConnections.PredAndSucc) {
            var1 = ((DirectedGraphConnections.PredAndSucc)var2).successorValue;
         }

         return (V)var1;
      }
   }

   private abstract static class NodeConnection<N> {
      final N node;

      NodeConnection(N var1) {
         this.node = Preconditions.checkNotNull((N)var1);
      }

      static final class Pred<N> extends DirectedGraphConnections.NodeConnection<N> {
         Pred(N var1) {
            super((N)var1);
         }

         @Override
         public boolean equals(@CheckForNull Object var1) {
            return var1 instanceof DirectedGraphConnections.NodeConnection.Pred
               ? this.node.equals(((DirectedGraphConnections.NodeConnection.Pred)var1).node)
               : false;
         }

         @Override
         public int hashCode() {
            return DirectedGraphConnections.NodeConnection.Pred.class.hashCode() + this.node.hashCode();
         }
      }

      static final class Succ<N> extends DirectedGraphConnections.NodeConnection<N> {
         Succ(N var1) {
            super((N)var1);
         }

         @Override
         public boolean equals(@CheckForNull Object var1) {
            return var1 instanceof DirectedGraphConnections.NodeConnection.Succ
               ? this.node.equals(((DirectedGraphConnections.NodeConnection.Succ)var1).node)
               : false;
         }

         @Override
         public int hashCode() {
            return DirectedGraphConnections.NodeConnection.Succ.class.hashCode() + this.node.hashCode();
         }
      }
   }

   private static final class PredAndSucc {
      private final Object successorValue;

      PredAndSucc(Object var1) {
         this.successorValue = var1;
      }
   }
}
