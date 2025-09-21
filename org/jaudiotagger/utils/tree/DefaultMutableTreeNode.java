package org.jaudiotagger.utils.tree;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.EmptyStackException;
import java.util.Enumeration;
import java.util.NoSuchElementException;
import java.util.Stack;
import java.util.Vector;

public class DefaultMutableTreeNode implements Cloneable, MutableTreeNode, Serializable {
   public static final Enumeration<TreeNode> EMPTY_ENUMERATION = new Enumeration<TreeNode>() {
      @Override
      public boolean hasMoreElements() {
         return false;
      }

      public TreeNode nextElement() {
         throw new NoSuchElementException("No more elements");
      }
   };
   protected boolean allowsChildren;
   protected Vector children;
   protected MutableTreeNode parent = null;
   protected transient Object userObject;

   public DefaultMutableTreeNode() {
      this(null);
   }

   public DefaultMutableTreeNode(Object var1) {
      this(var1, true);
   }

   public DefaultMutableTreeNode(Object var1, boolean var2) {
      this.allowsChildren = var2;
      this.userObject = var1;
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      Object[] var2 = (Object[])var1.readObject();
      if (var2.length > 0 && var2[0].equals("userObject")) {
         this.userObject = var2[1];
      }
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      Object var3 = this.userObject;
      Object[] var2;
      if (var3 != null && var3 instanceof Serializable) {
         var2 = new Object[]{"userObject", var3};
      } else {
         var2 = new Object[0];
      }

      var1.writeObject(var2);
   }

   public void add(MutableTreeNode var1) {
      if (var1 != null && var1.getParent() == this) {
         this.insert(var1, this.getChildCount() - 1);
      } else {
         this.insert(var1, this.getChildCount());
      }
   }

   public Enumeration breadthFirstEnumeration() {
      return new DefaultMutableTreeNode.BreadthFirstEnumeration(this, this);
   }

   @Override
   public Enumeration children() {
      Vector var1 = this.children;
      return var1 == null ? EMPTY_ENUMERATION : var1.elements();
   }

   @Override
   public Object clone() {
      try {
         DefaultMutableTreeNode var1 = (DefaultMutableTreeNode)super.clone();
         var1.children = null;
         var1.parent = null;
         return var1;
      } catch (CloneNotSupportedException var2) {
         throw new Error(var2.toString());
      }
   }

   public Enumeration depthFirstEnumeration() {
      return this.postorderEnumeration();
   }

   @Override
   public boolean getAllowsChildren() {
      return this.allowsChildren;
   }

   public TreeNode getChildAfter(TreeNode var1) {
      if (var1 != null) {
         int var2 = this.getIndex(var1);
         if (var2 != -1) {
            return var2 < this.getChildCount() - 1 ? this.getChildAt(var2 + 1) : null;
         } else {
            throw new IllegalArgumentException("node is not a child");
         }
      } else {
         throw new IllegalArgumentException("argument is null");
      }
   }

   @Override
   public TreeNode getChildAt(int var1) {
      Vector var2 = this.children;
      if (var2 != null) {
         return (TreeNode)var2.elementAt(var1);
      } else {
         throw new ArrayIndexOutOfBoundsException("node has no children");
      }
   }

   public TreeNode getChildBefore(TreeNode var1) {
      if (var1 != null) {
         int var2 = this.getIndex(var1);
         if (var2 != -1) {
            return var2 > 0 ? this.getChildAt(var2 - 1) : null;
         } else {
            throw new IllegalArgumentException("argument is not a child");
         }
      } else {
         throw new IllegalArgumentException("argument is null");
      }
   }

   @Override
   public int getChildCount() {
      Vector var1 = this.children;
      return var1 == null ? 0 : var1.size();
   }

   public int getDepth() {
      Enumeration var2 = this.breadthFirstEnumeration();
      Object var1 = null;

      while (var2.hasMoreElements()) {
         var1 = var2.nextElement();
      }

      if (var1 != null) {
         return ((DefaultMutableTreeNode)var1).getLevel() - this.getLevel();
      } else {
         throw new Error("nodes should be null");
      }
   }

   public TreeNode getFirstChild() {
      if (this.getChildCount() != 0) {
         return this.getChildAt(0);
      } else {
         throw new NoSuchElementException("node has no children");
      }
   }

   public DefaultMutableTreeNode getFirstLeaf() {
      DefaultMutableTreeNode var1 = this;

      while (!var1.isLeaf()) {
         var1 = (DefaultMutableTreeNode)var1.getFirstChild();
      }

      return var1;
   }

