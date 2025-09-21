package com.google.android.exoplayer2;

import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;

public interface LoadControl {
   Allocator getAllocator();

   long getBackBufferDurationUs();

   void onPrepared();

   void onReleased();

   void onStopped();

   void onTracksSelected(Renderer[] var1, TrackGroupArray var2, ExoTrackSelection[] var3);

   boolean retainBackBufferFromKeyframe();

   boolean shouldContinueLoading(long var1, long var3, float var5);

   boolean shouldStartPlayback(long var1, float var3, boolean var4, long var5);
}
