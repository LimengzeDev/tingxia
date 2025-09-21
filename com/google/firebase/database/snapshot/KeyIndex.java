package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.utilities.Utilities;

public class KeyIndex extends Index {
   private static final KeyIndex INSTANCE = new KeyIndex();

   private KeyIndex() {
   }

   public static KeyIndex getInstance() {
      return INSTANCE;
   }

   public int compare(NamedNode var1, NamedNode var2) {
      return var1.getName().compareTo(var2.getName());
   }

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof KeyIndex;
   }

   @Override
   public String getQueryDefinition() {
      return ".key";
   }

   @Override
   public int hashCode() {
      return 37;
   }

   @Override
   public boolean isDefinedOn(Node var1) {
      return true;
   }

   @Override
   public NamedNode makePost(ChildKey var1, Node var2) {
      Utilities.hardAssert(var2 instanceof StringNode);
      return new NamedNode(ChildKey.fromString((String)var2.getValue()), EmptyNode.Empty());
   }

   @Override
   public NamedNode maxPost() {
      return NamedNode.getMaxNode();
   }

   @Override
   public String toString() {
      return "KeyIndex";
   }
}
