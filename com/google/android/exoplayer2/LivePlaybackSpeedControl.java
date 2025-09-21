package com.google.android.exoplayer2;

public interface LivePlaybackSpeedControl {
   float getAdjustedPlaybackSpeed(long var1, long var3);

   long getTargetLiveOffsetUs();

   void notifyRebuffer();

   void setLiveConfiguration(MediaItem.LiveConfiguration var1);

   void setTargetLiveOffsetOverrideUs(long var1);
}
