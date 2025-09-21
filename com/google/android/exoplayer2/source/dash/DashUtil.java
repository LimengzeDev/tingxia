package com.google.android.exoplayer2.source.dash;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.source.chunk.BundledChunkExtractor;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.source.chunk.InitializationChunk;
import com.google.android.exoplayer2.source.dash.manifest.BaseUrl;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.DashManifestParser;
import com.google.android.exoplayer2.source.dash.manifest.Period;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.ParsingLoadable;
import com.google.android.exoplayer2.upstream.DataSpec.Builder;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.List;

public final class DashUtil {
   private DashUtil() {
   }

   public static DataSpec buildDataSpec(Representation var0, RangedUri var1, int var2) {
      return buildDataSpec(var0, ((BaseUrl)var0.baseUrls.get(0)).url, var1, var2);
   }

   public static DataSpec buildDataSpec(Representation var0, String var1, RangedUri var2, int var3) {
      return new Builder()
         .setUri(var2.resolveUri(var1))
         .setPosition(var2.start)
         .setLength(var2.length)
         .setKey(resolveCacheKey(var0, var2))
         .setFlags(var3)
         .build();
   }

   private static Representation getFirstRepresentation(Period var0, int var1) {
      var1 = var0.getAdaptationSetIndex(var1);
      Object var2 = null;
      if (var1 == -1) {
         return null;
      } else {
         List var3 = var0.adaptationSets.get(var1).representations;
         Representation var4;
         if (var3.isEmpty()) {
            var4 = (Representation)var2;
         } else {
            var4 = (Representation)var3.get(0);
         }

         return var4;
      }
   }

   public static ChunkIndex loadChunkIndex(DataSource var0, int var1, Representation var2) throws IOException {
      return loadChunkIndex(var0, var1, var2, 0);
   }

   public static ChunkIndex loadChunkIndex(DataSource var0, int var1, Representation var2, int var3) throws IOException {
      if (var2.getInitializationUri() == null) {
         return null;
      } else {
         ChunkExtractor var4 = newChunkExtractor(var1, var2.format);

         try {
            loadInitializationData(var4, var0, var2, var3, true);
         } finally {
            var4.release();
         }

         return var4.getChunkIndex();
      }
   }

   public static Format loadFormatWithDrmInitData(DataSource var0, Period var1) throws IOException {
      byte var2 = 2;
      Representation var4 = getFirstRepresentation(var1, 2);
      Representation var3 = var4;
      if (var4 == null) {
         var2 = 1;
         Representation var7 = getFirstRepresentation(var1, 1);
         var3 = var7;
         if (var7 == null) {
            return null;
         }
      }

      Format var8 = var3.format;
      Format var5 = loadSampleFormat(var0, var2, var3);
      Format var6;
      if (var5 == null) {
         var6 = var8;
      } else {
         var6 = var5.withManifestFormatInfo(var8);
      }

      return var6;
   }

   private static void loadInitializationData(ChunkExtractor var0, DataSource var1, Representation var2, int var3, boolean var4) throws IOException {
      RangedUri var6 = (RangedUri)Assertions.checkNotNull(var2.getInitializationUri());
      RangedUri var5 = var6;
      if (var4) {
         var5 = var2.getIndexUri();
         if (var5 == null) {
            return;
         }

         RangedUri var7 = var6.attemptMerge(var5, ((BaseUrl)var2.baseUrls.get(var3)).url);
         if (var7 == null) {
            loadInitializationData(var1, var2, var3, var0, var6);
         } else {
            var5 = var7;
         }
      }

      loadInitializationData(var1, var2, var3, var0, var5);
   }

   public static void loadInitializationData(ChunkExtractor var0, DataSource var1, Representation var2, boolean var3) throws IOException {
      loadInitializationData(var0, var1, var2, 0, var3);
   }

   private static void loadInitializationData(DataSource var0, Representation var1, int var2, ChunkExtractor var3, RangedUri var4) throws IOException {
      new InitializationChunk(var0, buildDataSpec(var1, ((BaseUrl)var1.baseUrls.get(var2)).url, var4, 0), var1.format, 0, null, var3).load();
   }

   public static DashManifest loadManifest(DataSource var0, Uri var1) throws IOException {
      return (DashManifest)ParsingLoadable.load(var0, new DashManifestParser(), var1, 4);
   }

   public static Format loadSampleFormat(DataSource var0, int var1, Representation var2) throws IOException {
      return loadSampleFormat(var0, var1, var2, 0);
   }

   public static Format loadSampleFormat(DataSource var0, int var1, Representation var2, int var3) throws IOException {
      if (var2.getInitializationUri() == null) {
         return null;
      } else {
         ChunkExtractor var4 = newChunkExtractor(var1, var2.format);

         try {
            loadInitializationData(var4, var0, var2, var3, false);
         } finally {
            var4.release();
         }

         return ((Format[])Assertions.checkStateNotNull(var4.getSampleFormats()))[0];
      }
   }

   private static ChunkExtractor newChunkExtractor(int var0, Format var1) {
      String var3 = var1.containerMimeType;
      boolean var2;
      if (var3 == null || !var3.startsWith("video/webm") && !var3.startsWith("audio/webm")) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (var2) {
         var3 = new MatroskaExtractor();
      } else {
         var3 = new FragmentedMp4Extractor();
      }

      return new BundledChunkExtractor(var3, var0, var1);
   }

   public static String resolveCacheKey(Representation var0, RangedUri var1) {
      String var2 = var0.getCacheKey();
      String var3;
      if (var2 != null) {
         var3 = var2;
      } else {
         var3 = var1.resolveUri(((BaseUrl)var0.baseUrls.get(0)).url).toString();
      }

      return var3;
   }
}
