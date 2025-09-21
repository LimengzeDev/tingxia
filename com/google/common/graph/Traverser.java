package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableSet;
import com.google.errorprone.annotations.DoNotMock;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
@DoNotMock("Call forGraph or forTree, passing a lambda or a Graph with the desired edges (built with GraphBuilder)")
public abstract class Traverser<N> {
   private final SuccessorsFunction<N> successorFunction;

   private Traverser(SuccessorsFunction<N> var1) {
      this.successorFunction = Preconditions.checkNotNull(var1);
   }

   public static <N> Traverser<N> forGraph(SuccessorsFunction<N> var0) {
      return new Traverser<N>(var0, var0) {
         final SuccessorsFunction val$graph;

         {
            this.val$graph = var2;
         }

         @Override
         Traverser.Traversal<N> newTraversal() {
            return Traverser.Traversal.inGraph(this.val$graph);
         }
      };
   }

   public static <N> Traverser<N> forTree(SuccessorsFunction<N> var0) {
      if (var0 instanceof BaseGraph) {
         Preconditions.checkArgument(((BaseGraph)var0).isDirected(), "Undirected graphs can never be trees.");
      }

      if (var0 instanceof Network) {
         Preconditions.checkArgument(((Network)var0).isDirected(), "Undirected networks can never be trees.");
      }

      return new Traverser<N>(var0, var0) {
         final SuccessorsFunction val$tree;

         {
            this.val$tree = var2;
         }

         @Override
         Traverser.Traversal<N> newTraversal() {
            return Traverser.Traversal.inTree(this.val$tree);
         }
      };
   }

   private ImmutableSet<N> validate(Iterable<? extends N> var1) {
      ImmutableSet var4 = ImmutableSet.copyOf(var1);

      for (Object var2 : var4) {
         this.successorFunction.successors((N)var2);
      }

      return var4;
   }

   public final Iterable<N> breadthFirst(Iterable<? extends N> var1) {
      return new Iterable<N>(this, this.validate(var1)) {
         final Traverser this$0;
         final ImmutableSet val$validated;

         {
            this.this$0 = var1;
            this.val$validated = var2;
         }

         @Override
         public Iterator<N> iterator() {
            return this.this$0.newTraversal().breadthFirst(this.val$validated.iterator());
         }
      };
   }

   public final Iterable<N> breadthFirst(N var1) {
      return this.breadthFirst(ImmutableSet.of((N)var1));
   }

   public final Iterable<N> depthFirstPostOrder(Iterable<? extends N> var1) {
      return new Iterable<N>(this, this.validate(var1)) {
         final Traverser this$0;
         final ImmutableSet val$validated;

         {
            this.this$0 = var1;
            this.val$validated = var2;
         }

         @Override
         public Iterator<N> iterator() {
            return this.this$0.newTraversal().postOrder(this.val$validated.iterator());
         }
      };
   }

   public final Iterable<N> depthFirstPostOrder(N var1) {
      return this.depthFirstPostOrder(ImmutableSet.of((N)var1));
   }

   public final Iterable<N> depthFirstPreOrder(Iterable<? extends N> var1) {
      return new Iterable<N>(this, this.validate(var1)) {
         final Traverser this$0;
         final ImmutableSet val$validated;

         {
            this.this$0 = var1;
            this.val$validated = var2;
         }

         @Override
         public Iterator<N> iterator() {
            return this.this$0.newTraversal().preOrder(this.val$validated.iterator());
         }
      };
   }

   public final Iterable<N> depthFirstPreOrder(N var1) {
      return this.depthFirstPreOrder(ImmutableSet.of((N)var1));
   }

   abstract Traverser.Traversal<N> newTraversal();

   private static enum InsertionOrder {
      BACK {
         @Override
         <T> void insertInto(Deque<T> var1, T var2) {
            var1.addLast(var2);
         }
      },
      FRONT {
         @Override
         <T> void insertInto(Deque<T> var1, T var2) {
            var1.addFirst(var2);
         }
      };
      private static final Traverser.InsertionOrder[] $VALUES = $values();

