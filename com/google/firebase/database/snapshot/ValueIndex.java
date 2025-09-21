package com.google.firebase.database.snapshot;

public class ValueIndex extends Index {
   private static final ValueIndex INSTANCE = new ValueIndex();

   private ValueIndex() {
   }

   public static ValueIndex getInstance() {
      return INSTANCE;
   }

   public int compare(NamedNode var1, NamedNode var2) {
      int var3 = var1.getNode().compareTo(var2.getNode());
      return var3 == 0 ? var1.getName().compareTo(var2.getName()) : var3;
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof ValueIndex;
   }

   @Override
   public String getQueryDefinition() {
      return ".value";
   }

   @Override
   public int hashCode() {
      return 4;
   }

   @Override
   public boolean isDefinedOn(Node var1) {
      return true;
   }

   @Override
   public NamedNode makePost(ChildKey var1, Node var2) {
      return new NamedNode(var1, var2);
   }

   @Override
   public NamedNode maxPost() {
      return new NamedNode(ChildKey.getMaxName(), Node.MAX_NODE);
   }

   @Override
   public String toString() {
      return "ValueIndex";
   }
}
