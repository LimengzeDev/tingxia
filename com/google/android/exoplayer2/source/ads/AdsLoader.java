package com.google.android.exoplayer2.source.ads;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.ui.AdViewProvider;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;

public interface AdsLoader {
   void handlePrepareComplete(AdsMediaSource var1, int var2, int var3);

   void handlePrepareError(AdsMediaSource var1, int var2, int var3, IOException var4);

   void release();

   void setPlayer(Player var1);

   void setSupportedContentTypes(int... var1);

   void start(AdsMediaSource var1, DataSpec var2, Object var3, AdViewProvider var4, AdsLoader.EventListener var5);

   void stop(AdsMediaSource var1, AdsLoader.EventListener var2);

   public interface EventListener {
      void onAdClicked();

      void onAdLoadError(AdsMediaSource.AdLoadException var1, DataSpec var2);

      void onAdPlaybackState(AdPlaybackState var1);

      void onAdTapped();
   }

   public interface Provider {
      AdsLoader getAdsLoader(MediaItem.AdsConfiguration var1);
   }
}