   @Override
   public int getIndex(TreeNode var1) {
      if (var1 != null) {
         return !this.isNodeChild(var1) ? -1 : this.children.indexOf(var1);
      } else {
         throw new IllegalArgumentException("argument is null");
      }
   }

   public TreeNode getLastChild() {
      if (this.getChildCount() != 0) {
         return this.getChildAt(this.getChildCount() - 1);
      } else {
         throw new NoSuchElementException("node has no children");
      }
   }

   public DefaultMutableTreeNode getLastLeaf() {
      DefaultMutableTreeNode var1 = this;

      while (!var1.isLeaf()) {
         var1 = (DefaultMutableTreeNode)var1.getLastChild();
      }

      return var1;
   }

   public int getLeafCount() {
      Enumeration var2 = this.breadthFirstEnumeration();
      int var1 = 0;

      while (var2.hasMoreElements()) {
         if (((TreeNode)var2.nextElement()).isLeaf()) {
            var1++;
         }
      }

      if (var1 >= 1) {
         return var1;
      } else {
         throw new Error("tree has zero leaves");
      }
   }

   public int getLevel() {
      int var1 = 0;
      Object var2 = this;

      while (true) {
         var2 = ((TreeNode)var2).getParent();
         if (var2 == null) {
            return var1;
         }

         var1++;
      }
   }

   public DefaultMutableTreeNode getNextLeaf() {
      DefaultMutableTreeNode var1 = (DefaultMutableTreeNode)this.getParent();
      if (var1 == null) {
         return null;
      } else {
         DefaultMutableTreeNode var2 = this.getNextSibling();
         return var2 != null ? var2.getFirstLeaf() : var1.getNextLeaf();
      }
   }

   public DefaultMutableTreeNode getNextNode() {
      if (this.getChildCount() != 0) {
         return (DefaultMutableTreeNode)this.getChildAt(0);
      } else {
         DefaultMutableTreeNode var1 = this.getNextSibling();
         if (var1 != null) {
            return var1;
         } else {
            for (DefaultMutableTreeNode var3 = (DefaultMutableTreeNode)this.getParent(); var3 != null; var3 = (DefaultMutableTreeNode)var3.getParent()) {
               DefaultMutableTreeNode var2 = var3.getNextSibling();
               if (var2 != null) {
                  return var2;
               }
            }

            return null;
         }
      }
   }

   public DefaultMutableTreeNode getNextSibling() {
      DefaultMutableTreeNode var1 = (DefaultMutableTreeNode)this.getParent();
      if (var1 == null) {
         var1 = null;
      } else {
         var1 = (DefaultMutableTreeNode)var1.getChildAfter(this);
      }

      if (var1 != null && !this.isNodeSibling(var1)) {
         throw new Error("child of parent is not a sibling");
      } else {
         return var1;
      }
   }

   @Override
   public TreeNode getParent() {
      return this.parent;
   }

   public TreeNode[] getPath() {
      return this.getPathToRoot(this, 0);
   }

   protected TreeNode[] getPathToRoot(TreeNode var1, int var2) {
      TreeNode[] var4;
      if (var1 == null) {
         if (var2 == 0) {
            return null;
         }

         var4 = new TreeNode[var2];
      } else {
         TreeNode[] var3 = this.getPathToRoot(var1.getParent(), ++var2);
         var3[var3.length - var2] = var1;
         var4 = var3;
      }

      return var4;
   }

   public DefaultMutableTreeNode getPreviousLeaf() {
      DefaultMutableTreeNode var2 = (DefaultMutableTreeNode)this.getParent();
      if (var2 == null) {
         return null;
      } else {
         DefaultMutableTreeNode var1 = this.getPreviousSibling();
         return var1 != null ? var1.getLastLeaf() : var2.getPreviousLeaf();
      }
   }

   public DefaultMutableTreeNode getPreviousNode() {
      DefaultMutableTreeNode var1 = (DefaultMutableTreeNode)this.getParent();
      if (var1 == null) {
         return null;
      } else {
         DefaultMutableTreeNode var2 = this.getPreviousSibling();
         if (var2 != null) {
            if (var2.getChildCount() == 0) {
               return var2;
            }

            var1 = var2.getLastLeaf();
         }

         return var1;
      }
   }

