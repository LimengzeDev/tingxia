package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import java.util.Collections;
import java.util.Iterator;

public class EmptyNode extends ChildrenNode implements Node {
   private static final EmptyNode empty = new EmptyNode();

   private EmptyNode() {
   }

   public static EmptyNode Empty() {
      return empty;
   }

   @Override
   public int compareTo(Node var1) {
      byte var2;
      if (var1.isEmpty()) {
         var2 = 0;
      } else {
         var2 = -1;
      }

      return var2;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof EmptyNode;
      boolean var2 = true;
      if (var3) {
         return true;
      } else {
         if (var1 instanceof Node) {
            var1 = var1;
            if (var1.isEmpty() && this.getPriority().equals(var1.getPriority())) {
               return var2;
            }
         }

         return false;
      }
   }

   @Override
   public Node getChild(Path var1) {
      return this;
   }

   @Override
   public int getChildCount() {
      return 0;
   }

   @Override
   public String getHash() {
      return "";
   }

   @Override
   public String getHashRepresentation(Node.HashVersion var1) {
      return "";
   }

   @Override
   public Node getImmediateChild(ChildKey var1) {
      return this;
   }

   @Override
   public ChildKey getPredecessorChildKey(ChildKey var1) {
      return null;
   }

   @Override
   public Node getPriority() {
      return this;
   }

   @Override
   public ChildKey getSuccessorChildKey(ChildKey var1) {
      return null;
   }

   @Override
   public Object getValue() {
      return null;
   }

   @Override
   public Object getValue(boolean var1) {
      return null;
   }

   @Override
   public boolean hasChild(ChildKey var1) {
      return false;
   }

   @Override
   public int hashCode() {
      return 0;
   }

   @Override
   public boolean isEmpty() {
      return true;
   }

   @Override
   public boolean isLeafNode() {
      return false;
   }

   @Override
   public Iterator<NamedNode> iterator() {
      return Collections.<NamedNode>emptyList().iterator();
   }

   @Override
   public Iterator<NamedNode> reverseIterator() {
      return Collections.<NamedNode>emptyList().iterator();
   }

   @Override
   public String toString() {
      return "<Empty Node>";
   }

   @Override
   public Node updateChild(Path var1, Node var2) {
      if (var1.isEmpty()) {
         return var2;
      } else {
         ChildKey var3 = var1.getFront();
         return this.updateImmediateChild(var3, this.getImmediateChild(var3).updateChild(var1.popFront(), var2));
      }
   }

   @Override
   public Node updateImmediateChild(ChildKey var1, Node var2) {
      if (var2.isEmpty()) {
         return this;
      } else {
         return (Node)(var1.isPriorityChildName() ? this : new ChildrenNode().updateImmediateChild(var1, var2));
      }
   }

   public EmptyNode updatePriority(Node var1) {
      return this;
   }
}
