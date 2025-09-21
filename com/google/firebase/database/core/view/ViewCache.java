package com.google.firebase.database.core.view;

import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;

public class ViewCache {
   private final CacheNode eventSnap;
   private final CacheNode serverSnap;

   public ViewCache(CacheNode var1, CacheNode var2) {
      this.eventSnap = var1;
      this.serverSnap = var2;
   }

   public Node getCompleteEventSnap() {
      Node var1;
      if (this.eventSnap.isFullyInitialized()) {
         var1 = this.eventSnap.getNode();
      } else {
         var1 = null;
      }

      return var1;
   }

   public Node getCompleteServerSnap() {
      Node var1;
      if (this.serverSnap.isFullyInitialized()) {
         var1 = this.serverSnap.getNode();
      } else {
         var1 = null;
      }

      return var1;
   }

   public CacheNode getEventCache() {
      return this.eventSnap;
   }

   public CacheNode getServerCache() {
      return this.serverSnap;
   }

   public ViewCache updateEventSnap(IndexedNode var1, boolean var2, boolean var3) {
      return new ViewCache(new CacheNode(var1, var2, var3), this.serverSnap);
   }

   public ViewCache updateServerSnap(IndexedNode var1, boolean var2, boolean var3) {
      return new ViewCache(this.eventSnap, new CacheNode(var1, var2, var3));
   }
}