   public DefaultMutableTreeNode getPreviousSibling() {
      DefaultMutableTreeNode var1 = (DefaultMutableTreeNode)this.getParent();
      if (var1 == null) {
         var1 = null;
      } else {
         var1 = (DefaultMutableTreeNode)var1.getChildBefore(this);
      }

      if (var1 != null && !this.isNodeSibling(var1)) {
         throw new Error("child of parent is not a sibling");
      } else {
         return var1;
      }
   }

   public TreeNode getRoot() {
      Object var1 = this;

      while (true) {
         TreeNode var2 = ((TreeNode)var1).getParent();
         if (var2 == null) {
            return (TreeNode)var1;
         }

         var1 = var2;
      }
   }

   public TreeNode getSharedAncestor(DefaultMutableTreeNode var1) {
      if (var1 == this) {
         return this;
      } else if (var1 == null) {
         return null;
      } else {
         int var3 = this.getLevel();
         int var2 = ((DefaultMutableTreeNode)var1).getLevel();
         Object var4;
         if (var2 > var3) {
            var2 -= var3;
            var4 = this;
         } else {
            var2 = var3 - var2;
            var4 = var1;
            var1 = this;
         }

         while (true) {
            Object var5 = var4;
            Object var6 = var1;
            if (var2 <= 0) {
               while (var6 != var5) {
                  TreeNode var7 = ((TreeNode)var6).getParent();
                  var4 = ((TreeNode)var5).getParent();
                  var5 = var4;
                  var6 = var7;
                  if (var7 == null) {
                     if (var7 == null && var4 == null) {
                        return null;
                     }

                     throw new Error("nodes should be null");
                  }
               }

               return (TreeNode)var6;
            }

            var1 = ((TreeNode)var1).getParent();
            var2--;
         }
      }
   }

   public int getSiblingCount() {
      TreeNode var1 = this.getParent();
      return var1 == null ? 1 : var1.getChildCount();
   }

   public Object getUserObject() {
      return this.userObject;
   }

   public Object[] getUserObjectPath() {
      TreeNode[] var3 = this.getPath();
      Object[] var2 = new Object[var3.length];

      for (int var1 = 0; var1 < var3.length; var1++) {
         var2[var1] = ((DefaultMutableTreeNode)var3[var1]).getUserObject();
      }

      return var2;
   }

   @Override
   public void insert(MutableTreeNode var1, int var2) {
      if (this.allowsChildren) {
         if (var1 != null) {
            if (!this.isNodeAncestor(var1)) {
               MutableTreeNode var3 = (MutableTreeNode)var1.getParent();
               if (var3 != null) {
                  var3.remove(var1);
               }

               var1.setParent(this);
               if (this.children == null) {
                  this.children = new Vector();
               }

               this.children.insertElementAt(var1, var2);
            } else {
               throw new IllegalArgumentException("new child is an ancestor");
            }
         } else {
            throw new IllegalArgumentException("new child is null");
         }
      } else {
         throw new IllegalStateException("node does not allow children");
      }
   }

