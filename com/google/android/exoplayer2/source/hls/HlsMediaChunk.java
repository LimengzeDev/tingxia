package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.DataSpec.Builder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

final class HlsMediaChunk extends MediaChunk {
   public static final String PRIV_TIMESTAMP_FRAME_OWNER = "com.apple.streaming.transportStreamTimestamp";
   private static final AtomicInteger uidSource = new AtomicInteger();
   public final int discontinuitySequenceNumber;
   private final DrmInitData drmInitData;
   private HlsMediaChunkExtractor extractor;
   private final HlsExtractorFactory extractorFactory;
   private boolean extractorInvalidated;
   private final boolean hasGapTag;
   private final Id3Decoder id3Decoder;
   private boolean initDataLoadRequired;
   private final DataSource initDataSource;
   private final DataSpec initDataSpec;
   private final boolean initSegmentEncrypted;
   private final boolean isMasterTimestampSource;
   private boolean isPublished;
   private volatile boolean loadCanceled;
   private boolean loadCompleted;
   private final boolean mediaSegmentEncrypted;
   private final List<Format> muxedCaptionFormats;
   private int nextLoadPosition;
   private HlsSampleStreamWrapper output;
   public final int partIndex;
   private final PlayerId playerId;
   public final Uri playlistUrl;
   private final HlsMediaChunkExtractor previousExtractor;
   private ImmutableList<Integer> sampleQueueFirstSampleIndices;
   private final ParsableByteArray scratchId3Data;
   public final boolean shouldSpliceIn;
   private final TimestampAdjuster timestampAdjuster;
   public final int uid;

   private HlsMediaChunk(
      HlsExtractorFactory var1,
      DataSource var2,
      DataSpec var3,
      Format var4,
      boolean var5,
      DataSource var6,
      DataSpec var7,
      boolean var8,
      Uri var9,
      List<Format> var10,
      int var11,
      Object var12,
      long var13,
      long var15,
      long var17,
      int var19,
      boolean var20,
      int var21,
      boolean var22,
      boolean var23,
      TimestampAdjuster var24,
      DrmInitData var25,
      HlsMediaChunkExtractor var26,
      Id3Decoder var27,
      ParsableByteArray var28,
      boolean var29,
      PlayerId var30
   ) {
      super(var2, var3, var4, var11, var12, var13, var15, var17);
      this.mediaSegmentEncrypted = var5;
      this.partIndex = var19;
      this.isPublished = var20;
      this.discontinuitySequenceNumber = var21;
      this.initDataSpec = var7;
      this.initDataSource = var6;
      if (var7 != null) {
         var5 = true;
      } else {
         var5 = false;
      }

      this.initDataLoadRequired = var5;
      this.initSegmentEncrypted = var8;
      this.playlistUrl = var9;
      this.isMasterTimestampSource = var23;
      this.timestampAdjuster = var24;
      this.hasGapTag = var22;
      this.extractorFactory = var1;
      this.muxedCaptionFormats = var10;
      this.drmInitData = var25;
      this.previousExtractor = var26;
      this.id3Decoder = var27;
      this.scratchId3Data = var28;
      this.shouldSpliceIn = var29;
      this.playerId = var30;
      this.sampleQueueFirstSampleIndices = ImmutableList.of();
      this.uid = uidSource.getAndIncrement();
   }

   private static DataSource buildDataSource(DataSource var0, byte[] var1, byte[] var2) {
      if (var1 != null) {
         Assertions.checkNotNull(var2);
         return new Aes128DataSource(var0, var1, var2);
      } else {
         return var0;
      }
   }

