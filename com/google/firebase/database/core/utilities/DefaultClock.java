package com.google.firebase.database.core.utilities;

public class DefaultClock implements Clock {
   @Override
   public long millis() {
      return System.currentTimeMillis();
   }
}
