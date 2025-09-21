package com.google.firebase.database.core.view;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;

public class CacheNode {
   private final boolean filtered;
   private final boolean fullyInitialized;
   private final IndexedNode indexedNode;

   public CacheNode(IndexedNode var1, boolean var2, boolean var3) {
      this.indexedNode = var1;
      this.fullyInitialized = var2;
      this.filtered = var3;
   }

   public IndexedNode getIndexedNode() {
      return this.indexedNode;
   }

   public Node getNode() {
      return this.indexedNode.getNode();
   }

   public boolean isCompleteForChild(ChildKey var1) {
      boolean var2;
      if ((!this.isFullyInitialized() || this.filtered) && !this.indexedNode.getNode().hasChild(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public boolean isCompleteForPath(Path var1) {
      if (!var1.isEmpty()) {
         return this.isCompleteForChild(var1.getFront());
      } else {
         boolean var2;
         if (this.isFullyInitialized() && !this.filtered) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   public boolean isFiltered() {
      return this.filtered;
   }

   public boolean isFullyInitialized() {
      return this.fullyInitialized;
   }
}
