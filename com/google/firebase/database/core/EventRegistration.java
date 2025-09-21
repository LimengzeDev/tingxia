package com.google.firebase.database.core;

import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.DataEvent;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.core.view.QuerySpec;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class EventRegistration {
   private boolean isUserInitiated;
   private EventRegistrationZombieListener listener;
   private AtomicBoolean zombied = new AtomicBoolean(false);

   public EventRegistration() {
      this.isUserInitiated = false;
   }

   public abstract EventRegistration clone(QuerySpec var1);

   public abstract DataEvent createEvent(Change var1, QuerySpec var2);

   public abstract void fireCancelEvent(DatabaseError var1);

   public abstract void fireEvent(DataEvent var1);

   public abstract QuerySpec getQuerySpec();

   Repo getRepo() {
      return null;
   }

   public abstract boolean isSameListener(EventRegistration var1);

   public boolean isUserInitiated() {
      return this.isUserInitiated;
   }

   public boolean isZombied() {
      return this.zombied.get();
   }

   public abstract boolean respondsTo(Event.EventType var1);

   public void setIsUserInitiated(boolean var1) {
      this.isUserInitiated = var1;
   }

   public void setOnZombied(EventRegistrationZombieListener var1) {
      boolean var3 = this.isZombied();
      boolean var2 = true;
      Utilities.hardAssert(var3 ^ true);
      if (this.listener != null) {
         var2 = false;
      }

      Utilities.hardAssert(var2);
      this.listener = var1;
   }

   public void zombify() {
      if (this.zombied.compareAndSet(false, true)) {
         EventRegistrationZombieListener var1 = this.listener;
         if (var1 != null) {
            var1.onZombied(this);
            this.listener = null;
         }
      }
   }
}
