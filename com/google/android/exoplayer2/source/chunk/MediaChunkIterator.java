package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.upstream.DataSpec;
import java.util.NoSuchElementException;

public interface MediaChunkIterator {
   MediaChunkIterator EMPTY = new MediaChunkIterator() {
      @Override
      public long getChunkEndTimeUs() {
         throw new NoSuchElementException();
      }

      @Override
      public long getChunkStartTimeUs() {
         throw new NoSuchElementException();
      }

      @Override
      public DataSpec getDataSpec() {
         throw new NoSuchElementException();
      }

      @Override
      public boolean isEnded() {
         return true;
      }

      @Override
      public boolean next() {
         return false;
      }

      @Override
      public void reset() {
      }
   };

   long getChunkEndTimeUs();

   long getChunkStartTimeUs();

   DataSpec getDataSpec();

   boolean isEnded();

   boolean next();

   void reset();
}
