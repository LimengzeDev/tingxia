package org.jaudiotagger.utils.tree;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Objects;
import java.util.Vector;

public class TreePath implements Serializable {
   private transient Object lastPathComponent;
   private TreePath parentPath;

   protected TreePath() {
   }

   public TreePath(Object var1) {
      if (var1 != null) {
         this.lastPathComponent = var1;
         this.parentPath = null;
      } else {
         throw new IllegalArgumentException("path in TreePath must be non null.");
      }
   }

   protected TreePath(TreePath var1, Object var2) {
      if (var2 != null) {
         this.parentPath = var1;
         this.lastPathComponent = var2;
      } else {
         throw new IllegalArgumentException("path in TreePath must be non null.");
      }
   }

   public TreePath(Object[] var1) {
      if (var1 != null && var1.length != 0) {
         this.lastPathComponent = var1[var1.length - 1];
         if (var1.length > 1) {
            this.parentPath = new TreePath(var1, var1.length - 1);
         }
      } else {
         throw new IllegalArgumentException("path in TreePath must be non null and not empty.");
      }
   }

   protected TreePath(Object[] var1, int var2) {
      int var3 = var2 - 1;
      this.lastPathComponent = var1[var3];
      if (var2 > 1) {
         this.parentPath = new TreePath(var1, var3);
      }
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      Vector var2 = (Vector)var1.readObject();
      if (var2.size() > 0 && var2.elementAt(0).equals("lastPathComponent")) {
         this.lastPathComponent = var2.elementAt(1);
      }
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      Vector var3 = new Vector();
      Object var2 = this.lastPathComponent;
      if (var2 != null && var2 instanceof Serializable) {
         var3.addElement("lastPathComponent");
         var3.addElement(this.lastPathComponent);
      }

      var1.writeObject(var3);
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 instanceof TreePath) {
         TreePath var2 = (TreePath)var1;
         if (this.getPathCount() != var2.getPathCount()) {
            return false;
         } else {
            for (TreePath var3 = this; var3 != null; var3 = var3.parentPath) {
               if (!var3.lastPathComponent.equals(var2.lastPathComponent)) {
                  return false;
               }

               var2 = var2.parentPath;
            }

            return true;
         }
      } else {
         return false;
      }
   }

   public Object getLastPathComponent() {
      return this.lastPathComponent;
   }

   public TreePath getParentPath() {
      return this.parentPath;
   }

   public Object[] getPath() {
      int var2 = this.getPathCount();
      int var1 = var2 - 1;
      Object[] var4 = new Object[var2];

      for (TreePath var3 = this; var3 != null; var1--) {
         var4[var1] = var3.lastPathComponent;
         var3 = var3.parentPath;
      }

      return var4;
   }

   public Object getPathComponent(int var1) {
      int var2 = this.getPathCount();
      if (var1 >= 0 && var1 < var2) {
         var2--;

         TreePath var5;
         for (var5 = this; var2 != var1; var2--) {
            var5 = var5.parentPath;
         }

         return var5.lastPathComponent;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Index ");
         var3.append(var1);
         var3.append(" is out of the specified range");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public int getPathCount() {
      int var1 = 0;

      for (TreePath var2 = this; var2 != null; var2 = var2.parentPath) {
         var1++;
      }

      return var1;
   }

   @Override
   public int hashCode() {
      return this.lastPathComponent.hashCode();
   }

   public boolean isDescendant(TreePath var1) {
      if (var1 == this) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         int var4 = this.getPathCount();
         int var3 = var1.getPathCount();
         int var2 = var3;
         if (var3 < var4) {
            return false;
         } else {
            while (var2 > var4) {
               var1 = var1.getParentPath();
               var2--;
            }

            return this.equals(var1);
         }
      }
   }

   public TreePath pathByAddingChild(Object var1) {
      Objects.requireNonNull(var1, "Null child not allowed");
      return new TreePath(this, var1);
   }

   @Override
   public String toString() {
      StringBuffer var3 = new StringBuffer("[");
      int var2 = this.getPathCount();

      for (int var1 = 0; var1 < var2; var1++) {
         if (var1 > 0) {
            var3.append(", ");
         }

         var3.append(this.getPathComponent(var1));
      }

      var3.append("]");
      return var3.toString();
   }
}
