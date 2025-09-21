package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;

public final class AdPlaybackState implements Bundleable {
   public static final int AD_STATE_AVAILABLE = 1;
   public static final int AD_STATE_ERROR = 4;
   public static final int AD_STATE_PLAYED = 3;
   public static final int AD_STATE_SKIPPED = 2;
   public static final int AD_STATE_UNAVAILABLE = 0;
   public static final Bundleable.Creator<AdPlaybackState> CREATOR = AdPlaybackState$$ExternalSyntheticLambda0.INSTANCE;
   private static final int FIELD_AD_GROUPS = 1;
   private static final int FIELD_AD_RESUME_POSITION_US = 2;
   private static final int FIELD_CONTENT_DURATION_US = 3;
   private static final int FIELD_REMOVED_AD_GROUP_COUNT = 4;
   public static final AdPlaybackState NONE = new AdPlaybackState(null, new AdPlaybackState.AdGroup[0], 0L, -9223372036854775807L, 0);
   private static final AdPlaybackState.AdGroup REMOVED_AD_GROUP = new AdPlaybackState.AdGroup(0L).withAdCount(0);
   public final int adGroupCount;
   private final AdPlaybackState.AdGroup[] adGroups;
   public final long adResumePositionUs;
   public final Object adsId;
   public final long contentDurationUs;
   public final int removedAdGroupCount;

   public AdPlaybackState(Object var1, long... var2) {
      this(var1, createEmptyAdGroups(var2), 0L, -9223372036854775807L, 0);
   }

   private AdPlaybackState(Object var1, AdPlaybackState.AdGroup[] var2, long var3, long var5, int var7) {
      this.adsId = var1;
      this.adResumePositionUs = var3;
      this.contentDurationUs = var5;
      this.adGroupCount = var2.length + var7;
      this.adGroups = var2;
      this.removedAdGroupCount = var7;
   }

