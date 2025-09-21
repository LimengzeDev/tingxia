package com.google.firebase.database.core.utilities;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.Map.Entry;

public class Tree<T> {
   private ChildKey name;
   private TreeNode<T> node;
   private Tree<T> parent;

   public Tree() {
      this(null, null, new TreeNode<>());
   }

   public Tree(ChildKey var1, Tree<T> var2, TreeNode<T> var3) {
      this.name = var1;
      this.parent = var2;
      this.node = var3;
   }

   private void updateChild(ChildKey var1, Tree<T> var2) {
      boolean var4 = var2.isEmpty();
      boolean var3 = this.node.children.containsKey(var1);
      if (var4 && var3) {
         this.node.children.remove(var1);
         this.updateParents();
      } else if (!var4 && !var3) {
         this.node.children.put(var1, var2.node);
         this.updateParents();
      }
   }

   private void updateParents() {
      Tree var1 = this.parent;
      if (var1 != null) {
         var1.updateChild(this.name, this);
      }
   }

   public boolean forEachAncestor(Tree.TreeFilter<T> var1) {
      return this.forEachAncestor(var1, false);
   }

   public boolean forEachAncestor(Tree.TreeFilter<T> var1, boolean var2) {
      Tree var3;
      if (var2) {
         var3 = this;
      } else {
         var3 = this.parent;
      }

      while (var3 != null) {
         if (var1.filterTreeNode(var3)) {
            return true;
         }

         var3 = var3.parent;
      }

      return false;
   }

   public void forEachChild(Tree.TreeVisitor<T> var1) {
      Object[] var4 = this.node.children.entrySet().toArray();

      for (int var2 = 0; var2 < var4.length; var2++) {
         Entry var3 = (Entry)var4[var2];
         var1.visitTree(new Tree<>((ChildKey)var3.getKey(), this, (TreeNode<T>)var3.getValue()));
      }
   }

   public void forEachDescendant(Tree.TreeVisitor<T> var1) {
      this.forEachDescendant(var1, false, false);
   }

   public void forEachDescendant(Tree.TreeVisitor<T> var1, boolean var2) {
      this.forEachDescendant(var1, var2, false);
   }

   public void forEachDescendant(Tree.TreeVisitor<T> var1, boolean var2, boolean var3) {
      if (var2 && !var3) {
         var1.visitTree(this);
      }

      this.forEachChild(new Tree.TreeVisitor<T>(this, var1, var3) {
         final Tree this$0;
         final boolean val$childrenFirst;
         final Tree.TreeVisitor val$visitor;

         {
            this.this$0 = var1;
            this.val$visitor = var2;
            this.val$childrenFirst = var3;
         }

         @Override
         public void visitTree(Tree<T> var1) {
            var1.forEachDescendant(this.val$visitor, true, this.val$childrenFirst);
         }
      });
      if (var2 && var3) {
         var1.visitTree(this);
      }
   }

   public ChildKey getName() {
      return this.name;
   }

   public Tree<T> getParent() {
      return this.parent;
   }

   public Path getPath() {
      Tree var2 = this.parent;
      boolean var1 = false;
      if (var2 != null) {
         if (this.name != null) {
            var1 = true;
         }

         Utilities.hardAssert(var1);
         return this.parent.getPath().child(this.name);
      } else {
         Path var3;
         if (this.name != null) {
            var3 = new Path(this.name);
         } else {
            var3 = Path.getEmptyPath();
         }

         return var3;
      }
   }

   public T getValue() {
      return this.node.value;
   }

   public boolean hasChildren() {
      return this.node.children.isEmpty() ^ true;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.node.value == null && this.node.children.isEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public TreeNode<T> lastNodeOnPath(Path var1) {
      TreeNode var2 = this.node;
      ChildKey var4 = var1.getFront();
      Path var3 = var1;
      ChildKey var5 = var4;

      while (var5 != null) {
         TreeNode var6;
         if (var2.children.containsKey(var5)) {
            var6 = var2.children.get(var5);
         } else {
            var6 = null;
         }

         if (var6 == null) {
            return var2;
         }

         var3 = var3.popFront();
         var4 = var3.getFront();
         var2 = var6;
         var5 = var4;
      }

      return var2;
   }

   public void setValue(T var1) {
      this.node.value = (T)var1;
      this.updateParents();
   }

   public Tree<T> subTree(Path var1) {
      ChildKey var2 = var1.getFront();

      Tree var3;
      for (var3 = this; var2 != null; var2 = var1.getFront()) {
         TreeNode var4;
         if (var3.node.children.containsKey(var2)) {
            var4 = var3.node.children.get(var2);
         } else {
            var4 = new TreeNode();
         }

         var3 = new Tree(var2, var3, var4);
         var1 = var1.popFront();
      }

      return var3;
   }

   @Override
   public String toString() {
      return this.toString("");
   }

   String toString(String var1) {
      ChildKey var2 = this.name;
      String var5;
      if (var2 == null) {
         var5 = "<anon>";
      } else {
         var5 = var2.asString();
      }

      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append(var5);
      var3.append("\n");
      TreeNode var4 = this.node;
      StringBuilder var6 = new StringBuilder();
      var6.append(var1);
      var6.append("\t");
      var3.append(var4.toString(var6.toString()));
      return var3.toString();
   }

   public interface TreeFilter<T> {
      boolean filterTreeNode(Tree<T> var1);
   }

   public interface TreeVisitor<T> {
      void visitTree(Tree<T> var1);
   }
}
