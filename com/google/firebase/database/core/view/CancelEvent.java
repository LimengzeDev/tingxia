package com.google.firebase.database.core.view;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.core.EventRegistration;
import com.google.firebase.database.core.Path;

public class CancelEvent implements Event {
   private final DatabaseError error;
   private final EventRegistration eventRegistration;
   private final Path path;

   public CancelEvent(EventRegistration var1, DatabaseError var2, Path var3) {
      this.eventRegistration = var1;
      this.path = var3;
      this.error = var2;
   }

   @Override
   public void fire() {
      this.eventRegistration.fireCancelEvent(this.error);
   }

   @Override
   public Path getPath() {
      return this.path;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getPath());
      var1.append(":CANCEL");
      return var1.toString();
   }
}
