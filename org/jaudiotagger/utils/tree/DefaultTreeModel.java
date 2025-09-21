package org.jaudiotagger.utils.tree;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.EventListener;
import java.util.Vector;

public class DefaultTreeModel implements Serializable, TreeModel {
   protected boolean asksAllowsChildren;
   protected EventListenerList listenerList = new EventListenerList();
   protected TreeNode root;

   public DefaultTreeModel(TreeNode var1) {
      this(var1, false);
   }

   public DefaultTreeModel(TreeNode var1, boolean var2) {
      this.root = var1;
      this.asksAllowsChildren = var2;
   }

   private void fireTreeStructureChanged(Object var1, TreePath var2) {
      Object[] var6 = this.listenerList.getListenerList();
      int var3 = var6.length - 2;
      TreeModelEvent var4 = null;

      while (var3 >= 0) {
         TreeModelEvent var5 = var4;
         if (var6[var3] == TreeModelListener.class) {
            var5 = var4;
            if (var4 == null) {
               var5 = new TreeModelEvent(var1, var2);
            }

            ((TreeModelListener)var6[var3 + 1]).treeStructureChanged(var5);
         }

         var3 -= 2;
         var4 = var5;
      }
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      Vector var2 = (Vector)var1.readObject();
      if (var2.size() > 0 && var2.elementAt(0).equals("root")) {
         this.root = (TreeNode)var2.elementAt(1);
      }
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      Vector var2 = new Vector();
      var1.defaultWriteObject();
      TreeNode var3 = this.root;
      if (var3 != null && var3 instanceof Serializable) {
         var2.addElement("root");
         var2.addElement(this.root);
      }

      var1.writeObject(var2);
   }

   @Override
   public void addTreeModelListener(TreeModelListener var1) {
      this.listenerList.add(TreeModelListener.class, var1);
   }

   public boolean asksAllowsChildren() {
      return this.asksAllowsChildren;
   }

   protected void fireTreeNodesChanged(Object var1, Object[] var2, int[] var3, Object[] var4) {
      Object[] var8 = this.listenerList.getListenerList();
      int var5 = var8.length - 2;
      TreeModelEvent var6 = null;

      while (var5 >= 0) {
         TreeModelEvent var7 = var6;
         if (var8[var5] == TreeModelListener.class) {
            var7 = var6;
            if (var6 == null) {
               var7 = new TreeModelEvent(var1, var2, var3, var4);
            }

            ((TreeModelListener)var8[var5 + 1]).treeNodesChanged(var7);
         }

         var5 -= 2;
         var6 = var7;
      }
   }

   protected void fireTreeNodesInserted(Object var1, Object[] var2, int[] var3, Object[] var4) {
      Object[] var8 = this.listenerList.getListenerList();
      int var5 = var8.length - 2;
      TreeModelEvent var6 = null;

      while (var5 >= 0) {
         TreeModelEvent var7 = var6;
         if (var8[var5] == TreeModelListener.class) {
            var7 = var6;
            if (var6 == null) {
               var7 = new TreeModelEvent(var1, var2, var3, var4);
            }

            ((TreeModelListener)var8[var5 + 1]).treeNodesInserted(var7);
         }

         var5 -= 2;
         var6 = var7;
      }
   }

   protected void fireTreeNodesRemoved(Object var1, Object[] var2, int[] var3, Object[] var4) {
      Object[] var8 = this.listenerList.getListenerList();
      int var5 = var8.length - 2;
      TreeModelEvent var6 = null;

      while (var5 >= 0) {
         TreeModelEvent var7 = var6;
         if (var8[var5] == TreeModelListener.class) {
            var7 = var6;
            if (var6 == null) {
               var7 = new TreeModelEvent(var1, var2, var3, var4);
            }

            ((TreeModelListener)var8[var5 + 1]).treeNodesRemoved(var7);
         }

         var5 -= 2;
         var6 = var7;
      }
   }

   protected void fireTreeStructureChanged(Object var1, Object[] var2, int[] var3, Object[] var4) {
      Object[] var8 = this.listenerList.getListenerList();
      int var5 = var8.length - 2;
      TreeModelEvent var6 = null;

      while (var5 >= 0) {
         TreeModelEvent var7 = var6;
         if (var8[var5] == TreeModelListener.class) {
            var7 = var6;
            if (var6 == null) {
               var7 = new TreeModelEvent(var1, var2, var3, var4);
            }

            ((TreeModelListener)var8[var5 + 1]).treeStructureChanged(var7);
         }

         var5 -= 2;
         var6 = var7;
      }
   }

   @Override
   public Object getChild(Object var1, int var2) {
      return ((TreeNode)var1).getChildAt(var2);
   }

   @Override
   public int getChildCount(Object var1) {
      return ((TreeNode)var1).getChildCount();
   }

