package org.jaudiotagger.utils.tree;

public interface TreeModel {
   void addTreeModelListener(TreeModelListener var1);

   Object getChild(Object var1, int var2);

   int getChildCount(Object var1);

   int getIndexOfChild(Object var1, Object var2);

   Object getRoot();

   boolean isLeaf(Object var1);

   void removeTreeModelListener(TreeModelListener var1);

   void valueForPathChanged(TreePath var1, Object var2);
}
