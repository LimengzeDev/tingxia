package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import java.nio.ByteBuffer;

public class ForwardingAudioSink implements AudioSink {
   private final AudioSink sink;

   public ForwardingAudioSink(AudioSink var1) {
      this.sink = var1;
   }

   @Override
   public void configure(Format var1, int var2, int[] var3) throws AudioSink.ConfigurationException {
      this.sink.configure(var1, var2, var3);
   }

   @Override
   public void disableTunneling() {
      this.sink.disableTunneling();
   }

   @Override
   public void enableTunnelingV21() {
      this.sink.enableTunnelingV21();
   }

   @Override
   public void experimentalFlushWithoutAudioTrackRelease() {
      this.sink.experimentalFlushWithoutAudioTrackRelease();
   }

   @Override
   public void flush() {
      this.sink.flush();
   }

   @Override
   public AudioAttributes getAudioAttributes() {
      return this.sink.getAudioAttributes();
   }

   @Override
   public long getCurrentPositionUs(boolean var1) {
      return this.sink.getCurrentPositionUs(var1);
   }

   @Override
   public int getFormatSupport(Format var1) {
      return this.sink.getFormatSupport(var1);
   }

   @Override
   public PlaybackParameters getPlaybackParameters() {
      return this.sink.getPlaybackParameters();
   }

   @Override
   public boolean getSkipSilenceEnabled() {
      return this.sink.getSkipSilenceEnabled();
   }

   @Override
   public boolean handleBuffer(ByteBuffer var1, long var2, int var4) throws AudioSink.InitializationException, AudioSink.WriteException {
      return this.sink.handleBuffer(var1, var2, var4);
   }

   @Override
   public void handleDiscontinuity() {
      this.sink.handleDiscontinuity();
   }

   @Override
   public boolean hasPendingData() {
      return this.sink.hasPendingData();
   }

   @Override
   public boolean isEnded() {
      return this.sink.isEnded();
   }

   @Override
   public void pause() {
      this.sink.pause();
   }

   @Override
   public void play() {
      this.sink.play();
   }

   @Override
   public void playToEndOfStream() throws AudioSink.WriteException {
      this.sink.playToEndOfStream();
   }

   @Override
   public void reset() {
      this.sink.reset();
   }

   @Override
   public void setAudioAttributes(AudioAttributes var1) {
      this.sink.setAudioAttributes(var1);
   }

   @Override
   public void setAudioSessionId(int var1) {
      this.sink.setAudioSessionId(var1);
   }

   @Override
   public void setAuxEffectInfo(AuxEffectInfo var1) {
      this.sink.setAuxEffectInfo(var1);
   }

   @Override
   public void setListener(AudioSink.Listener var1) {
      this.sink.setListener(var1);
   }

   @Override
   public void setPlaybackParameters(PlaybackParameters var1) {
      this.sink.setPlaybackParameters(var1);
   }

   @Override
   public void setPlayerId(PlayerId var1) {
      this.sink.setPlayerId(var1);
   }

   @Override
   public void setSkipSilenceEnabled(boolean var1) {
      this.sink.setSkipSilenceEnabled(var1);
   }

   @Override
   public void setVolume(float var1) {
      this.sink.setVolume(var1);
   }

   @Override
   public boolean supportsFormat(Format var1) {
      return this.sink.supportsFormat(var1);
   }
}
