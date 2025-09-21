package com.google.android.exoplayer2.source.chunk;

import java.util.NoSuchElementException;

public abstract class BaseMediaChunkIterator implements MediaChunkIterator {
   private long currentIndex;
   private final long fromIndex;
   private final long toIndex;

   public BaseMediaChunkIterator(long var1, long var3) {
      this.fromIndex = var1;
      this.toIndex = var3;
      this.reset();
   }

   protected final void checkInBounds() {
      long var1 = this.currentIndex;
      if (var1 < this.fromIndex || var1 > this.toIndex) {
         throw new NoSuchElementException();
      }
   }

   protected final long getCurrentIndex() {
      return this.currentIndex;
   }

   @Override
   public boolean isEnded() {
      boolean var1;
      if (this.currentIndex > this.toIndex) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean next() {
      this.currentIndex++;
      return this.isEnded() ^ true;
   }

   @Override
   public void reset() {
      this.currentIndex = this.fromIndex - 1L;
   }
}
