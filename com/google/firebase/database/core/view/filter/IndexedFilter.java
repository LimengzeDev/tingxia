package com.google.firebase.database.core.view.filter;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;

public class IndexedFilter implements NodeFilter {
   private final Index index;

   public IndexedFilter(Index var1) {
      this.index = var1;
   }

   @Override
   public boolean filtersNodes() {
      return false;
   }

   @Override
   public Index getIndex() {
      return this.index;
   }

   @Override
   public NodeFilter getIndexedFilter() {
      return this;
   }

   @Override
   public IndexedNode updateChild(IndexedNode var1, ChildKey var2, Node var3, Path var4, NodeFilter.CompleteChildSource var5, ChildChangeAccumulator var6) {
      Utilities.hardAssert(var1.hasIndex(this.index), "The index must match the filter");
      Node var8 = var1.getNode();
      Node var7 = var8.getImmediateChild(var2);
      if (var7.getChild(var4).equals(var3.getChild(var4)) && var7.isEmpty() == var3.isEmpty()) {
         return var1;
      } else {
         if (var6 != null) {
            if (var3.isEmpty()) {
               if (var8.hasChild(var2)) {
                  var6.trackChildChange(Change.childRemovedChange(var2, var7));
               } else {
                  Utilities.hardAssert(var8.isLeafNode(), "A child remove without an old child only makes sense on a leaf node");
               }
            } else if (var7.isEmpty()) {
               var6.trackChildChange(Change.childAddedChange(var2, var3));
            } else {
               var6.trackChildChange(Change.childChangedChange(var2, var3, var7));
            }
         }

         return var8.isLeafNode() && var3.isEmpty() ? var1 : var1.updateChild(var2, var3);
      }
   }

   @Override
   public IndexedNode updateFullNode(IndexedNode var1, IndexedNode var2, ChildChangeAccumulator var3) {
      Utilities.hardAssert(var2.hasIndex(this.index), "Can't use IndexedNode that doesn't have filter's index");
      if (var3 != null) {
         for (NamedNode var5 : var1.getNode()) {
            if (!var2.getNode().hasChild(var5.getName())) {
               var3.trackChildChange(Change.childRemovedChange(var5.getName(), var5.getNode()));
            }
         }

         if (!var2.getNode().isLeafNode()) {
            for (NamedNode var7 : var2.getNode()) {
               if (var1.getNode().hasChild(var7.getName())) {
                  Node var6 = var1.getNode().getImmediateChild(var7.getName());
                  if (!var6.equals(var7.getNode())) {
                     var3.trackChildChange(Change.childChangedChange(var7.getName(), var7.getNode(), var6));
                  }
               } else {
                  var3.trackChildChange(Change.childAddedChange(var7.getName(), var7.getNode()));
               }
            }
         }
      }

      return var2;
   }

   @Override
   public IndexedNode updatePriority(IndexedNode var1, Node var2) {
      return var1.getNode().isEmpty() ? var1 : var1.updatePriority(var2);
   }
}
