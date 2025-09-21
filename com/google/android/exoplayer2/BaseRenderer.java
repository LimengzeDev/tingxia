package com.google.android.exoplayer2;

import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MediaClock;
import java.io.IOException;

public abstract class BaseRenderer implements Renderer, RendererCapabilities {
   private RendererConfiguration configuration;
   private final FormatHolder formatHolder;
   private int index;
   private long lastResetPositionUs;
   private PlayerId playerId;
   private long readingPositionUs;
   private int state;
   private SampleStream stream;
   private Format[] streamFormats;
   private boolean streamIsFinal;
   private long streamOffsetUs;
   private boolean throwRendererExceptionIsExecuting;
   private final int trackType;

   public BaseRenderer(int var1) {
      this.trackType = var1;
      this.formatHolder = new FormatHolder();
      this.readingPositionUs = Long.MIN_VALUE;
   }

   private void resetPosition(long var1, boolean var3) throws ExoPlaybackException {
      this.streamIsFinal = false;
      this.lastResetPositionUs = var1;
      this.readingPositionUs = var1;
      this.onPositionReset(var1, var3);
   }

   protected final ExoPlaybackException createRendererException(Throwable var1, Format var2, int var3) {
      return this.createRendererException(var1, var2, false, var3);
   }

   protected final ExoPlaybackException createRendererException(Throwable var1, Format var2, boolean var3, int var4) {
      if (var2 != null && !this.throwRendererExceptionIsExecuting) {
         this.throwRendererExceptionIsExecuting = true;

         try {
            int var11 = RendererCapabilities$-CC.getFormatSupport(this.supportsFormat(var2));
            return ExoPlaybackException.createForRenderer(var1, this.getName(), this.getIndex(), var2, var11, var3, var4);
         } catch (ExoPlaybackException var9) {
         } finally {
            this.throwRendererExceptionIsExecuting = false;
         }
      }

      byte var5 = 4;
      return ExoPlaybackException.createForRenderer(var1, this.getName(), this.getIndex(), var2, var5, var3, var4);
   }

   @Override
   public final void disable() {
      int var1 = this.state;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      Assertions.checkState(var2);
      this.formatHolder.clear();
      this.state = 0;
      this.stream = null;
      this.streamFormats = null;
      this.streamIsFinal = false;
      this.onDisabled();
   }

   @Override
   public final void enable(RendererConfiguration var1, Format[] var2, SampleStream var3, long var4, boolean var6, boolean var7, long var8, long var10) throws ExoPlaybackException {
      boolean var12;
      if (this.state == 0) {
         var12 = true;
      } else {
         var12 = false;
      }

      Assertions.checkState(var12);
      this.configuration = var1;
      this.state = 1;
      this.onEnabled(var6, var7);
      this.replaceStream(var2, var3, var8, var10);
      this.resetPosition(var4, var6);
   }

   @Override
   public final RendererCapabilities getCapabilities() {
      return this;
   }

   protected final RendererConfiguration getConfiguration() {
      return (RendererConfiguration)Assertions.checkNotNull(this.configuration);
   }

   protected final FormatHolder getFormatHolder() {
      this.formatHolder.clear();
      return this.formatHolder;
   }

   protected final int getIndex() {
      return this.index;
   }

   protected final long getLastResetPositionUs() {
      return this.lastResetPositionUs;
   }

   @Override
   public MediaClock getMediaClock() {
      return null;
   }

   protected final PlayerId getPlayerId() {
      return (PlayerId)Assertions.checkNotNull(this.playerId);
   }

   @Override
   public final long getReadingPositionUs() {
      return this.readingPositionUs;
   }

   @Override
   public final int getState() {
      return this.state;
   }

   @Override
   public final SampleStream getStream() {
      return this.stream;
   }

   protected final Format[] getStreamFormats() {
      return (Format[])Assertions.checkNotNull(this.streamFormats);
   }

   @Override
   public final int getTrackType() {
      return this.trackType;
   }

   @Override
   public void handleMessage(int var1, Object var2) throws ExoPlaybackException {
   }

   @Override
   public final boolean hasReadStreamToEnd() {
      boolean var1;
      if (this.readingPositionUs == Long.MIN_VALUE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public final void init(int var1, PlayerId var2) {
      this.index = var1;
      this.playerId = var2;
   }

   @Override
   public final boolean isCurrentStreamFinal() {
      return this.streamIsFinal;
   }

   protected final boolean isSourceReady() {
      boolean var1;
      if (this.hasReadStreamToEnd()) {
         var1 = this.streamIsFinal;
      } else {
         var1 = ((SampleStream)Assertions.checkNotNull(this.stream)).isReady();
      }

      return var1;
   }

   @Override
   public final void maybeThrowStreamError() throws IOException {
      ((SampleStream)Assertions.checkNotNull(this.stream)).maybeThrowError();
   }

   protected void onDisabled() {
   }

   protected void onEnabled(boolean var1, boolean var2) throws ExoPlaybackException {
   }

   protected void onPositionReset(long var1, boolean var3) throws ExoPlaybackException {
   }

   protected void onReset() {
   }

   protected void onStarted() throws ExoPlaybackException {
   }

   protected void onStopped() {
   }

   protected void onStreamChanged(Format[] var1, long var2, long var4) throws ExoPlaybackException {
   }

   protected final int readSource(FormatHolder var1, DecoderInputBuffer var2, int var3) {
      int var4 = ((SampleStream)Assertions.checkNotNull(this.stream)).readData(var1, var2, var3);
      byte var6 = -4;
      if (var4 == -4) {
         if (var2.isEndOfStream()) {
            this.readingPositionUs = Long.MIN_VALUE;
            if (!this.streamIsFinal) {
               var6 = -3;
            }

            return var6;
         }

         var2.timeUs = var2.timeUs + this.streamOffsetUs;
         this.readingPositionUs = Math.max(this.readingPositionUs, var2.timeUs);
      } else if (var4 == -5) {
         Format var5 = (Format)Assertions.checkNotNull(var1.format);
         if (var5.subsampleOffsetUs != Long.MAX_VALUE) {
            var1.format = var5.buildUpon().setSubsampleOffsetUs(var5.subsampleOffsetUs + this.streamOffsetUs).build();
         }
      }

      return var4;
   }

   @Override
   public final void replaceStream(Format[] var1, SampleStream var2, long var3, long var5) throws ExoPlaybackException {
      Assertions.checkState(this.streamIsFinal ^ true);
      this.stream = var2;
      if (this.readingPositionUs == Long.MIN_VALUE) {
         this.readingPositionUs = var3;
      }

      this.streamFormats = var1;
      this.streamOffsetUs = var5;
      this.onStreamChanged(var1, var3, var5);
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
      this.formatHolder.clear();
      this.onReset();
   }

   @Override
   public final void resetPosition(long var1) throws ExoPlaybackException {
      this.resetPosition(var1, false);
   }

   @Override
   public final void setCurrentStreamFinal() {
      this.streamIsFinal = true;
   }

   protected int skipSource(long var1) {
      return ((SampleStream)Assertions.checkNotNull(this.stream)).skipData(var1 - this.streamOffsetUs);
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
   public int supportsMixedMimeTypeAdaptation() throws ExoPlaybackException {
      return 0;
   }
}