   @Override
   public int getIndexOfChild(Object var1, Object var2) {
      return var1 != null && var2 != null ? ((TreeNode)var1).getIndex((TreeNode)var2) : -1;
   }

   public <T extends EventListener> T[] getListeners(Class<T> var1) {
      return (T[])this.listenerList.getListeners(var1);
   }

   public TreeNode[] getPathToRoot(TreeNode var1) {
      return this.getPathToRoot(var1, 0);
   }

   protected TreeNode[] getPathToRoot(TreeNode var1, int var2) {
      TreeNode[] var4;
      if (var1 == null) {
         if (var2 == 0) {
            return null;
         }

         var4 = new TreeNode[var2];
      } else {
         var2++;
         TreeNode[] var3;
         if (var1 == this.root) {
            var3 = new TreeNode[var2];
         } else {
            var3 = this.getPathToRoot(var1.getParent(), var2);
         }

         var3[var3.length - var2] = var1;
         var4 = var3;
      }

      return var4;
   }

   @Override
   public Object getRoot() {
      return this.root;
   }

   public TreeModelListener[] getTreeModelListeners() {
      return this.listenerList.getListeners(TreeModelListener.class);
   }

   public void insertNodeInto(MutableTreeNode var1, MutableTreeNode var2, int var3) {
      var2.insert(var1, var3);
      this.nodesWereInserted(var2, new int[]{var3});
   }

   @Override
   public boolean isLeaf(Object var1) {
      return this.asksAllowsChildren ? ((TreeNode)var1).getAllowsChildren() ^ true : ((TreeNode)var1).isLeaf();
   }

   public void nodeChanged(TreeNode var1) {
      if (this.listenerList != null && var1 != null) {
         TreeNode var3 = var1.getParent();
         if (var3 != null) {
            int var2 = var3.getIndex(var1);
            if (var2 != -1) {
               this.nodesChanged(var3, new int[]{var2});
            }
         } else if (var1 == this.getRoot()) {
            this.nodesChanged(var1, null);
         }
      }
   }

   public void nodeStructureChanged(TreeNode var1) {
      if (var1 != null) {
         this.fireTreeStructureChanged(this, this.getPathToRoot(var1), null, null);
      }
   }

   public void nodesChanged(TreeNode var1, int[] var2) {
      if (var1 != null) {
         if (var2 != null) {
            int var4 = var2.length;
            if (var4 > 0) {
               Object[] var5 = new Object[var4];

               for (int var3 = 0; var3 < var4; var3++) {
                  var5[var3] = var1.getChildAt(var2[var3]);
               }

               this.fireTreeNodesChanged(this, this.getPathToRoot(var1), var2, var5);
            }
         } else if (var1 == this.getRoot()) {
            this.fireTreeNodesChanged(this, this.getPathToRoot(var1), null, null);
         }
      }
   }

   public void nodesWereInserted(TreeNode var1, int[] var2) {
      if (this.listenerList != null && var1 != null && var2 != null && var2.length > 0) {
         int var4 = var2.length;
         Object[] var5 = new Object[var4];

         for (int var3 = 0; var3 < var4; var3++) {
            var5[var3] = var1.getChildAt(var2[var3]);
         }

         this.fireTreeNodesInserted(this, this.getPathToRoot(var1), var2, var5);
      }
   }

   public void nodesWereRemoved(TreeNode var1, int[] var2, Object[] var3) {
      if (var1 != null && var2 != null) {
         this.fireTreeNodesRemoved(this, this.getPathToRoot(var1), var2, var3);
      }
   }

   public void reload() {
      this.reload(this.root);
   }

   public void reload(TreeNode var1) {
      if (var1 != null) {
         this.fireTreeStructureChanged(this, this.getPathToRoot(var1), null, null);
      }
   }

   public void removeNodeFromParent(MutableTreeNode var1) {
      MutableTreeNode var2 = (MutableTreeNode)var1.getParent();
      if (var2 != null) {
         int[] var3 = new int[]{var2.getIndex(var1)};
         var2.remove(var3[0]);
         this.nodesWereRemoved(var2, var3, new Object[]{var1});
      } else {
         throw new IllegalArgumentException("node does not have a parent.");
      }
   }

   @Override
   public void removeTreeModelListener(TreeModelListener var1) {
      this.listenerList.remove(TreeModelListener.class, var1);
   }

   public void setAsksAllowsChildren(boolean var1) {
      this.asksAllowsChildren = var1;
   }

   public void setRoot(TreeNode var1) {
      TreeNode var2 = this.root;
      this.root = var1;
      if (var1 == null && var2 != null) {
         this.fireTreeStructureChanged(this, null);
      } else {
         this.nodeStructureChanged(var1);
      }
   }

   @Override
   public void valueForPathChanged(TreePath var1, Object var2) {
      MutableTreeNode var3 = (MutableTreeNode)var1.getLastPathComponent();
      var3.setUserObject(var2);
      this.nodeChanged(var3);
   }
}
