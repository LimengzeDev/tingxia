package com.google.android.exoplayer2.trackselection;

import android.os.SystemClock;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.trackselection.BaseTrackSelection..ExternalSyntheticLambda0;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.List;

public abstract class BaseTrackSelection implements ExoTrackSelection {
   private final long[] excludeUntilTimes;
   private final Format[] formats;
   protected final TrackGroup group;
   private int hashCode;
   protected final int length;
   protected final int[] tracks;
   private final int type;

   public BaseTrackSelection(TrackGroup var1, int... var2) {
      this(var1, var2, 0);
   }

   public BaseTrackSelection(TrackGroup var1, int[] var2, int var3) {
      int var5 = var2.length;
      int var4 = 0;
      boolean var6;
      if (var5 > 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      Assertions.checkState(var6);
      this.type = var3;
      this.group = (TrackGroup)Assertions.checkNotNull(var1);
      var3 = var2.length;
      this.length = var3;
      this.formats = new Format[var3];

      for (int var8 = 0; var8 < var2.length; var8++) {
         this.formats[var8] = var1.getFormat(var2[var8]);
      }

      Arrays.sort(this.formats, ExternalSyntheticLambda0.INSTANCE);
      this.tracks = new int[this.length];
      var3 = var4;

      while (true) {
         var4 = this.length;
         if (var3 >= var4) {
            this.excludeUntilTimes = new long[var4];
            return;
         }

         this.tracks[var3] = var1.indexOf(this.formats[var3]);
         var3++;
      }
   }

   @Override
   public boolean blacklist(int var1, long var2) {
      long var5 = SystemClock.elapsedRealtime();
      boolean var7 = this.isBlacklisted(var1, var5);

      for (int var4 = 0; var4 < this.length && !var7; var4++) {
         if (var4 != var1 && !this.isBlacklisted(var4, var5)) {
            var7 = true;
         } else {
            var7 = false;
         }
      }

      if (!var7) {
         return false;
      } else {
         long[] var8 = this.excludeUntilTimes;
         var8[var1] = Math.max(var8[var1], Util.addWithOverflowDefault(var5, var2, Long.MAX_VALUE));
         return true;
      }
   }

   @Override
   public void disable() {
   }

   @Override
   public void enable() {
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.group != var1.group || !Arrays.equals(this.tracks, var1.tracks)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int evaluateQueueSize(long var1, List<? extends MediaChunk> var3) {
      return var3.size();
   }

   @Override
   public final Format getFormat(int var1) {
      return this.formats[var1];
   }

   @Override
   public final int getIndexInTrackGroup(int var1) {
      return this.tracks[var1];
   }

   @Override
   public final Format getSelectedFormat() {
      return this.formats[this.getSelectedIndex()];
   }

   @Override
   public final int getSelectedIndexInTrackGroup() {
      return this.tracks[this.getSelectedIndex()];
   }

   @Override
   public final TrackGroup getTrackGroup() {
      return this.group;
   }

   @Override
   public final int getType() {
      return this.type;
   }

   @Override
   public int hashCode() {
      if (this.hashCode == 0) {
         this.hashCode = System.identityHashCode(this.group) * 31 + Arrays.hashCode(this.tracks);
      }

      return this.hashCode;
   }

   @Override
   public final int indexOf(int var1) {
      for (int var2 = 0; var2 < this.length; var2++) {
         if (this.tracks[var2] == var1) {
            return var2;
         }
      }

      return -1;
   }

   @Override
   public final int indexOf(Format var1) {
      for (int var2 = 0; var2 < this.length; var2++) {
         if (this.formats[var2] == var1) {
            return var2;
         }
      }

      return -1;
   }

   @Override
   public boolean isBlacklisted(int var1, long var2) {
      boolean var4;
      if (this.excludeUntilTimes[var1] > var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   @Override
   public final int length() {
      return this.tracks.length;
   }

   @Override
   public void onPlaybackSpeed(float var1) {
   }
}
