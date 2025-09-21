package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.upstream.TransferListener;

// $VF: synthetic class
public final class MediaSource$-CC {
   public static Timeline $default$getInitialTimeline(MediaSource var0) {
      return null;
   }

   public static boolean $default$isSingleWindow(MediaSource var0) {
      return true;
   }

   @Deprecated
   public static void $default$prepareSource(MediaSource var0, MediaSource.MediaSourceCaller var1, TransferListener var2) {
      var0.prepareSource(var1, var2, PlayerId.UNSET);
   }
}
