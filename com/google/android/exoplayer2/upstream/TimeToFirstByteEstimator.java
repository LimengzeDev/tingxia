package com.google.android.exoplayer2.upstream;

public interface TimeToFirstByteEstimator {
   long getTimeToFirstByteEstimateUs();

   void onTransferInitializing(DataSpec var1);

   void onTransferStart(DataSpec var1);

   void reset();
}
