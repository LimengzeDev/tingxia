package org.jaudiotagger.utils.tree;

import java.util.EventObject;

public class TreeModelEvent extends EventObject {
   protected int[] childIndices;
   protected Object[] children;
   protected TreePath path;

   public TreeModelEvent(Object var1, TreePath var2) {
      super(var1);
      this.path = var2;
      this.childIndices = new int[0];
   }

   public TreeModelEvent(Object var1, TreePath var2, int[] var3, Object[] var4) {
      super(var1);
      this.path = var2;
      this.childIndices = var3;
      this.children = var4;
   }

   public TreeModelEvent(Object var1, Object[] var2) {
      this(var1, new TreePath(var2));
   }

   public TreeModelEvent(Object var1, Object[] var2, int[] var3, Object[] var4) {
      this(var1, new TreePath(var2), var3, var4);
   }

   public int[] getChildIndices() {
      int[] var2 = this.childIndices;
      if (var2 != null) {
         int var1 = var2.length;
         int[] var3 = new int[var1];
         System.arraycopy(var2, 0, var3, 0, var1);
         return var3;
      } else {
         return null;
      }
   }

   public Object[] getChildren() {
      Object[] var3 = this.children;
      if (var3 != null) {
         int var1 = var3.length;
         Object[] var2 = new Object[var1];
         System.arraycopy(var3, 0, var2, 0, var1);
         return var2;
      } else {
         return null;
      }
   }

   public Object[] getPath() {
      TreePath var1 = this.path;
      return var1 != null ? var1.getPath() : null;
   }

   public TreePath getTreePath() {
      return this.path;
   }

   @Override
   public String toString() {
      StringBuffer var3 = new StringBuffer();
      StringBuilder var4 = new StringBuilder();
      var4.append(this.getClass().getName());
      var4.append(" ");
      var4.append(Integer.toString(this.hashCode()));
      var3.append(var4.toString());
      if (this.path != null) {
         var4 = new StringBuilder();
         var4.append(" path ");
         var4.append(this.path);
         var3.append(var4.toString());
      }

      int[] var7 = this.childIndices;
      byte var2 = 0;
      if (var7 != null) {
         var3.append(" indices [ ");

         for (int var1 = 0; var1 < this.childIndices.length; var1++) {
            var4 = new StringBuilder();
            var4.append(Integer.toString(this.childIndices[var1]));
            var4.append(" ");
            var3.append(var4.toString());
         }

         var3.append("]");
      }

      if (this.children != null) {
         var3.append(" children [ ");

         for (int var5 = var2; var5 < this.children.length; var5++) {
            var4 = new StringBuilder();
            var4.append(this.children[var5]);
            var4.append(" ");
            var3.append(var4.toString());
         }

         var3.append("]");
      }

      return var3.toString();
   }
}
