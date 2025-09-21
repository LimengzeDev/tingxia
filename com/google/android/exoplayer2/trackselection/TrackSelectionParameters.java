package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Bundleable.Creator;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.primitives.Ints;
import java.util.Locale;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

public class TrackSelectionParameters implements Bundleable {
   public static final Creator<TrackSelectionParameters> CREATOR = TrackSelectionParameters$$ExternalSyntheticLambda0.INSTANCE;
   @Deprecated
   public static final TrackSelectionParameters DEFAULT;
   public static final TrackSelectionParameters DEFAULT_WITHOUT_CONTEXT;
   private static final int FIELD_DISABLED_TRACK_TYPE = 25;
   private static final int FIELD_FORCE_HIGHEST_SUPPORTED_BITRATE = 22;
   private static final int FIELD_FORCE_LOWEST_BITRATE = 21;
   private static final int FIELD_MAX_AUDIO_BITRATE = 19;
   private static final int FIELD_MAX_AUDIO_CHANNEL_COUNT = 18;
   private static final int FIELD_MAX_VIDEO_BITRATE = 9;
   private static final int FIELD_MAX_VIDEO_FRAMERATE = 8;
   private static final int FIELD_MAX_VIDEO_HEIGHT = 7;
   private static final int FIELD_MAX_VIDEO_WIDTH = 6;
   private static final int FIELD_MIN_VIDEO_BITRATE = 13;
   private static final int FIELD_MIN_VIDEO_FRAMERATE = 12;
   private static final int FIELD_MIN_VIDEO_HEIGHT = 11;
   private static final int FIELD_MIN_VIDEO_WIDTH = 10;
   private static final int FIELD_PREFERRED_AUDIO_LANGUAGES = 1;
   private static final int FIELD_PREFERRED_AUDIO_MIME_TYPES = 20;
   private static final int FIELD_PREFERRED_AUDIO_ROLE_FLAGS = 2;
   private static final int FIELD_PREFERRED_TEXT_LANGUAGES = 3;
   private static final int FIELD_PREFERRED_TEXT_ROLE_FLAGS = 4;
   private static final int FIELD_PREFERRED_VIDEO_MIMETYPES = 17;
   private static final int FIELD_PREFERRED_VIDEO_ROLE_FLAGS = 26;
   private static final int FIELD_SELECTION_OVERRIDE_KEYS = 23;
   private static final int FIELD_SELECTION_OVERRIDE_VALUES = 24;
   private static final int FIELD_SELECT_UNDETERMINED_TEXT_LANGUAGE = 5;
   private static final int FIELD_VIEWPORT_HEIGHT = 15;
   private static final int FIELD_VIEWPORT_ORIENTATION_MAY_CHANGE = 16;
   private static final int FIELD_VIEWPORT_WIDTH = 14;
   public final ImmutableSet<Integer> disabledTrackTypes;
   public final boolean forceHighestSupportedBitrate;
   public final boolean forceLowestBitrate;
   public final int maxAudioBitrate;
   public final int maxAudioChannelCount;
   public final int maxVideoBitrate;
   public final int maxVideoFrameRate;
   public final int maxVideoHeight;
   public final int maxVideoWidth;
   public final int minVideoBitrate;
   public final int minVideoFrameRate;
   public final int minVideoHeight;
   public final int minVideoWidth;
   public final ImmutableList<String> preferredAudioLanguages;
   public final ImmutableList<String> preferredAudioMimeTypes;
   public final int preferredAudioRoleFlags;
   public final ImmutableList<String> preferredTextLanguages;
   public final int preferredTextRoleFlags;
   public final ImmutableList<String> preferredVideoMimeTypes;
   public final int preferredVideoRoleFlags;
   public final boolean selectUndeterminedTextLanguage;
   public final TrackSelectionOverrides trackSelectionOverrides;
   public final int viewportHeight;
   public final boolean viewportOrientationMayChange;
   public final int viewportWidth;

   static {
      TrackSelectionParameters var0 = new TrackSelectionParameters.Builder().build();
      DEFAULT_WITHOUT_CONTEXT = var0;
      DEFAULT = var0;
   }

