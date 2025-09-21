package com.google.android.exoplayer2.source;

public interface SequenceableLoader {
   boolean continueLoading(long var1);

   long getBufferedPositionUs();

   long getNextLoadPositionUs();

   boolean isLoading();

   void reevaluateBuffer(long var1);

   public interface Callback<T extends SequenceableLoader> {
      void onContinueLoadingRequested(T var1);
   }
}
