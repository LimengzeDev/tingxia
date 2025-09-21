package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.ts.Ac3Extractor;
import com.google.android.exoplayer2.extractor.ts.Ac4Extractor;
import com.google.android.exoplayer2.extractor.ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.ts.DefaultTsPayloadReaderFactory;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.FileTypes;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.common.primitives.Ints;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public final class DefaultHlsExtractorFactory implements HlsExtractorFactory {
   private static final int[] DEFAULT_EXTRACTOR_ORDER = new int[]{8, 13, 11, 2, 0, 1, 7};
   private final boolean exposeCea608WhenMissingDeclarations;
   private final int payloadReaderFactoryFlags;

   public DefaultHlsExtractorFactory() {
      this(0, true);
   }

   public DefaultHlsExtractorFactory(int var1, boolean var2) {
      this.payloadReaderFactoryFlags = var1;
      this.exposeCea608WhenMissingDeclarations = var2;
   }

   private static void addFileTypeIfValidAndNotPresent(int var0, List<Integer> var1) {
      if (Ints.indexOf(DEFAULT_EXTRACTOR_ORDER, var0) != -1 && !var1.contains(var0)) {
         var1.add(var0);
      }
   }

   private Extractor createExtractorByFileType(int var1, Format var2, List<Format> var3, TimestampAdjuster var4) {
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 7) {
                  if (var1 != 8) {
                     if (var1 != 11) {
                        return var1 != 13 ? null : new WebvttExtractor(var2.language, var4);
                     } else {
                        return createTsExtractor(this.payloadReaderFactoryFlags, this.exposeCea608WhenMissingDeclarations, var2, var3, var4);
                     }
                  } else {
                     return createFragmentedMp4Extractor(var4, var2, var3);
                  }
               } else {
                  return new Mp3Extractor(0, 0L);
               }
            } else {
               return new AdtsExtractor();
            }
         } else {
            return new Ac4Extractor();
         }
      } else {
         return new Ac3Extractor();
      }
   }

   private static FragmentedMp4Extractor createFragmentedMp4Extractor(TimestampAdjuster var0, Format var1, List<Format> var2) {
      byte var3;
      if (isFmp4Variant(var1)) {
         var3 = 4;
      } else {
         var3 = 0;
      }

      if (var2 == null) {
         var2 = Collections.emptyList();
      }

      return new FragmentedMp4Extractor(var3, var0, null, var2);
   }

   private static TsExtractor createTsExtractor(int var0, boolean var1, Format var2, List<Format> var3, TimestampAdjuster var4) {
      var0 |= 16;
      if (var3 != null) {
         var0 |= 32;
      } else if (var1) {
         var3 = Collections.singletonList(new Format.Builder().setSampleMimeType("application/cea-608").build());
      } else {
         var3 = Collections.emptyList();
      }

      String var8 = var2.codecs;
      int var5 = var0;
      if (!TextUtils.isEmpty(var8)) {
         int var6 = var0;
         if (!MimeTypes.containsCodecsCorrespondingToMimeType(var8, "audio/mp4a-latm")) {
            var6 = var0 | 2;
         }

         var5 = var6;
         if (!MimeTypes.containsCodecsCorrespondingToMimeType(var8, "video/avc")) {
            var5 = var6 | 4;
         }
      }

      return new TsExtractor(2, var4, new DefaultTsPayloadReaderFactory(var5, var3));
   }

   private static boolean isFmp4Variant(Format var0) {
      Metadata var3 = var0.metadata;
      if (var3 == null) {
         return false;
      } else {
         for (int var1 = 0; var1 < var3.length(); var1++) {
            Metadata.Entry var2 = var3.get(var1);
            if (var2 instanceof HlsTrackMetadataEntry) {
               return ((HlsTrackMetadataEntry)var2).variantInfos.isEmpty() ^ true;
            }
         }

         return false;
      }
   }

   private static boolean sniffQuietly(Extractor var0, ExtractorInput var1) throws IOException {
      try {
         return var0.sniff(var1);
      } catch (EOFException var5) {
      } finally {
         var1.resetPeekPosition();
      }

      return false;
   }

   public BundledHlsMediaChunkExtractor createExtractor(
      Uri var1, Format var2, List<Format> var3, TimestampAdjuster var4, Map<String, List<String>> var5, ExtractorInput var6, PlayerId var7
   ) throws IOException {
      int var10 = FileTypes.inferFileTypeFromMimeType(var2.sampleMimeType);
      int var12 = FileTypes.inferFileTypeFromResponseHeaders(var5);
      int var11 = FileTypes.inferFileTypeFromUri(var1);
      int[] var15 = DEFAULT_EXTRACTOR_ORDER;
      ArrayList var14 = new ArrayList(var15.length);
      addFileTypeIfValidAndNotPresent(var10, var14);
      addFileTypeIfValidAndNotPresent(var12, var14);
      addFileTypeIfValidAndNotPresent(var11, var14);
      int var13 = var15.length;
      int var9 = 0;

      for (int var8 = 0; var8 < var13; var8++) {
         addFileTypeIfValidAndNotPresent(var15[var8], var14);
      }

      Extractor var16 = null;
      var6.resetPeekPosition();
      int var19 = var9;

      while (var19 < var14.size()) {
         var9 = (Integer)var14.get(var19);
         Extractor var18 = (Extractor)Assertions.checkNotNull(this.createExtractorByFileType(var9, var2, var3, var4));
         if (sniffQuietly(var18, var6)) {
            return new BundledHlsMediaChunkExtractor(var18, var2, var4);
         }

         var17 = var16;
         label29:
         if (var16 == null) {
            if (var9 != var10 && var9 != var12 && var9 != var11) {
               var17 = var16;
               if (var9 != 11) {
                  break label29;
               }
            }

            var17 = var18;
         }

         var19++;
         var16 = var17;
      }

      return new BundledHlsMediaChunkExtractor((Extractor)Assertions.checkNotNull(var16), var2, var4);
   }
}