   protected TrackSelectionParameters(TrackSelectionParameters.Builder var1) {
      this.maxVideoWidth = var1.maxVideoWidth;
      this.maxVideoHeight = var1.maxVideoHeight;
      this.maxVideoFrameRate = var1.maxVideoFrameRate;
      this.maxVideoBitrate = var1.maxVideoBitrate;
      this.minVideoWidth = var1.minVideoWidth;
      this.minVideoHeight = var1.minVideoHeight;
      this.minVideoFrameRate = var1.minVideoFrameRate;
      this.minVideoBitrate = var1.minVideoBitrate;
      this.viewportWidth = var1.viewportWidth;
      this.viewportHeight = var1.viewportHeight;
      this.viewportOrientationMayChange = var1.viewportOrientationMayChange;
      this.preferredVideoMimeTypes = var1.preferredVideoMimeTypes;
      this.preferredVideoRoleFlags = var1.preferredVideoRoleFlags;
      this.preferredAudioLanguages = var1.preferredAudioLanguages;
      this.preferredAudioRoleFlags = var1.preferredAudioRoleFlags;
      this.maxAudioChannelCount = var1.maxAudioChannelCount;
      this.maxAudioBitrate = var1.maxAudioBitrate;
      this.preferredAudioMimeTypes = var1.preferredAudioMimeTypes;
      this.preferredTextLanguages = var1.preferredTextLanguages;
      this.preferredTextRoleFlags = var1.preferredTextRoleFlags;
      this.selectUndeterminedTextLanguage = var1.selectUndeterminedTextLanguage;
      this.forceLowestBitrate = var1.forceLowestBitrate;
      this.forceHighestSupportedBitrate = var1.forceHighestSupportedBitrate;
      this.trackSelectionOverrides = var1.trackSelectionOverrides;
      this.disabledTrackTypes = var1.disabledTrackTypes;
   }

