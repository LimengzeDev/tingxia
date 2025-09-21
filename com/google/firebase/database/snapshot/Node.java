package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import java.util.Iterator;

public interface Node extends Comparable<Node>, Iterable<NamedNode> {
   ChildrenNode MAX_NODE = new ChildrenNode() {
      @Override
      public int compareTo(Node var1) {
         byte var2;
         if (var1 == this) {
            var2 = 0;
         } else {
            var2 = 1;
         }

         return var2;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2;
         if (var1 == this) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public Node getImmediateChild(ChildKey var1) {
         return (Node)(var1.isPriorityChildName() ? this.getPriority() : EmptyNode.Empty());
      }

      @Override
      public Node getPriority() {
         return this;
      }

      @Override
      public boolean hasChild(ChildKey var1) {
         return false;
      }

      @Override
      public boolean isEmpty() {
         return false;
      }

      @Override
      public String toString() {
         return "<Max Node>";
      }
   };

   Node getChild(Path var1);

   int getChildCount();

   String getHash();

   String getHashRepresentation(Node.HashVersion var1);

   Node getImmediateChild(ChildKey var1);

   ChildKey getPredecessorChildKey(ChildKey var1);

   Node getPriority();

   ChildKey getSuccessorChildKey(ChildKey var1);

   Object getValue();

   Object getValue(boolean var1);

   boolean hasChild(ChildKey var1);

   boolean isEmpty();

   boolean isLeafNode();

   Iterator<NamedNode> reverseIterator();

   Node updateChild(Path var1, Node var2);

   Node updateImmediateChild(ChildKey var1, Node var2);

   Node updatePriority(Node var1);

   public static enum HashVersion {
      V1,
      V2;
      private static final Node.HashVersion[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         Node.HashVersion var0 = new Node.HashVersion();
         V1 = var0;
         Node.HashVersion var1 = new Node.HashVersion();
         V2 = var1;
         $VALUES = new Node.HashVersion[]{var0, var1};
      }
   }
}
