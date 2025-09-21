package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Pair;
import com.google.android.exoplayer2.source.ads.AdPlaybackState;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import java.util.ArrayList;

public abstract class Timeline implements Bundleable {
   public static final Bundleable.Creator<Timeline> CREATOR = Timeline$$ExternalSyntheticLambda0.INSTANCE;
   public static final Timeline EMPTY = new Timeline() {
      @Override
      public int getIndexOfPeriod(Object var1) {
         return -1;
      }

      @Override
      public Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3) {
         throw new IndexOutOfBoundsException();
      }

      @Override
      public int getPeriodCount() {
         return 0;
      }

      @Override
      public Object getUidOfPeriod(int var1) {
         throw new IndexOutOfBoundsException();
      }

      @Override
      public Timeline.Window getWindow(int var1, Timeline.Window var2, long var3) {
         throw new IndexOutOfBoundsException();
      }

      @Override
      public int getWindowCount() {
         return 0;
      }
   };
   private static final int FIELD_PERIODS = 1;
   private static final int FIELD_SHUFFLED_WINDOW_INDICES = 2;
   private static final int FIELD_WINDOWS = 0;

   protected Timeline() {
   }

   private static Timeline fromBundle(Bundle var0) {
      ImmutableList var2 = fromBundleListRetriever(Timeline.Window.CREATOR, BundleUtil.getBinder(var0, keyForField(0)));
      ImmutableList var3 = fromBundleListRetriever(Timeline.Period.CREATOR, BundleUtil.getBinder(var0, keyForField(1)));
      int[] var1 = var0.getIntArray(keyForField(2));
      int[] var4 = var1;
      if (var1 == null) {
         var4 = generateUnshuffledIndices(var2.size());
      }

      return new Timeline.RemotableTimeline(var2, var3, var4);
   }

   private static <T extends Bundleable> ImmutableList<T> fromBundleListRetriever(Bundleable.Creator<T> var0, IBinder var1) {
      if (var1 == null) {
         return ImmutableList.of();
      } else {
         Builder var3 = new Builder();
         ImmutableList var4 = BundleListRetriever.getList(var1);

         for (int var2 = 0; var2 < var4.size(); var2++) {
            var3.add(var0.fromBundle((Bundle)var4.get(var2)));
         }

         return var3.build();
      }
   }

   private static int[] generateUnshuffledIndices(int var0) {
      int[] var2 = new int[var0];
      int var1 = 0;

      while (var1 < var0) {
         var2[var1] = var1++;
      }

      return var2;
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Timeline)) {
         return false;
      } else {
         Timeline var6 = (Timeline)var1;
         if (var6.getWindowCount() == this.getWindowCount() && var6.getPeriodCount() == this.getPeriodCount()) {
            Timeline.Window var4 = new Timeline.Window();
            Timeline.Period var3 = new Timeline.Period();
            Timeline.Window var5 = new Timeline.Window();
            var1 = new Timeline.Period();

            for (int var2 = 0; var2 < this.getWindowCount(); var2++) {
               if (!this.getWindow(var2, var4).equals(var6.getWindow(var2, var5))) {
                  return false;
               }
            }

            for (int var8 = 0; var8 < this.getPeriodCount(); var8++) {
               if (!this.getPeriod(var8, var3, true).equals(var6.getPeriod(var8, var1, true))) {
                  return false;
               }
            }

            return true;
         } else {
            return false;
         }
      }
   }

   public int getFirstWindowIndex(boolean var1) {
      byte var2;
      if (this.isEmpty()) {
         var2 = -1;
      } else {
         var2 = 0;
      }

      return var2;
   }

   public abstract int getIndexOfPeriod(Object var1);

   public int getLastWindowIndex(boolean var1) {
      int var2;
      if (this.isEmpty()) {
         var2 = -1;
      } else {
         var2 = this.getWindowCount() - 1;
      }

      return var2;
   }

   public final int getNextPeriodIndex(int var1, Timeline.Period var2, Timeline.Window var3, int var4, boolean var5) {
      int var6 = this.getPeriod(var1, var2).windowIndex;
      if (this.getWindow(var6, var3).lastPeriodIndex == var1) {
         var1 = this.getNextWindowIndex(var6, var4, var5);
         return var1 == -1 ? -1 : this.getWindow(var1, var3).firstPeriodIndex;
      } else {
         return var1 + 1;
      }
   }

   public int getNextWindowIndex(int var1, int var2, boolean var3) {
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 == 2) {
               if (var1 == this.getLastWindowIndex(var3)) {
                  var1 = this.getFirstWindowIndex(var3);
               } else {
                  var1++;
               }

               return var1;
            } else {
               throw new IllegalStateException();
            }
         } else {
            return var1;
         }
      } else {
         if (var1 == this.getLastWindowIndex(var3)) {
            var1 = -1;
         } else {
            var1++;
         }

         return var1;
      }
   }

   public final Timeline.Period getPeriod(int var1, Timeline.Period var2) {
      return this.getPeriod(var1, var2, false);
   }

   public abstract Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3);

   public Timeline.Period getPeriodByUid(Object var1, Timeline.Period var2) {
      return this.getPeriod(this.getIndexOfPeriod(var1), var2, true);
   }

   public abstract int getPeriodCount();

   @Deprecated
   public final Pair<Object, Long> getPeriodPosition(Timeline.Window var1, Timeline.Period var2, int var3, long var4) {
      return this.getPeriodPositionUs(var1, var2, var3, var4);
   }

   @Deprecated
   public final Pair<Object, Long> getPeriodPosition(Timeline.Window var1, Timeline.Period var2, int var3, long var4, long var6) {
      return this.getPeriodPositionUs(var1, var2, var3, var4, var6);
   }

   public final Pair<Object, Long> getPeriodPositionUs(Timeline.Window var1, Timeline.Period var2, int var3, long var4) {
      return (Pair<Object, Long>)Assertions.checkNotNull(this.getPeriodPositionUs(var1, var2, var3, var4, 0L));
   }

   public final Pair<Object, Long> getPeriodPositionUs(Timeline.Window var1, Timeline.Period var2, int var3, long var4, long var6) {
      Assertions.checkIndex(var3, 0, this.getWindowCount());
      this.getWindow(var3, var1, var6);
      var6 = var4;
      if (var4 == -9223372036854775807L) {
         var4 = var1.getDefaultPositionUs();
         var6 = var4;
         if (var4 == -9223372036854775807L) {
            return null;
         }
      }

      var3 = var1.firstPeriodIndex;
      this.getPeriod(var3, var2);

      while (var3 < var1.lastPeriodIndex && var2.positionInWindowUs != var6) {
         int var8 = var3 + 1;
         if (this.getPeriod(var8, var2).positionInWindowUs > var6) {
            break;
         }

         var3 = var8;
      }

      this.getPeriod(var3, var2, true);
      var6 -= var2.positionInWindowUs;
      var4 = var6;
      if (var2.durationUs != -9223372036854775807L) {
         var4 = Math.min(var6, var2.durationUs - 1L);
      }

      var4 = Math.max(0L, var4);
      return Pair.create(Assertions.checkNotNull(var2.uid), var4);
   }

   public int getPreviousWindowIndex(int var1, int var2, boolean var3) {
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 == 2) {
               if (var1 == this.getFirstWindowIndex(var3)) {
                  var1 = this.getLastWindowIndex(var3);
               } else {
                  var1--;
               }

               return var1;
            } else {
               throw new IllegalStateException();
            }
         } else {
            return var1;
         }
      } else {
         if (var1 == this.getFirstWindowIndex(var3)) {
            var1 = -1;
         } else {
            var1--;
         }

         return var1;
      }
   }

   public abstract Object getUidOfPeriod(int var1);

   public final Timeline.Window getWindow(int var1, Timeline.Window var2) {
      return this.getWindow(var1, var2, 0L);
   }

   public abstract Timeline.Window getWindow(int var1, Timeline.Window var2, long var3);

   public abstract int getWindowCount();

   @Override
   public int hashCode() {
      Timeline.Window var4 = new Timeline.Window();
      Timeline.Period var5 = new Timeline.Period();
      int var2 = 217 + this.getWindowCount();
      byte var3 = 0;

      for (int var1 = 0; var1 < this.getWindowCount(); var1++) {
         var2 = var2 * 31 + this.getWindow(var1, var4).hashCode();
      }

      var2 = var2 * 31 + this.getPeriodCount();

      for (int var6 = var3; var6 < this.getPeriodCount(); var6++) {
         var2 = var2 * 31 + this.getPeriod(var6, var5, true).hashCode();
      }

      return var2;
   }

   public final boolean isEmpty() {
      boolean var1;
      if (this.getWindowCount() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isLastPeriod(int var1, Timeline.Period var2, Timeline.Window var3, int var4, boolean var5) {
      if (this.getNextPeriodIndex(var1, var2, var3, var4, var5) == -1) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   @Override
   public final Bundle toBundle() {
      return this.toBundle(false);
   }

   public final Bundle toBundle(boolean var1) {
      ArrayList var5 = new ArrayList();
      int var3 = this.getWindowCount();
      Timeline.Window var6 = new Timeline.Window();

      for (int var2 = 0; var2 < var3; var2++) {
         var5.add(this.getWindow(var2, var6, 0L).toBundle(var1));
      }

      ArrayList var11 = new ArrayList();
      int var4 = this.getPeriodCount();
      Timeline.Period var7 = new Timeline.Period();

      for (int var9 = 0; var9 < var4; var9++) {
         var11.add(this.getPeriod(var9, var7, false).toBundle());
      }

      int[] var12 = new int[var3];
      if (var3 > 0) {
         var12[0] = this.getFirstWindowIndex(true);
      }

      for (int var10 = 1; var10 < var3; var10++) {
         var12[var10] = this.getNextWindowIndex(var12[var10 - 1], 0, true);
      }

      Bundle var8 = new Bundle();
      BundleUtil.putBinder(var8, keyForField(0), new BundleListRetriever(var5));
      BundleUtil.putBinder(var8, keyForField(1), new BundleListRetriever(var11));
      var8.putIntArray(keyForField(2), var12);
      return var8;
   }

   public static final class Period implements Bundleable {
      public static final Bundleable.Creator<Timeline.Period> CREATOR = Timeline$Period$$ExternalSyntheticLambda0.INSTANCE;
      private static final int FIELD_AD_PLAYBACK_STATE = 4;
      private static final int FIELD_DURATION_US = 1;
      private static final int FIELD_PLACEHOLDER = 3;
      private static final int FIELD_POSITION_IN_WINDOW_US = 2;
      private static final int FIELD_WINDOW_INDEX = 0;
      private AdPlaybackState adPlaybackState = AdPlaybackState.NONE;
      public long durationUs;
      public Object id;
      public boolean isPlaceholder;
      public long positionInWindowUs;
      public Object uid;
      public int windowIndex;

      private static Timeline.Period fromBundle(Bundle var0) {
         int var1 = var0.getInt(keyForField(0), 0);
         long var2 = var0.getLong(keyForField(1), -9223372036854775807L);
         long var4 = var0.getLong(keyForField(2), 0L);
         boolean var6 = var0.getBoolean(keyForField(3));
         var0 = var0.getBundle(keyForField(4));
         AdPlaybackState var9;
         if (var0 != null) {
            var9 = AdPlaybackState.CREATOR.fromBundle(var0);
         } else {
            var9 = AdPlaybackState.NONE;
         }

         Timeline.Period var7 = new Timeline.Period();
         var7.set(null, null, var1, var2, var4, var9, var6);
         return var7;
      }

      private static String keyForField(int var0) {
         return Integer.toString(var0, 36);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass().equals(var1.getClass())) {
            var1 = var1;
            if (!Util.areEqual(this.id, var1.id)
               || !Util.areEqual(this.uid, var1.uid)
               || this.windowIndex != var1.windowIndex
               || this.durationUs != var1.durationUs
               || this.positionInWindowUs != var1.positionInWindowUs
               || this.isPlaceholder != var1.isPlaceholder
               || !Util.areEqual(this.adPlaybackState, var1.adPlaybackState)) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      public int getAdCountInAdGroup(int var1) {
         return this.adPlaybackState.getAdGroup(var1).count;
      }

      public long getAdDurationUs(int var1, int var2) {
         AdPlaybackState.AdGroup var5 = this.adPlaybackState.getAdGroup(var1);
         long var3;
         if (var5.count != -1) {
            var3 = var5.durationsUs[var2];
         } else {
            var3 = -9223372036854775807L;
         }

         return var3;
      }

      public int getAdGroupCount() {
         return this.adPlaybackState.adGroupCount;
      }

      public int getAdGroupIndexAfterPositionUs(long var1) {
         return this.adPlaybackState.getAdGroupIndexAfterPositionUs(var1, this.durationUs);
      }

      public int getAdGroupIndexForPositionUs(long var1) {
         return this.adPlaybackState.getAdGroupIndexForPositionUs(var1, this.durationUs);
      }

      public long getAdGroupTimeUs(int var1) {
         return this.adPlaybackState.getAdGroup(var1).timeUs;
      }

      public long getAdResumePositionUs() {
         return this.adPlaybackState.adResumePositionUs;
      }

      public int getAdState(int var1, int var2) {
         AdPlaybackState.AdGroup var3 = this.adPlaybackState.getAdGroup(var1);
         if (var3.count != -1) {
            var1 = var3.states[var2];
         } else {
            var1 = 0;
         }

         return var1;
      }

      public Object getAdsId() {
         return this.adPlaybackState.adsId;
      }

      public long getContentResumeOffsetUs(int var1) {
         return this.adPlaybackState.getAdGroup(var1).contentResumeOffsetUs;
      }

      public long getDurationMs() {
         return Util.usToMs(this.durationUs);
      }

      public long getDurationUs() {
         return this.durationUs;
      }

      public int getFirstAdIndexToPlay(int var1) {
         return this.adPlaybackState.getAdGroup(var1).getFirstAdIndexToPlay();
      }

      public int getNextAdIndexToPlay(int var1, int var2) {
         return this.adPlaybackState.getAdGroup(var1).getNextAdIndexToPlay(var2);
      }

      public long getPositionInWindowMs() {
         return Util.usToMs(this.positionInWindowUs);
      }

      public long getPositionInWindowUs() {
         return this.positionInWindowUs;
      }

      public int getRemovedAdGroupCount() {
         return this.adPlaybackState.removedAdGroupCount;
      }

      public boolean hasPlayedAdGroup(int var1) {
         return this.adPlaybackState.getAdGroup(var1).hasUnplayedAds() ^ true;
      }

      @Override
      public int hashCode() {
         Object var7 = this.id;
         int var2 = 0;
         int var1;
         if (var7 == null) {
            var1 = 0;
         } else {
            var1 = var7.hashCode();
         }

         var7 = this.uid;
         if (var7 != null) {
            var2 = var7.hashCode();
         }

         int var4 = this.windowIndex;
         long var5 = this.durationUs;
         int var3 = (int)(var5 ^ var5 >>> 32);
         var5 = this.positionInWindowUs;
         return ((((((217 + var1) * 31 + var2) * 31 + var4) * 31 + var3) * 31 + (int)(var5 ^ var5 >>> 32)) * 31 + this.isPlaceholder) * 31
            + this.adPlaybackState.hashCode();
      }

      public boolean isServerSideInsertedAdGroup(int var1) {
         return this.adPlaybackState.getAdGroup(var1).isServerSideInserted;
      }

      public Timeline.Period set(Object var1, Object var2, int var3, long var4, long var6) {
         return this.set(var1, var2, var3, var4, var6, AdPlaybackState.NONE, false);
      }

      public Timeline.Period set(Object var1, Object var2, int var3, long var4, long var6, AdPlaybackState var8, boolean var9) {
         this.id = var1;
         this.uid = var2;
         this.windowIndex = var3;
         this.durationUs = var4;
         this.positionInWindowUs = var6;
         this.adPlaybackState = var8;
         this.isPlaceholder = var9;
         return this;
      }

      @Override
      public Bundle toBundle() {
         Bundle var1 = new Bundle();
         var1.putInt(keyForField(0), this.windowIndex);
         var1.putLong(keyForField(1), this.durationUs);
         var1.putLong(keyForField(2), this.positionInWindowUs);
         var1.putBoolean(keyForField(3), this.isPlaceholder);
         var1.putBundle(keyForField(4), this.adPlaybackState.toBundle());
         return var1;
      }
   }

   public static final class RemotableTimeline extends Timeline {
      private final ImmutableList<Timeline.Period> periods;
      private final int[] shuffledWindowIndices;
      private final int[] windowIndicesInShuffled;
      private final ImmutableList<Timeline.Window> windows;

      public RemotableTimeline(ImmutableList<Timeline.Window> var1, ImmutableList<Timeline.Period> var2, int[] var3) {
         int var5 = var1.size();
         int var6 = var3.length;
         int var4 = 0;
         boolean var7;
         if (var5 == var6) {
            var7 = true;
         } else {
            var7 = false;
         }

         Assertions.checkArgument(var7);
         this.windows = var1;
         this.periods = var2;
         this.shuffledWindowIndices = var3;
         this.windowIndicesInShuffled = new int[var3.length];

         while (var4 < var3.length) {
            this.windowIndicesInShuffled[var3[var4]] = var4++;
         }
      }

      @Override
      public int getFirstWindowIndex(boolean var1) {
         if (this.isEmpty()) {
            return -1;
         } else {
            int var2 = 0;
            if (var1) {
               var2 = this.shuffledWindowIndices[0];
            }

            return var2;
         }
      }

      @Override
      public int getIndexOfPeriod(Object var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public int getLastWindowIndex(boolean var1) {
         if (this.isEmpty()) {
            return -1;
         } else {
            int var2;
            if (var1) {
               var2 = this.shuffledWindowIndices[this.getWindowCount() - 1];
            } else {
               var2 = this.getWindowCount() - 1;
            }

            return var2;
         }
      }

      @Override
      public int getNextWindowIndex(int var1, int var2, boolean var3) {
         if (var2 == 1) {
            return var1;
         } else if (var1 == this.getLastWindowIndex(var3)) {
            if (var2 == 2) {
               var1 = this.getFirstWindowIndex(var3);
            } else {
               var1 = -1;
            }

            return var1;
         } else {
            if (var3) {
               var1 = this.shuffledWindowIndices[this.windowIndicesInShuffled[var1] + 1];
            } else {
               var1++;
            }

            return var1;
         }
      }

      @Override
      public Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3) {
         Timeline.Period var4 = (Timeline.Period)this.periods.get(var1);
         var2.set(var4.id, var4.uid, var4.windowIndex, var4.durationUs, var4.positionInWindowUs, var4.adPlaybackState, var4.isPlaceholder);
         return var2;
      }

      @Override
      public int getPeriodCount() {
         return this.periods.size();
      }

      @Override
      public int getPreviousWindowIndex(int var1, int var2, boolean var3) {
         if (var2 == 1) {
            return var1;
         } else if (var1 == this.getFirstWindowIndex(var3)) {
            if (var2 == 2) {
               var1 = this.getLastWindowIndex(var3);
            } else {
               var1 = -1;
            }

            return var1;
         } else {
            if (var3) {
               var1 = this.shuffledWindowIndices[this.windowIndicesInShuffled[var1] - 1];
            } else {
               var1--;
            }

            return var1;
         }
      }

      @Override
      public Object getUidOfPeriod(int var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public Timeline.Window getWindow(int var1, Timeline.Window var2, long var3) {
         Timeline.Window var5 = (Timeline.Window)this.windows.get(var1);
         var2.set(
            var5.uid,
            var5.mediaItem,
            var5.manifest,
            var5.presentationStartTimeMs,
            var5.windowStartTimeMs,
            var5.elapsedRealtimeEpochOffsetMs,
            var5.isSeekable,
            var5.isDynamic,
            var5.liveConfiguration,
            var5.defaultPositionUs,
            var5.durationUs,
            var5.firstPeriodIndex,
            var5.lastPeriodIndex,
            var5.positionInFirstPeriodUs
         );
         var2.isPlaceholder = var5.isPlaceholder;
         return var2;
      }

      @Override
      public int getWindowCount() {
         return this.windows.size();
      }
   }

   public static final class Window implements Bundleable {
      public static final Bundleable.Creator<Timeline.Window> CREATOR = Timeline$Window$$ExternalSyntheticLambda0.INSTANCE;
      private static final MediaItem EMPTY_MEDIA_ITEM = new MediaItem.Builder().setMediaId("com.google.android.exoplayer2.Timeline").setUri(Uri.EMPTY).build();
      private static final Object FAKE_WINDOW_UID = new Object();
      private static final int FIELD_DEFAULT_POSITION_US = 9;
      private static final int FIELD_DURATION_US = 10;
      private static final int FIELD_ELAPSED_REALTIME_EPOCH_OFFSET_MS = 4;
      private static final int FIELD_FIRST_PERIOD_INDEX = 11;
      private static final int FIELD_IS_DYNAMIC = 6;
      private static final int FIELD_IS_PLACEHOLDER = 8;
      private static final int FIELD_IS_SEEKABLE = 5;
      private static final int FIELD_LAST_PERIOD_INDEX = 12;
      private static final int FIELD_LIVE_CONFIGURATION = 7;
      private static final int FIELD_MEDIA_ITEM = 1;
      private static final int FIELD_POSITION_IN_FIRST_PERIOD_US = 13;
      private static final int FIELD_PRESENTATION_START_TIME_MS = 2;
      private static final int FIELD_WINDOW_START_TIME_MS = 3;
      public static final Object SINGLE_WINDOW_UID = new Object();
      public long defaultPositionUs;
      public long durationUs;
      public long elapsedRealtimeEpochOffsetMs;
      public int firstPeriodIndex;
      public boolean isDynamic;
      @Deprecated
      public boolean isLive;
      public boolean isPlaceholder;
      public boolean isSeekable;
      public int lastPeriodIndex;
      public MediaItem.LiveConfiguration liveConfiguration;
      public Object manifest;
      public MediaItem mediaItem;
      public long positionInFirstPeriodUs;
      public long presentationStartTimeMs;
      @Deprecated
      public Object tag;
      public Object uid = SINGLE_WINDOW_UID;
      public long windowStartTimeMs;

      public Window() {
         this.mediaItem = EMPTY_MEDIA_ITEM;
      }

      private static Timeline.Window fromBundle(Bundle var0) {
         Bundle var18 = var0.getBundle(keyForField(1));
         MediaItem.LiveConfiguration var19 = null;
         MediaItem var22;
         if (var18 != null) {
            var22 = MediaItem.CREATOR.fromBundle(var18);
         } else {
            var22 = null;
         }

         long var10 = var0.getLong(keyForField(2), -9223372036854775807L);
         long var14 = var0.getLong(keyForField(3), -9223372036854775807L);
         long var16 = var0.getLong(keyForField(4), -9223372036854775807L);
         boolean var5 = var0.getBoolean(keyForField(5), false);
         boolean var3 = var0.getBoolean(keyForField(6), false);
         Bundle var20 = var0.getBundle(keyForField(7));
         if (var20 != null) {
            var19 = MediaItem.LiveConfiguration.CREATOR.fromBundle(var20);
         }

         boolean var4 = var0.getBoolean(keyForField(8), false);
         long var12 = var0.getLong(keyForField(9), 0L);
         long var8 = var0.getLong(keyForField(10), -9223372036854775807L);
         int var2 = var0.getInt(keyForField(11), 0);
         int var1 = var0.getInt(keyForField(12), 0);
         long var6 = var0.getLong(keyForField(13), 0L);
         Timeline.Window var21 = new Timeline.Window();
         var21.set(FAKE_WINDOW_UID, var22, null, var10, var14, var16, var5, var3, var19, var12, var8, var2, var1, var6);
         var21.isPlaceholder = var4;
         return var21;
      }

      private static String keyForField(int var0) {
         return Integer.toString(var0, 36);
      }

      private final Bundle toBundle(boolean var1) {
         Bundle var3 = new Bundle();
         String var4 = keyForField(1);
         MediaItem var2;
         if (var1) {
            var2 = MediaItem.EMPTY;
         } else {
            var2 = this.mediaItem;
         }

         var3.putBundle(var4, var2.toBundle());
         var3.putLong(keyForField(2), this.presentationStartTimeMs);
         var3.putLong(keyForField(3), this.windowStartTimeMs);
         var3.putLong(keyForField(4), this.elapsedRealtimeEpochOffsetMs);
         var3.putBoolean(keyForField(5), this.isSeekable);
         var3.putBoolean(keyForField(6), this.isDynamic);
         MediaItem.LiveConfiguration var5 = this.liveConfiguration;
         if (var5 != null) {
            var3.putBundle(keyForField(7), var5.toBundle());
         }

         var3.putBoolean(keyForField(8), this.isPlaceholder);
         var3.putLong(keyForField(9), this.defaultPositionUs);
         var3.putLong(keyForField(10), this.durationUs);
         var3.putInt(keyForField(11), this.firstPeriodIndex);
         var3.putInt(keyForField(12), this.lastPeriodIndex);
         var3.putLong(keyForField(13), this.positionInFirstPeriodUs);
         return var3;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass().equals(var1.getClass())) {
            var1 = var1;
            if (!Util.areEqual(this.uid, var1.uid)
               || !Util.areEqual(this.mediaItem, var1.mediaItem)
               || !Util.areEqual(this.manifest, var1.manifest)
               || !Util.areEqual(this.liveConfiguration, var1.liveConfiguration)
               || this.presentationStartTimeMs != var1.presentationStartTimeMs
               || this.windowStartTimeMs != var1.windowStartTimeMs
               || this.elapsedRealtimeEpochOffsetMs != var1.elapsedRealtimeEpochOffsetMs
               || this.isSeekable != var1.isSeekable
               || this.isDynamic != var1.isDynamic
               || this.isPlaceholder != var1.isPlaceholder
               || this.defaultPositionUs != var1.defaultPositionUs
               || this.durationUs != var1.durationUs
               || this.firstPeriodIndex != var1.firstPeriodIndex
               || this.lastPeriodIndex != var1.lastPeriodIndex
               || this.positionInFirstPeriodUs != var1.positionInFirstPeriodUs) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      public long getCurrentUnixTimeMs() {
         return Util.getNowUnixTimeMs(this.elapsedRealtimeEpochOffsetMs);
      }

      public long getDefaultPositionMs() {
         return Util.usToMs(this.defaultPositionUs);
      }

      public long getDefaultPositionUs() {
         return this.defaultPositionUs;
      }

      public long getDurationMs() {
         return Util.usToMs(this.durationUs);
      }

      public long getDurationUs() {
         return this.durationUs;
      }

      public long getPositionInFirstPeriodMs() {
         return Util.usToMs(this.positionInFirstPeriodUs);
      }

      public long getPositionInFirstPeriodUs() {
         return this.positionInFirstPeriodUs;
      }

      @Override
      public int hashCode() {
         int var3 = this.uid.hashCode();
         int var4 = this.mediaItem.hashCode();
         MediaItem.LiveConfiguration var17 = (MediaItem.LiveConfiguration)this.manifest;
         int var2 = 0;
         int var1;
         if (var17 == null) {
            var1 = 0;
         } else {
            var1 = var17.hashCode();
         }

         var17 = this.liveConfiguration;
         if (var17 != null) {
            var2 = var17.hashCode();
         }

         long var15 = this.presentationStartTimeMs;
         int var11 = (int)(var15 ^ var15 >>> 32);
         var15 = this.windowStartTimeMs;
         int var9 = (int)(var15 ^ var15 >>> 32);
         var15 = this.elapsedRealtimeEpochOffsetMs;
         int var5 = (int)(var15 ^ var15 >>> 32);
         byte var7 = this.isSeekable;
         byte var13 = this.isDynamic;
         byte var14 = this.isPlaceholder;
         var15 = this.defaultPositionUs;
         int var8 = (int)(var15 ^ var15 >>> 32);
         var15 = this.durationUs;
         int var6 = (int)(var15 ^ var15 >>> 32);
         int var10 = this.firstPeriodIndex;
         int var12 = this.lastPeriodIndex;
         var15 = this.positionInFirstPeriodUs;
         return (
                  (
                           (
                                    (
                                             (
                                                      (
                                                               (
                                                                        (
                                                                                 (
                                                                                          (((((217 + var3) * 31 + var4) * 31 + var1) * 31 + var2) * 31 + var11)
                                                                                                * 31
                                                                                             + var9
                                                                                       )
                                                                                       * 31
                                                                                    + var5
                                                                              )
                                                                              * 31
                                                                           + var7
                                                                     )
                                                                     * 31
                                                                  + var13
                                                            )
                                                            * 31
                                                         + var14
                                                   )
                                                   * 31
                                                + var8
                                          )
                                          * 31
                                       + var6
                                 )
                                 * 31
                              + var10
                        )
                        * 31
                     + var12
               )
               * 31
            + (int)(var15 ^ var15 >>> 32);
      }

      public boolean isLive() {
         boolean var3 = this.isLive;
         MediaItem.LiveConfiguration var4 = this.liveConfiguration;
         boolean var2 = true;
         boolean var1;
         if (var4 != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var3 == var1) {
            var1 = true;
         } else {
            var1 = false;
         }

         Assertions.checkState(var1);
         if (this.liveConfiguration != null) {
            var1 = var2;
         } else {
            var1 = false;
         }

         return var1;
      }

      public Timeline.Window set(
         Object var1,
         MediaItem var2,
         Object var3,
         long var4,
         long var6,
         long var8,
         boolean var10,
         boolean var11,
         MediaItem.LiveConfiguration var12,
         long var13,
         long var15,
         int var17,
         int var18,
         long var19
      ) {
         this.uid = var1;
         if (var2 != null) {
            var1 = var2;
         } else {
            var1 = EMPTY_MEDIA_ITEM;
         }

         this.mediaItem = var1;
         if (var2 != null && var2.localConfiguration != null) {
            var1 = var2.localConfiguration.tag;
         } else {
            var1 = null;
         }

         this.tag = var1;
         this.manifest = var3;
         this.presentationStartTimeMs = var4;
         this.windowStartTimeMs = var6;
         this.elapsedRealtimeEpochOffsetMs = var8;
         this.isSeekable = var10;
         this.isDynamic = var11;
         if (var12 != null) {
            var10 = true;
         } else {
            var10 = false;
         }

         this.isLive = var10;
         this.liveConfiguration = var12;
         this.defaultPositionUs = var13;
         this.durationUs = var15;
         this.firstPeriodIndex = var17;
         this.lastPeriodIndex = var18;
         this.positionInFirstPeriodUs = var19;
         this.isPlaceholder = false;
         return this;
      }

      @Override
      public Bundle toBundle() {
         return this.toBundle(false);
      }
   }
}
