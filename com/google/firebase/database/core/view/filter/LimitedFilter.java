package com.google.firebase.database.core.view.filter;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.QueryParams;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.PriorityUtilities;
import java.util.Iterator;

public class LimitedFilter implements NodeFilter {
   private final Index index;
   private final int limit;
   private final RangedFilter rangedFilter;
   private final boolean reverse;

   public LimitedFilter(QueryParams var1) {
      this.rangedFilter = new RangedFilter(var1);
      this.index = var1.getIndex();
      this.limit = var1.getLimit();
      this.reverse = var1.isViewFromLeft() ^ true;
   }

   private IndexedNode fullLimitUpdateChild(IndexedNode var1, ChildKey var2, Node var3, NodeFilter.CompleteChildSource var4, ChildChangeAccumulator var5) {
      int var6 = var1.getNode().getChildCount();
      int var8 = this.limit;
      boolean var7 = false;
      boolean var9;
      if (var6 == var8) {
         var9 = true;
      } else {
         var9 = false;
      }

      Utilities.hardAssert(var9);
      NamedNode var11 = new NamedNode(var2, var3);
      NamedNode var10;
      if (this.reverse) {
         var10 = var1.getFirstChild();
      } else {
         var10 = var1.getLastChild();
      }

      var9 = this.rangedFilter.matches(var11);
      if (!var1.getNode().hasChild(var2)) {
         if (var3.isEmpty()) {
            return var1;
         } else {
            IndexedNode var15 = var1;
            if (var9) {
               var15 = var1;
               if (this.index.compare(var10, var11, this.reverse) >= 0) {
                  if (var5 != null) {
                     var5.trackChildChange(Change.childRemovedChange(var10.getName(), var10.getNode()));
                     var5.trackChildChange(Change.childAddedChange(var2, var3));
                  }

                  var15 = var1.updateChild(var2, var3).updateChild(var10.getName(), EmptyNode.Empty());
               }
            }

            return var15;
         }
      } else {
         Node var12 = var1.getNode().getImmediateChild(var2);
         var10 = var4.getChildAfterChild(this.index, var10, this.reverse);

         while (var10 != null && (var10.getName().equals(var2) || var1.getNode().hasChild(var10.getName()))) {
            var10 = var4.getChildAfterChild(this.index, var10, this.reverse);
         }

         if (var10 == null) {
            var6 = 1;
         } else {
            var6 = this.index.compare(var10, var11, this.reverse);
         }

         boolean var17;
         if (var9 && !var3.isEmpty() && var6 >= 0) {
            var17 = true;
         } else {
            var17 = false;
         }

         if (var17) {
            if (var5 != null) {
               var5.trackChildChange(Change.childChangedChange(var2, var3, var12));
            }

            return var1.updateChild(var2, var3);
         } else {
            if (var5 != null) {
               var5.trackChildChange(Change.childRemovedChange(var2, var12));
            }

            IndexedNode var14 = var1.updateChild(var2, EmptyNode.Empty());
            var17 = var7;
            if (var10 != null) {
               var17 = var7;
               if (this.rangedFilter.matches(var10)) {
                  var17 = true;
               }
            }

            var1 = var14;
            if (var17) {
               if (var5 != null) {
                  var5.trackChildChange(Change.childAddedChange(var10.getName(), var10.getNode()));
               }

               var1 = var14.updateChild(var10.getName(), var10.getNode());
            }

            return var1;
         }
      }
   }

   @Override
   public boolean filtersNodes() {
      return true;
   }

   @Override
   public Index getIndex() {
      return this.index;
   }

   @Override
   public NodeFilter getIndexedFilter() {
      return this.rangedFilter.getIndexedFilter();
   }

   @Override
   public IndexedNode updateChild(IndexedNode var1, ChildKey var2, Node var3, Path var4, NodeFilter.CompleteChildSource var5, ChildChangeAccumulator var6) {
      Object var7 = var3;
      if (!this.rangedFilter.matches(new NamedNode(var2, var3))) {
         var7 = EmptyNode.Empty();
      }

      if (var1.getNode().getImmediateChild(var2).equals(var7)) {
         return var1;
      } else {
         return var1.getNode().getChildCount() < this.limit
            ? this.rangedFilter.getIndexedFilter().updateChild(var1, var2, (Node)var7, var4, var5, var6)
            : this.fullLimitUpdateChild(var1, var2, (Node)var7, var5, var6);
      }
   }

   @Override
   public IndexedNode updateFullNode(IndexedNode var1, IndexedNode var2, ChildChangeAccumulator var3) {
      IndexedNode var11;
      if (!var2.getNode().isLeafNode() && !var2.getNode().isEmpty()) {
         var11 = var2.updatePriority(PriorityUtilities.NullPriority());
         byte var4;
         Iterator var8;
         NamedNode var9;
         NamedNode var10;
         if (this.reverse) {
            var8 = var2.reverseIterator();
            var9 = this.rangedFilter.getEndPost();
            var10 = this.rangedFilter.getStartPost();
            var4 = -1;
         } else {
            var8 = var2.iterator();
            var9 = this.rangedFilter.getStartPost();
            var10 = this.rangedFilter.getEndPost();
            var4 = 1;
         }

         boolean var7 = false;
         int var5 = 0;
         var2 = var11;

         while (true) {
            var11 = var2;
            if (!var8.hasNext()) {
               break;
            }

            NamedNode var15 = (NamedNode)var8.next();
            boolean var6 = var7;
            if (!var7) {
               var6 = var7;
               if (this.index.compare(var9, var15) * var4 <= 0) {
                  var6 = true;
               }
            }

            if (var6 && var5 < this.limit && this.index.compare(var15, var10) * var4 <= 0) {
               var7 = true;
            } else {
               var7 = false;
            }

            if (var7) {
               var5++;
               var7 = var6;
            } else {
               var2 = var2.updateChild(var15.getName(), EmptyNode.Empty());
               var7 = var6;
            }
         }
      } else {
         var11 = IndexedNode.from(EmptyNode.Empty(), this.index);
      }

      return this.rangedFilter.getIndexedFilter().updateFullNode(var1, var11, var3);
   }

   @Override
   public IndexedNode updatePriority(IndexedNode var1, Node var2) {
      return var1;
   }
}
