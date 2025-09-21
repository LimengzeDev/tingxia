package com.google.android.exoplayer2.ui;

public interface TimeBar {
   void addListener(TimeBar.OnScrubListener var1);

   long getPreferredUpdateDelay();

   void removeListener(TimeBar.OnScrubListener var1);

   void setAdGroupTimesMs(long[] var1, boolean[] var2, int var3);

   void setBufferedPosition(long var1);

   void setDuration(long var1);

   void setEnabled(boolean var1);

   void setKeyCountIncrement(int var1);

   void setKeyTimeIncrement(long var1);

   void setPosition(long var1);

   public interface OnScrubListener {
      void onScrubMove(TimeBar var1, long var2);

      void onScrubStart(TimeBar var1, long var2);

      void onScrubStop(TimeBar var1, long var2, boolean var4);
   }
}
