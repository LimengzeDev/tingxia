package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;
import java.util.Comparator;

public abstract class Index implements Comparator<NamedNode> {
   public static Index fromQueryDefinition(String var0) {
      if (var0.equals(".value")) {
         return ValueIndex.getInstance();
      } else if (var0.equals(".key")) {
         return KeyIndex.getInstance();
      } else if (!var0.equals(".priority")) {
         return new PathIndex(new Path(var0));
      } else {
         throw new IllegalStateException("queryDefinition shouldn't ever be .priority since it's the default");
      }
   }

   public int compare(NamedNode var1, NamedNode var2, boolean var3) {
      return var3 ? this.compare(var2, var1) : this.compare(var1, var2);
   }

   public abstract String getQueryDefinition();

   public boolean indexedValueChanged(Node var1, Node var2) {
      boolean var3;
      if (this.compare(new NamedNode(ChildKey.getMinName(), var1), new NamedNode(ChildKey.getMinName(), var2)) != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public abstract boolean isDefinedOn(Node var1);

   public abstract NamedNode makePost(ChildKey var1, Node var2);

   public abstract NamedNode maxPost();

   public NamedNode minPost() {
      return NamedNode.getMinNode();
   }
}
