package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import java.io.IOException;
import java.util.List;

public interface MediaPeriod extends SequenceableLoader {
   @Override
   boolean continueLoading(long var1);

   void discardBuffer(long var1, boolean var3);

   long getAdjustedSeekPositionUs(long var1, SeekParameters var3);

   @Override
   long getBufferedPositionUs();

   @Override
   long getNextLoadPositionUs();

   List<StreamKey> getStreamKeys(List<ExoTrackSelection> var1);

   TrackGroupArray getTrackGroups();

   @Override
   boolean isLoading();

   void maybeThrowPrepareError() throws IOException;

   void prepare(MediaPeriod.Callback var1, long var2);

   long readDiscontinuity();

   @Override
   void reevaluateBuffer(long var1);

   long seekToUs(long var1);

   long selectTracks(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3, boolean[] var4, long var5);

   public interface Callback extends SequenceableLoader.Callback<MediaPeriod> {
      void onPrepared(MediaPeriod var1);
   }
}
