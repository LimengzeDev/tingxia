package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

public final class MediaItem implements Bundleable {
   public static final Bundleable.Creator<MediaItem> CREATOR = MediaItem$$ExternalSyntheticLambda0.INSTANCE;
   public static final String DEFAULT_MEDIA_ID = "";
   public static final MediaItem EMPTY = new MediaItem.Builder().build();
   private static final int FIELD_CLIPPING_PROPERTIES = 3;
   private static final int FIELD_LIVE_CONFIGURATION = 1;
   private static final int FIELD_MEDIA_ID = 0;
   private static final int FIELD_MEDIA_METADATA = 2;
   public final MediaItem.ClippingConfiguration clippingConfiguration;
   @Deprecated
   public final MediaItem.ClippingProperties clippingProperties;
   public final MediaItem.LiveConfiguration liveConfiguration;
   public final MediaItem.LocalConfiguration localConfiguration;
   public final String mediaId;
   public final MediaMetadata mediaMetadata;
   @Deprecated
   public final MediaItem.PlaybackProperties playbackProperties;

   private MediaItem(String var1, MediaItem.ClippingProperties var2, MediaItem.PlaybackProperties var3, MediaItem.LiveConfiguration var4, MediaMetadata var5) {
      this.mediaId = var1;
      this.localConfiguration = var3;
      this.playbackProperties = var3;
      this.liveConfiguration = var4;
      this.mediaMetadata = var5;
      this.clippingConfiguration = var2;
      this.clippingProperties = var2;
   }

   private static MediaItem fromBundle(Bundle var0) {
      String var3 = (String)Assertions.checkNotNull(var0.getString(keyForField(0), ""));
      Bundle var1 = var0.getBundle(keyForField(1));
      MediaItem.LiveConfiguration var6;
      if (var1 == null) {
         var6 = MediaItem.LiveConfiguration.UNSET;
      } else {
         var6 = MediaItem.LiveConfiguration.CREATOR.fromBundle(var1);
      }

      Bundle var2 = var0.getBundle(keyForField(2));
      MediaMetadata var7;
      if (var2 == null) {
         var7 = MediaMetadata.EMPTY;
      } else {
         var7 = MediaMetadata.CREATOR.fromBundle(var2);
      }

      var0 = var0.getBundle(keyForField(3));
      MediaItem.ClippingProperties var5;
      if (var0 == null) {
         var5 = MediaItem.ClippingProperties.UNSET;
      } else {
         var5 = MediaItem.ClippingConfiguration.CREATOR.fromBundle(var0);
      }

      return new MediaItem(var3, var5, null, var6, var7);
   }

   public static MediaItem fromUri(Uri var0) {
      return new MediaItem.Builder().setUri(var0).build();
   }

   public static MediaItem fromUri(String var0) {
      return new MediaItem.Builder().setUri(var0).build();
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   public MediaItem.Builder buildUpon() {
      return new MediaItem.Builder(this);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof MediaItem)) {
         return false;
      } else {
         var1 = var1;
         if (!Util.areEqual(this.mediaId, var1.mediaId)
            || !this.clippingConfiguration.equals(var1.clippingConfiguration)
            || !Util.areEqual(this.localConfiguration, var1.localConfiguration)
            || !Util.areEqual(this.liveConfiguration, var1.liveConfiguration)
            || !Util.areEqual(this.mediaMetadata, var1.mediaMetadata)) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public int hashCode() {
      int var2 = this.mediaId.hashCode();
      MediaItem.LocalConfiguration var3 = this.localConfiguration;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      return (((var2 * 31 + var1) * 31 + this.liveConfiguration.hashCode()) * 31 + this.clippingConfiguration.hashCode()) * 31 + this.mediaMetadata.hashCode();
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putString(keyForField(0), this.mediaId);
      var1.putBundle(keyForField(1), this.liveConfiguration.toBundle());
      var1.putBundle(keyForField(2), this.mediaMetadata.toBundle());
      var1.putBundle(keyForField(3), this.clippingConfiguration.toBundle());
      return var1;
   }

   public static final class AdsConfiguration {
      public final Uri adTagUri;
      public final Object adsId;

      private AdsConfiguration(MediaItem.AdsConfiguration.Builder var1) {
         this.adTagUri = var1.adTagUri;
         this.adsId = var1.adsId;
      }

      public MediaItem.AdsConfiguration.Builder buildUpon() {
         return new MediaItem.AdsConfiguration.Builder(this.adTagUri).setAdsId(this.adsId);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof MediaItem.AdsConfiguration)) {
            return false;
         } else {
            var1 = var1;
            if (!this.adTagUri.equals(var1.adTagUri) || !Util.areEqual(this.adsId, var1.adsId)) {
               var2 = false;
            }

            return var2;
         }
      }

      @Override
      public int hashCode() {
         int var2 = this.adTagUri.hashCode();
         Object var3 = this.adsId;
         int var1;
         if (var3 != null) {
            var1 = var3.hashCode();
         } else {
            var1 = 0;
         }

         return var2 * 31 + var1;
      }

      public static final class Builder {
         private Uri adTagUri;
         private Object adsId;

         public Builder(Uri var1) {
            this.adTagUri = var1;
         }