   public static TrackSelectionParameters getDefaults(Context var0) {
      return new TrackSelectionParameters.Builder(var0).build();
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   public TrackSelectionParameters.Builder buildUpon() {
      return new TrackSelectionParameters.Builder(this);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.maxVideoWidth != var1.maxVideoWidth
            || this.maxVideoHeight != var1.maxVideoHeight
            || this.maxVideoFrameRate != var1.maxVideoFrameRate
            || this.maxVideoBitrate != var1.maxVideoBitrate
            || this.minVideoWidth != var1.minVideoWidth
            || this.minVideoHeight != var1.minVideoHeight
            || this.minVideoFrameRate != var1.minVideoFrameRate
            || this.minVideoBitrate != var1.minVideoBitrate
            || this.viewportOrientationMayChange != var1.viewportOrientationMayChange
            || this.viewportWidth != var1.viewportWidth
            || this.viewportHeight != var1.viewportHeight
            || !this.preferredVideoMimeTypes.equals(var1.preferredVideoMimeTypes)
            || this.preferredVideoRoleFlags != var1.preferredVideoRoleFlags
            || !this.preferredAudioLanguages.equals(var1.preferredAudioLanguages)
            || this.preferredAudioRoleFlags != var1.preferredAudioRoleFlags
            || this.maxAudioChannelCount != var1.maxAudioChannelCount
            || this.maxAudioBitrate != var1.maxAudioBitrate
            || !this.preferredAudioMimeTypes.equals(var1.preferredAudioMimeTypes)
            || !this.preferredTextLanguages.equals(var1.preferredTextLanguages)
            || this.preferredTextRoleFlags != var1.preferredTextRoleFlags
            || this.selectUndeterminedTextLanguage != var1.selectUndeterminedTextLanguage
            || this.forceLowestBitrate != var1.forceLowestBitrate
            || this.forceHighestSupportedBitrate != var1.forceHighestSupportedBitrate
            || !this.trackSelectionOverrides.equals(var1.trackSelectionOverrides)
            || !this.disabledTrackTypes.equals(var1.disabledTrackTypes)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return (
               (
                        (
                                 (
                                          (
                                                   (
                                                            (
                                                                     (
                                                                              (
                                                                                       (
                                                                                                (
                                                                                                         (
                                                                                                                  (
                                                                                                                           (
                                                                                                                                    (
                                                                                                                                             (
                                                                                                                                                      (
                                                                                                                                                               (
                                                                                                                                                                        (
                                                                                                                                                                                 (
                                                                                                                                                                                          (
                                                                                                                                                                                                   (
                                                                                                                                                                                                            (
                                                                                                                                                                                                                     (
                                                                                                                                                                                                                              this.maxVideoWidth
                                                                                                                                                                                                                                 + 31
                                                                                                                                                                                                                           )
                                                                                                                                                                                                                           * 31
                                                                                                                                                                                                                        + this.maxVideoHeight
                                                                                                                                                                                                                  )
                                                                                                                                                                                                                  * 31
                                                                                                                                                                                                               + this.maxVideoFrameRate
                                                                                                                                                                                                         )
                                                                                                                                                                                                         * 31
                                                                                                                                                                                                      + this.maxVideoBitrate
                                                                                                                                                                                                )
                                                                                                                                                                                                * 31
                                                                                                                                                                                             + this.minVideoWidth
                                                                                                                                                                                       )
                                                                                                                                                                                       * 31
                                                                                                                                                                                    + this.minVideoHeight
                                                                                                                                                                              )
                                                                                                                                                                              * 31
                                                                                                                                                                           + this.minVideoFrameRate
                                                                                                                                                                     )
                                                                                                                                                                     * 31
                                                                                                                                                                  + this.minVideoBitrate
                                                                                                                                                            )
                                                                                                                                                            * 31
                                                                                                                                                         + this.viewportOrientationMayChange
                                                                                                                                                   )
                                                                                                                                                   * 31
                                                                                                                                                + this.viewportWidth
                                                                                                                                          )
                                                                                                                                          * 31
                                                                                                                                       + this.viewportHeight
                                                                                                                                 )
                                                                                                                                 * 31
                                                                                                                              + this.preferredVideoMimeTypes
                                                                                                                                 .hashCode()
                                                                                                                        )
                                                                                                                        * 31
                                                                                                                     + this.preferredVideoRoleFlags
                                                                                                               )
                                                                                                               * 31
                                                                                                            + this.preferredAudioLanguages.hashCode()
                                                                                                      )
                                                                                                      * 31
                                                                                                   + this.preferredAudioRoleFlags
                                                                                             )
                                                                                             * 31
                                                                                          + this.maxAudioChannelCount
                                                                                    )
                                                                                    * 31
                                                                                 + this.maxAudioBitrate
                                                                           )
                                                                           * 31
                                                                        + this.preferredAudioMimeTypes.hashCode()
                                                                  )
                                                                  * 31
                                                               + this.preferredTextLanguages.hashCode()
                                                         )
                                                         * 31
                                                      + this.preferredTextRoleFlags
                                                )
                                                * 31
                                             + this.selectUndeterminedTextLanguage
                                       )
                                       * 31
                                    + this.forceLowestBitrate
                              )
                              * 31
                           + this.forceHighestSupportedBitrate
                     )
                     * 31
                  + this.trackSelectionOverrides.hashCode()
            )
            * 31
         + this.disabledTrackTypes.hashCode();
   }

   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putInt(keyForField(6), this.maxVideoWidth);
      var1.putInt(keyForField(7), this.maxVideoHeight);
      var1.putInt(keyForField(8), this.maxVideoFrameRate);
      var1.putInt(keyForField(9), this.maxVideoBitrate);
      var1.putInt(keyForField(10), this.minVideoWidth);
      var1.putInt(keyForField(11), this.minVideoHeight);
      var1.putInt(keyForField(12), this.minVideoFrameRate);
      var1.putInt(keyForField(13), this.minVideoBitrate);
      var1.putInt(keyForField(14), this.viewportWidth);
      var1.putInt(keyForField(15), this.viewportHeight);
      var1.putBoolean(keyForField(16), this.viewportOrientationMayChange);
      var1.putStringArray(keyForField(17), this.preferredVideoMimeTypes.toArray(new String[0]));
      var1.putInt(keyForField(26), this.preferredVideoRoleFlags);
      var1.putStringArray(keyForField(1), this.preferredAudioLanguages.toArray(new String[0]));
      var1.putInt(keyForField(2), this.preferredAudioRoleFlags);
      var1.putInt(keyForField(18), this.maxAudioChannelCount);
      var1.putInt(keyForField(19), this.maxAudioBitrate);
      var1.putStringArray(keyForField(20), this.preferredAudioMimeTypes.toArray(new String[0]));
      var1.putStringArray(keyForField(3), this.preferredTextLanguages.toArray(new String[0]));
      var1.putInt(keyForField(4), this.preferredTextRoleFlags);
      var1.putBoolean(keyForField(5), this.selectUndeterminedTextLanguage);
      var1.putBoolean(keyForField(21), this.forceLowestBitrate);
      var1.putBoolean(keyForField(22), this.forceHighestSupportedBitrate);
      var1.putBundle(keyForField(23), this.trackSelectionOverrides.toBundle());
      var1.putIntArray(keyForField(25), Ints.toArray(this.disabledTrackTypes));
      return var1;
   }

