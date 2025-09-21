package com.google.firebase.database.core;

import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.InternalHelpers;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.DataEvent;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.core.view.QuerySpec;

public class ChildEventRegistration extends EventRegistration {
   private final ChildEventListener eventListener;
   private final Repo repo;
   private final QuerySpec spec;

   public ChildEventRegistration(Repo var1, ChildEventListener var2, QuerySpec var3) {
      this.repo = var1;
      this.eventListener = var2;
      this.spec = var3;
   }

   @Override
   public EventRegistration clone(QuerySpec var1) {
      return new ChildEventRegistration(this.repo, this.eventListener, var1);
   }

   @Override
   public DataEvent createEvent(Change var1, QuerySpec var2) {
      DataSnapshot var3 = InternalHelpers.createDataSnapshot(
         InternalHelpers.createReference(this.repo, var2.getPath().child(var1.getChildKey())), var1.getIndexedNode()
      );
      String var4;
      if (var1.getPrevName() != null) {
         var4 = var1.getPrevName().asString();
      } else {
         var4 = null;
      }

      return new DataEvent(var1.getEventType(), this, var3, var4);
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof ChildEventRegistration) {
         var1 = var1;
         if (var1.eventListener.equals(this.eventListener) && var1.repo.equals(this.repo) && var1.spec.equals(this.spec)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void fireCancelEvent(DatabaseError var1) {
      this.eventListener.onCancelled(var1);
   }

   @Override
   public void fireEvent(DataEvent var1) {
      if (!this.isZombied()) {
         int var2 = <unrepresentable>.$SwitchMap$com$google$firebase$database$core$view$Event$EventType[var1.getEventType().ordinal()];
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 != 3) {
                  if (var2 == 4) {
                     this.eventListener.onChildRemoved(var1.getSnapshot());
                  }
               } else {
                  this.eventListener.onChildMoved(var1.getSnapshot(), var1.getPreviousName());
               }
            } else {
               this.eventListener.onChildChanged(var1.getSnapshot(), var1.getPreviousName());
            }
         } else {
            this.eventListener.onChildAdded(var1.getSnapshot(), var1.getPreviousName());
         }
      }
   }

   @Override
   public QuerySpec getQuerySpec() {
      return this.spec;
   }

   @Override
   Repo getRepo() {
      return this.repo;
   }

   @Override
   public int hashCode() {
      return (this.eventListener.hashCode() * 31 + this.repo.hashCode()) * 31 + this.spec.hashCode();
   }

   @Override
   public boolean isSameListener(EventRegistration var1) {
      boolean var2;
      if (var1 instanceof ChildEventRegistration && ((ChildEventRegistration)var1).eventListener.equals(this.eventListener)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean respondsTo(Event.EventType var1) {
      boolean var2;
      if (var1 != Event.EventType.VALUE) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public String toString() {
      return "ChildEventRegistration";
   }
}
