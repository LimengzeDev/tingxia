package org.jaudiotagger.utils.tree;

import java.util.Enumeration;

public interface TreeNode {
   Enumeration children();

   boolean getAllowsChildren();

   TreeNode getChildAt(int var1);

   int getChildCount();

   int getIndex(TreeNode var1);

   TreeNode getParent();

   boolean isLeaf();
}