   public static class Builder {
      private ImmutableSet<Integer> disabledTrackTypes;
      private boolean forceHighestSupportedBitrate;
      private boolean forceLowestBitrate;
      private int maxAudioBitrate;
      private int maxAudioChannelCount;
      private int maxVideoBitrate;
      private int maxVideoFrameRate;
      private int maxVideoHeight;
      private int maxVideoWidth;
      private int minVideoBitrate;
      private int minVideoFrameRate;
      private int minVideoHeight;
      private int minVideoWidth;
      private ImmutableList<String> preferredAudioLanguages;
      private ImmutableList<String> preferredAudioMimeTypes;
      private int preferredAudioRoleFlags;
      private ImmutableList<String> preferredTextLanguages;
      private int preferredTextRoleFlags;
      private ImmutableList<String> preferredVideoMimeTypes;
      private int preferredVideoRoleFlags;
      private boolean selectUndeterminedTextLanguage;
      private TrackSelectionOverrides trackSelectionOverrides;
      private int viewportHeight;
      private boolean viewportOrientationMayChange;
      private int viewportWidth;

      @Deprecated
      public Builder() {
         this.maxVideoWidth = Integer.MAX_VALUE;
         this.maxVideoHeight = Integer.MAX_VALUE;
         this.maxVideoFrameRate = Integer.MAX_VALUE;
         this.maxVideoBitrate = Integer.MAX_VALUE;
         this.viewportWidth = Integer.MAX_VALUE;
         this.viewportHeight = Integer.MAX_VALUE;
         this.viewportOrientationMayChange = true;
         this.preferredVideoMimeTypes = ImmutableList.of();
         this.preferredVideoRoleFlags = 0;
         this.preferredAudioLanguages = ImmutableList.of();
         this.preferredAudioRoleFlags = 0;
         this.maxAudioChannelCount = Integer.MAX_VALUE;
         this.maxAudioBitrate = Integer.MAX_VALUE;
         this.preferredAudioMimeTypes = ImmutableList.of();
         this.preferredTextLanguages = ImmutableList.of();
         this.preferredTextRoleFlags = 0;
         this.selectUndeterminedTextLanguage = false;
         this.forceLowestBitrate = false;
         this.forceHighestSupportedBitrate = false;
         this.trackSelectionOverrides = TrackSelectionOverrides.EMPTY;
         this.disabledTrackTypes = ImmutableSet.of();
      }

      public Builder(Context var1) {
         this();
         this.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(var1);
         this.setViewportSizeToPhysicalDisplaySize(var1, true);
      }

