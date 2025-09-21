package com.google.firebase.database.core;

import com.google.firebase.database.core.view.CacheNode;
import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.NamedNode;
import com.google.firebase.database.snapshot.Node;
import java.util.Collections;
import java.util.List;

public class WriteTreeRef {
   private final Path treePath;
   private final WriteTree writeTree;

   public WriteTreeRef(Path var1, WriteTree var2) {
      this.treePath = var1;
      this.writeTree = var2;
   }

   public Node calcCompleteChild(ChildKey var1, CacheNode var2) {
      return this.writeTree.calcCompleteChild(this.treePath, var1, var2);
   }

   public Node calcCompleteEventCache(Node var1) {
      return this.calcCompleteEventCache(var1, Collections.emptyList());
   }

   public Node calcCompleteEventCache(Node var1, List<Long> var2) {
      return this.calcCompleteEventCache(var1, var2, false);
   }

   public Node calcCompleteEventCache(Node var1, List<Long> var2, boolean var3) {
      return this.writeTree.calcCompleteEventCache(this.treePath, var1, var2, var3);
   }

   public Node calcCompleteEventChildren(Node var1) {
      return this.writeTree.calcCompleteEventChildren(this.treePath, var1);
   }

   public Node calcEventCacheAfterServerOverwrite(Path var1, Node var2, Node var3) {
      return this.writeTree.calcEventCacheAfterServerOverwrite(this.treePath, var1, var2, var3);
   }

   public NamedNode calcNextNodeAfterPost(Node var1, NamedNode var2, boolean var3, Index var4) {
      return this.writeTree.calcNextNodeAfterPost(this.treePath, var1, var2, var3, var4);
   }

   public WriteTreeRef child(ChildKey var1) {
      return new WriteTreeRef(this.treePath.child(var1), this.writeTree);
   }

   public Node shadowingWrite(Path var1) {
      return this.writeTree.shadowingWrite(this.treePath.child(var1));
   }
}
