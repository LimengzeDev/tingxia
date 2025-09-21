package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class DashManifest implements FilterableManifest<DashManifest> {
   public final long availabilityStartTimeMs;
   public final long durationMs;
   public final boolean dynamic;
   public final Uri location;
   public final long minBufferTimeMs;
   public final long minUpdatePeriodMs;
   private final List<Period> periods;
   public final ProgramInformation programInformation;
   public final long publishTimeMs;
   public final ServiceDescriptionElement serviceDescription;
   public final long suggestedPresentationDelayMs;
   public final long timeShiftBufferDepthMs;
   public final UtcTimingElement utcTiming;

   public DashManifest(
      long var1,
      long var3,
      long var5,
      boolean var7,
      long var8,
      long var10,
      long var12,
      long var14,
      ProgramInformation var16,
      UtcTimingElement var17,
      ServiceDescriptionElement var18,
      Uri var19,
      List<Period> var20
   ) {
      this.availabilityStartTimeMs = var1;
      this.durationMs = var3;
      this.minBufferTimeMs = var5;
      this.dynamic = var7;
      this.minUpdatePeriodMs = var8;
      this.timeShiftBufferDepthMs = var10;
      this.suggestedPresentationDelayMs = var12;
      this.publishTimeMs = var14;
      this.programInformation = var16;
      this.utcTiming = var17;
      this.location = var19;
      this.serviceDescription = var18;
      if (var20 == null) {
         var20 = Collections.emptyList();
      }

      this.periods = var20;
   }

   private static ArrayList<AdaptationSet> copyAdaptationSets(List<AdaptationSet> var0, LinkedList<StreamKey> var1) {
      StreamKey var4 = (StreamKey)var1.poll();
      int var2 = var4.periodIndex;
      ArrayList var6 = new ArrayList();

      StreamKey var5;
      do {
         int var3 = var4.groupIndex;
         AdaptationSet var9 = (AdaptationSet)var0.get(var3);
         List var7 = var9.representations;
         ArrayList var8 = new ArrayList();

         do {
            var8.add((Representation)var7.get(var4.streamIndex));
            var5 = (StreamKey)var1.poll();
            if (var5.periodIndex != var2) {
               break;
            }

            var4 = var5;
         } while (var5.groupIndex == var3);

         var6.add(new AdaptationSet(var9.id, var9.type, var8, var9.accessibilityDescriptors, var9.essentialProperties, var9.supplementalProperties));
         var4 = var5;
      } while (var5.periodIndex == var2);

      var1.addFirst(var5);
      return var6;
   }

   public final DashManifest copy(List<StreamKey> var1) {
      LinkedList var13 = new LinkedList(var1);
      Collections.sort(var13);
      var13.add(new StreamKey(-1, -1, -1));
      ArrayList var12 = new ArrayList();
      long var4 = 0L;
      int var2 = 0;

      while (true) {
         int var3 = this.getPeriodCount();
         long var6 = -9223372036854775807L;
         if (var2 >= var3) {
            long var15 = this.durationMs;
            if (var15 != -9223372036854775807L) {
               var6 = var15 - var4;
            }

            return new DashManifest(
               this.availabilityStartTimeMs,
               var6,
               this.minBufferTimeMs,
               this.dynamic,
               this.minUpdatePeriodMs,
               this.timeShiftBufferDepthMs,
               this.suggestedPresentationDelayMs,
               this.publishTimeMs,
               this.programInformation,
               this.utcTiming,
               this.serviceDescription,
               this.location,
               var12
            );
         }

         if (((StreamKey)var13.peek()).periodIndex != var2) {
            long var8 = this.getPeriodDurationMs(var2);
            var6 = var4;
            if (var8 != -9223372036854775807L) {
               var6 = var4 + var8;
            }
         } else {
            Period var11 = this.getPeriod(var2);
            ArrayList var10 = copyAdaptationSets(var11.adaptationSets, var13);
            var12.add(new Period(var11.id, var11.startMs - var4, var10, var11.eventStreams));
            var6 = var4;
         }

         var2++;
         var4 = var6;
      }
   }

   public final Period getPeriod(int var1) {
      return this.periods.get(var1);
   }

   public final int getPeriodCount() {
      return this.periods.size();
   }

   public final long getPeriodDurationMs(int var1) {
      int var2 = this.periods.size();
      long var3 = -9223372036854775807L;
      if (var1 == var2 - 1) {
         long var5 = this.durationMs;
         if (var5 != -9223372036854775807L) {
            var3 = var5 - this.periods.get(var1).startMs;
         }
      } else {
         var3 = this.periods.get(var1 + 1).startMs - this.periods.get(var1).startMs;
      }

      return var3;
   }

   public final long getPeriodDurationUs(int var1) {
      return Util.msToUs(this.getPeriodDurationMs(var1));
   }
}