      protected Builder(Bundle var1) {
         this.maxVideoWidth = var1.getInt(TrackSelectionParameters.keyForField(6), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.maxVideoWidth);
         this.maxVideoHeight = var1.getInt(TrackSelectionParameters.keyForField(7), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.maxVideoHeight);
         this.maxVideoFrameRate = var1.getInt(TrackSelectionParameters.keyForField(8), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.maxVideoFrameRate);
         this.maxVideoBitrate = var1.getInt(TrackSelectionParameters.keyForField(9), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.maxVideoBitrate);
         this.minVideoWidth = var1.getInt(TrackSelectionParameters.keyForField(10), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.minVideoWidth);
         this.minVideoHeight = var1.getInt(TrackSelectionParameters.keyForField(11), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.minVideoHeight);
         this.minVideoFrameRate = var1.getInt(TrackSelectionParameters.keyForField(12), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.minVideoFrameRate);
         this.minVideoBitrate = var1.getInt(TrackSelectionParameters.keyForField(13), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.minVideoBitrate);
         this.viewportWidth = var1.getInt(TrackSelectionParameters.keyForField(14), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.viewportWidth);
         this.viewportHeight = var1.getInt(TrackSelectionParameters.keyForField(15), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.viewportHeight);
         this.viewportOrientationMayChange = var1.getBoolean(
            TrackSelectionParameters.keyForField(16), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.viewportOrientationMayChange
         );
         this.preferredVideoMimeTypes = ImmutableList.copyOf(
            MoreObjects.firstNonNull(var1.getStringArray(TrackSelectionParameters.keyForField(17)), new String[0])
         );
         this.preferredVideoRoleFlags = var1.getInt(
            TrackSelectionParameters.keyForField(26), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.preferredVideoRoleFlags
         );
         this.preferredAudioLanguages = normalizeLanguageCodes(
            MoreObjects.firstNonNull(var1.getStringArray(TrackSelectionParameters.keyForField(1)), new String[0])
         );
         this.preferredAudioRoleFlags = var1.getInt(
            TrackSelectionParameters.keyForField(2), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.preferredAudioRoleFlags
         );
         this.maxAudioChannelCount = var1.getInt(
            TrackSelectionParameters.keyForField(18), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.maxAudioChannelCount
         );
         this.maxAudioBitrate = var1.getInt(TrackSelectionParameters.keyForField(19), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.maxAudioBitrate);
         this.preferredAudioMimeTypes = ImmutableList.copyOf(
            MoreObjects.firstNonNull(var1.getStringArray(TrackSelectionParameters.keyForField(20)), new String[0])
         );
         this.preferredTextLanguages = normalizeLanguageCodes(
            MoreObjects.firstNonNull(var1.getStringArray(TrackSelectionParameters.keyForField(3)), new String[0])
         );
         this.preferredTextRoleFlags = var1.getInt(
            TrackSelectionParameters.keyForField(4), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.preferredTextRoleFlags
         );
         this.selectUndeterminedTextLanguage = var1.getBoolean(
            TrackSelectionParameters.keyForField(5), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.selectUndeterminedTextLanguage
         );
         this.forceLowestBitrate = var1.getBoolean(
            TrackSelectionParameters.keyForField(21), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.forceLowestBitrate
         );
         this.forceHighestSupportedBitrate = var1.getBoolean(
            TrackSelectionParameters.keyForField(22), TrackSelectionParameters.DEFAULT_WITHOUT_CONTEXT.forceHighestSupportedBitrate
         );
         this.trackSelectionOverrides = BundleableUtil.fromNullableBundle(
            TrackSelectionOverrides.CREATOR, var1.getBundle(TrackSelectionParameters.keyForField(23)), TrackSelectionOverrides.EMPTY
         );
         this.disabledTrackTypes = ImmutableSet.copyOf(
            Ints.asList(MoreObjects.firstNonNull(var1.getIntArray(TrackSelectionParameters.keyForField(25)), new int[0]))
         );
      }

      protected Builder(TrackSelectionParameters var1) {
         this.init(var1);
      }

