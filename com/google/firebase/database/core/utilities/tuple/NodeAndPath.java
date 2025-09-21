package com.google.firebase.database.core.utilities.tuple;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.snapshot.Node;

public class NodeAndPath {
   private Node node;
   private Path path;

   public NodeAndPath(Node var1, Path var2) {
      this.node = var1;
      this.path = var2;
   }

   public Node getNode() {
      return this.node;
   }

   public Path getPath() {
      return this.path;
   }

   public void setNode(Node var1) {
      this.node = var1;
   }

   public void setPath(Path var1) {
      this.path = var1;
   }
}
