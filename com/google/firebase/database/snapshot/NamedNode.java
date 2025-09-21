package com.google.firebase.database.snapshot;

public final class NamedNode {
   private static final NamedNode MAX_NODE = new NamedNode(ChildKey.getMaxName(), Node.MAX_NODE);
   private static final NamedNode MIN_NODE = new NamedNode(ChildKey.getMinName(), EmptyNode.Empty());
   private final ChildKey name;
   private final Node node;

   public NamedNode(ChildKey var1, Node var2) {
      this.name = var1;
      this.node = var2;
   }

   public static NamedNode getMaxNode() {
      return MAX_NODE;
   }

   public static NamedNode getMinNode() {
      return MIN_NODE;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         return !this.name.equals(var1.name) ? false : this.node.equals(var1.node);
      } else {
         return false;
      }
   }

   public ChildKey getName() {
      return this.name;
   }

   public Node getNode() {
      return this.node;
   }

   @Override
   public int hashCode() {
      return this.name.hashCode() * 31 + this.node.hashCode();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("NamedNode{name=");
      var1.append(this.name);
      var1.append(", node=");
      var1.append(this.node);
      var1.append('}');
      return var1.toString();
   }
}
