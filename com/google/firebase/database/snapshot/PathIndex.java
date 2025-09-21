package com.google.firebase.database.snapshot;

import com.google.firebase.database.core.Path;

public final class PathIndex extends Index {
   private final Path indexPath;

   public PathIndex(Path var1) {
      if (var1.size() == 1 && var1.getFront().isPriorityChildName()) {
         throw new IllegalArgumentException("Can't create PathIndex with '.priority' as key. Please use PriorityIndex instead!");
      } else {
         this.indexPath = var1;
      }
   }

   public int compare(NamedNode var1, NamedNode var2) {
      int var3 = var1.getNode().getChild(this.indexPath).compareTo(var2.getNode().getChild(this.indexPath));
      return var3 == 0 ? var1.getName().compareTo(var2.getName()) : var3;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         return this.indexPath.equals(var1.indexPath);
      } else {
         return false;
      }
   }

   @Override
   public String getQueryDefinition() {
      return this.indexPath.wireFormat();
   }

   @Override
   public int hashCode() {
      return this.indexPath.hashCode();
   }

   @Override
   public boolean isDefinedOn(Node var1) {
      return var1.getChild(this.indexPath).isEmpty() ^ true;
   }

   @Override
   public NamedNode makePost(ChildKey var1, Node var2) {
      return new NamedNode(var1, EmptyNode.Empty().updateChild(this.indexPath, var2));
   }

   @Override
   public NamedNode maxPost() {
      Node var1 = EmptyNode.Empty().updateChild(this.indexPath, Node.MAX_NODE);
      return new NamedNode(ChildKey.getMaxName(), var1);
   }
}
