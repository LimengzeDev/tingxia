package com.google.android.exoplayer2;

import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaClock;
import java.io.IOException;

public abstract class NoSampleRenderer implements Renderer, RendererCapabilities {
   private RendererConfiguration configuration;
   private int index;
   private int state;
   private SampleStream stream;
   private boolean streamIsFinal;

   @Override
   public final void disable() {
      int var1 = this.state;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      Assertions.checkState(var2);
      this.state = 0;
      this.stream = null;
      this.streamIsFinal = false;
      this.onDisabled();
   }

   @Override
   public final void enable(RendererConfiguration var1, Format[] var2, SampleStream var3, long var4, boolean var6, boolean var7, long var8, long var10) throws ExoPlaybackException {
      if (this.state == 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      Assertions.checkState(var7);
      this.configuration = var1;
      this.state = 1;
      this.onEnabled(var6);
      this.replaceStream(var2, var3, var8, var10);
      this.onPositionReset(var4, var6);
   }

   @Override
   public final RendererCapabilities getCapabilities() {
      return this;
   }

   protected final RendererConfiguration getConfiguration() {
      return this.configuration;
   }

   protected final int getIndex() {
      return this.index;
   }

   @Override
   public MediaClock getMediaClock() {
      return null;
   }

   @Override
   public long getReadingPositionUs() {
      return Long.MIN_VALUE;
   }

   @Override
   public final int getState() {
      return this.state;
   }

   @Override
   public final SampleStream getStream() {
      return this.stream;
   }

   @Override
   public final int getTrackType() {
      return -2;
   }

   @Override
   public void handleMessage(int var1, Object var2) throws ExoPlaybackException {
   }

   @Override
   public final boolean hasReadStreamToEnd() {
      return true;
   }

   @Override
   public final void init(int var1, PlayerId var2) {
      this.index = var1;
   }

   @Override
   public final boolean isCurrentStreamFinal() {
      return this.streamIsFinal;
   }

   @Override
   public boolean isEnded() {
      return true;
   }

   @Override
   public boolean isReady() {
      return true;
   }

   @Override
   public final void maybeThrowStreamError() throws IOException {
   }

   protected void onDisabled() {
   }

   protected void onEnabled(boolean var1) throws ExoPlaybackException {
   }

   protected void onPositionReset(long var1, boolean var3) throws ExoPlaybackException {
   }

   protected void onRendererOffsetChanged(long var1) throws ExoPlaybackException {
   }

   protected void onReset() {
   }

   protected void onStarted() throws ExoPlaybackException {
   }

   protected void onStopped() {
   }

   @Override
   public final void replaceStream(Format[] var1, SampleStream var2, long var3, long var5) throws ExoPlaybackException {
      Assertions.checkState(this.streamIsFinal ^ true);
      this.stream = var2;
      this.onRendererOffsetChanged(var5);
   }

   @Override
   public final void reset() {
      boolean var1;
      if (this.state == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      Assertions.checkState(var1);
      this.onReset();
   }

   @Override
   public final void resetPosition(long var1) throws ExoPlaybackException {
      this.streamIsFinal = false;
      this.onPositionReset(var1, false);
   }

   @Override
   public final void setCurrentStreamFinal() {
      this.streamIsFinal = true;
   }

   @Override
   public final void start() throws ExoPlaybackException {
      int var1 = this.state;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      Assertions.checkState(var2);
      this.state = 2;
      this.onStarted();
   }

   @Override
   public final void stop() {
      boolean var1;
      if (this.state == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      Assertions.checkState(var1);
      this.state = 1;
      this.onStopped();
   }

   @Override
   public int supportsFormat(Format var1) throws ExoPlaybackException {
      return RendererCapabilities$-CC.create(0);
   }

   @Override
   public int supportsMixedMimeTypeAdaptation() throws ExoPlaybackException {
      return 0;
   }
}
