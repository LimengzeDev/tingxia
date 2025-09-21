package com.google.firebase.database.core;

import com.google.firebase.database.snapshot.EmptyNode;
import com.google.firebase.database.snapshot.Node;

public class SnapshotHolder {
   private Node rootNode;

   SnapshotHolder() {
      this.rootNode = EmptyNode.Empty();
   }

   public SnapshotHolder(Node var1) {
      this.rootNode = var1;
   }

   public Node getNode(Path var1) {
      return this.rootNode.getChild(var1);
   }

   public Node getRootNode() {
      return this.rootNode;
   }

   public void update(Path var1, Node var2) {
      this.rootNode = this.rootNode.updateChild(var1, var2);
   }
}
