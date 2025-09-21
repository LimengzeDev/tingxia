package com.google.firebase.database.core.view.filter;

import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.snapshot.ChildKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChildChangeAccumulator {
   private final Map<ChildKey, Change> changeMap = new HashMap<>();

   public List<Change> getChanges() {
      return new ArrayList<>(this.changeMap.values());
   }

   public void trackChildChange(Change var1) {
      Event.EventType var4 = var1.getEventType();
      ChildKey var6 = var1.getChildKey();
      boolean var2;
      if (var4 != Event.EventType.CHILD_ADDED && var4 != Event.EventType.CHILD_CHANGED && var4 != Event.EventType.CHILD_REMOVED) {
         var2 = false;
      } else {
         var2 = true;
      }

      Utilities.hardAssert(var2, "Only child changes supported for tracking");
      Utilities.hardAssert(var1.getChildKey().isPriorityChildName() ^ true);
      if (this.changeMap.containsKey(var6)) {
         Change var3 = this.changeMap.get(var6);
         Event.EventType var5 = var3.getEventType();
         if (var4 == Event.EventType.CHILD_ADDED && var5 == Event.EventType.CHILD_REMOVED) {
            this.changeMap.put(var1.getChildKey(), Change.childChangedChange(var6, var1.getIndexedNode(), var3.getIndexedNode()));
         } else if (var4 == Event.EventType.CHILD_REMOVED && var5 == Event.EventType.CHILD_ADDED) {
            this.changeMap.remove(var6);
         } else if (var4 == Event.EventType.CHILD_REMOVED && var5 == Event.EventType.CHILD_CHANGED) {
            this.changeMap.put(var6, Change.childRemovedChange(var6, var3.getOldIndexedNode()));
         } else if (var4 == Event.EventType.CHILD_CHANGED && var5 == Event.EventType.CHILD_ADDED) {
            this.changeMap.put(var6, Change.childAddedChange(var6, var1.getIndexedNode()));
         } else {
            if (var4 != Event.EventType.CHILD_CHANGED || var5 != Event.EventType.CHILD_CHANGED) {
               StringBuilder var7 = new StringBuilder();
               var7.append("Illegal combination of changes: ");
               var7.append(var1);
               var7.append(" occurred after ");
               var7.append(var3);
               throw new IllegalStateException(var7.toString());
            }

            this.changeMap.put(var6, Change.childChangedChange(var6, var1.getIndexedNode(), var3.getOldIndexedNode()));
         }
      } else {
         this.changeMap.put(var1.getChildKey(), var1);
      }
   }
}
