package com.google.firebase.database.core.persistence;

import com.google.firebase.database.collection.ImmutableSortedMap;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.ImmutableTree;
import com.google.firebase.database.core.utilities.Predicate;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.Iterator;
import java.util.Set;

public class PruneForest {
   private static final Predicate<Boolean> KEEP_PREDICATE = new Predicate<Boolean>() {
      public boolean evaluate(Boolean var1) {
         return var1 ^ true;
      }
   };
   private static final ImmutableTree<Boolean> KEEP_TREE = new ImmutableTree<>(false);
   private static final Predicate<Boolean> PRUNE_PREDICATE = new Predicate<Boolean>() {
      public boolean evaluate(Boolean var1) {
         return var1;
      }
   };
   private static final ImmutableTree<Boolean> PRUNE_TREE = new ImmutableTree<>(true);
   private final ImmutableTree<Boolean> pruneForest;

   public PruneForest() {
      this.pruneForest = ImmutableTree.emptyInstance();
   }

   private PruneForest(ImmutableTree<Boolean> var1) {
      this.pruneForest = var1;
   }

   private PruneForest doAll(Path var1, Set<ChildKey> var2, ImmutableTree<Boolean> var3) {
      ImmutableTree var5 = this.pruneForest.subtree(var1);
      ImmutableSortedMap var4 = var5.getChildren();
      Iterator var6 = var2.iterator();
      ImmutableSortedMap var7 = var4;

      while (var6.hasNext()) {
         var7 = var7.insert((ChildKey)var6.next(), var3);
      }

      return new PruneForest(this.pruneForest.setTree(var1, new ImmutableTree<>((Boolean)var5.getValue(), var7)));
   }

   public boolean affectsPath(Path var1) {
      boolean var2;
      if (this.pruneForest.rootMostValue(var1) == null && this.pruneForest.subtree(var1).isEmpty()) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public PruneForest child(Path var1) {
      return var1.isEmpty() ? this : this.child(var1.getFront()).child(var1.popFront());
   }

   public PruneForest child(ChildKey var1) {
      ImmutableTree var2 = this.pruneForest.getChild(var1);
      ImmutableTree var3;
      if (var2 == null) {
         var3 = new ImmutableTree<>(this.pruneForest.getValue());
      } else {
         var3 = var2;
         if (var2.getValue() == null) {
            var3 = var2;
            if (this.pruneForest.getValue() != null) {
               var3 = var2.set(Path.getEmptyPath(), this.pruneForest.getValue());
            }
         }
      }

      return new PruneForest(var3);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof PruneForest)) {
         return false;
      } else {
         var1 = var1;
         return this.pruneForest.equals(var1.pruneForest);
      }
   }

   public <T> T foldKeptNodes(T var1, ImmutableTree.TreeVisitor<Void, T> var2) {
      return this.pruneForest.fold((T)var1, new ImmutableTree.TreeVisitor<Boolean, T>(this, var2) {
         final PruneForest this$0;
         final ImmutableTree.TreeVisitor val$treeVisitor;

         {
            this.this$0 = var1;
            this.val$treeVisitor = var2;
         }

         public T onNodeValue(Path var1, Boolean var2, T var3) {
            return (T)(!var2 ? this.val$treeVisitor.onNodeValue(var1, null, var3) : var3);
         }
      });
   }

   @Override
   public int hashCode() {
      return this.pruneForest.hashCode();
   }

   public PruneForest keep(Path var1) {
      return this.pruneForest.rootMostValueMatching(var1, KEEP_PREDICATE) != null ? this : new PruneForest(this.pruneForest.setTree(var1, KEEP_TREE));
   }

   public PruneForest keepAll(Path var1, Set<ChildKey> var2) {
      return this.pruneForest.rootMostValueMatching(var1, KEEP_PREDICATE) != null ? this : this.doAll(var1, var2, KEEP_TREE);
   }

   public PruneForest prune(Path var1) {
      if (this.pruneForest.rootMostValueMatching(var1, KEEP_PREDICATE) == null) {
         return this.pruneForest.rootMostValueMatching(var1, PRUNE_PREDICATE) != null ? this : new PruneForest(this.pruneForest.setTree(var1, PRUNE_TREE));
      } else {
         throw new IllegalArgumentException("Can't prune path that was kept previously!");
      }
   }

   public PruneForest pruneAll(Path var1, Set<ChildKey> var2) {
      if (this.pruneForest.rootMostValueMatching(var1, KEEP_PREDICATE) == null) {
         return this.pruneForest.rootMostValueMatching(var1, PRUNE_PREDICATE) != null ? this : this.doAll(var1, var2, PRUNE_TREE);
      } else {
         throw new IllegalArgumentException("Can't prune path that was kept previously!");
      }
   }

   public boolean prunesAnything() {
      return this.pruneForest.containsMatchingValue(PRUNE_PREDICATE);
   }

   public boolean shouldKeep(Path var1) {
      Boolean var3 = this.pruneForest.leafMostValue(var1);
      boolean var2;
      if (var3 != null && !var3) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean shouldPruneUnkeptDescendants(Path var1) {
      Boolean var3 = this.pruneForest.leafMostValue(var1);
      boolean var2;
      if (var3 != null && var3) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("{PruneForest:");
      var1.append(this.pruneForest.toString());
      var1.append("}");
      return var1.toString();
   }
}
