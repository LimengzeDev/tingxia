package com.google.firebase.database.core.view;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.core.EventRegistration;
import com.google.firebase.database.core.Path;

public class DataEvent implements Event {
   private final EventRegistration eventRegistration;
   private final Event.EventType eventType;
   private final String prevName;
   private final DataSnapshot snapshot;

   public DataEvent(Event.EventType var1, EventRegistration var2, DataSnapshot var3, String var4) {
      this.eventType = var1;
      this.eventRegistration = var2;
      this.snapshot = var3;
      this.prevName = var4;
   }

   @Override
   public void fire() {
      this.eventRegistration.fireEvent(this);
   }

   public Event.EventType getEventType() {
      return this.eventType;
   }

   @Override
   public Path getPath() {
      Path var1 = this.snapshot.getRef().getPath();
      return this.eventType == Event.EventType.VALUE ? var1 : var1.getParent();
   }

   public String getPreviousName() {
      return this.prevName;
   }

   public DataSnapshot getSnapshot() {
      return this.snapshot;
   }

   @Override
   public String toString() {
      if (this.eventType == Event.EventType.VALUE) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.getPath());
         var2.append(": ");
         var2.append(this.eventType);
         var2.append(": ");
         var2.append(this.snapshot.getValue(true));
         return var2.toString();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.getPath());
         var1.append(": ");
         var1.append(this.eventType);
         var1.append(": { ");
         var1.append(this.snapshot.getKey());
         var1.append(": ");
         var1.append(this.snapshot.getValue(true));
         var1.append(" }");
         return var1.toString();
      }
   }
}
