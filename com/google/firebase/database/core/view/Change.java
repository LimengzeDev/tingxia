package com.google.firebase.database.core.view;

import com.google.firebase.database.snapshot.ChildKey;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.Node;

public class Change {
   private final ChildKey childKey;
   private final Event.EventType eventType;
   private final IndexedNode indexedNode;
   private final IndexedNode oldIndexedNode;
   private final ChildKey prevName;

   private Change(Event.EventType var1, IndexedNode var2, ChildKey var3, ChildKey var4, IndexedNode var5) {
      this.eventType = var1;
      this.indexedNode = var2;
      this.childKey = var3;
      this.prevName = var4;
      this.oldIndexedNode = var5;
   }

   public static Change childAddedChange(ChildKey var0, IndexedNode var1) {
      return new Change(Event.EventType.CHILD_ADDED, var1, var0, null, null);
   }

   public static Change childAddedChange(ChildKey var0, Node var1) {
      return childAddedChange(var0, IndexedNode.from(var1));
   }

   public static Change childChangedChange(ChildKey var0, IndexedNode var1, IndexedNode var2) {
      return new Change(Event.EventType.CHILD_CHANGED, var1, var0, null, var2);
   }

   public static Change childChangedChange(ChildKey var0, Node var1, Node var2) {
      return childChangedChange(var0, IndexedNode.from(var1), IndexedNode.from(var2));
   }

   public static Change childMovedChange(ChildKey var0, IndexedNode var1) {
      return new Change(Event.EventType.CHILD_MOVED, var1, var0, null, null);
   }

   public static Change childMovedChange(ChildKey var0, Node var1) {
      return childMovedChange(var0, IndexedNode.from(var1));
   }

   public static Change childRemovedChange(ChildKey var0, IndexedNode var1) {
      return new Change(Event.EventType.CHILD_REMOVED, var1, var0, null, null);
   }

   public static Change childRemovedChange(ChildKey var0, Node var1) {
      return childRemovedChange(var0, IndexedNode.from(var1));
   }

   public static Change valueChange(IndexedNode var0) {
      return new Change(Event.EventType.VALUE, var0, null, null, null);
   }

   public Change changeWithPrevName(ChildKey var1) {
      return new Change(this.eventType, this.indexedNode, this.childKey, var1, this.oldIndexedNode);
   }

   public ChildKey getChildKey() {
      return this.childKey;
   }

   public Event.EventType getEventType() {
      return this.eventType;
   }

   public IndexedNode getIndexedNode() {
      return this.indexedNode;
   }

   public IndexedNode getOldIndexedNode() {
      return this.oldIndexedNode;
   }

   public ChildKey getPrevName() {
      return this.prevName;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Change: ");
      var1.append(this.eventType);
      var1.append(" ");
      var1.append(this.childKey);
      return var1.toString();
   }
}