         public MediaItem.AdsConfiguration build() {
            return new MediaItem.AdsConfiguration(this);
         }

         public MediaItem.AdsConfiguration.Builder setAdTagUri(Uri var1) {
            this.adTagUri = var1;
            return this;
         }

         public MediaItem.AdsConfiguration.Builder setAdsId(Object var1) {
            this.adsId = var1;
            return this;
         }
      }
   }

   public static final class Builder {
      private MediaItem.AdsConfiguration adsConfiguration;
      private MediaItem.ClippingConfiguration.Builder clippingConfiguration = new MediaItem.ClippingConfiguration.Builder();
      private String customCacheKey;
      private MediaItem.DrmConfiguration.Builder drmConfiguration = new MediaItem.DrmConfiguration.Builder();
      private MediaItem.LiveConfiguration.Builder liveConfiguration;
      private String mediaId;
      private MediaMetadata mediaMetadata;
      private String mimeType;
      private List<StreamKey> streamKeys = Collections.emptyList();
      private ImmutableList<MediaItem.SubtitleConfiguration> subtitleConfigurations = ImmutableList.of();
      private Object tag;
      private Uri uri;

      public Builder() {
         this.liveConfiguration = new MediaItem.LiveConfiguration.Builder();
      }

      private Builder(MediaItem var1) {
         this();
         this.clippingConfiguration = var1.clippingConfiguration.buildUpon();
         this.mediaId = var1.mediaId;
         this.mediaMetadata = var1.mediaMetadata;
         this.liveConfiguration = var1.liveConfiguration.buildUpon();
         MediaItem.LocalConfiguration var2 = var1.localConfiguration;
         if (var2 != null) {
            this.customCacheKey = var2.customCacheKey;
            this.mimeType = var2.mimeType;
            this.uri = var2.uri;
            this.streamKeys = var2.streamKeys;
            this.subtitleConfigurations = var2.subtitleConfigurations;
            this.tag = var2.tag;
            MediaItem.DrmConfiguration.Builder var3;
            if (var2.drmConfiguration != null) {
               var3 = var2.drmConfiguration.buildUpon();
            } else {
               var3 = new MediaItem.DrmConfiguration.Builder();
            }

            this.drmConfiguration = var3;
            this.adsConfiguration = var2.adsConfiguration;
         }
      }

      public MediaItem build() {
         boolean var1;
         if (this.drmConfiguration.licenseUri != null && this.drmConfiguration.scheme == null) {
            var1 = false;
         } else {
            var1 = true;
         }

         Assertions.checkState(var1);
         Uri var3 = this.uri;
         MediaItem.DrmConfiguration var2 = null;
         MediaItem.PlaybackProperties var7;
         if (var3 != null) {
            String var4 = this.mimeType;
            if (this.drmConfiguration.scheme != null) {
               var2 = this.drmConfiguration.build();
            }

            var7 = new MediaItem.PlaybackProperties(
               var3, var4, var2, this.adsConfiguration, this.streamKeys, this.customCacheKey, this.subtitleConfigurations, this.tag
            );
         } else {
            var7 = null;
         }

         String var8 = this.mediaId;
         if (var8 == null) {
            var8 = "";
         }

         MediaItem.ClippingProperties var5 = this.clippingConfiguration.buildClippingProperties();
         MediaItem.LiveConfiguration var6 = this.liveConfiguration.build();
         MediaMetadata var9 = this.mediaMetadata;
         if (var9 == null) {
            var9 = MediaMetadata.EMPTY;
         }

         return new MediaItem(var8, var5, var7, var6, var9);
      }

      @Deprecated
      public MediaItem.Builder setAdTagUri(Uri var1) {
         return this.setAdTagUri(var1, null);
      }

      @Deprecated
      public MediaItem.Builder setAdTagUri(Uri var1, Object var2) {
         MediaItem.AdsConfiguration var3;
         if (var1 != null) {
            var3 = new MediaItem.AdsConfiguration.Builder(var1).setAdsId(var2).build();
         } else {
            var3 = null;
         }

         this.adsConfiguration = var3;
         return this;
      }

      @Deprecated
      public MediaItem.Builder setAdTagUri(String var1) {
         Uri var2;
         if (var1 != null) {
            var2 = Uri.parse(var1);
         } else {
            var2 = null;
         }

         return this.setAdTagUri(var2);
      }

      public MediaItem.Builder setAdsConfiguration(MediaItem.AdsConfiguration var1) {
         this.adsConfiguration = var1;
         return this;
      }

      @Deprecated
      public MediaItem.Builder setClipEndPositionMs(long var1) {
         this.clippingConfiguration.setEndPositionMs(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setClipRelativeToDefaultPosition(boolean var1) {
         this.clippingConfiguration.setRelativeToDefaultPosition(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setClipRelativeToLiveWindow(boolean var1) {
         this.clippingConfiguration.setRelativeToLiveWindow(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setClipStartPositionMs(long var1) {
         this.clippingConfiguration.setStartPositionMs(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setClipStartsAtKeyFrame(boolean var1) {
         this.clippingConfiguration.setStartsAtKeyFrame(var1);
         return this;
      }

      public MediaItem.Builder setClippingConfiguration(MediaItem.ClippingConfiguration var1) {
         this.clippingConfiguration = var1.buildUpon();
         return this;
      }

      public MediaItem.Builder setCustomCacheKey(String var1) {
         this.customCacheKey = var1;
         return this;
      }

      public MediaItem.Builder setDrmConfiguration(MediaItem.DrmConfiguration var1) {
         MediaItem.DrmConfiguration.Builder var2;
         if (var1 != null) {
            var2 = var1.buildUpon();
         } else {
            var2 = new MediaItem.DrmConfiguration.Builder();
         }

         this.drmConfiguration = var2;
         return this;
      }

      @Deprecated
      public MediaItem.Builder setDrmForceDefaultLicenseUri(boolean var1) {
         this.drmConfiguration.setForceDefaultLicenseUri(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setDrmKeySetId(byte[] var1) {
         this.drmConfiguration.setKeySetId(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setDrmLicenseRequestHeaders(Map<String, String> var1) {
         MediaItem.DrmConfiguration.Builder var2 = this.drmConfiguration;
         if (var1 == null) {
            var1 = ImmutableMap.of();
         }

         var2.setLicenseRequestHeaders((Map<String, String>)var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setDrmLicenseUri(Uri var1) {
         this.drmConfiguration.setLicenseUri(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setDrmLicenseUri(String var1) {
         this.drmConfiguration.setLicenseUri(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setDrmMultiSession(boolean var1) {
         this.drmConfiguration.setMultiSession(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setDrmPlayClearContentWithoutKey(boolean var1) {
         this.drmConfiguration.setPlayClearContentWithoutKey(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setDrmSessionForClearPeriods(boolean var1) {
         this.drmConfiguration.forceSessionsForAudioAndVideoTracks(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setDrmSessionForClearTypes(List<Integer> var1) {
         MediaItem.DrmConfiguration.Builder var2 = this.drmConfiguration;
         if (var1 == null) {
            var1 = ImmutableList.of();
         }

         var2.setForcedSessionTrackTypes((List<Integer>)var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setDrmUuid(UUID var1) {
         this.drmConfiguration.setNullableScheme(var1);
         return this;
      }

      public MediaItem.Builder setLiveConfiguration(MediaItem.LiveConfiguration var1) {
         this.liveConfiguration = var1.buildUpon();
         return this;
      }

      @Deprecated
      public MediaItem.Builder setLiveMaxOffsetMs(long var1) {
         this.liveConfiguration.setMaxOffsetMs(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setLiveMaxPlaybackSpeed(float var1) {
         this.liveConfiguration.setMaxPlaybackSpeed(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setLiveMinOffsetMs(long var1) {
         this.liveConfiguration.setMinOffsetMs(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setLiveMinPlaybackSpeed(float var1) {
         this.liveConfiguration.setMinPlaybackSpeed(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setLiveTargetOffsetMs(long var1) {
         this.liveConfiguration.setTargetOffsetMs(var1);
         return this;
      }

      public MediaItem.Builder setMediaId(String var1) {
         this.mediaId = (String)Assertions.checkNotNull(var1);
         return this;
      }

      public MediaItem.Builder setMediaMetadata(MediaMetadata var1) {
         this.mediaMetadata = var1;
         return this;
      }

      public MediaItem.Builder setMimeType(String var1) {
         this.mimeType = var1;
         return this;
      }

      public MediaItem.Builder setStreamKeys(List<StreamKey> var1) {
         if (var1 != null && !var1.isEmpty()) {
            var1 = Collections.unmodifiableList(new ArrayList(var1));
         } else {
            var1 = Collections.emptyList();
         }

         this.streamKeys = var1;
         return this;
      }

      public MediaItem.Builder setSubtitleConfigurations(List<MediaItem.SubtitleConfiguration> var1) {
         this.subtitleConfigurations = ImmutableList.copyOf(var1);
         return this;
      }

      @Deprecated
      public MediaItem.Builder setSubtitles(List<MediaItem.Subtitle> var1) {
         ImmutableList var2;
         if (var1 != null) {
            var2 = ImmutableList.copyOf(var1);
         } else {
            var2 = ImmutableList.of();
         }

         this.subtitleConfigurations = var2;
         return this;
      }

      public MediaItem.Builder setTag(Object var1) {
         this.tag = var1;
         return this;
      }

      public MediaItem.Builder setUri(Uri var1) {
         this.uri = var1;
         return this;
      }

      public MediaItem.Builder setUri(String var1) {
         Uri var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = Uri.parse(var1);
         }

         return this.setUri(var2);
      }
   }

   public static class ClippingConfiguration implements Bundleable {
      public static final Bundleable.Creator<MediaItem.ClippingProperties> CREATOR = MediaItem$ClippingConfiguration$$ExternalSyntheticLambda0.INSTANCE;
      private static final int FIELD_END_POSITION_MS = 1;
      private static final int FIELD_RELATIVE_TO_DEFAULT_POSITION = 3;
      private static final int FIELD_RELATIVE_TO_LIVE_WINDOW = 2;
      private static final int FIELD_STARTS_AT_KEY_FRAME = 4;
      private static final int FIELD_START_POSITION_MS = 0;
      public static final MediaItem.ClippingConfiguration UNSET = new MediaItem.ClippingConfiguration.Builder().build();
      public final long endPositionMs;
      public final boolean relativeToDefaultPosition;
      public final boolean relativeToLiveWindow;
      public final long startPositionMs;
      public final boolean startsAtKeyFrame;

      private ClippingConfiguration(MediaItem.ClippingConfiguration.Builder var1) {
         this.startPositionMs = var1.startPositionMs;
         this.endPositionMs = var1.endPositionMs;
         this.relativeToLiveWindow = var1.relativeToLiveWindow;
         this.relativeToDefaultPosition = var1.relativeToDefaultPosition;
         this.startsAtKeyFrame = var1.startsAtKeyFrame;
      }

      private static String keyForField(int var0) {
         return Integer.toString(var0, 36);
      }

      public MediaItem.ClippingConfiguration.Builder buildUpon() {
         return new MediaItem.ClippingConfiguration.Builder(this);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof MediaItem.ClippingConfiguration)) {
            return false;
         } else {
            var1 = var1;
            if (this.startPositionMs != var1.startPositionMs
               || this.endPositionMs != var1.endPositionMs
               || this.relativeToLiveWindow != var1.relativeToLiveWindow
               || this.relativeToDefaultPosition != var1.relativeToDefaultPosition
               || this.startsAtKeyFrame != var1.startsAtKeyFrame) {
               var2 = false;
            }

            return var2;
         }
      }

      @Override
      public int hashCode() {
         long var2 = this.startPositionMs;
         int var1 = (int)(var2 ^ var2 >>> 32);
         var2 = this.endPositionMs;
         return (((var1 * 31 + (int)(var2 ^ var2 >>> 32)) * 31 + this.relativeToLiveWindow) * 31 + this.relativeToDefaultPosition) * 31 + this.startsAtKeyFrame;
      }

      @Override
      public Bundle toBundle() {
         Bundle var1 = new Bundle();
         var1.putLong(keyForField(0), this.startPositionMs);
         var1.putLong(keyForField(1), this.endPositionMs);
         var1.putBoolean(keyForField(2), this.relativeToLiveWindow);
         var1.putBoolean(keyForField(3), this.relativeToDefaultPosition);
         var1.putBoolean(keyForField(4), this.startsAtKeyFrame);
         return var1;
      }

      public static final class Builder {
         private long endPositionMs;
         private boolean relativeToDefaultPosition;
         private boolean relativeToLiveWindow;
         private long startPositionMs;
         private boolean startsAtKeyFrame;

         public Builder() {
            this.endPositionMs = Long.MIN_VALUE;
         }

         private Builder(MediaItem.ClippingConfiguration var1) {
            this.startPositionMs = var1.startPositionMs;
            this.endPositionMs = var1.endPositionMs;
            this.relativeToLiveWindow = var1.relativeToLiveWindow;
            this.relativeToDefaultPosition = var1.relativeToDefaultPosition;
            this.startsAtKeyFrame = var1.startsAtKeyFrame;
         }

         public MediaItem.ClippingConfiguration build() {
            return this.buildClippingProperties();
         }

         @Deprecated
         public MediaItem.ClippingProperties buildClippingProperties() {
            return new MediaItem.ClippingProperties(this);
         }

         public MediaItem.ClippingConfiguration.Builder setEndPositionMs(long var1) {
            boolean var3;
            if (var1 != Long.MIN_VALUE && var1 < 0L) {
               var3 = false;
            } else {
               var3 = true;
            }

            Assertions.checkArgument(var3);
            this.endPositionMs = var1;
            return this;
         }

         public MediaItem.ClippingConfiguration.Builder setRelativeToDefaultPosition(boolean var1) {
            this.relativeToDefaultPosition = var1;
            return this;
         }

         public MediaItem.ClippingConfiguration.Builder setRelativeToLiveWindow(boolean var1) {
            this.relativeToLiveWindow = var1;
            return this;
         }

         public MediaItem.ClippingConfiguration.Builder setStartPositionMs(long var1) {
            boolean var3;
            if (var1 >= 0L) {
               var3 = true;
            } else {
               var3 = false;
            }

            Assertions.checkArgument(var3);
            this.startPositionMs = var1;
            return this;
         }

         public MediaItem.ClippingConfiguration.Builder setStartsAtKeyFrame(boolean var1) {
            this.startsAtKeyFrame = var1;
            return this;
         }
      }
   }

   @Deprecated
   public static final class ClippingProperties extends MediaItem.ClippingConfiguration {
      public static final MediaItem.ClippingProperties UNSET = new MediaItem.ClippingConfiguration.Builder().buildClippingProperties();

      private ClippingProperties(MediaItem.ClippingConfiguration.Builder var1) {
         super(var1);
      }
   }

   public static final class DrmConfiguration {
      public final boolean forceDefaultLicenseUri;
      public final ImmutableList<Integer> forcedSessionTrackTypes;
      private final byte[] keySetId;
      public final ImmutableMap<String, String> licenseRequestHeaders;
      public final Uri licenseUri;
      public final boolean multiSession;
      public final boolean playClearContentWithoutKey;
      @Deprecated
      public final ImmutableMap<String, String> requestHeaders;
      public final UUID scheme;
      @Deprecated
      public final ImmutableList<Integer> sessionForClearTypes;
      @Deprecated
      public final UUID uuid;

      private DrmConfiguration(MediaItem.DrmConfiguration.Builder var1) {
         boolean var2;
         if (var1.forceDefaultLicenseUri && var1.licenseUri == null) {
            var2 = false;
         } else {
            var2 = true;
         }

         Assertions.checkState(var2);
         UUID var3 = (UUID)Assertions.checkNotNull(var1.scheme);
         this.scheme = var3;
         this.uuid = var3;
         this.licenseUri = var1.licenseUri;
         this.requestHeaders = var1.licenseRequestHeaders;
         this.licenseRequestHeaders = var1.licenseRequestHeaders;
         this.multiSession = var1.multiSession;
         this.forceDefaultLicenseUri = var1.forceDefaultLicenseUri;
         this.playClearContentWithoutKey = var1.playClearContentWithoutKey;
         this.sessionForClearTypes = var1.forcedSessionTrackTypes;
         this.forcedSessionTrackTypes = var1.forcedSessionTrackTypes;
         byte[] var4;
         if (var1.keySetId != null) {
            var4 = Arrays.copyOf(var1.keySetId, var1.keySetId.length);
         } else {
            var4 = null;
         }

         this.keySetId = var4;
      }

      public MediaItem.DrmConfiguration.Builder buildUpon() {
         return new MediaItem.DrmConfiguration.Builder(this);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof MediaItem.DrmConfiguration)) {
            return false;
         } else {
            var1 = var1;
            if (!this.scheme.equals(var1.scheme)
               || !Util.areEqual(this.licenseUri, var1.licenseUri)
               || !Util.areEqual(this.licenseRequestHeaders, var1.licenseRequestHeaders)
               || this.multiSession != var1.multiSession
               || this.forceDefaultLicenseUri != var1.forceDefaultLicenseUri
               || this.playClearContentWithoutKey != var1.playClearContentWithoutKey
               || !this.forcedSessionTrackTypes.equals(var1.forcedSessionTrackTypes)
               || !Arrays.equals(this.keySetId, var1.keySetId)) {
               var2 = false;
            }

            return var2;
         }
      }

      public byte[] getKeySetId() {
         byte[] var1 = this.keySetId;
         if (var1 != null) {
            var1 = Arrays.copyOf(var1, var1.length);
         } else {
            var1 = null;
         }

         return var1;
      }

      @Override
      public int hashCode() {
         int var2 = this.scheme.hashCode();
         Uri var3 = this.licenseUri;
         int var1;
         if (var3 != null) {
            var1 = var3.hashCode();
         } else {
            var1 = 0;
         }

         return (
                  (
                           ((((var2 * 31 + var1) * 31 + this.licenseRequestHeaders.hashCode()) * 31 + this.multiSession) * 31 + this.forceDefaultLicenseUri)
                                 * 31
                              + this.playClearContentWithoutKey
                        )
                        * 31
                     + this.forcedSessionTrackTypes.hashCode()
               )
               * 31
            + Arrays.hashCode(this.keySetId);
      }

      public static final class Builder {
         private boolean forceDefaultLicenseUri;
         private ImmutableList<Integer> forcedSessionTrackTypes;
         private byte[] keySetId;
         private ImmutableMap<String, String> licenseRequestHeaders;
         private Uri licenseUri;
         private boolean multiSession;
         private boolean playClearContentWithoutKey;
         private UUID scheme;

         @Deprecated
         private Builder() {
            this.licenseRequestHeaders = ImmutableMap.of();
            this.forcedSessionTrackTypes = ImmutableList.of();
         }

         private Builder(MediaItem.DrmConfiguration var1) {
            this.scheme = var1.scheme;
            this.licenseUri = var1.licenseUri;
            this.licenseRequestHeaders = var1.licenseRequestHeaders;
            this.multiSession = var1.multiSession;
            this.playClearContentWithoutKey = var1.playClearContentWithoutKey;
            this.forceDefaultLicenseUri = var1.forceDefaultLicenseUri;
            this.forcedSessionTrackTypes = var1.forcedSessionTrackTypes;
            this.keySetId = var1.keySetId;
         }

         public Builder(UUID var1) {
            this.scheme = var1;
            this.licenseRequestHeaders = ImmutableMap.of();
            this.forcedSessionTrackTypes = ImmutableList.of();
         }

         @Deprecated
         private MediaItem.DrmConfiguration.Builder setNullableScheme(UUID var1) {
            this.scheme = var1;
            return this;
         }

         public MediaItem.DrmConfiguration build() {
            return new MediaItem.DrmConfiguration(this);
         }

         public MediaItem.DrmConfiguration.Builder forceSessionsForAudioAndVideoTracks(boolean var1) {
            ImmutableList var2;
            if (var1) {
               var2 = ImmutableList.of(2, 1);
            } else {
               var2 = ImmutableList.of();
            }

            this.setForcedSessionTrackTypes(var2);
            return this;
         }

         public MediaItem.DrmConfiguration.Builder setForceDefaultLicenseUri(boolean var1) {
            this.forceDefaultLicenseUri = var1;
            return this;
         }

         public MediaItem.DrmConfiguration.Builder setForcedSessionTrackTypes(List<Integer> var1) {
            this.forcedSessionTrackTypes = ImmutableList.copyOf(var1);
            return this;
         }

         public MediaItem.DrmConfiguration.Builder setKeySetId(byte[] var1) {
            if (var1 != null) {
               var1 = Arrays.copyOf(var1, var1.length);
            } else {
               var1 = null;
            }

            this.keySetId = var1;
            return this;
         }

         public MediaItem.DrmConfiguration.Builder setLicenseRequestHeaders(Map<String, String> var1) {
            this.licenseRequestHeaders = ImmutableMap.copyOf(var1);
            return this;
         }

         public MediaItem.DrmConfiguration.Builder setLicenseUri(Uri var1) {
            this.licenseUri = var1;
            return this;
         }

         public MediaItem.DrmConfiguration.Builder setLicenseUri(String var1) {
            Uri var2;
            if (var1 == null) {
               var2 = null;
            } else {
               var2 = Uri.parse(var1);
            }

            this.licenseUri = var2;
            return this;
         }

         public MediaItem.DrmConfiguration.Builder setMultiSession(boolean var1) {
            this.multiSession = var1;
            return this;
         }

         public MediaItem.DrmConfiguration.Builder setPlayClearContentWithoutKey(boolean var1) {
            this.playClearContentWithoutKey = var1;
            return this;
         }

         public MediaItem.DrmConfiguration.Builder setScheme(UUID var1) {
            this.scheme = var1;
            return this;
         }
      }
   }

   public static final class LiveConfiguration implements Bundleable {
      public static final Bundleable.Creator<MediaItem.LiveConfiguration> CREATOR = MediaItem$LiveConfiguration$$ExternalSyntheticLambda0.INSTANCE;
      private static final int FIELD_MAX_OFFSET_MS = 2;
      private static final int FIELD_MAX_PLAYBACK_SPEED = 4;
      private static final int FIELD_MIN_OFFSET_MS = 1;
      private static final int FIELD_MIN_PLAYBACK_SPEED = 3;
      private static final int FIELD_TARGET_OFFSET_MS = 0;
      public static final MediaItem.LiveConfiguration UNSET = new MediaItem.LiveConfiguration.Builder().build();
      public final long maxOffsetMs;
      public final float maxPlaybackSpeed;
      public final long minOffsetMs;
      public final float minPlaybackSpeed;
      public final long targetOffsetMs;

      @Deprecated
      public LiveConfiguration(long var1, long var3, long var5, float var7, float var8) {
         this.targetOffsetMs = var1;
         this.minOffsetMs = var3;
         this.maxOffsetMs = var5;
         this.minPlaybackSpeed = var7;
         this.maxPlaybackSpeed = var8;
      }

      private LiveConfiguration(MediaItem.LiveConfiguration.Builder var1) {
         this(var1.targetOffsetMs, var1.minOffsetMs, var1.maxOffsetMs, var1.minPlaybackSpeed, var1.maxPlaybackSpeed);
      }

      private static String keyForField(int var0) {
         return Integer.toString(var0, 36);
      }

      public MediaItem.LiveConfiguration.Builder buildUpon() {
         return new MediaItem.LiveConfiguration.Builder(this);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof MediaItem.LiveConfiguration)) {
            return false;
         } else {
            var1 = var1;
            if (this.targetOffsetMs != var1.targetOffsetMs
               || this.minOffsetMs != var1.minOffsetMs
               || this.maxOffsetMs != var1.maxOffsetMs
               || this.minPlaybackSpeed != var1.minPlaybackSpeed
               || this.maxPlaybackSpeed != var1.maxPlaybackSpeed) {
               var2 = false;
            }

            return var2;
         }
      }

      @Override
      public int hashCode() {
         long var7 = this.targetOffsetMs;
         int var6 = (int)(var7 ^ var7 >>> 32);
         var7 = this.minOffsetMs;
         int var5 = (int)(var7 ^ var7 >>> 32);
         var7 = this.maxOffsetMs;
         int var4 = (int)(var7 ^ var7 >>> 32);
         float var1 = this.minPlaybackSpeed;
         int var3 = 0;
         int var2;
         if (var1 != 0.0F) {
            var2 = Float.floatToIntBits(var1);
         } else {
            var2 = 0;
         }

         var1 = this.maxPlaybackSpeed;
         if (var1 != 0.0F) {
            var3 = Float.floatToIntBits(var1);
         }

         return (((var6 * 31 + var5) * 31 + var4) * 31 + var2) * 31 + var3;
      }

      @Override
      public Bundle toBundle() {
         Bundle var1 = new Bundle();
         var1.putLong(keyForField(0), this.targetOffsetMs);
         var1.putLong(keyForField(1), this.minOffsetMs);
         var1.putLong(keyForField(2), this.maxOffsetMs);
         var1.putFloat(keyForField(3), this.minPlaybackSpeed);
         var1.putFloat(keyForField(4), this.maxPlaybackSpeed);
         return var1;
      }

      public static final class Builder {
         private long maxOffsetMs;
         private float maxPlaybackSpeed;
         private long minOffsetMs;
         private float minPlaybackSpeed;
         private long targetOffsetMs;

         public Builder() {
            this.targetOffsetMs = -9223372036854775807L;
            this.minOffsetMs = -9223372036854775807L;
            this.maxOffsetMs = -9223372036854775807L;
            this.minPlaybackSpeed = -Float.MAX_VALUE;
            this.maxPlaybackSpeed = -Float.MAX_VALUE;
         }

         private Builder(MediaItem.LiveConfiguration var1) {
            this.targetOffsetMs = var1.targetOffsetMs;
            this.minOffsetMs = var1.minOffsetMs;
            this.maxOffsetMs = var1.maxOffsetMs;
            this.minPlaybackSpeed = var1.minPlaybackSpeed;
            this.maxPlaybackSpeed = var1.maxPlaybackSpeed;
         }

         public MediaItem.LiveConfiguration build() {
            return new MediaItem.LiveConfiguration(this);
         }

         public MediaItem.LiveConfiguration.Builder setMaxOffsetMs(long var1) {
            this.maxOffsetMs = var1;
            return this;
         }

         public MediaItem.LiveConfiguration.Builder setMaxPlaybackSpeed(float var1) {
            this.maxPlaybackSpeed = var1;
            return this;
         }

         public MediaItem.LiveConfiguration.Builder setMinOffsetMs(long var1) {
            this.minOffsetMs = var1;
            return this;
         }

         public MediaItem.LiveConfiguration.Builder setMinPlaybackSpeed(float var1) {
            this.minPlaybackSpeed = var1;
            return this;
         }

         public MediaItem.LiveConfiguration.Builder setTargetOffsetMs(long var1) {
            this.targetOffsetMs = var1;
            return this;
         }
      }
   }

   public static class LocalConfiguration {
      public final MediaItem.AdsConfiguration adsConfiguration;
      public final String customCacheKey;
      public final MediaItem.DrmConfiguration drmConfiguration;
      public final String mimeType;
      public final List<StreamKey> streamKeys;
      public final ImmutableList<MediaItem.SubtitleConfiguration> subtitleConfigurations;
      @Deprecated
      public final List<MediaItem.Subtitle> subtitles;
      public final Object tag;
      public final Uri uri;

      private LocalConfiguration(
         Uri var1,
         String var2,
         MediaItem.DrmConfiguration var3,
         MediaItem.AdsConfiguration var4,
         List<StreamKey> var5,
         String var6,
         ImmutableList<MediaItem.SubtitleConfiguration> var7,
         Object var8
      ) {
         this.uri = var1;
         this.mimeType = var2;
         this.drmConfiguration = var3;
         this.adsConfiguration = var4;
         this.streamKeys = var5;
         this.customCacheKey = var6;
         this.subtitleConfigurations = var7;
         com.google.common.collect.ImmutableList.Builder var10 = ImmutableList.builder();

         for (int var9 = 0; var9 < var7.size(); var9++) {
            var10.add(((MediaItem.SubtitleConfiguration)var7.get(var9)).buildUpon().buildSubtitle());
         }

         this.subtitles = var10.build();
         this.tag = var8;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof MediaItem.LocalConfiguration)) {
            return false;
         } else {
            var1 = var1;
            if (!this.uri.equals(var1.uri)
               || !Util.areEqual(this.mimeType, var1.mimeType)
               || !Util.areEqual(this.drmConfiguration, var1.drmConfiguration)
               || !Util.areEqual(this.adsConfiguration, var1.adsConfiguration)
               || !this.streamKeys.equals(var1.streamKeys)
               || !Util.areEqual(this.customCacheKey, var1.customCacheKey)
               || !this.subtitleConfigurations.equals(var1.subtitleConfigurations)
               || !Util.areEqual(this.tag, var1.tag)) {
               var2 = false;
            }

            return var2;
         }
      }

      @Override
      public int hashCode() {
         int var6 = this.uri.hashCode();
         String var9 = this.mimeType;
         int var5 = 0;
         int var1;
         if (var9 == null) {
            var1 = 0;
         } else {
            var1 = var9.hashCode();
         }

         MediaItem.DrmConfiguration var10 = this.drmConfiguration;
         int var2;
         if (var10 == null) {
            var2 = 0;
         } else {
            var2 = var10.hashCode();
         }

         MediaItem.AdsConfiguration var11 = this.adsConfiguration;
         int var3;
         if (var11 == null) {
            var3 = 0;
         } else {
            var3 = var11.hashCode();
         }

         int var7 = this.streamKeys.hashCode();
         var9 = this.customCacheKey;
         int var4;
         if (var9 == null) {
            var4 = 0;
         } else {
            var4 = var9.hashCode();
         }

         int var8 = this.subtitleConfigurations.hashCode();
         Object var13 = this.tag;
         if (var13 != null) {
            var5 = var13.hashCode();
         }

         return ((((((var6 * 31 + var1) * 31 + var2) * 31 + var3) * 31 + var7) * 31 + var4) * 31 + var8) * 31 + var5;
      }
   }

   @Deprecated
   public static final class PlaybackProperties extends MediaItem.LocalConfiguration {
      private PlaybackProperties(
         Uri var1,
         String var2,
         MediaItem.DrmConfiguration var3,
         MediaItem.AdsConfiguration var4,
         List<StreamKey> var5,
         String var6,
         ImmutableList<MediaItem.SubtitleConfiguration> var7,
         Object var8
      ) {
         super(var1, var2, var3, var4, var5, var6, var7, var8);
      }
   }

   @Deprecated
   public static final class Subtitle extends MediaItem.SubtitleConfiguration {
      @Deprecated
      public Subtitle(Uri var1, String var2, String var3) {
         this(var1, var2, var3, 0);
      }

      @Deprecated
      public Subtitle(Uri var1, String var2, String var3, int var4) {
         this(var1, var2, var3, var4, 0, null);
      }

      @Deprecated
      public Subtitle(Uri var1, String var2, String var3, int var4, int var5, String var6) {
         super(var1, var2, var3, var4, var5, var6, null);
      }

      private Subtitle(MediaItem.SubtitleConfiguration.Builder var1) {
         super(var1);
      }
   }

   public static class SubtitleConfiguration {
      public final String id;
      public final String label;
      public final String language;
      public final String mimeType;
      public final int roleFlags;
      public final int selectionFlags;
      public final Uri uri;

      private SubtitleConfiguration(Uri var1, String var2, String var3, int var4, int var5, String var6, String var7) {
         this.uri = var1;
         this.mimeType = var2;
         this.language = var3;
         this.selectionFlags = var4;
         this.roleFlags = var5;
         this.label = var6;
         this.id = var7;
      }

      private SubtitleConfiguration(MediaItem.SubtitleConfiguration.Builder var1) {
         this.uri = var1.uri;
         this.mimeType = var1.mimeType;
         this.language = var1.language;
         this.selectionFlags = var1.selectionFlags;
         this.roleFlags = var1.roleFlags;
         this.label = var1.label;
         this.id = var1.id;
      }

      public MediaItem.SubtitleConfiguration.Builder buildUpon() {
         return new MediaItem.SubtitleConfiguration.Builder(this);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof MediaItem.SubtitleConfiguration)) {
            return false;
         } else {
            var1 = var1;
            if (!this.uri.equals(var1.uri)
               || !Util.areEqual(this.mimeType, var1.mimeType)
               || !Util.areEqual(this.language, var1.language)
               || this.selectionFlags != var1.selectionFlags
               || this.roleFlags != var1.roleFlags
               || !Util.areEqual(this.label, var1.label)
               || !Util.areEqual(this.id, var1.id)) {
               var2 = false;
            }

            return var2;
         }
      }

      @Override
      public int hashCode() {
         int var5 = this.uri.hashCode();
         String var8 = this.mimeType;
         int var4 = 0;
         int var1;
         if (var8 == null) {
            var1 = 0;
         } else {
            var1 = var8.hashCode();
         }

         var8 = this.language;
         int var2;
         if (var8 == null) {
            var2 = 0;
         } else {
            var2 = var8.hashCode();
         }

         int var7 = this.selectionFlags;
         int var6 = this.roleFlags;
         var8 = this.label;
         int var3;
         if (var8 == null) {
            var3 = 0;
         } else {
            var3 = var8.hashCode();
         }

         var8 = this.id;
         if (var8 != null) {
            var4 = var8.hashCode();
         }

         return (((((var5 * 31 + var1) * 31 + var2) * 31 + var7) * 31 + var6) * 31 + var3) * 31 + var4;
      }

      public static final class Builder {
         private String id;
         private String label;
         private String language;
         private String mimeType;
         private int roleFlags;
         private int selectionFlags;
         private Uri uri;

         public Builder(Uri var1) {
            this.uri = var1;
         }

         private Builder(MediaItem.SubtitleConfiguration var1) {
            this.uri = var1.uri;
            this.mimeType = var1.mimeType;
            this.language = var1.language;
            this.selectionFlags = var1.selectionFlags;
            this.roleFlags = var1.roleFlags;
            this.label = var1.label;
            this.id = var1.id;
         }

         private MediaItem.Subtitle buildSubtitle() {
            return new MediaItem.Subtitle(this);
         }

         public MediaItem.SubtitleConfiguration build() {
            return new MediaItem.SubtitleConfiguration(this);
         }

         public MediaItem.SubtitleConfiguration.Builder setId(String var1) {
            this.id = var1;
            return this;
         }

         public MediaItem.SubtitleConfiguration.Builder setLabel(String var1) {
            this.label = var1;
            return this;
         }

         public MediaItem.SubtitleConfiguration.Builder setLanguage(String var1) {
            this.language = var1;
            return this;
         }

         public MediaItem.SubtitleConfiguration.Builder setMimeType(String var1) {
            this.mimeType = var1;
            return this;
         }

         public MediaItem.SubtitleConfiguration.Builder setRoleFlags(int var1) {
            this.roleFlags = var1;
            return this;
         }

         public MediaItem.SubtitleConfiguration.Builder setSelectionFlags(int var1) {
            this.selectionFlags = var1;
            return this;
         }

         public MediaItem.SubtitleConfiguration.Builder setUri(Uri var1) {
            this.uri = var1;
            return this;
         }
      }
   }
}
