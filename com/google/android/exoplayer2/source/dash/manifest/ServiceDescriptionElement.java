package com.google.android.exoplayer2.source.dash.manifest;

public final class ServiceDescriptionElement {
   public final long maxOffsetMs;
   public final float maxPlaybackSpeed;
   public final long minOffsetMs;
   public final float minPlaybackSpeed;
   public final long targetOffsetMs;

   public ServiceDescriptionElement(long var1, long var3, long var5, float var7, float var8) {
      this.targetOffsetMs = var1;
      this.minOffsetMs = var3;
      this.maxOffsetMs = var5;
      this.minPlaybackSpeed = var7;
      this.maxPlaybackSpeed = var8;
   }
}
