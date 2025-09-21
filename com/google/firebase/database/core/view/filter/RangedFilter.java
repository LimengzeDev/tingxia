package com.google.firebase.database.core.view.filter;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.view.QueryParams;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import com.google.firebase.database.snapshot.PriorityUtilities;
import java.util.Iterator;

public class RangedFilter implements NodeFilter {
   private final NamedNode endPost;
   private final Index index;
   private final IndexedFilter indexedFilter;
   private final NamedNode startPost;

   public RangedFilter(QueryParams var1) {
      this.indexedFilter = new IndexedFilter(var1.getIndex());
      this.index = var1.getIndex();
      this.startPost = getStartPost(var1);
      this.endPost = getEndPost(var1);
   }

   private static NamedNode getEndPost(QueryParams var0) {
      if (var0.hasEnd()) {
         ChildKey var1 = var0.getIndexEndName();
         return var0.getIndex().makePost(var1, var0.getIndexEndValue());
      } else {
         return var0.getIndex().maxPost();
      }
   }

   private static NamedNode getStartPost(QueryParams var0) {
      if (var0.hasStart()) {
         ChildKey var1 = var0.getIndexStartName();
         return var0.getIndex().makePost(var1, var0.getIndexStartValue());
      } else {
         return var0.getIndex().minPost();
      }
   }

   @Override
   public boolean filtersNodes() {
      return true;
   }

   public NamedNode getEndPost() {
      return this.endPost;
   }

   @Override
   public Index getIndex() {
      return this.index;
   }

   @Override
   public NodeFilter getIndexedFilter() {
      return this.indexedFilter;
   }

   public NamedNode getStartPost() {
      return this.startPost;
   }

   public boolean matches(NamedNode var1) {
      return this.index.compare(this.getStartPost(), var1) <= 0 && this.index.compare(var1, this.getEndPost()) <= 0;
   }

   @Override
   public IndexedNode updateChild(IndexedNode var1, ChildKey var2, Node var3, Path var4, NodeFilter.CompleteChildSource var5, ChildChangeAccumulator var6) {
      Object var7 = var3;
      if (!this.matches(new NamedNode(var2, var3))) {
         var7 = EmptyNode.Empty();
      }

      return this.indexedFilter.updateChild(var1, var2, (Node)var7, var4, var5, var6);
   }

   @Override
   public IndexedNode updateFullNode(IndexedNode var1, IndexedNode var2, ChildChangeAccumulator var3) {
      if (var2.getNode().isLeafNode()) {
         var2 = IndexedNode.from(EmptyNode.Empty(), this.index);
      } else {
         IndexedNode var4 = var2.updatePriority(PriorityUtilities.NullPriority());
         Iterator var5 = var2.iterator();
         var2 = var4;

         while (var5.hasNext()) {
            NamedNode var7 = (NamedNode)var5.next();
            if (!this.matches(var7)) {
               var2 = var2.updateChild(var7.getName(), EmptyNode.Empty());
            }
         }
      }

      return this.indexedFilter.updateFullNode(var1, var2, var3);
   }

   @Override
   public IndexedNode updatePriority(IndexedNode var1, Node var2) {
      return var1;
   }
}
