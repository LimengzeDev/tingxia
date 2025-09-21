package com.google.firebase.database.snapshot;

public class PriorityIndex extends Index {
   private static final PriorityIndex INSTANCE = new PriorityIndex();

   private PriorityIndex() {
   }

   public static PriorityIndex getInstance() {
      return INSTANCE;
   }

   public int compare(NamedNode var1, NamedNode var2) {
      Node var4 = var1.getNode().getPriority();
      Node var3 = var2.getNode().getPriority();
      return NodeUtilities.nameAndPriorityCompare(var1.getName(), var4, var2.getName(), var3);
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof PriorityIndex;
   }

   @Override
   public String getQueryDefinition() {
      throw new IllegalArgumentException("Can't get query definition on priority index!");
   }

   @Override
   public int hashCode() {
      return 3155577;
   }

   @Override
   public boolean isDefinedOn(Node var1) {
      return var1.getPriority().isEmpty() ^ true;
   }

   @Override
   public NamedNode makePost(ChildKey var1, Node var2) {
      return new NamedNode(var1, new StringNode("[PRIORITY-POST]", var2));
   }

   @Override
   public NamedNode maxPost() {
      return this.makePost(ChildKey.getMaxName(), Node.MAX_NODE);
   }

   @Override
   public String toString() {
      return "PriorityIndex";
   }
}
