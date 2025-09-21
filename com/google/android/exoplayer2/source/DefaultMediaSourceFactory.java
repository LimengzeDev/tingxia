package com.google.android.exoplayer2.source;

import android.content.Context;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.extractor.DefaultExtractorsFactory;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.source.ads.AdsLoader;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.ui.AdViewProvider;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.DataSource.Factory;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Supplier;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class DefaultMediaSourceFactory implements MediaSourceFactory {
   private static final String TAG = "DMediaSourceFactory";
   private AdViewProvider adViewProvider;
   private AdsLoader.Provider adsLoaderProvider;
   private final Factory dataSourceFactory;
   private final DefaultMediaSourceFactory.DelegateFactoryLoader delegateFactoryLoader;
   private long liveMaxOffsetMs;
   private float liveMaxSpeed;
   private long liveMinOffsetMs;
   private float liveMinSpeed;
   private long liveTargetOffsetMs;
   private LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   private MediaSource.Factory serverSideAdInsertionMediaSourceFactory;
   private boolean useProgressiveMediaSourceForSubtitles;

   public DefaultMediaSourceFactory(Context var1) {
      this(new com.google.android.exoplayer2.upstream.DefaultDataSource.Factory(var1));
   }

   public DefaultMediaSourceFactory(Context var1, ExtractorsFactory var2) {
      this(new com.google.android.exoplayer2.upstream.DefaultDataSource.Factory(var1), var2);
   }

   public DefaultMediaSourceFactory(Factory var1) {
      this(var1, new DefaultExtractorsFactory());
   }

   public DefaultMediaSourceFactory(Factory var1, ExtractorsFactory var2) {
      this.dataSourceFactory = var1;
      this.delegateFactoryLoader = new DefaultMediaSourceFactory.DelegateFactoryLoader(var1, var2);
      this.liveTargetOffsetMs = -9223372036854775807L;
      this.liveMinOffsetMs = -9223372036854775807L;
      this.liveMaxOffsetMs = -9223372036854775807L;
      this.liveMinSpeed = -Float.MAX_VALUE;
      this.liveMaxSpeed = -Float.MAX_VALUE;
   }

   private static MediaSource maybeClipMediaSource(MediaItem var0, MediaSource var1) {
      return (MediaSource)(var0.clippingConfiguration.startPositionMs == 0L
            && var0.clippingConfiguration.endPositionMs == Long.MIN_VALUE
            && !var0.clippingConfiguration.relativeToDefaultPosition
         ? var1
         : new ClippingMediaSource(
            var1,
            Util.msToUs(var0.clippingConfiguration.startPositionMs),
            Util.msToUs(var0.clippingConfiguration.endPositionMs),
            var0.clippingConfiguration.startsAtKeyFrame ^ true,
            var0.clippingConfiguration.relativeToLiveWindow,
            var0.clippingConfiguration.relativeToDefaultPosition
         ));
   }

   private MediaSource maybeWrapWithAdsMediaSource(MediaItem var1, MediaSource var2) {
      Assertions.checkNotNull(var1.localConfiguration);
      MediaItem.AdsConfiguration var6 = var1.localConfiguration.adsConfiguration;
      if (var6 == null) {
         return var2;
      } else {
         AdsLoader.Provider var4 = this.adsLoaderProvider;
         AdViewProvider var3 = this.adViewProvider;
         if (var4 != null && var3 != null) {
            AdsLoader var8 = var4.getAdsLoader(var6);
            if (var8 == null) {
               Log.w("DMediaSourceFactory", "Playing media without ads, as no AdsLoader was provided.");
               return var2;
            } else {
               DataSpec var5 = new DataSpec(var6.adTagUri);
               Object var7;
               if (var6.adsId != null) {
                  var7 = var6.adsId;
               } else {
                  var7 = ImmutableList.of(var1.mediaId, var1.localConfiguration.uri, var6.adTagUri);
               }

               return new AdsMediaSource(var2, var5, var7, this, var8, var3);
            }
         } else {
            Log.w("DMediaSourceFactory", "Playing media without ads. Configure ad support by calling setAdsLoaderProvider and setAdViewProvider.");
            return var2;
         }
      }
   }

   private static MediaSource.Factory newInstance(Class<? extends MediaSource.Factory> var0) {
      try {
         return (MediaSource.Factory)var0.getConstructor().newInstance();
      } catch (Exception var1) {
         throw new IllegalStateException(var1);
      }
   }

   private static MediaSource.Factory newInstance(Class<? extends MediaSource.Factory> var0, Factory var1) {
      try {
         return (MediaSource.Factory)var0.getConstructor(Factory.class).newInstance(var1);
      } catch (Exception var2) {
         throw new IllegalStateException(var2);
      }
   }

   @Override
   public MediaSource createMediaSource(MediaItem var1) {
      Assertions.checkNotNull(var1.localConfiguration);
      String var3 = var1.localConfiguration.uri.getScheme();
      if (var3 != null && var3.equals("ssai")) {
         return ((MediaSource.Factory)Assertions.checkNotNull(this.serverSideAdInsertionMediaSourceFactory)).createMediaSource(var1);
      } else {
         int var2 = Util.inferContentTypeForUriAndMimeType(var1.localConfiguration.uri, var1.localConfiguration.mimeType);
         MediaSource.Factory var4 = this.delegateFactoryLoader.getMediaSourceFactory(var2);
         StringBuilder var9 = new StringBuilder(68);
         var9.append("No suitable media source factory found for content type: ");
         var9.append(var2);
         Assertions.checkStateNotNull(var4, var9.toString());
         MediaItem.LiveConfiguration.Builder var10 = var1.liveConfiguration.buildUpon();
         if (var1.liveConfiguration.targetOffsetMs == -9223372036854775807L) {
            var10.setTargetOffsetMs(this.liveTargetOffsetMs);
         }

         if (var1.liveConfiguration.minPlaybackSpeed == -Float.MAX_VALUE) {
            var10.setMinPlaybackSpeed(this.liveMinSpeed);
         }

         if (var1.liveConfiguration.maxPlaybackSpeed == -Float.MAX_VALUE) {
            var10.setMaxPlaybackSpeed(this.liveMaxSpeed);
         }

         if (var1.liveConfiguration.minOffsetMs == -9223372036854775807L) {
            var10.setMinOffsetMs(this.liveMinOffsetMs);
         }

         if (var1.liveConfiguration.maxOffsetMs == -9223372036854775807L) {
            var10.setMaxOffsetMs(this.liveMaxOffsetMs);
         }

         MediaItem.LiveConfiguration var5 = var10.build();
         MediaItem var11 = var1;
         if (!var5.equals(var1.liveConfiguration)) {
            var11 = var1.buildUpon().setLiveConfiguration(var5).build();
         }

         MediaSource var12 = var4.createMediaSource(var11);
         ImmutableList var14 = ((MediaItem.LocalConfiguration)Util.castNonNull(var11.localConfiguration)).subtitleConfigurations;
         Object var6 = var12;
         if (!var14.isEmpty()) {
            var6 = new MediaSource[var14.size() + 1];
            var2 = 0;

            for (((Object[])var6)[0] = var12; var2 < var14.size(); var2++) {
               if (this.useProgressiveMediaSourceForSubtitles) {
                  DefaultMediaSourceFactory$$ExternalSyntheticLambda0 var13 = new DefaultMediaSourceFactory$$ExternalSyntheticLambda0(
                     new Format.Builder()
                        .setSampleMimeType(((MediaItem.SubtitleConfiguration)var14.get(var2)).mimeType)
                        .setLanguage(((MediaItem.SubtitleConfiguration)var14.get(var2)).language)
                        .setSelectionFlags(((MediaItem.SubtitleConfiguration)var14.get(var2)).selectionFlags)
                        .setRoleFlags(((MediaItem.SubtitleConfiguration)var14.get(var2)).roleFlags)
                        .setLabel(((MediaItem.SubtitleConfiguration)var14.get(var2)).label)
                        .setId(((MediaItem.SubtitleConfiguration)var14.get(var2)).id)
                        .build()
                  );
                  ((Object[])var6)[var2 + 1] = new ProgressiveMediaSource.Factory(this.dataSourceFactory, var13)
                     .setLoadErrorHandlingPolicy(this.loadErrorHandlingPolicy)
                     .createMediaSource(MediaItem.fromUri(((MediaItem.SubtitleConfiguration)var14.get(var2)).uri.toString()));
               } else {
                  ((Object[])var6)[var2 + 1] = new SingleSampleMediaSource.Factory(this.dataSourceFactory)
                     .setLoadErrorHandlingPolicy(this.loadErrorHandlingPolicy)
                     .createMediaSource((MediaItem.SubtitleConfiguration)var14.get(var2), -9223372036854775807L);
               }
            }

            var6 = new MergingMediaSource((MediaSource[])var6);
         }

         return this.maybeWrapWithAdsMediaSource(var11, maybeClipMediaSource(var11, (MediaSource)var6));
      }
   }

   public DefaultMediaSourceFactory experimentalUseProgressiveMediaSourceForSubtitles(boolean var1) {
      this.useProgressiveMediaSourceForSubtitles = var1;
      return this;
   }

   @Override
   public int[] getSupportedTypes() {
      return this.delegateFactoryLoader.getSupportedTypes();
   }

   public DefaultMediaSourceFactory setAdViewProvider(AdViewProvider var1) {
      this.adViewProvider = var1;
      return this;
   }

   public DefaultMediaSourceFactory setAdsLoaderProvider(AdsLoader.Provider var1) {
      this.adsLoaderProvider = var1;
      return this;
   }

   public DefaultMediaSourceFactory setDrmSessionManagerProvider(DrmSessionManagerProvider var1) {
      this.delegateFactoryLoader.setDrmSessionManagerProvider(var1);
      return this;
   }

   public DefaultMediaSourceFactory setLiveMaxOffsetMs(long var1) {
      this.liveMaxOffsetMs = var1;
      return this;
   }

   public DefaultMediaSourceFactory setLiveMaxSpeed(float var1) {
      this.liveMaxSpeed = var1;
      return this;
   }

   public DefaultMediaSourceFactory setLiveMinOffsetMs(long var1) {
      this.liveMinOffsetMs = var1;
      return this;
   }

   public DefaultMediaSourceFactory setLiveMinSpeed(float var1) {
      this.liveMinSpeed = var1;
      return this;
   }

   public DefaultMediaSourceFactory setLiveTargetOffsetMs(long var1) {
      this.liveTargetOffsetMs = var1;
      return this;
   }

   public DefaultMediaSourceFactory setLoadErrorHandlingPolicy(LoadErrorHandlingPolicy var1) {
      this.loadErrorHandlingPolicy = var1;
      this.delegateFactoryLoader.setLoadErrorHandlingPolicy(var1);
      return this;
   }

   public DefaultMediaSourceFactory setServerSideAdInsertionMediaSourceFactory(MediaSource.Factory var1) {
      this.serverSideAdInsertionMediaSourceFactory = var1;
      return this;
   }

   @Deprecated
   public interface AdsLoaderProvider extends AdsLoader.Provider {
   }

   private static final class DelegateFactoryLoader {
      private final Factory dataSourceFactory;
      private DrmSessionManagerProvider drmSessionManagerProvider;
      private final ExtractorsFactory extractorsFactory;
      private LoadErrorHandlingPolicy loadErrorHandlingPolicy;
      private final Map<Integer, MediaSource.Factory> mediaSourceFactories;
      private final Map<Integer, Supplier<MediaSource.Factory>> mediaSourceFactorySuppliers;
      private final Set<Integer> supportedTypes;

      public DelegateFactoryLoader(Factory var1, ExtractorsFactory var2) {
         this.dataSourceFactory = var1;
         this.extractorsFactory = var2;
         this.mediaSourceFactorySuppliers = new HashMap<>();
         this.supportedTypes = new HashSet<>();
         this.mediaSourceFactories = new HashMap<>();
      }

      private void ensureAllSuppliersAreLoaded() {
         this.maybeLoadSupplier(0);
         this.maybeLoadSupplier(1);
         this.maybeLoadSupplier(2);
         this.maybeLoadSupplier(3);
         this.maybeLoadSupplier(4);
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      private Supplier<MediaSource.Factory> maybeLoadSupplier(int var1) {
         if (this.mediaSourceFactorySuppliers.containsKey(var1)) {
            return this.mediaSourceFactorySuppliers.get(var1);
         } else {
            Object var2 = null;
            if (var1 != 0) {
               if (var1 != 1) {
                  if (var1 != 2) {
                     if (var1 != 3) {
                        label42:
                        if (var1 == 4) {
                           DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda0 var3;
                           try {
                              var3 = new DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda0(this);
                           } catch (ClassNotFoundException var4) {
                              boolean var10001 = false;
                              break label42;
                           }

                           var2 = var3;
                        }
                     } else {
                        label49: {
                           DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda4 var9;
                           try {
                              var9 = new DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda4(
                                 Class.forName("com.google.android.exoplayer2.source.rtsp.RtspMediaSource$Factory").asSubclass(MediaSource.Factory.class)
                              );
                           } catch (ClassNotFoundException var5) {
                              boolean var13 = false;
                              break label49;
                           }

                           var2 = var9;
                        }
                     }
                  } else {
                     label53: {
                        DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda3 var10;
                        try {
                           var10 = new DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda3(
                              this, Class.forName("com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory").asSubclass(MediaSource.Factory.class)
                           );
                        } catch (ClassNotFoundException var6) {
                           boolean var14 = false;
                           break label53;
                        }

                        var2 = var10;
                     }
                  }
               } else {
                  label57: {
                     DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda2 var11;
                     try {
                        var11 = new DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda2(
                           this,
                           Class.forName("com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory").asSubclass(MediaSource.Factory.class)
                        );
                     } catch (ClassNotFoundException var7) {
                        boolean var15 = false;
                        break label57;
                     }

                     var2 = var11;
                  }
               }
            } else {
               label61: {
                  DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda1 var12;
                  try {
                     var12 = new DefaultMediaSourceFactory$DelegateFactoryLoader$$ExternalSyntheticLambda1(
                        this, Class.forName("com.google.android.exoplayer2.source.dash.DashMediaSource$Factory").asSubclass(MediaSource.Factory.class)
                     );
                  } catch (ClassNotFoundException var8) {
                     boolean var16 = false;
                     break label61;
                  }

                  var2 = var12;
               }
            }

            this.mediaSourceFactorySuppliers.put(var1, (Supplier<MediaSource.Factory>)var2);
            if (var2 != null) {
               this.supportedTypes.add(var1);
            }

            return (Supplier<MediaSource.Factory>)var2;
         }
      }

      public MediaSource.Factory getMediaSourceFactory(int var1) {
         MediaSource.Factory var2 = this.mediaSourceFactories.get(var1);
         if (var2 != null) {
            return var2;
         } else {
            Supplier var4 = this.maybeLoadSupplier(var1);
            if (var4 == null) {
               return null;
            } else {
               var2 = (MediaSource.Factory)var4.get();
               DrmSessionManagerProvider var3 = this.drmSessionManagerProvider;
               if (var3 != null) {
                  var2.setDrmSessionManagerProvider(var3);
               }

               LoadErrorHandlingPolicy var6 = this.loadErrorHandlingPolicy;
               if (var6 != null) {
                  var2.setLoadErrorHandlingPolicy(var6);
               }

               this.mediaSourceFactories.put(var1, var2);
               return var2;
            }
         }
      }

      public int[] getSupportedTypes() {
         this.ensureAllSuppliersAreLoaded();
         return Ints.toArray(this.supportedTypes);
      }

      public void setDrmSessionManagerProvider(DrmSessionManagerProvider var1) {
         this.drmSessionManagerProvider = var1;
         Iterator var2 = this.mediaSourceFactories.values().iterator();

         while (var2.hasNext()) {
            ((MediaSource.Factory)var2.next()).setDrmSessionManagerProvider(var1);
         }
      }

      public void setLoadErrorHandlingPolicy(LoadErrorHandlingPolicy var1) {
         this.loadErrorHandlingPolicy = var1;
         Iterator var2 = this.mediaSourceFactories.values().iterator();

         while (var2.hasNext()) {
            ((MediaSource.Factory)var2.next()).setLoadErrorHandlingPolicy(var1);
         }
      }
   }

   private static final class UnknownSubtitlesExtractor implements Extractor {
      private final Format format;

      public UnknownSubtitlesExtractor(Format var1) {
         this.format = var1;
      }

      @Override
      public void init(ExtractorOutput var1) {
         TrackOutput var2 = var1.track(0, 3);
         var1.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
         var1.endTracks();
         var2.format(this.format.buildUpon().setSampleMimeType("text/x-unknown").setCodecs(this.format.sampleMimeType).build());
      }

      @Override
      public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
         return var1.skip(Integer.MAX_VALUE) == -1 ? -1 : 0;
      }

      @Override
      public void release() {
      }

      @Override
      public void seek(long var1, long var3) {
      }

      @Override
      public boolean sniff(ExtractorInput var1) {
         return true;
      }
   }
}
