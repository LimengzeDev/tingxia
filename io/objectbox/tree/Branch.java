package io.objectbox.tree;

import javax.annotation.Nullable;

public class Branch {
   private final long id;
   private final Tree tree;

   Branch(Tree var1, long var2) {
      this.tree = var1;
      this.id = var2;
   }

   private void checkNameOrPath(String var1) {
      if (var1 == null || var1.length() == 0) {
         throw new IllegalArgumentException("name/path must not be null or empty");
      }
   }

   private void checkPath(String[] var1) {
      if (var1 == null || var1.length == 0) {
         throw new IllegalArgumentException("path must not be null or empty");
      }
   }

   private native long nativeGetBranchId(long var1, long var3, String[] var5);

   private native LeafNode nativeGetLeaf(long var1, long var3, String[] var5);

   @Nullable
   public Branch branch(String var1) {
      this.checkNameOrPath(var1);
      return this.branch(var1.split(this.tree.getPathSeparatorRegex()));
   }

   @Nullable
   public Branch branch(String[] var1) {
      this.checkPath(var1);
      long var2 = this.nativeGetBranchId(this.tree.getHandle(), this.id, var1);
      return var2 == 0L ? null : new Branch(this.tree, var2);
   }

   @Nullable
   public Branch branchChild(String var1) {
      return this.branch(new String[]{var1});
   }

   public long getId() {
      return this.id;
   }

   public Tree getTree() {
      return this.tree;
   }

   @Nullable
   public Leaf leaf(String var1) {
      this.checkNameOrPath(var1);
      return this.leaf(var1.split(this.tree.getPathSeparatorRegex()));
   }

   @Nullable
   public Leaf leaf(String[] var1) {
      this.checkPath(var1);
      LeafNode var2 = this.nativeGetLeaf(this.tree.getHandle(), this.id, var1);
      return var2 == null ? null : new Leaf(var2);
   }

   @Nullable
   public Leaf leafChild(String var1) {
      this.checkNameOrPath(var1);
      return this.leaf(new String[]{var1});
   }
}
