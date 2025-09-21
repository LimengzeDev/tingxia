package kotlin.reflect.jvm.internal.impl.utils;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.jvm.functions.Function1;

public class DFS {
   public static <N, R> R dfs(Collection<N> var0, DFS.Neighbors<N> var1, DFS.NodeHandler<N, R> var2) {
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      if (var2 == null) {
         $$$reportNull$$$0(6);
      }

      return dfs(var0, var1, new DFS.VisitedWithSet<>(), var2);
   }

   public static <N, R> R dfs(Collection<N> var0, DFS.Neighbors<N> var1, DFS.Visited<N> var2, DFS.NodeHandler<N, R> var3) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var2 == null) {
         $$$reportNull$$$0(2);
      }

      if (var3 == null) {
         $$$reportNull$$$0(3);
      }

      Iterator var4 = var0.iterator();

      while (var4.hasNext()) {
         doDfs(var4.next(), var1, var2, var3);
      }

      return (R)var3.result();
   }

   public static <N> void doDfs(N var0, DFS.Neighbors<N> var1, DFS.Visited<N> var2, DFS.NodeHandler<N, ?> var3) {
      if (var0 == null) {
         $$$reportNull$$$0(22);
      }

      if (var1 == null) {
         $$$reportNull$$$0(23);
      }

      if (var2 == null) {
         $$$reportNull$$$0(24);
      }

      if (var3 == null) {
         $$$reportNull$$$0(25);
      }

      if (var2.checkAndMarkVisited(var0)) {
         if (var3.beforeChildren(var0)) {
            Iterator var4 = var1.getNeighbors(var0).iterator();

            while (var4.hasNext()) {
               doDfs(var4.next(), var1, var2, var3);
            }

            var3.afterChildren(var0);
         }
      }
   }

   public static <N> Boolean ifAny(Collection<N> var0, DFS.Neighbors<N> var1, Function1<N, Boolean> var2) {
      if (var0 == null) {
         $$$reportNull$$$0(7);
      }

      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      if (var2 == null) {
         $$$reportNull$$$0(9);
      }

      return dfs(var0, var1, new DFS.AbstractNodeHandler<N, Boolean>(var2, new boolean[1]) {
         final Function1 val$predicate;
         final boolean[] val$result;

         {
            this.val$predicate = var1;
            this.val$result = var2;
         }

         @Override
         public boolean beforeChildren(N var1) {
            if ((Boolean)this.val$predicate.invoke(var1)) {
               this.val$result[0] = true;
            }

            return this.val$result[0] ^ true;
         }

         public Boolean result() {
            return this.val$result[0];
         }
      });
   }

   public abstract static class AbstractNodeHandler<N, R> implements DFS.NodeHandler<N, R> {
      @Override
      public void afterChildren(N var1) {
      }

      @Override
      public boolean beforeChildren(N var1) {
         return true;
      }
   }

   public abstract static class CollectingNodeHandler<N, R, C extends Iterable<R>> extends DFS.AbstractNodeHandler<N, C> {
      protected final C result;

      protected CollectingNodeHandler(C var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         super();
         this.result = (C)var1;
      }

      public C result() {
         Iterable var1 = this.result;
         if (var1 == null) {
            $$$reportNull$$$0(1);
         }

         return (C)var1;
      }
   }

   public interface Neighbors<N> {
      Iterable<? extends N> getNeighbors(N var1);
   }

   public interface NodeHandler<N, R> {
      void afterChildren(N var1);

      boolean beforeChildren(N var1);

      R result();
   }

   public abstract static class NodeHandlerWithListResult<N, R> extends DFS.CollectingNodeHandler<N, R, LinkedList<R>> {
      protected NodeHandlerWithListResult() {
         super(new LinkedList<>());
      }
   }

   public interface Visited<N> {
      boolean checkAndMarkVisited(N var1);
   }

   public static class VisitedWithSet<N> implements DFS.Visited<N> {
      private final Set<N> visited;

      public VisitedWithSet() {
         this(new HashSet<>());
      }

      public VisitedWithSet(Set<N> var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         super();
         this.visited = var1;
      }

      @Override
      public boolean checkAndMarkVisited(N var1) {
         return this.visited.add((N)var1);
      }
   }
}
