package com.google.firebase.database.snapshot;

import com.google.android.gms.common.internal.Objects;
import com.google.firebase.database.collection.ImmutableSortedSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class IndexedNode implements Iterable<NamedNode> {
   private static final ImmutableSortedSet<NamedNode> FALLBACK_INDEX = new ImmutableSortedSet<>(Collections.emptyList(), null);
   private final Index index;
   private ImmutableSortedSet<NamedNode> indexed;
   private final Node node;

   private IndexedNode(Node var1, Index var2) {
      this.index = var2;
      this.node = var1;
      this.indexed = null;
   }

   private IndexedNode(Node var1, Index var2, ImmutableSortedSet<NamedNode> var3) {
      this.index = var2;
      this.node = var1;
      this.indexed = var3;
   }

   private void ensureIndexed() {
      if (this.indexed == null) {
         if (this.index.equals(KeyIndex.getInstance())) {
            this.indexed = FALLBACK_INDEX;
         } else {
            ArrayList var2 = new ArrayList();
            Iterator var4 = this.node.iterator();
            boolean var1 = false;

            while (var4.hasNext()) {
               NamedNode var3 = (NamedNode)var4.next();
               if (!var1 && !this.index.isDefinedOn(var3.getNode())) {
                  var1 = false;
               } else {
                  var1 = true;
               }

               var2.add(new NamedNode(var3.getName(), var3.getNode()));
            }

            if (var1) {
               this.indexed = new ImmutableSortedSet<>(var2, this.index);
            } else {
               this.indexed = FALLBACK_INDEX;
            }
         }
      }
   }

   public static IndexedNode from(Node var0) {
      return new IndexedNode(var0, PriorityIndex.getInstance());
   }

   public static IndexedNode from(Node var0, Index var1) {
      return new IndexedNode(var0, var1);
   }

   public NamedNode getFirstChild() {
      if (!(this.node instanceof ChildrenNode)) {
         return null;
      } else {
         this.ensureIndexed();
         if (Objects.equal(this.indexed, FALLBACK_INDEX)) {
            ChildKey var1 = ((ChildrenNode)this.node).getFirstChildKey();
            return new NamedNode(var1, this.node.getImmediateChild(var1));
         } else {
            return this.indexed.getMinEntry();
         }
      }
   }

   public NamedNode getLastChild() {
      if (!(this.node instanceof ChildrenNode)) {
         return null;
      } else {
         this.ensureIndexed();
         if (Objects.equal(this.indexed, FALLBACK_INDEX)) {
            ChildKey var1 = ((ChildrenNode)this.node).getLastChildKey();
            return new NamedNode(var1, this.node.getImmediateChild(var1));
         } else {
            return this.indexed.getMaxEntry();
         }
      }
   }

   public Node getNode() {
      return this.node;
   }

   public ChildKey getPredecessorChildName(ChildKey var1, Node var2, Index var3) {
      if (!this.index.equals(KeyIndex.getInstance()) && !this.index.equals(var3)) {
         throw new IllegalArgumentException("Index not available in IndexedNode!");
      } else {
         this.ensureIndexed();
         if (Objects.equal(this.indexed, FALLBACK_INDEX)) {
            return this.node.getPredecessorChildKey(var1);
         } else {
            NamedNode var4 = this.indexed.getPredecessorEntry(new NamedNode(var1, var2));
            if (var4 != null) {
               var1 = var4.getName();
            } else {
               var1 = null;
            }

            return var1;
         }
      }
   }

   public boolean hasIndex(Index var1) {
      boolean var2;
      if (this.index == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public Iterator<NamedNode> iterator() {
      this.ensureIndexed();
      return Objects.equal(this.indexed, FALLBACK_INDEX) ? this.node.iterator() : this.indexed.iterator();
   }

   public Iterator<NamedNode> reverseIterator() {
      this.ensureIndexed();
      return Objects.equal(this.indexed, FALLBACK_INDEX) ? this.node.reverseIterator() : this.indexed.reverseIterator();
   }

   public IndexedNode updateChild(ChildKey var1, Node var2) {
      Node var5 = this.node.updateImmediateChild(var1, var2);
      ImmutableSortedSet var4 = this.indexed;
      ImmutableSortedSet var3 = FALLBACK_INDEX;
      if (Objects.equal(var4, var3) && !this.index.isDefinedOn(var2)) {
         return new IndexedNode(var5, this.index, var3);
      } else {
         var4 = this.indexed;
         if (var4 != null && !Objects.equal(var4, var3)) {
            Node var6 = this.node.getImmediateChild(var1);
            var4 = this.indexed.remove(new NamedNode(var1, var6));
            var3 = var4;
            if (!var2.isEmpty()) {
               var3 = var4.insert(new NamedNode(var1, var2));
            }

            return new IndexedNode(var5, this.index, var3);
         } else {
            return new IndexedNode(var5, this.index, null);
         }
      }
   }

   public IndexedNode updatePriority(Node var1) {
      return new IndexedNode(this.node.updatePriority(var1), this.index, this.indexed);
   }
}