      @EnsuresNonNull({"preferredVideoMimeTypes", "preferredAudioLanguages", "preferredAudioMimeTypes", "preferredTextLanguages", "trackSelectionOverrides", "disabledTrackTypes"})
      private void init(TrackSelectionParameters var1) {
         this.maxVideoWidth = var1.maxVideoWidth;
         this.maxVideoHeight = var1.maxVideoHeight;
         this.maxVideoFrameRate = var1.maxVideoFrameRate;
         this.maxVideoBitrate = var1.maxVideoBitrate;
         this.minVideoWidth = var1.minVideoWidth;
         this.minVideoHeight = var1.minVideoHeight;
         this.minVideoFrameRate = var1.minVideoFrameRate;
         this.minVideoBitrate = var1.minVideoBitrate;
         this.viewportWidth = var1.viewportWidth;
         this.viewportHeight = var1.viewportHeight;
         this.viewportOrientationMayChange = var1.viewportOrientationMayChange;
         this.preferredVideoMimeTypes = var1.preferredVideoMimeTypes;
         this.preferredVideoRoleFlags = var1.preferredVideoRoleFlags;
         this.preferredAudioLanguages = var1.preferredAudioLanguages;
         this.preferredAudioRoleFlags = var1.preferredAudioRoleFlags;
         this.maxAudioChannelCount = var1.maxAudioChannelCount;
         this.maxAudioBitrate = var1.maxAudioBitrate;
         this.preferredAudioMimeTypes = var1.preferredAudioMimeTypes;
         this.preferredTextLanguages = var1.preferredTextLanguages;
         this.preferredTextRoleFlags = var1.preferredTextRoleFlags;
         this.selectUndeterminedTextLanguage = var1.selectUndeterminedTextLanguage;
         this.forceLowestBitrate = var1.forceLowestBitrate;
         this.forceHighestSupportedBitrate = var1.forceHighestSupportedBitrate;
         this.trackSelectionOverrides = var1.trackSelectionOverrides;
         this.disabledTrackTypes = var1.disabledTrackTypes;
      }

      private static ImmutableList<String> normalizeLanguageCodes(String[] var0) {
         ImmutableList.Builder var3 = ImmutableList.builder();
         var0 = Assertions.checkNotNull(var0);
         int var2 = var0.length;

         for (int var1 = 0; var1 < var2; var1++) {
            var3.add(Util.normalizeLanguageCode(Assertions.checkNotNull(var0[var1])));
         }

         return var3.build();
      }

      private void setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettingsV19(Context var1) {
         if (Util.SDK_INT >= 23 || Looper.myLooper() != null) {
            CaptioningManager var2 = (CaptioningManager)var1.getSystemService("captioning");
            if (var2 != null && var2.isEnabled()) {
               this.preferredTextRoleFlags = 1088;
               Locale var3 = var2.getLocale();
               if (var3 != null) {
                  this.preferredTextLanguages = ImmutableList.of(Util.getLocaleLanguageTag(var3));
               }
            }
         }
      }

      public TrackSelectionParameters build() {
         return new TrackSelectionParameters(this);
      }

      public TrackSelectionParameters.Builder clearVideoSizeConstraints() {
         return this.setMaxVideoSize(Integer.MAX_VALUE, Integer.MAX_VALUE);
      }

      public TrackSelectionParameters.Builder clearViewportSizeConstraints() {
         return this.setViewportSize(Integer.MAX_VALUE, Integer.MAX_VALUE, true);
      }

      protected TrackSelectionParameters.Builder set(TrackSelectionParameters var1) {
         this.init(var1);
         return this;
      }

      public TrackSelectionParameters.Builder setDisabledTrackTypes(Set<Integer> var1) {
         this.disabledTrackTypes = ImmutableSet.copyOf(var1);
         return this;
      }

      public TrackSelectionParameters.Builder setForceHighestSupportedBitrate(boolean var1) {
         this.forceHighestSupportedBitrate = var1;
         return this;
      }

      public TrackSelectionParameters.Builder setForceLowestBitrate(boolean var1) {
         this.forceLowestBitrate = var1;
         return this;
      }

      public TrackSelectionParameters.Builder setMaxAudioBitrate(int var1) {
         this.maxAudioBitrate = var1;
         return this;
      }

      public TrackSelectionParameters.Builder setMaxAudioChannelCount(int var1) {
         this.maxAudioChannelCount = var1;
         return this;
      }

      public TrackSelectionParameters.Builder setMaxVideoBitrate(int var1) {
         this.maxVideoBitrate = var1;
         return this;
      }

      public TrackSelectionParameters.Builder setMaxVideoFrameRate(int var1) {
         this.maxVideoFrameRate = var1;
         return this;
      }

      public TrackSelectionParameters.Builder setMaxVideoSize(int var1, int var2) {
         this.maxVideoWidth = var1;
         this.maxVideoHeight = var2;
         return this;
      }