      private InsertionOrder() {
      }

      abstract <T> void insertInto(Deque<T> var1, T var2);
   }

   private abstract static class Traversal<N> {
      final SuccessorsFunction<N> successorFunction;

      Traversal(SuccessorsFunction<N> var1) {
         this.successorFunction = var1;
      }

      static <N> Traverser.Traversal<N> inGraph(SuccessorsFunction<N> var0) {
         return new Traverser.Traversal<N>(var0, new HashSet()) {
            final Set val$visited;

            {
               this.val$visited = var2;
            }

            @CheckForNull
            @Override
            N visitNext(Deque<Iterator<? extends N>> var1) {
               Iterator var2 = (Iterator)var1.getFirst();

               while (var2.hasNext()) {
                  Object var3 = var2.next();
                  Objects.requireNonNull(var3);
                  if (this.val$visited.add(var3)) {
                     return (N)var3;
                  }
               }

               var1.removeFirst();
               return null;
            }
         };
      }

      static <N> Traverser.Traversal<N> inTree(SuccessorsFunction<N> var0) {
         return new Traverser.Traversal<N>(var0) {
            @CheckForNull
            @Override
            N visitNext(Deque<Iterator<? extends N>> var1) {
               Iterator var2 = (Iterator)var1.getFirst();
               if (var2.hasNext()) {
                  return Preconditions.checkNotNull((N)var2.next());
               } else {
                  var1.removeFirst();
                  return null;
               }
            }
         };
      }

      private Iterator<N> topDown(Iterator<? extends N> var1, Traverser.InsertionOrder var2) {
         ArrayDeque var3 = new ArrayDeque();
         var3.add(var1);
         return new AbstractIterator<N>(this, var3, var2) {
            final Traverser.Traversal this$0;
            final Deque val$horizon;
            final Traverser.InsertionOrder val$order;

            {
               this.this$0 = var1;
               this.val$horizon = var2;
               this.val$order = var3;
            }

            @CheckForNull
            @Override
            protected N computeNext() {
               do {
                  Object var2 = this.this$0.visitNext(this.val$horizon);
                  if (var2 != null) {
                     Iterator var1 = this.this$0.successorFunction.successors((N)var2).iterator();
                     if (var1.hasNext()) {
                        this.val$order.insertInto(this.val$horizon, var1);
                     }

                     return (N)var2;
                  }
               } while (!this.val$horizon.isEmpty());

               return (N)this.endOfData();
            }
         };
      }

      final Iterator<N> breadthFirst(Iterator<? extends N> var1) {
         return this.topDown(var1, Traverser.InsertionOrder.BACK);
      }

      final Iterator<N> postOrder(Iterator<? extends N> var1) {
         ArrayDeque var2 = new ArrayDeque();
         ArrayDeque var3 = new ArrayDeque();
         var3.add(var1);
         return new AbstractIterator<N>(this, var3, var2) {
            final Traverser.Traversal this$0;
            final Deque val$ancestorStack;
            final Deque val$horizon;

            {
               this.this$0 = var1;
               this.val$horizon = var2;
               this.val$ancestorStack = var3;
            }

            @CheckForNull
            @Override
            protected N computeNext() {
               while (true) {
                  Object var1 = this.this$0.visitNext(this.val$horizon);
                  if (var1 == null) {
                     if (!this.val$ancestorStack.isEmpty()) {
                        return (N)this.val$ancestorStack.pop();
                     }

                     return (N)this.endOfData();
                  }

                  Iterator var2 = this.this$0.successorFunction.successors((N)var1).iterator();
                  if (!var2.hasNext()) {
                     return (N)var1;
                  }

                  this.val$horizon.addFirst(var2);
                  this.val$ancestorStack.push(var1);
               }
            }
         };
      }

      final Iterator<N> preOrder(Iterator<? extends N> var1) {
         return this.topDown(var1, Traverser.InsertionOrder.FRONT);
      }

      @CheckForNull
      abstract N visitNext(Deque<Iterator<? extends N>> var1);
   }
}