   public static HlsMediaChunk createInstance(
      HlsExtractorFactory var0,
      DataSource var1,
      Format var2,
      long var3,
      HlsMediaPlaylist var5,
      HlsChunkSource.SegmentBaseHolder var6,
      Uri var7,
      List<Format> var8,
      int var9,
      Object var10,
      boolean var11,
      TimestampAdjusterProvider var12,
      HlsMediaChunk var13,
      byte[] var14,
      byte[] var15,
      boolean var16,
      PlayerId var17
   ) {
      HlsMediaPlaylist.SegmentBase var26 = var6.segmentBase;
      Builder var25 = new Builder().setUri(UriUtil.resolveToUri(var5.baseUri, var26.url)).setPosition(var26.byteRangeOffset).setLength(var26.byteRangeLength);
      byte var18;
      if (var6.isPreload) {
         var18 = 8;
      } else {
         var18 = 0;
      }

      DataSpec var27 = var25.setFlags(var18).build();
      boolean var22;
      if (var14 != null) {
         var22 = true;
      } else {
         var22 = false;
      }

      byte[] var39;
      if (var22) {
         var39 = getEncryptionIvArray((String)Assertions.checkNotNull(var26.encryptionIV));
      } else {
         var39 = null;
      }

      DataSource var28 = buildDataSource(var1, var14, var39);
      HlsMediaPlaylist.Segment var40 = var26.initializationSegment;
      boolean var21;
      DataSpec var36;
      DataSource var37;
      if (var40 != null) {
         if (var15 != null) {
            var21 = true;
         } else {
            var21 = false;
         }

         if (var21) {
            var14 = getEncryptionIvArray((String)Assertions.checkNotNull(var40.encryptionIV));
         } else {
            var14 = null;
         }

         DataSpec var41 = new DataSpec(UriUtil.resolveToUri(var5.baseUri, var40.url), var40.byteRangeOffset, var40.byteRangeLength);
         var37 = buildDataSource(var1, var15, var14);
         var36 = var41;
      } else {
         var37 = null;
         var36 = null;
         var21 = false;
      }

      long var23 = var3 + var26.relativeStartTimeUs;
      var3 = var26.durationUs;
      int var20 = var5.discontinuitySequence + var26.relativeDiscontinuitySequence;
      HlsMediaChunkExtractor var30;
      ParsableByteArray var33;
      Id3Decoder var34;
      if (var13 != null) {
         DataSpec var29 = var13.initDataSpec;
         boolean var38;
         if (var36 == var29 || var36 != null && var29 != null && var36.uri.equals(var13.initDataSpec.uri) && var36.position == var13.initDataSpec.position) {
            var38 = true;
         } else {
            var38 = false;
         }

         boolean var19;
         if (var7.equals(var13.playlistUrl) && var13.loadCompleted) {
            var19 = true;
         } else {
            var19 = false;
         }

         Id3Decoder var42 = var13.id3Decoder;
         var33 = var13.scratchId3Data;
         if (var38 && var19 && !var13.extractorInvalidated && var13.discontinuitySequenceNumber == var20) {
            var30 = var13.extractor;
         } else {
            var30 = null;
         }

         var34 = var42;
      } else {
         Id3Decoder var31 = new Id3Decoder();
         var33 = new ParsableByteArray(10);
         var25 = null;
         var34 = var31;
         var30 = var25;
      }

      return new HlsMediaChunk(
         var0,
         var28,
         var27,
         var2,
         var22,
         var37,
         var36,
         var21,
         var7,
         var8,
         var9,
         var10,
         var23,
         var23 + var3,
         var6.mediaSequence,
         var6.partIndex,
         var6.isPreload ^ true,
         var20,
         var26.hasGapTag,
         var11,
         var12.getAdjuster(var20),
         var26.drmInitData,
         var30,
         var34,
         var33,
         var16,
         var17
      );
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @RequiresNonNull({"output"})
   private void feedDataToExtractor(DataSource var1, DataSpec var2, boolean var3, boolean var4) throws IOException {
      boolean var6 = false;
      boolean var5 = false;
      DataSpec var11;
      if (var3) {
         if (this.nextLoadPosition != 0) {
            var5 = true;
         }

         var11 = var2;
      } else {
         var11 = var2.subrange((long)this.nextLoadPosition);
         var5 = var6;
      }

      label588: {
         Throwable var10000;
         label592: {
            try {
               var115 = this.prepareExtraction(var1, var11, var4);
            } catch (Throwable var112) {
               var10000 = var112;
               boolean var10001 = false;
               break label592;
            }

            if (var5) {
               try {
                  var115.skipFully(this.nextLoadPosition);
               } catch (Throwable var108) {
                  var10000 = var108;
                  boolean var118 = false;
                  break label592;
               }
            }

            long var7;
            long var9;
            label582: {
               do {
                  label594: {
                     EOFException var12;
                     try {
                        try {
                           if (this.loadCanceled) {
                              break;
                           }

                           var3 = this.extractor.read(var115);
                           continue;
                        } catch (EOFException var109) {
                           var12 = var109;
                        }
                     } catch (Throwable var110) {
                        var10000 = var110;
                        boolean var119 = false;
                        break label594;
                     }

                     label595: {
                        try {
                           if ((this.trackFormat.roleFlags & 16384) == 0) {
                              break label595;
                           }

                           this.extractor.onTruncatedSegmentParsed();
                        } catch (Throwable var111) {
                           var10000 = var111;
                           boolean var120 = false;
                           break label594;
                        }

                        try {
                           var9 = var115.getPosition();
                           var7 = var2.position;
                           break label582;
                        } catch (Throwable var106) {
                           var10000 = var106;
                           boolean var121 = false;
                           break label592;
                        }
                     }

                     label552:
                     try {
                        throw var12;
                     } catch (Throwable var104) {
                        var10000 = var104;
                        boolean var122 = false;
                        break label552;
                     }
                  }

                  Throwable var116 = var10000;

                  try {
                     this.nextLoadPosition = (int)(var115.getPosition() - var2.position);
                     throw var116;
                  } catch (Throwable var103) {
                     var10000 = var103;
                     boolean var123 = false;
                     break label592;
                  }
               } while (var3);

               try {
                  var9 = var115.getPosition();
                  var7 = var2.position;
               } catch (Throwable var107) {
                  var10000 = var107;
                  boolean var124 = false;
                  break label592;
               }
            }

            label554:
            try {
               this.nextLoadPosition = (int)(var9 - var7);
               break label588;
            } catch (Throwable var105) {
               var10000 = var105;
               boolean var125 = false;
               break label554;
            }
         }

         Throwable var113 = var10000;
         DataSourceUtil.closeQuietly(var1);
         throw var113;
      }

      DataSourceUtil.closeQuietly(var1);
   }

   private static byte[] getEncryptionIvArray(String var0) {
      String var2 = var0;
      if (Ascii.toLowerCase(var0).startsWith("0x")) {
         var2 = var0.substring(2);
      }

      byte[] var4 = new BigInteger(var2, 16).toByteArray();
      byte[] var3 = new byte[16];
      int var1;
      if (var4.length > 16) {
         var1 = var4.length - 16;
      } else {
         var1 = 0;
      }

      System.arraycopy(var4, var1, var3, 16 - var4.length + var1, var4.length - var1);
      return var3;
   }

   private static boolean isIndependent(HlsChunkSource.SegmentBaseHolder var0, HlsMediaPlaylist var1) {
      if (!(var0.segmentBase instanceof HlsMediaPlaylist.Part)) {
         return var1.hasIndependentSegments;
      } else {
         boolean var2;
         if (((HlsMediaPlaylist.Part)var0.segmentBase).isIndependent || var0.partIndex == 0 && var1.hasIndependentSegments) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   @RequiresNonNull({"output"})
   private void loadMedia() throws IOException {
      this.feedDataToExtractor(this.dataSource, this.dataSpec, this.mediaSegmentEncrypted, true);
   }

   @RequiresNonNull({"output"})
   private void maybeLoadInitData() throws IOException {
      if (this.initDataLoadRequired) {
         Assertions.checkNotNull(this.initDataSource);
         Assertions.checkNotNull(this.initDataSpec);
         this.feedDataToExtractor(this.initDataSource, this.initDataSpec, this.initSegmentEncrypted, false);
         this.nextLoadPosition = 0;
         this.initDataLoadRequired = false;
      }
   }

   private long peekId3PrivTimestamp(ExtractorInput var1) throws IOException {
      var1.resetPeekPosition();

      try {
         this.scratchId3Data.reset(10);
         var1.peekFully(this.scratchId3Data.getData(), 0, 10);
      } catch (EOFException var5) {
         return -9223372036854775807L;
      }

      if (this.scratchId3Data.readUnsignedInt24() != 4801587) {
         return -9223372036854775807L;
      } else {
         this.scratchId3Data.skipBytes(3);
         int var3 = this.scratchId3Data.readSynchSafeInt();
         int var2 = var3 + 10;
         if (var2 > this.scratchId3Data.capacity()) {
            byte[] var4 = this.scratchId3Data.getData();
            this.scratchId3Data.reset(var2);
            System.arraycopy(var4, 0, this.scratchId3Data.getData(), 0, 10);
         }

         var1.peekFully(this.scratchId3Data.getData(), 10, var3);
         Metadata var6 = this.id3Decoder.decode(this.scratchId3Data.getData(), var3);
         if (var6 == null) {
            return -9223372036854775807L;
         } else {
            var3 = var6.length();

            for (int var7 = 0; var7 < var3; var7++) {
               Metadata.Entry var9 = var6.get(var7);
               if (var9 instanceof PrivFrame) {
                  PrivFrame var10 = (PrivFrame)var9;
                  if ("com.apple.streaming.transportStreamTimestamp".equals(var10.owner)) {
                     System.arraycopy(var10.privateData, 0, this.scratchId3Data.getData(), 0, 8);
                     this.scratchId3Data.setPosition(0);
                     this.scratchId3Data.setLimit(8);
                     return this.scratchId3Data.readLong() & 8589934591L;
                  }
               }
            }

            return -9223372036854775807L;
         }
      }
   }

   @EnsuresNonNull({"extractor"})
   @RequiresNonNull({"output"})
   private DefaultExtractorInput prepareExtraction(DataSource var1, DataSpec var2, boolean var3) throws IOException {
      long var4 = var1.open(var2);
      if (var3) {
         try {
            this.timestampAdjuster.sharedInitializeOrWait(this.isMasterTimestampSource, this.startTimeUs);
         } catch (InterruptedException var8) {
            throw new InterruptedIOException();
         }
      }

      DefaultExtractorInput var6 = new DefaultExtractorInput(var1, var2.position, var4);
      if (this.extractor == null) {
         var4 = this.peekId3PrivTimestamp(var6);
         var6.resetPeekPosition();
         HlsMediaChunkExtractor var7 = this.previousExtractor;
         HlsMediaChunkExtractor var9;
         if (var7 != null) {
            var9 = var7.recreate();
         } else {
            var9 = this.extractorFactory
               .createExtractor(var2.uri, this.trackFormat, this.muxedCaptionFormats, this.timestampAdjuster, var1.getResponseHeaders(), var6, this.playerId);
         }

         this.extractor = var9;
         if (var9.isPackedAudioExtractor()) {
            HlsSampleStreamWrapper var10 = this.output;
            if (var4 != -9223372036854775807L) {
               var4 = this.timestampAdjuster.adjustTsTimestamp(var4);
            } else {
               var4 = this.startTimeUs;
            }

            var10.setSampleOffsetUs(var4);
         } else {
            this.output.setSampleOffsetUs(0L);
         }

         this.output.onNewExtractor();
         this.extractor.init(this.output);
      }

      this.output.setDrmInitData(this.drmInitData);
      return var6;
   }

   public static boolean shouldSpliceIn(HlsMediaChunk var0, Uri var1, HlsMediaPlaylist var2, HlsChunkSource.SegmentBaseHolder var3, long var4) {
      boolean var8 = false;
      if (var0 == null) {
         return false;
      } else if (var1.equals(var0.playlistUrl) && var0.loadCompleted) {
         return false;
      } else {
         long var6 = var3.segmentBase.relativeStartTimeUs;
         if (!isIndependent(var3, var2) || var4 + var6 < var0.endTimeUs) {
            var8 = true;
         }

         return var8;
      }
   }

   @Override
   public void cancelLoad() {
      this.loadCanceled = true;
   }

   public int getFirstSampleIndex(int var1) {
      Assertions.checkState(this.shouldSpliceIn ^ true);
      return var1 >= this.sampleQueueFirstSampleIndices.size() ? 0 : (Integer)this.sampleQueueFirstSampleIndices.get(var1);
   }

   public void init(HlsSampleStreamWrapper var1, ImmutableList<Integer> var2) {
      this.output = var1;
      this.sampleQueueFirstSampleIndices = var2;
   }

   public void invalidateExtractor() {
      this.extractorInvalidated = true;
   }

   @Override
   public boolean isLoadCompleted() {
      return this.loadCompleted;
   }

   public boolean isPublished() {
      return this.isPublished;
   }

   @Override
   public void load() throws IOException {
      Assertions.checkNotNull(this.output);
      if (this.extractor == null) {
         HlsMediaChunkExtractor var1 = this.previousExtractor;
         if (var1 != null && var1.isReusable()) {
            this.extractor = this.previousExtractor;
            this.initDataLoadRequired = false;
         }
      }

      this.maybeLoadInitData();
      if (!this.loadCanceled) {
         if (!this.hasGapTag) {
            this.loadMedia();
         }

         this.loadCompleted = this.loadCanceled ^ true;
      }
   }

   public void publish() {
      this.isPublished = true;
   }
}
