package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

final class WebvttSubtitle implements Subtitle {
   private final List<WebvttCueInfo> cueInfos;
   private final long[] cueTimesUs;
   private final long[] sortedCueTimesUs;

   public WebvttSubtitle(List<WebvttCueInfo> var1) {
      this.cueInfos = Collections.unmodifiableList(new ArrayList<>(var1));
      this.cueTimesUs = new long[var1.size() * 2];

      for (int var2 = 0; var2 < var1.size(); var2++) {
         WebvttCueInfo var4 = (WebvttCueInfo)var1.get(var2);
         int var3 = var2 * 2;
         this.cueTimesUs[var3] = var4.startTimeUs;
         this.cueTimesUs[var3 + 1] = var4.endTimeUs;
      }

      long[] var5 = this.cueTimesUs;
      long[] var6 = Arrays.copyOf(var5, var5.length);
      this.sortedCueTimesUs = var6;
      Arrays.sort(var6);
   }

   public List<Cue> getCues(long var1) {
      ArrayList var7 = new ArrayList();
      ArrayList var6 = new ArrayList();
      byte var4 = 0;

      for (int var3 = 0; var3 < this.cueInfos.size(); var3++) {
         long[] var8 = this.cueTimesUs;
         int var5 = var3 * 2;
         if (var8[var5] <= var1 && var1 < var8[var5 + 1]) {
            WebvttCueInfo var10 = this.cueInfos.get(var3);
            if (var10.cue.line == -Float.MAX_VALUE) {
               var6.add(var10);
            } else {
               var7.add(var10.cue);
            }
         }
      }

      Collections.sort(var6, WebvttSubtitle$$ExternalSyntheticLambda0.INSTANCE);

      for (int var9 = var4; var9 < var6.size(); var9++) {
         var7.add(((WebvttCueInfo)var6.get(var9)).cue.buildUpon().setLine((float)(-1 - var9), 1).build());
      }

      return var7;
   }

   public long getEventTime(int var1) {
      boolean var3 = true;
      boolean var2;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      if (var1 < this.sortedCueTimesUs.length) {
         var2 = var3;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      return this.sortedCueTimesUs[var1];
   }

   public int getEventTimeCount() {
      return this.sortedCueTimesUs.length;
   }

   public int getNextEventTimeIndex(long var1) {
      int var3 = Util.binarySearchCeil(this.sortedCueTimesUs, var1, false, false);
      if (var3 >= this.sortedCueTimesUs.length) {
         var3 = -1;
      }

      return var3;
   }
}
