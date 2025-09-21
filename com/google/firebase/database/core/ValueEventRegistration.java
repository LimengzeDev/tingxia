package com.google.firebase.database.core;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.InternalHelpers;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.database.core.view.Change;
import com.google.firebase.database.core.view.DataEvent;
import com.google.firebase.database.core.view.Event;
import com.google.firebase.database.core.view.QuerySpec;

public class ValueEventRegistration extends EventRegistration {
   private final ValueEventListener eventListener;
   private final Repo repo;
   private final QuerySpec spec;

   public ValueEventRegistration(Repo var1, ValueEventListener var2, QuerySpec var3) {
      this.repo = var1;
      this.eventListener = var2;
      this.spec = var3;
   }

   @Override
   public EventRegistration clone(QuerySpec var1) {
      return new ValueEventRegistration(this.repo, this.eventListener, var1);
   }

   @Override
   public DataEvent createEvent(Change var1, QuerySpec var2) {
      DataSnapshot var3 = InternalHelpers.createDataSnapshot(InternalHelpers.createReference(this.repo, var2.getPath()), var1.getIndexedNode());
      return new DataEvent(Event.EventType.VALUE, this, var3, null);
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof ValueEventRegistration) {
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
         this.eventListener.onDataChange(var1.getSnapshot());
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
      if (var1 instanceof ValueEventRegistration && ((ValueEventRegistration)var1).eventListener.equals(this.eventListener)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean respondsTo(Event.EventType var1) {
      boolean var2;
      if (var1 == Event.EventType.VALUE) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public String toString() {
      return "ValueEventRegistration";
   }
}
