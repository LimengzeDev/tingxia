package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Node;
import java.util.ArrayList;

abstract class ValueProvider {
   public abstract ValueProvider getImmediateChild(ChildKey var1);

   public abstract Node node();

   public static class DeferredValueProvider extends ValueProvider {
      private final Path path;
      private final SyncTree syncTree;

      DeferredValueProvider(SyncTree var1, Path var2) {
         this.syncTree = var1;
         this.path = var2;
      }

      @Override
      public ValueProvider getImmediateChild(ChildKey var1) {
         Path var2 = this.path.child(var1);
         return new ValueProvider.DeferredValueProvider(this.syncTree, var2);
      }

      @Override
      public Node node() {
         return this.syncTree.calcCompleteEventCache(this.path, new ArrayList<>());
      }
   }

   public static class ExistingValueProvider extends ValueProvider {
      private final Node node;

      ExistingValueProvider(Node var1) {
         this.node = var1;
      }

      @Override
      public ValueProvider getImmediateChild(ChildKey var1) {
         return new ValueProvider.ExistingValueProvider(this.node.getImmediateChild(var1));
      }

      @Override
      public Node node() {
         return this.node;
      }
   }
}