   private static AdPlaybackState.AdGroup[] createEmptyAdGroups(long[] var0) {
      int var2 = var0.length;
      AdPlaybackState.AdGroup[] var3 = new AdPlaybackState.AdGroup[var2];

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1] = new AdPlaybackState.AdGroup(var0[var1]);
      }

      return var3;
   }

   private static AdPlaybackState fromBundle(Bundle var0) {
      ArrayList var3 = var0.getParcelableArrayList(keyForField(1));
      int var1 = 0;
      AdPlaybackState.AdGroup[] var2;
      if (var3 == null) {
         var2 = new AdPlaybackState.AdGroup[0];
      } else {
         for (var2 = new AdPlaybackState.AdGroup[var3.size()]; var1 < var3.size(); var1++) {
            var2[var1] = AdPlaybackState.AdGroup.CREATOR.fromBundle((Bundle)var3.get(var1));
         }
      }

      return new AdPlaybackState(null, var2, var0.getLong(keyForField(2), 0L), var0.getLong(keyForField(3), -9223372036854775807L), var0.getInt(keyForField(4)));
   }

   private boolean isPositionBeforeAdGroup(long var1, long var3, int var5) {
      boolean var7 = false;
      boolean var6 = false;
      if (var1 == Long.MIN_VALUE) {
         return false;
      } else {
         long var8 = this.getAdGroup(var5).timeUs;
         if (var8 != Long.MIN_VALUE) {
            var6 = var7;
            if (var1 < var8) {
               var6 = true;
            }

            return var6;
         } else {
            if (var3 == -9223372036854775807L || var1 < var3) {
               var6 = true;
            }

            return var6;
         }
      }
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!Util.areEqual(this.adsId, var1.adsId)
            || this.adGroupCount != var1.adGroupCount
            || this.adResumePositionUs != var1.adResumePositionUs
            || this.contentDurationUs != var1.contentDurationUs
            || this.removedAdGroupCount != var1.removedAdGroupCount
            || !Arrays.equals((Object[])this.adGroups, (Object[])var1.adGroups)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public AdPlaybackState.AdGroup getAdGroup(int var1) {
      int var2 = this.removedAdGroupCount;
      AdPlaybackState.AdGroup var3;
      if (var1 < var2) {
         var3 = REMOVED_AD_GROUP;
      } else {
         var3 = this.adGroups[var1 - var2];
      }

      return var3;
   }

   public int getAdGroupIndexAfterPositionUs(long var1, long var3) {
      byte var7 = -1;
      int var6 = var7;
      if (var1 != Long.MIN_VALUE) {
         if (var3 != -9223372036854775807L && var1 >= var3) {
            var6 = var7;
         } else {
            int var5 = this.removedAdGroupCount;

            while (
               var5 < this.adGroupCount
                  && (this.getAdGroup(var5).timeUs != Long.MIN_VALUE && this.getAdGroup(var5).timeUs <= var1 || !this.getAdGroup(var5).shouldPlayAdGroup())
            ) {
               var5++;
            }

            var6 = var7;
            if (var5 < this.adGroupCount) {
               var6 = var5;
            }
         }
      }

      return var6;
   }

   public int getAdGroupIndexForPositionUs(long var1, long var3) {
      int var5 = this.adGroupCount - 1;

      while (var5 >= 0 && this.isPositionBeforeAdGroup(var1, var3, var5)) {
         var5--;
      }

      if (var5 < 0 || !this.getAdGroup(var5).hasUnplayedAds()) {
         var5 = -1;
      }

      return var5;
   }

   @Override
   public int hashCode() {
      int var2 = this.adGroupCount;
      Object var3 = this.adsId;
      int var1;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.hashCode();
      }

      return ((((var2 * 31 + var1) * 31 + (int)this.adResumePositionUs) * 31 + (int)this.contentDurationUs) * 31 + this.removedAdGroupCount) * 31
         + Arrays.hashCode((Object[])this.adGroups);
   }

   public boolean isAdInErrorState(int var1, int var2) {
      int var3 = this.adGroupCount;
      boolean var5 = false;
      if (var1 >= var3) {
         return false;
      } else {
         AdPlaybackState.AdGroup var6 = this.getAdGroup(var1);
         boolean var4 = var5;
         if (var6.count != -1) {
            if (var2 >= var6.count) {
               var4 = var5;
            } else {
               var4 = var5;
               if (var6.states[var2] == 4) {
                  var4 = true;
               }
            }
         }

         return var4;
      }
   }

   @Override
   public Bundle toBundle() {
      Bundle var4 = new Bundle();
      ArrayList var3 = new ArrayList();
      AdPlaybackState.AdGroup[] var5 = this.adGroups;
      int var2 = var5.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3.add(var5[var1].toBundle());
      }

      var4.putParcelableArrayList(keyForField(1), var3);
      var4.putLong(keyForField(2), this.adResumePositionUs);
      var4.putLong(keyForField(3), this.contentDurationUs);
      var4.putInt(keyForField(4), this.removedAdGroupCount);
      return var4;
   }

   @Override
   public String toString() {
      StringBuilder var4 = new StringBuilder();
      var4.append("AdPlaybackState(adsId=");
      var4.append(this.adsId);
      var4.append(", adResumePositionUs=");
      var4.append(this.adResumePositionUs);
      var4.append(", adGroups=[");

      for (int var1 = 0; var1 < this.adGroups.length; var1++) {
         var4.append("adGroup(timeUs=");
         var4.append(this.adGroups[var1].timeUs);
         var4.append(", ads=[");

         for (int var2 = 0; var2 < this.adGroups[var1].states.length; var2++) {
            var4.append("ad(state=");
            int var3 = this.adGroups[var1].states[var2];
            if (var3 != 0) {
               if (var3 != 1) {
                  if (var3 != 2) {
                     if (var3 != 3) {
                        if (var3 != 4) {
                           var4.append('?');
                        } else {
                           var4.append('!');
                        }
                     } else {
                        var4.append('P');
                     }
                  } else {
                     var4.append('S');
                  }
               } else {
                  var4.append('R');
               }
            } else {
               var4.append('_');
            }

            var4.append(", durationUs=");
            var4.append(this.adGroups[var1].durationsUs[var2]);
            var4.append(')');
            if (var2 < this.adGroups[var1].states.length - 1) {
               var4.append(", ");
            }
         }

         var4.append("])");
         if (var1 < this.adGroups.length - 1) {
            var4.append(", ");
         }
      }

      var4.append("])");
      return var4.toString();
   }

   public AdPlaybackState withAdCount(int var1, int var2) {
      boolean var3;
      if (var2 > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkArgument(var3);
      var1 -= this.removedAdGroupCount;
      if (this.adGroups[var1].count == var2) {
         return this;
      } else {
         AdPlaybackState.AdGroup[] var4 = this.adGroups;
         var4 = (AdPlaybackState.AdGroup[])Util.nullSafeArrayCopy(var4, var4.length);
         var4[var1] = this.adGroups[var1].withAdCount(var2);
         return new AdPlaybackState(this.adsId, var4, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
      }
   }

   public AdPlaybackState withAdDurationsUs(int var1, long... var2) {
      var1 -= this.removedAdGroupCount;
      AdPlaybackState.AdGroup[] var3 = this.adGroups;
      var3 = (AdPlaybackState.AdGroup[])Util.nullSafeArrayCopy(var3, var3.length);
      var3[var1] = var3[var1].withAdDurationsUs(var2);
      return new AdPlaybackState(this.adsId, var3, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
   }

   public AdPlaybackState withAdDurationsUs(long[][] var1) {
      int var3 = this.removedAdGroupCount;
      int var2 = 0;
      boolean var4;
      if (var3 == 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      Assertions.checkState(var4);
      AdPlaybackState.AdGroup[] var5 = this.adGroups;

      for (var5 = (AdPlaybackState.AdGroup[])Util.nullSafeArrayCopy(var5, var5.length); var2 < this.adGroupCount; var2++) {
         var5[var2] = var5[var2].withAdDurationsUs(var1[var2]);
      }

      return new AdPlaybackState(this.adsId, var5, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
   }

   public AdPlaybackState withAdGroupTimeUs(int var1, long var2) {
      var1 -= this.removedAdGroupCount;
      AdPlaybackState.AdGroup[] var4 = this.adGroups;
      var4 = (AdPlaybackState.AdGroup[])Util.nullSafeArrayCopy(var4, var4.length);
      var4[var1] = this.adGroups[var1].withTimeUs(var2);
      return new AdPlaybackState(this.adsId, var4, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
   }

   public AdPlaybackState withAdLoadError(int var1, int var2) {
      var1 -= this.removedAdGroupCount;
      AdPlaybackState.AdGroup[] var3 = this.adGroups;
      var3 = (AdPlaybackState.AdGroup[])Util.nullSafeArrayCopy(var3, var3.length);
      var3[var1] = var3[var1].withAdState(4, var2);
      return new AdPlaybackState(this.adsId, var3, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
   }

   public AdPlaybackState withAdResumePositionUs(long var1) {
      return this.adResumePositionUs == var1 ? this : new AdPlaybackState(this.adsId, this.adGroups, var1, this.contentDurationUs, this.removedAdGroupCount);
   }

   public AdPlaybackState withAdUri(int var1, int var2, Uri var3) {
      var1 -= this.removedAdGroupCount;
      AdPlaybackState.AdGroup[] var4 = this.adGroups;
      var4 = (AdPlaybackState.AdGroup[])Util.nullSafeArrayCopy(var4, var4.length);
      var4[var1] = var4[var1].withAdUri(var3, var2);
      return new AdPlaybackState(this.adsId, var4, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
   }

   public AdPlaybackState withContentDurationUs(long var1) {
      return this.contentDurationUs == var1 ? this : new AdPlaybackState(this.adsId, this.adGroups, this.adResumePositionUs, var1, this.removedAdGroupCount);
   }

   public AdPlaybackState withContentResumeOffsetUs(int var1, long var2) {
      var1 -= this.removedAdGroupCount;
      if (this.adGroups[var1].contentResumeOffsetUs == var2) {
         return this;
      } else {
         AdPlaybackState.AdGroup[] var4 = this.adGroups;
         var4 = (AdPlaybackState.AdGroup[])Util.nullSafeArrayCopy(var4, var4.length);
         var4[var1] = var4[var1].withContentResumeOffsetUs(var2);
         return new AdPlaybackState(this.adsId, var4, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
      }
   }

   public AdPlaybackState withIsServerSideInserted(int var1, boolean var2) {
      var1 -= this.removedAdGroupCount;
      if (this.adGroups[var1].isServerSideInserted == var2) {
         return this;
      } else {
         AdPlaybackState.AdGroup[] var3 = this.adGroups;
         var3 = (AdPlaybackState.AdGroup[])Util.nullSafeArrayCopy(var3, var3.length);
         var3[var1] = var3[var1].withIsServerSideInserted(var2);
         return new AdPlaybackState(this.adsId, var3, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
      }
   }

   public AdPlaybackState withNewAdGroup(int var1, long var2) {
      var1 -= this.removedAdGroupCount;
      AdPlaybackState.AdGroup var4 = new AdPlaybackState.AdGroup(var2);
      AdPlaybackState.AdGroup[] var5 = (AdPlaybackState.AdGroup[])Util.nullSafeArrayAppend(this.adGroups, var4);
      System.arraycopy(var5, var1, var5, var1 + 1, this.adGroups.length - var1);
      var5[var1] = var4;
      return new AdPlaybackState(this.adsId, var5, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
   }

   public AdPlaybackState withPlayedAd(int var1, int var2) {
      var1 -= this.removedAdGroupCount;
      AdPlaybackState.AdGroup[] var3 = this.adGroups;
      var3 = (AdPlaybackState.AdGroup[])Util.nullSafeArrayCopy(var3, var3.length);
      var3[var1] = var3[var1].withAdState(3, var2);
      return new AdPlaybackState(this.adsId, var3, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
   }

   public AdPlaybackState withRemovedAdGroupCount(int var1) {
      int var2 = this.removedAdGroupCount;
      if (var2 == var1) {
         return this;
      } else {
         boolean var3;
         if (var1 > var2) {
            var3 = true;
         } else {
            var3 = false;
         }

         Assertions.checkArgument(var3);
         var2 = this.adGroupCount - var1;
         AdPlaybackState.AdGroup[] var4 = new AdPlaybackState.AdGroup[var2];
         System.arraycopy(this.adGroups, var1 - this.removedAdGroupCount, var4, 0, var2);
         return new AdPlaybackState(this.adsId, var4, this.adResumePositionUs, this.contentDurationUs, var1);
      }
   }

   public AdPlaybackState withResetAdGroup(int var1) {
      var1 -= this.removedAdGroupCount;
      AdPlaybackState.AdGroup[] var2 = this.adGroups;
      var2 = (AdPlaybackState.AdGroup[])Util.nullSafeArrayCopy(var2, var2.length);
      var2[var1] = var2[var1].withAllAdsReset();
      return new AdPlaybackState(this.adsId, var2, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
   }

   public AdPlaybackState withSkippedAd(int var1, int var2) {
      var1 -= this.removedAdGroupCount;
      AdPlaybackState.AdGroup[] var3 = this.adGroups;
      var3 = (AdPlaybackState.AdGroup[])Util.nullSafeArrayCopy(var3, var3.length);
      var3[var1] = var3[var1].withAdState(2, var2);
      return new AdPlaybackState(this.adsId, var3, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
   }

   public AdPlaybackState withSkippedAdGroup(int var1) {
      var1 -= this.removedAdGroupCount;
      AdPlaybackState.AdGroup[] var2 = this.adGroups;
      var2 = (AdPlaybackState.AdGroup[])Util.nullSafeArrayCopy(var2, var2.length);
      var2[var1] = var2[var1].withAllAdsSkipped();
      return new AdPlaybackState(this.adsId, var2, this.adResumePositionUs, this.contentDurationUs, this.removedAdGroupCount);
   }

   public static final class AdGroup implements Bundleable {
      public static final Bundleable.Creator<AdPlaybackState.AdGroup> CREATOR = AdPlaybackState$AdGroup$$ExternalSyntheticLambda0.INSTANCE;
      private static final int FIELD_CONTENT_RESUME_OFFSET_US = 5;
      private static final int FIELD_COUNT = 1;
      private static final int FIELD_DURATIONS_US = 4;
      private static final int FIELD_IS_SERVER_SIDE_INSERTED = 6;
      private static final int FIELD_STATES = 3;
      private static final int FIELD_TIME_US = 0;
      private static final int FIELD_URIS = 2;
      public final long contentResumeOffsetUs;
      public final int count;
      public final long[] durationsUs;
      public final boolean isServerSideInserted;
      public final int[] states;
      public final long timeUs;
      public final Uri[] uris;

      public AdGroup(long var1) {
         this(var1, -1, new int[0], new Uri[0], new long[0], 0L, false);
      }

      private AdGroup(long var1, int var3, int[] var4, Uri[] var5, long[] var6, long var7, boolean var9) {
         boolean var10;
         if (var4.length == var5.length) {
            var10 = true;
         } else {
            var10 = false;
         }

         Assertions.checkArgument(var10);
         this.timeUs = var1;
         this.count = var3;
         this.states = var4;
         this.uris = var5;
         this.durationsUs = var6;
         this.contentResumeOffsetUs = var7;
         this.isServerSideInserted = var9;
      }

      private static long[] copyDurationsUsWithSpaceForAdCount(long[] var0, int var1) {
         int var2 = var0.length;
         var1 = Math.max(var1, var2);
         var0 = Arrays.copyOf(var0, var1);
         Arrays.fill(var0, var2, var1, -9223372036854775807L);
         return var0;
      }

      private static int[] copyStatesWithSpaceForAdCount(int[] var0, int var1) {
         int var2 = var0.length;
         var1 = Math.max(var1, var2);
         var0 = Arrays.copyOf(var0, var1);
         Arrays.fill(var0, var2, var1, 0);
         return var0;
      }

      private static AdPlaybackState.AdGroup fromBundle(Bundle var0) {
         long var4 = var0.getLong(keyForField(0));
         int var1 = var0.getInt(keyForField(1), -1);
         ArrayList var9 = var0.getParcelableArrayList(keyForField(2));
         int[] var7 = var0.getIntArray(keyForField(3));
         long[] var8 = var0.getLongArray(keyForField(4));
         long var2 = var0.getLong(keyForField(5));
         boolean var6 = var0.getBoolean(keyForField(6));
         int[] var10 = var7;
         if (var7 == null) {
            var10 = new int[0];
         }

         Uri[] var11;
         if (var9 == null) {
            var11 = new Uri[0];
         } else {
            var11 = var9.toArray(new Uri[0]);
         }

         if (var8 == null) {
            var8 = new long[0];
         }

         return new AdPlaybackState.AdGroup(var4, var1, var10, var11, var8, var2, var6);
      }

      private static String keyForField(int var0) {
         return Integer.toString(var0, 36);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            if (this.timeUs != var1.timeUs
               || this.count != var1.count
               || !Arrays.equals((Object[])this.uris, (Object[])var1.uris)
               || !Arrays.equals(this.states, var1.states)
               || !Arrays.equals(this.durationsUs, var1.durationsUs)
               || this.contentResumeOffsetUs != var1.contentResumeOffsetUs
               || this.isServerSideInserted != var1.isServerSideInserted) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      public int getFirstAdIndexToPlay() {
         return this.getNextAdIndexToPlay(-1);
      }

      public int getNextAdIndexToPlay(int var1) {
         var1++;

         while (true) {
            int[] var2 = this.states;
            if (var1 >= var2.length || this.isServerSideInserted || var2[var1] == 0 || var2[var1] == 1) {
               return var1;
            }

            var1++;
         }
      }

      public boolean hasUnplayedAds() {
         if (this.count == -1) {
            return true;
         } else {
            for (int var1 = 0; var1 < this.count; var1++) {
               int[] var2 = this.states;
               if (var2[var1] == 0 || var2[var1] == 1) {
                  return true;
               }
            }

            return false;
         }
      }

      @Override
      public int hashCode() {
         int var3 = this.count;
         long var6 = this.timeUs;
         int var1 = (int)(var6 ^ var6 >>> 32);
         int var2 = Arrays.hashCode((Object[])this.uris);
         int var5 = Arrays.hashCode(this.states);
         int var4 = Arrays.hashCode(this.durationsUs);
         var6 = this.contentResumeOffsetUs;
         return (((((var3 * 31 + var1) * 31 + var2) * 31 + var5) * 31 + var4) * 31 + (int)(var6 ^ var6 >>> 32)) * 31 + this.isServerSideInserted;
      }

      public boolean shouldPlayAdGroup() {
         boolean var1;
         if (this.count != -1 && this.getFirstAdIndexToPlay() >= this.count) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      @Override
      public Bundle toBundle() {
         Bundle var1 = new Bundle();
         var1.putLong(keyForField(0), this.timeUs);
         var1.putInt(keyForField(1), this.count);
         var1.putParcelableArrayList(keyForField(2), new ArrayList<>(Arrays.asList(this.uris)));
         var1.putIntArray(keyForField(3), this.states);
         var1.putLongArray(keyForField(4), this.durationsUs);
         var1.putLong(keyForField(5), this.contentResumeOffsetUs);
         var1.putBoolean(keyForField(6), this.isServerSideInserted);
         return var1;
      }

      public AdPlaybackState.AdGroup withAdCount(int var1) {
         int[] var2 = copyStatesWithSpaceForAdCount(this.states, var1);
         long[] var3 = copyDurationsUsWithSpaceForAdCount(this.durationsUs, var1);
         Uri[] var4 = Arrays.copyOf(this.uris, var1);
         return new AdPlaybackState.AdGroup(this.timeUs, var1, var2, var4, var3, this.contentResumeOffsetUs, this.isServerSideInserted);
      }

      public AdPlaybackState.AdGroup withAdDurationsUs(long[] var1) {
         int var2 = var1.length;
         Uri[] var4 = this.uris;
         long[] var3;
         if (var2 < var4.length) {
            var3 = copyDurationsUsWithSpaceForAdCount(var1, var4.length);
         } else {
            var3 = var1;
            if (this.count != -1) {
               var3 = var1;
               if (var1.length > var4.length) {
                  var3 = Arrays.copyOf(var1, var4.length);
               }
            }
         }

         return new AdPlaybackState.AdGroup(this.timeUs, this.count, this.states, this.uris, var3, this.contentResumeOffsetUs, this.isServerSideInserted);
      }

      public AdPlaybackState.AdGroup withAdState(int var1, int var2) {
         int var3 = this.count;
         boolean var5 = false;
         boolean var4;
         if (var3 != -1 && var2 >= var3) {
            var4 = false;
         } else {
            var4 = true;
         }

         int[] var8;
         label28: {
            Assertions.checkArgument(var4);
            var8 = copyStatesWithSpaceForAdCount(this.states, var2 + 1);
            if (var8[var2] != 0 && var8[var2] != 1) {
               var4 = var5;
               if (var8[var2] != var1) {
                  break label28;
               }
            }

            var4 = true;
         }

         Assertions.checkArgument(var4);
         long[] var6 = this.durationsUs;
         if (var6.length != var8.length) {
            var6 = copyDurationsUsWithSpaceForAdCount(var6, var8.length);
         }

         Uri[] var7 = this.uris;
         if (var7.length != var8.length) {
            var7 = Arrays.copyOf(var7, var8.length);
         }

         var8[var2] = var1;
         return new AdPlaybackState.AdGroup(this.timeUs, this.count, var8, var7, var6, this.contentResumeOffsetUs, this.isServerSideInserted);
      }

      public AdPlaybackState.AdGroup withAdUri(Uri var1, int var2) {
         int[] var4 = copyStatesWithSpaceForAdCount(this.states, var2 + 1);
         long[] var3 = this.durationsUs;
         if (var3.length != var4.length) {
            var3 = copyDurationsUsWithSpaceForAdCount(var3, var4.length);
         }

         Uri[] var5 = Arrays.copyOf(this.uris, var4.length);
         var5[var2] = var1;
         var4[var2] = 1;
         return new AdPlaybackState.AdGroup(this.timeUs, this.count, var4, var5, var3, this.contentResumeOffsetUs, this.isServerSideInserted);
      }

      public AdPlaybackState.AdGroup withAllAdsReset() {
         if (this.count == -1) {
            return this;
         } else {
            int[] var4 = this.states;
            int var3 = var4.length;
            var4 = Arrays.copyOf(var4, var3);

            for (int var1 = 0; var1 < var3; var1++) {
               if (var4[var1] == 3 || var4[var1] == 2 || var4[var1] == 4) {
                  byte var2;
                  if (this.uris[var1] == null) {
                     var2 = 0;
                  } else {
                     var2 = 1;
                  }

                  var4[var1] = var2;
               }
            }

            return new AdPlaybackState.AdGroup(this.timeUs, var3, var4, this.uris, this.durationsUs, this.contentResumeOffsetUs, this.isServerSideInserted);
         }
      }

      public AdPlaybackState.AdGroup withAllAdsSkipped() {
         int var2 = this.count;
         int var1 = 0;
         if (var2 == -1) {
            long var6 = this.timeUs;
            long var4 = this.contentResumeOffsetUs;
            boolean var3 = this.isServerSideInserted;
            return new AdPlaybackState.AdGroup(var6, 0, new int[0], new Uri[0], new long[0], var4, var3);
         } else {
            int[] var8 = this.states;
            var2 = var8.length;

            for (var8 = Arrays.copyOf(var8, var2); var1 < var2; var1++) {
               if (var8[var1] == 1 || var8[var1] == 0) {
                  var8[var1] = 2;
               }
            }

            return new AdPlaybackState.AdGroup(this.timeUs, var2, var8, this.uris, this.durationsUs, this.contentResumeOffsetUs, this.isServerSideInserted);
         }
      }

      public AdPlaybackState.AdGroup withContentResumeOffsetUs(long var1) {
         return new AdPlaybackState.AdGroup(this.timeUs, this.count, this.states, this.uris, this.durationsUs, var1, this.isServerSideInserted);
      }

      public AdPlaybackState.AdGroup withIsServerSideInserted(boolean var1) {
         return new AdPlaybackState.AdGroup(this.timeUs, this.count, this.states, this.uris, this.durationsUs, this.contentResumeOffsetUs, var1);
      }

      public AdPlaybackState.AdGroup withTimeUs(long var1) {
         return new AdPlaybackState.AdGroup(var1, this.count, this.states, this.uris, this.durationsUs, this.contentResumeOffsetUs, this.isServerSideInserted);
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface AdState {
   }
}
