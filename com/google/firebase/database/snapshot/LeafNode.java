package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.utilities.Utilities;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

public abstract class LeafNode<T extends LeafNode> implements Node {
   private String lazyHash;
   protected final Node priority;

   LeafNode(Node var1) {
      this.priority = var1;
   }

   private static int compareLongDoubleNodes(LongNode var0, DoubleNode var1) {
      return Double.valueOf((double)((Long)var0.getValue()).longValue()).compareTo((Double)var1.getValue());
   }

   protected abstract int compareLeafValues(T var1);

   public int compareTo(Node var1) {
      if (var1.isEmpty()) {
         return 1;
      } else if (var1 instanceof ChildrenNode) {
         return -1;
      } else {
         Utilities.hardAssert(var1.isLeafNode(), "Node is not leaf node!");
         if (this instanceof LongNode && var1 instanceof DoubleNode) {
            return compareLongDoubleNodes((LongNode)this, (DoubleNode)var1);
         } else {
            return this instanceof DoubleNode && var1 instanceof LongNode
               ? compareLongDoubleNodes((LongNode)var1, (DoubleNode)this) * -1
               : this.leafCompare((LeafNode<?>)var1);
         }
      }
   }

   @Override
   public abstract boolean equals(Object var1);

   @Override
   public Node getChild(Path var1) {
      if (var1.isEmpty()) {
         return this;
      } else {
         return (Node)(var1.getFront().isPriorityChildName() ? this.priority : EmptyNode.Empty());
      }
   }

   @Override
   public int getChildCount() {
      return 0;
   }

   @Override
   public String getHash() {
      if (this.lazyHash == null) {
         this.lazyHash = Utilities.sha1HexDigest(this.getHashRepresentation(Node.HashVersion.V1));
      }

      return this.lazyHash;
   }

   @Override
   public Node getImmediateChild(ChildKey var1) {
      return (Node)(var1.isPriorityChildName() ? this.priority : EmptyNode.Empty());
   }

   protected abstract LeafNode.LeafType getLeafType();

   @Override
   public ChildKey getPredecessorChildKey(ChildKey var1) {
      return null;
   }

   @Override
   public Node getPriority() {
      return this.priority;
   }

   protected String getPriorityHash(Node.HashVersion var1) {
      int var2 = <unrepresentable>.$SwitchMap$com$google$firebase$database$snapshot$Node$HashVersion[var1.ordinal()];
      if (var2 != 1 && var2 != 2) {
         StringBuilder var4 = new StringBuilder();
         var4.append("Unknown hash version: ");
         var4.append(var1);
         throw new IllegalArgumentException(var4.toString());
      } else if (this.priority.isEmpty()) {
         return "";
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("priority:");
         var3.append(this.priority.getHashRepresentation(var1));
         var3.append(":");
         return var3.toString();
      }
   }

   @Override
   public ChildKey getSuccessorChildKey(ChildKey var1) {
      return null;
   }

   @Override
   public Object getValue(boolean var1) {
      if (var1 && !this.priority.isEmpty()) {
         HashMap var2 = new HashMap();
         var2.put(".value", this.getValue());
         var2.put(".priority", this.priority.getValue());
         return var2;
      } else {
         return this.getValue();
      }
   }

   @Override
   public boolean hasChild(ChildKey var1) {
      return false;
   }

   @Override
   public abstract int hashCode();

   @Override
   public boolean isEmpty() {
      return false;
   }

   @Override
   public boolean isLeafNode() {
      return true;
   }

   @Override
   public Iterator<NamedNode> iterator() {
      return Collections.<NamedNode>emptyList().iterator();
   }

   protected int leafCompare(LeafNode<?> var1) {
      LeafNode.LeafType var2 = this.getLeafType();
      LeafNode.LeafType var3 = var1.getLeafType();
      return var2.equals(var3) ? this.compareLeafValues((T)var1) : var2.compareTo(var3);
   }

   @Override
   public Iterator<NamedNode> reverseIterator() {
      return Collections.<NamedNode>emptyList().iterator();
   }

   @Override
   public String toString() {
      String var1 = this.getValue(true).toString();
      if (var1.length() > 100) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var1.substring(0, 100));
         var2.append("...");
         var1 = var2.toString();
      }

      return var1;
   }

   @Override
   public Node updateChild(Path var1, Node var2) {
      ChildKey var6 = var1.getFront();
      if (var6 == null) {
         return var2;
      } else if (var2.isEmpty() && !var6.isPriorityChildName()) {
         return this;
      } else {
         boolean var5 = var1.getFront().isPriorityChildName();
         boolean var4 = true;
         boolean var3 = var4;
         if (var5) {
            if (var1.size() == 1) {
               var3 = var4;
            } else {
               var3 = false;
            }
         }

         Utilities.hardAssert(var3);
         return this.updateImmediateChild(var6, EmptyNode.Empty().updateChild(var1.popFront(), var2));
      }
   }

   @Override
   public Node updateImmediateChild(ChildKey var1, Node var2) {
      if (var1.isPriorityChildName()) {
         return this.updatePriority(var2);
      } else {
         return (Node)(var2.isEmpty() ? this : EmptyNode.Empty().updateImmediateChild(var1, var2).updatePriority(this.priority));
      }
   }

   protected static enum LeafType {
      Boolean,
      DeferredValue,
      Number,
      String;
      private static final LeafNode.LeafType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         LeafNode.LeafType var3 = new LeafNode.LeafType();
         DeferredValue = var3;
         LeafNode.LeafType var0 = new LeafNode.LeafType();
         Boolean = var0;
         LeafNode.LeafType var2 = new LeafNode.LeafType();
         Number = var2;
         LeafNode.LeafType var1 = new LeafNode.LeafType();
         String = var1;
         $VALUES = new LeafNode.LeafType[]{var3, var0, var2, var1};
      }
   }
}
