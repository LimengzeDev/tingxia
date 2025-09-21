package com.google.android.exoplayer2.source.smoothstreaming.offline;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.offline.DefaultDownloaderFactory$$ExternalSyntheticLambda0;
import com.google.android.exoplayer2.offline.SegmentDownloader;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifestParser;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource.Factory;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

public final class SsDownloader extends SegmentDownloader<SsManifest> {
   public SsDownloader(MediaItem var1, ParsingLoadable$Parser<SsManifest> var2, Factory var3, Executor var4) {
      super(var1, var2, var3, var4);
   }

   public SsDownloader(MediaItem var1, Factory var2) {
      this(var1, var2, DefaultDownloaderFactory$$ExternalSyntheticLambda0.INSTANCE);
   }

   public SsDownloader(MediaItem var1, Factory var2, Executor var3) {
      this(
         var1.buildUpon()
            .setUri(Util.fixSmoothStreamingIsmManifestUri(((MediaItem.LocalConfiguration)Assertions.checkNotNull(var1.localConfiguration)).uri))
            .build(),
         new SsManifestParser(),
         var2,
         var3
      );
   }

   protected List<SegmentDownloader.Segment> getSegments(DataSource var1, SsManifest var2, boolean var3) {
      ArrayList var9 = new ArrayList();

      for (SsManifest.StreamElement var10 : var2.streamElements) {
         for (int var5 = 0; var5 < var10.formats.length; var5++) {
            for (int var6 = 0; var6 < var10.chunkCount; var6++) {
               var9.add(new SegmentDownloader.Segment(var10.getStartTimeUs(var6), new DataSpec(var10.buildRequestUri(var5, var6))));
            }
         }
      }

      return var9;
   }
}
