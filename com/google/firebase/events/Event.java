package com.google.firebase.events;

import com.google.firebase.components.Preconditions;

public class Event<T> {
   private final T payload;
   private final Class<T> type;

   public Event(Class<T> var1, T var2) {
      this.type = Preconditions.checkNotNull(var1);
      this.payload = Preconditions.checkNotNull((T)var2);
   }

   public T getPayload() {
      return this.payload;
   }

   public Class<T> getType() {
      return this.type;
   }

   @Override
   public String toString() {
      return String.format("Event{type: %s, payload: %s}", this.type, this.payload);
   }
}