   @Override
   public boolean isLeaf() {
      boolean var1;
      if (this.getChildCount() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isNodeAncestor(TreeNode var1) {
      if (var1 == null) {
         return false;
      } else {
         Object var2 = this;

         while (var2 != var1) {
            TreeNode var3 = ((TreeNode)var2).getParent();
            var2 = var3;
            if (var3 == null) {
               return false;
            }
         }

         return true;
      }
   }

   public boolean isNodeChild(TreeNode var1) {
      boolean var2 = false;
      if (var1 != null && this.getChildCount() != 0 && var1.getParent() == this) {
         var2 = true;
      }

      return var2;
   }

   public boolean isNodeDescendant(DefaultMutableTreeNode var1) {
      return var1 == null ? false : var1.isNodeAncestor(this);
   }

   public boolean isNodeRelated(DefaultMutableTreeNode var1) {
      boolean var2;
      if (var1 != null && this.getRoot() == var1.getRoot()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isNodeSibling(TreeNode var1) {
      boolean var3 = true;
      boolean var2 = true;
      if (var1 == null) {
         var3 = false;
      } else if (var1 != this) {
         TreeNode var4 = this.getParent();
         if (var4 == null || var4 != var1.getParent()) {
            var2 = false;
         }

         var3 = var2;
         if (var2) {
            if (!((DefaultMutableTreeNode)this.getParent()).isNodeChild(var1)) {
               throw new Error("sibling has different parent");
            }

            var3 = var2;
         }
      }

      return var3;
   }

   public boolean isRoot() {
      boolean var1;
      if (this.getParent() == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Enumeration pathFromAncestorEnumeration(TreeNode var1) {
      return new DefaultMutableTreeNode.PathBetweenNodesEnumeration(this, var1, this);
   }

   public Enumeration postorderEnumeration() {
      return new DefaultMutableTreeNode.PostorderEnumeration(this, this);
   }

   public Enumeration preorderEnumeration() {
      return new DefaultMutableTreeNode.PreorderEnumeration(this, this);
   }

   @Override
   public void remove(int var1) {
      MutableTreeNode var2 = (MutableTreeNode)this.getChildAt(var1);
      this.children.removeElementAt(var1);
      var2.setParent(null);
   }

   @Override
   public void remove(MutableTreeNode var1) {
      if (var1 != null) {
         if (this.isNodeChild(var1)) {
            this.remove(this.getIndex(var1));
         } else {
            throw new IllegalArgumentException("argument is not a child");
         }
      } else {
         throw new IllegalArgumentException("argument is null");
      }
   }

   public void removeAllChildren() {
      for (int var1 = this.getChildCount() - 1; var1 >= 0; var1--) {
         this.remove(var1);
      }
   }

   @Override
   public void removeFromParent() {
      MutableTreeNode var1 = (MutableTreeNode)this.getParent();
      if (var1 != null) {
         var1.remove(this);
      }
   }

   public void setAllowsChildren(boolean var1) {
      if (var1 != this.allowsChildren) {
         this.allowsChildren = var1;
         if (!var1) {
            this.removeAllChildren();
         }
      }
   }

   @Override
   public void setParent(MutableTreeNode var1) {
      this.parent = var1;
   }

   @Override
   public void setUserObject(Object var1) {
      this.userObject = var1;
   }

   @Override
   public String toString() {
      Object var1 = this.userObject;
      return var1 == null ? null : var1.toString();
   }

   final class BreadthFirstEnumeration implements Enumeration<TreeNode> {
      protected DefaultMutableTreeNode.BreadthFirstEnumeration.Queue queue;
      final DefaultMutableTreeNode this$0;

      public BreadthFirstEnumeration(DefaultMutableTreeNode var1, TreeNode var2) {
         this.this$0 = var1;
         Vector var3 = new Vector(1);
         var3.addElement(var2);
         DefaultMutableTreeNode.BreadthFirstEnumeration.Queue var4 = new DefaultMutableTreeNode.BreadthFirstEnumeration.Queue(this);
         this.queue = var4;
         var4.enqueue(var3.elements());
      }

      @Override
      public boolean hasMoreElements() {
         boolean var1;
         if (!this.queue.isEmpty() && ((Enumeration)this.queue.firstObject()).hasMoreElements()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public TreeNode nextElement() {
         Enumeration var1 = (Enumeration)this.queue.firstObject();
         TreeNode var2 = (TreeNode)var1.nextElement();
         Enumeration var3 = var2.children();
         if (!var1.hasMoreElements()) {
            this.queue.dequeue();
         }

         if (var3.hasMoreElements()) {
            this.queue.enqueue(var3);
         }

         return var2;
      }

      final class Queue {
         DefaultMutableTreeNode.BreadthFirstEnumeration.Queue.QNode head;
         DefaultMutableTreeNode.BreadthFirstEnumeration.Queue.QNode tail;
         final DefaultMutableTreeNode.BreadthFirstEnumeration this$1;

         Queue(DefaultMutableTreeNode.BreadthFirstEnumeration var1) {
            this.this$1 = var1;
         }

         public Object dequeue() {
            DefaultMutableTreeNode.BreadthFirstEnumeration.Queue.QNode var1 = this.head;
            if (var1 != null) {
               Object var4 = var1.object;
               DefaultMutableTreeNode.BreadthFirstEnumeration.Queue.QNode var2 = this.head;
               DefaultMutableTreeNode.BreadthFirstEnumeration.Queue.QNode var3 = var2.next;
               this.head = var3;
               if (var3 == null) {
                  this.tail = null;
               } else {
                  var2.next = null;
               }

               return var4;
            } else {
               throw new NoSuchElementException("No more elements");
            }
         }

         public void enqueue(Object var1) {
            if (this.head == null) {
               var1 = new DefaultMutableTreeNode.BreadthFirstEnumeration.Queue.QNode(this, var1, null);
               this.tail = var1;
               this.head = var1;
            } else {
               this.tail.next = new DefaultMutableTreeNode.BreadthFirstEnumeration.Queue.QNode(this, var1, null);
               this.tail = this.tail.next;
            }
         }

         public Object firstObject() {
            DefaultMutableTreeNode.BreadthFirstEnumeration.Queue.QNode var1 = this.head;
            if (var1 != null) {
               return var1.object;
            } else {
               throw new NoSuchElementException("No more elements");
            }
         }

         public boolean isEmpty() {
            boolean var1;
            if (this.head == null) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         final class QNode {
            public DefaultMutableTreeNode.BreadthFirstEnumeration.Queue.QNode next;
            public Object object;
            final DefaultMutableTreeNode.BreadthFirstEnumeration.Queue this$2;

            public QNode(
               DefaultMutableTreeNode.BreadthFirstEnumeration.Queue var1, Object var2, DefaultMutableTreeNode.BreadthFirstEnumeration.Queue.QNode var3
            ) {
               this.this$2 = var1;
               this.object = var2;
               this.next = var3;
            }
         }
      }
   }

   final class PathBetweenNodesEnumeration implements Enumeration<TreeNode> {
      protected Stack<TreeNode> stack;
      final DefaultMutableTreeNode this$0;

      public PathBetweenNodesEnumeration(DefaultMutableTreeNode var1, TreeNode var2, TreeNode var3) {
         this.this$0 = var1;
         if (var2 != null && var3 != null) {
            Stack var4 = new Stack();
            this.stack = var4;
            var4.push(var3);
            TreeNode var5 = var3;

            while (var5 != var2) {
               var5 = var5.getParent();
               if (var5 == null && var3 != var2) {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("node ");
                  var6.append(var2);
                  var6.append(" is not an ancestor of ");
                  var6.append(var3);
                  throw new IllegalArgumentException(var6.toString());
               }

               this.stack.push(var5);
            }
         } else {
            throw new IllegalArgumentException("argument is null");
         }
      }

      @Override
      public boolean hasMoreElements() {
         boolean var1;
         if (this.stack.size() > 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public TreeNode nextElement() {
         try {
            return this.stack.pop();
         } catch (EmptyStackException var2) {
            throw new NoSuchElementException("No more elements");
         }
      }
   }

   final class PostorderEnumeration implements Enumeration<TreeNode> {
      protected Enumeration<TreeNode> children;
      protected TreeNode root;
      protected Enumeration<TreeNode> subtree;
      final DefaultMutableTreeNode this$0;

      public PostorderEnumeration(DefaultMutableTreeNode var1, TreeNode var2) {
         this.this$0 = var1;
         this.root = var2;
         this.children = var2.children();
         this.subtree = DefaultMutableTreeNode.EMPTY_ENUMERATION;
      }

      @Override
      public boolean hasMoreElements() {
         boolean var1;
         if (this.root != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public TreeNode nextElement() {
         TreeNode var1;
         if (this.subtree.hasMoreElements()) {
            var1 = this.subtree.nextElement();
         } else if (this.children.hasMoreElements()) {
            DefaultMutableTreeNode.PostorderEnumeration var2 = this.this$0.new PostorderEnumeration(this.this$0, this.children.nextElement());
            this.subtree = var2;
            var1 = (TreeNode)var2.nextElement();
         } else {
            var1 = this.root;
            this.root = null;
         }

         return var1;
      }
   }

   final class PreorderEnumeration implements Enumeration<TreeNode> {
      protected Stack stack;
      final DefaultMutableTreeNode this$0;

      public PreorderEnumeration(DefaultMutableTreeNode var1, TreeNode var2) {
         this.this$0 = var1;
         Vector var3 = new Vector(1);
         var3.addElement(var2);
         Stack var4 = new Stack();
         this.stack = var4;
         var4.push(var3.elements());
      }

      @Override
      public boolean hasMoreElements() {
         boolean var1;
         if (!this.stack.empty() && ((Enumeration)this.stack.peek()).hasMoreElements()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public TreeNode nextElement() {
         Enumeration var2 = (Enumeration)this.stack.peek();
         TreeNode var1 = (TreeNode)var2.nextElement();
         Enumeration var3 = var1.children();
         if (!var2.hasMoreElements()) {
            this.stack.pop();
         }

         if (var3.hasMoreElements()) {
            this.stack.push(var3);
         }

         return var1;
      }
   }
}
