package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.ChildrenNode;
import com.google.firebase.database.snapshot.Node;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

class SparseSnapshotTree {
   private Map<ChildKey, SparseSnapshotTree> children;
   private Node value = null;

   public SparseSnapshotTree() {
      this.children = null;
   }

   public void forEachChild(SparseSnapshotTree.SparseSnapshotChildVisitor var1) {
      Map var2 = this.children;
      if (var2 != null) {
         for (Entry var4 : var2.entrySet()) {
            var1.visitChild((ChildKey)var4.getKey(), (SparseSnapshotTree)var4.getValue());
         }
      }
   }

   public void forEachTree(Path var1, SparseSnapshotTree.SparseSnapshotTreeVisitor var2) {
      Node var3 = this.value;
      if (var3 != null) {
         var2.visitTree(var1, var3);
      } else {
         this.forEachChild(new SparseSnapshotTree.SparseSnapshotChildVisitor(this, var1, var2) {
            final SparseSnapshotTree this$0;
            final Path val$prefixPath;
            final SparseSnapshotTree.SparseSnapshotTreeVisitor val$visitor;

            {
               this.this$0 = var1;
               this.val$prefixPath = var2;
               this.val$visitor = var3;
            }

            @Override
            public void visitChild(ChildKey var1, SparseSnapshotTree var2) {
               var2.forEachTree(this.val$prefixPath.child(var1), this.val$visitor);
            }
         });
      }
   }

   public boolean forget(Path var1) {
      if (var1.isEmpty()) {
         this.value = null;
         this.children = null;
         return true;
      } else {
         Node var2 = this.value;
         if (var2 != null) {
            if (var2.isLeafNode()) {
               return false;
            } else {
               ChildrenNode var5 = (ChildrenNode)this.value;
               this.value = null;
               var5.forEachChild(new ChildrenNode.ChildVisitor(this, var1) {
                  final SparseSnapshotTree this$0;
                  final Path val$path;

                  {
                     this.this$0 = var1;
                     this.val$path = var2;
                  }

                  @Override
                  public void visitChild(ChildKey var1, Node var2) {
                     this.this$0.remember(this.val$path.child(var1), var2);
                  }
               });
               return this.forget(var1);
            }
         } else if (this.children != null) {
            ChildKey var4 = var1.getFront();
            var1 = var1.popFront();
            if (this.children.containsKey(var4) && this.children.get(var4).forget(var1)) {
               this.children.remove(var4);
            }

            if (this.children.isEmpty()) {
               this.children = null;
               return true;
            } else {
               return false;
            }
         } else {
            return true;
         }
      }
   }

   public void remember(Path var1, Node var2) {
      if (var1.isEmpty()) {
         this.value = var2;
         this.children = null;
      } else {
         Node var3 = this.value;
         if (var3 != null) {
            this.value = var3.updateChild(var1, var2);
         } else {
            if (this.children == null) {
               this.children = new HashMap<>();
            }

            ChildKey var4 = var1.getFront();
            if (!this.children.containsKey(var4)) {
               this.children.put(var4, new SparseSnapshotTree());
            }

            this.children.get(var4).remember(var1.popFront(), var2);
         }
      }
   }

   public interface SparseSnapshotChildVisitor {
      void visitChild(ChildKey var1, SparseSnapshotTree var2);
   }

   public interface SparseSnapshotTreeVisitor {
      void visitTree(Path var1, Node var2);
   }
}
