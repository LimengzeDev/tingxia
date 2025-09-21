package com.google.firebase.database.core.utilities;

public class OffsetClock implements Clock {
   private final Clock baseClock;
   private long offset = 0L;

   public OffsetClock(Clock var1, long var2) {
      this.baseClock = var1;
      this.offset = var2;
   }

   @Override
   public long millis() {
      return this.baseClock.millis() + this.offset;
   }

   public void setOffset(long var1) {
      this.offset = var1;
   }
}
