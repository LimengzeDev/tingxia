package com.google.android.exoplayer2.source.hls.offline;

import android.net.Uri;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.offline.DefaultDownloaderFactory$$ExternalSyntheticLambda0;
import com.google.android.exoplayer2.offline.SegmentDownloader;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsMultivariantPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistParser;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.upstream.cache.CacheDataSource.Factory;
import com.google.android.exoplayer2.util.UriUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;

public final class HlsDownloader extends SegmentDownloader<HlsPlaylist> {
   public HlsDownloader(MediaItem var1, ParsingLoadable$Parser<HlsPlaylist> var2, Factory var3, Executor var4) {
      super(var1, var2, var3, var4);
   }

   public HlsDownloader(MediaItem var1, Factory var2) {
      this(var1, var2, DefaultDownloaderFactory$$ExternalSyntheticLambda0.INSTANCE);
   }

   public HlsDownloader(MediaItem var1, Factory var2, Executor var3) {
      this(var1, new HlsPlaylistParser(), var2, var3);
   }

   private void addMediaPlaylistDataSpecs(List<Uri> var1, List<DataSpec> var2) {
      for (int var3 = 0; var3 < var1.size(); var3++) {
         var2.add(SegmentDownloader.getCompressibleDataSpec((Uri)var1.get(var3)));
      }
   }

   private void addSegment(HlsMediaPlaylist var1, HlsMediaPlaylist.Segment var2, HashSet<Uri> var3, ArrayList<SegmentDownloader.Segment> var4) {
      String var7 = var1.baseUri;
      long var5 = var1.startTimeUs + var2.relativeStartTimeUs;
      if (var2.fullSegmentEncryptionKeyUri != null) {
         Uri var8 = UriUtil.resolveToUri(var7, var2.fullSegmentEncryptionKeyUri);
         if (var3.add(var8)) {
            var4.add(new SegmentDownloader.Segment(var5, SegmentDownloader.getCompressibleDataSpec(var8)));
         }
      }

      var4.add(new SegmentDownloader.Segment(var5, new DataSpec(UriUtil.resolveToUri(var7, var2.url), var2.byteRangeOffset, var2.byteRangeLength)));
   }

   protected List<SegmentDownloader.Segment> getSegments(DataSource var1, HlsPlaylist var2, boolean var3) throws IOException, InterruptedException {
      ArrayList var5 = new ArrayList();
      if (var2 instanceof HlsMultivariantPlaylist) {
         this.addMediaPlaylistDataSpecs(((HlsMultivariantPlaylist)var2).mediaPlaylistUrls, var5);
      } else {
         var5.add(SegmentDownloader.getCompressibleDataSpec(Uri.parse(var2.baseUri)));
      }

      ArrayList var8 = new ArrayList();
      HashSet var7 = new HashSet();

      for (DataSpec var14 : var5) {
         var8.add(new SegmentDownloader.Segment(0L, var14));

         HlsMediaPlaylist var11;
         try {
            var11 = (HlsMediaPlaylist)this.getManifest(var1, var14, var3);
         } catch (IOException var13) {
            if (var3) {
               continue;
            }

            throw var13;
         }

         HlsMediaPlaylist.Segment var16 = null;
         List var10 = var11.segments;
         int var4 = 0;

         while (var4 < var10.size()) {
            HlsMediaPlaylist.Segment var12 = (HlsMediaPlaylist.Segment)var10.get(var4);
            HlsMediaPlaylist.Segment var6 = var12.initializationSegment;
            HlsMediaPlaylist.Segment var15 = var16;
            if (var6 != null) {
               var15 = var16;
               if (var6 != var16) {
                  this.addSegment(var11, var6, var7, var8);
                  var15 = var6;
               }
            }

            this.addSegment(var11, var12, var7, var8);
            var4++;
            var16 = var15;
         }
      }

      return var8;
   }
}