      public TrackSelectionParameters.Builder setMaxVideoSizeSd() {
         return this.setMaxVideoSize(1279, 719);
      }

      public TrackSelectionParameters.Builder setMinVideoBitrate(int var1) {
         this.minVideoBitrate = var1;
         return this;
      }

      public TrackSelectionParameters.Builder setMinVideoFrameRate(int var1) {
         this.minVideoFrameRate = var1;
         return this;
      }

      public TrackSelectionParameters.Builder setMinVideoSize(int var1, int var2) {
         this.minVideoWidth = var1;
         this.minVideoHeight = var2;
         return this;
      }

      public TrackSelectionParameters.Builder setPreferredAudioLanguage(String var1) {
         TrackSelectionParameters.Builder var2;
         if (var1 == null) {
            var2 = this.setPreferredAudioLanguages();
         } else {
            var2 = this.setPreferredAudioLanguages(var1);
         }

         return var2;
      }

      public TrackSelectionParameters.Builder setPreferredAudioLanguages(String... var1) {
         this.preferredAudioLanguages = normalizeLanguageCodes(var1);
         return this;
      }

      public TrackSelectionParameters.Builder setPreferredAudioMimeType(String var1) {
         TrackSelectionParameters.Builder var2;
         if (var1 == null) {
            var2 = this.setPreferredAudioMimeTypes();
         } else {
            var2 = this.setPreferredAudioMimeTypes(var1);
         }

         return var2;
      }

      public TrackSelectionParameters.Builder setPreferredAudioMimeTypes(String... var1) {
         this.preferredAudioMimeTypes = ImmutableList.copyOf(var1);
         return this;
      }

      public TrackSelectionParameters.Builder setPreferredAudioRoleFlags(int var1) {
         this.preferredAudioRoleFlags = var1;
         return this;
      }

      public TrackSelectionParameters.Builder setPreferredTextLanguage(String var1) {
         TrackSelectionParameters.Builder var2;
         if (var1 == null) {
            var2 = this.setPreferredTextLanguages();
         } else {
            var2 = this.setPreferredTextLanguages(var1);
         }

         return var2;
      }

      public TrackSelectionParameters.Builder setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context var1) {
         if (Util.SDK_INT >= 19) {
            this.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettingsV19(var1);
         }

         return this;
      }

      public TrackSelectionParameters.Builder setPreferredTextLanguages(String... var1) {
         this.preferredTextLanguages = normalizeLanguageCodes(var1);
         return this;
      }

      public TrackSelectionParameters.Builder setPreferredTextRoleFlags(int var1) {
         this.preferredTextRoleFlags = var1;
         return this;
      }

      public TrackSelectionParameters.Builder setPreferredVideoMimeType(String var1) {
         TrackSelectionParameters.Builder var2;
         if (var1 == null) {
            var2 = this.setPreferredVideoMimeTypes();
         } else {
            var2 = this.setPreferredVideoMimeTypes(var1);
         }

         return var2;
      }

      public TrackSelectionParameters.Builder setPreferredVideoMimeTypes(String... var1) {
         this.preferredVideoMimeTypes = ImmutableList.copyOf(var1);
         return this;
      }

      public TrackSelectionParameters.Builder setPreferredVideoRoleFlags(int var1) {
         this.preferredVideoRoleFlags = var1;
         return this;
      }

      public TrackSelectionParameters.Builder setSelectUndeterminedTextLanguage(boolean var1) {
         this.selectUndeterminedTextLanguage = var1;
         return this;
      }

      public TrackSelectionParameters.Builder setTrackSelectionOverrides(TrackSelectionOverrides var1) {
         this.trackSelectionOverrides = var1;
         return this;
      }

      public TrackSelectionParameters.Builder setViewportSize(int var1, int var2, boolean var3) {
         this.viewportWidth = var1;
         this.viewportHeight = var2;
         this.viewportOrientationMayChange = var3;
         return this;
      }

      public TrackSelectionParameters.Builder setViewportSizeToPhysicalDisplaySize(Context var1, boolean var2) {
         Point var3 = Util.getCurrentDisplayModeSize(var1);
         return this.setViewportSize(var3.x, var3.y, var2);
      }
   }
}
