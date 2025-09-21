package com.google.android.exoplayer2.source.dash.offline;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.offline.DefaultDownloaderFactory$$ExternalSyntheticLambda0;
import com.google.android.exoplayer2.offline.DownloadException;
import com.google.android.exoplayer2.offline.SegmentDownloader;
import com.google.android.exoplayer2.source.dash.BaseUrlExclusionList;
import com.google.android.exoplayer2.source.dash.DashSegmentIndex;
import com.google.android.exoplayer2.source.dash.DashUtil;
import com.google.android.exoplayer2.source.dash.DashWrappingSegmentIndex;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.BaseUrl;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.DashManifestParser;
import com.google.android.exoplayer2.source.dash.manifest.Period;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource.Factory;
import com.google.android.exoplayer2.util.RunnableFutureTask;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

public final class DashDownloader extends SegmentDownloader<DashManifest> {
   private final BaseUrlExclusionList baseUrlExclusionList = new BaseUrlExclusionList();

   public DashDownloader(MediaItem var1, ParsingLoadable$Parser<DashManifest> var2, Factory var3, Executor var4) {
      super(var1, var2, var3, var4);
   }

   public DashDownloader(MediaItem var1, Factory var2) {
      this(var1, var2, DefaultDownloaderFactory$$ExternalSyntheticLambda0.INSTANCE);
   }

   public DashDownloader(MediaItem var1, Factory var2, Executor var3) {
      this(var1, new DashManifestParser(), var2, var3);
   }

   private void addSegmentsForAdaptationSet(DataSource var1, AdaptationSet var2, long var3, long var5, boolean var7, ArrayList<SegmentDownloader.Segment> var8) throws IOException, InterruptedException {
      for (int var9 = 0; var9 < var2.representations.size(); var9++) {
         Representation var19 = var2.representations.get(var9);

         IOException var17;
         label64: {
            int var10;
            try {
               var10 = var2.type;
            } catch (IOException var23) {
               var17 = var23;
               break label64;
            }

            try {
               var24 = this.getSegmentIndex(var1, var10, var19, var7);
            } catch (IOException var22) {
               var17 = var22;
               break label64;
            }

            if (var24 != null) {
               long var15 = var24.getSegmentCount(var5);
               if (var15 == -1L) {
                  throw new DownloadException("Unbounded segment index");
               }

               String var18 = ((BaseUrl)Util.castNonNull(this.baseUrlExclusionList.selectBaseUrl(var19.baseUrls))).url;
               RangedUri var20 = var19.getInitializationUri();
               if (var20 != null) {
                  var8.add(this.createSegment(var19, var18, var3, var20));
               }

               var20 = var19.getIndexUri();
               if (var20 != null) {
                  var8.add(this.createSegment(var19, var18, var3, var20));
               }

               long var13 = var24.getFirstSegmentNum();

               for (long var11 = var13; var11 <= var13 + var15 - 1L; var11++) {
                  var8.add(this.createSegment(var19, var18, var3 + var24.getTimeUs(var11), var24.getSegmentUrl(var11)));
               }
               continue;
            }

            try {
               DownloadException var25 = new DownloadException("Missing segment index");
               throw var25;
            } catch (IOException var21) {
               var17 = var21;
            }
         }

         if (!var7) {
            throw var17;
         }
      }
   }

   private SegmentDownloader.Segment createSegment(Representation var1, String var2, long var3, RangedUri var5) {
      return new SegmentDownloader.Segment(var3, DashUtil.buildDataSpec(var1, var2, var5, 0));
   }

   private DashSegmentIndex getSegmentIndex(DataSource var1, int var2, Representation var3, boolean var4) throws IOException, InterruptedException {
      DashSegmentIndex var5 = var3.getIndex();
      if (var5 != null) {
         return var5;
      } else {
         ChunkIndex var6 = this.execute(new RunnableFutureTask<ChunkIndex, IOException>(this, var1, var2, var3) {
            final DataSource val$dataSource;
            final Representation val$representation;
            final int val$trackType;

            {
               this.val$dataSource = var2;
               this.val$trackType = var3;
               this.val$representation = var4;
            }

            protected ChunkIndex doWork() throws IOException {
               return DashUtil.loadChunkIndex(this.val$dataSource, this.val$trackType, this.val$representation);
            }
         }, var4);
         DashWrappingSegmentIndex var7;
         if (var6 == null) {
            var7 = null;
         } else {
            var7 = new DashWrappingSegmentIndex(var6, var3.presentationTimeOffsetUs);
         }

         return var7;
      }
   }

   protected List<SegmentDownloader.Segment> getSegments(DataSource var1, DashManifest var2, boolean var3) throws IOException, InterruptedException {
      ArrayList var11 = new ArrayList();

      for (int var4 = 0; var4 < var2.getPeriodCount(); var4++) {
         Period var10 = var2.getPeriod(var4);
         long var8 = Util.msToUs(var10.startMs);
         long var6 = var2.getPeriodDurationUs(var4);
         List var12 = var10.adaptationSets;

         for (int var5 = 0; var5 < var12.size(); var5++) {
            this.addSegmentsForAdaptationSet(var1, (AdaptationSet)var12.get(var5), var8, var6, var3, var11);
         }
      }

      return var11;
   }
}
