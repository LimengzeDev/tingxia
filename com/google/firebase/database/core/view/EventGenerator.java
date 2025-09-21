package com.google.firebase.database.core.view;

import com.google.firebase.database.core.EventRegistration;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.snapshot.Index;
import com.google.firebase.database.snapshot.IndexedNode;
import com.google.firebase.database.snapshot.NamedNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class EventGenerator {
   private final Index index;
   private final QuerySpec query;

   public EventGenerator(QuerySpec var1) {
      this.query = var1;
      this.index = var1.getIndex();
   }

   private Comparator<Change> changeComparator() {
      return new Comparator<Change>(this) {
         final EventGenerator this$0;

         {
            this.this$0 = var1;
         }

         public int compare(Change var1, Change var2) {
            boolean var3;
            if (var1.getChildKey() != null && var2.getChildKey() != null) {
               var3 = true;
            } else {
               var3 = false;
            }

            Utilities.hardAssert(var3);
            NamedNode var4 = new NamedNode(var1.getChildKey(), var1.getIndexedNode().getNode());
            NamedNode var5 = new NamedNode(var2.getChildKey(), var2.getIndexedNode().getNode());
            return this.this$0.index.compare(var4, var5);
         }
      };
   }

   private DataEvent generateEvent(Change var1, EventRegistration var2, IndexedNode var3) {
      Change var4 = var1;
      if (!var1.getEventType().equals(Event.EventType.VALUE)) {
         if (var1.getEventType().equals(Event.EventType.CHILD_REMOVED)) {
            var4 = var1;
         } else {
            var4 = var1.changeWithPrevName(var3.getPredecessorChildName(var1.getChildKey(), var1.getIndexedNode().getNode(), this.index));
         }
      }

      return var2.createEvent(var4, this.query);
   }

   private void generateEventsForType(List<DataEvent> var1, Event.EventType var2, List<Change> var3, List<EventRegistration> var4, IndexedNode var5) {
      ArrayList var6 = new ArrayList();

      for (Change var7 : var3) {
         if (var7.getEventType().equals(var2)) {
            var6.add(var7);
         }
      }

      Collections.sort(var6, this.changeComparator());

      for (Change var11 : var6) {
         for (EventRegistration var8 : var4) {
            if (var8.respondsTo(var2)) {
               var1.add(this.generateEvent(var11, var8, var5));
            }
         }
      }
   }

   public List<DataEvent> generateEventsForChanges(List<Change> var1, IndexedNode var2, List<EventRegistration> var3) {
      ArrayList var6 = new ArrayList();
      ArrayList var7 = new ArrayList();

      for (Change var5 : var1) {
         if (var5.getEventType().equals(Event.EventType.CHILD_CHANGED)
            && this.index.indexedValueChanged(var5.getOldIndexedNode().getNode(), var5.getIndexedNode().getNode())) {
            var7.add(Change.childMovedChange(var5.getChildKey(), var5.getIndexedNode()));
         }
      }

      this.generateEventsForType(var6, Event.EventType.CHILD_REMOVED, var1, var3, var2);
      this.generateEventsForType(var6, Event.EventType.CHILD_ADDED, var1, var3, var2);
      this.generateEventsForType(var6, Event.EventType.CHILD_MOVED, var7, var3, var2);
      this.generateEventsForType(var6, Event.EventType.CHILD_CHANGED, var1, var3, var2);
      this.generateEventsForType(var6, Event.EventType.VALUE, var1, var3, var2);
      return var6;
   }
}
