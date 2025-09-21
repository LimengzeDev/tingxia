package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class TsExtractor implements Extractor {
   private static final long AC3_FORMAT_IDENTIFIER = 1094921523L;
   private static final long AC4_FORMAT_IDENTIFIER = 1094921524L;
   private static final int BUFFER_SIZE = 9400;
   public static final int DEFAULT_TIMESTAMP_SEARCH_BYTES = 112800;
   private static final long E_AC3_FORMAT_IDENTIFIER = 1161904947L;
   public static final ExtractorsFactory FACTORY = TsExtractor$$ExternalSyntheticLambda0.INSTANCE;
   private static final long HEVC_FORMAT_IDENTIFIER = 1212503619L;
   private static final int MAX_PID_PLUS_ONE = 8192;
   public static final int MODE_HLS = 2;
   public static final int MODE_MULTI_PMT = 0;
   public static final int MODE_SINGLE_PMT = 1;
   private static final int SNIFF_TS_PACKET_COUNT = 5;
   public static final int TS_PACKET_SIZE = 188;
   private static final int TS_PAT_PID = 0;
   public static final int TS_STREAM_TYPE_AAC_ADTS = 15;
   public static final int TS_STREAM_TYPE_AAC_LATM = 17;
   public static final int TS_STREAM_TYPE_AC3 = 129;
   public static final int TS_STREAM_TYPE_AC4 = 172;
   public static final int TS_STREAM_TYPE_AIT = 257;
   public static final int TS_STREAM_TYPE_DC2_H262 = 128;
   public static final int TS_STREAM_TYPE_DTS = 138;
   public static final int TS_STREAM_TYPE_DVBSUBS = 89;
   public static final int TS_STREAM_TYPE_E_AC3 = 135;
   public static final int TS_STREAM_TYPE_H262 = 2;
   public static final int TS_STREAM_TYPE_H263 = 16;
   public static final int TS_STREAM_TYPE_H264 = 27;
   public static final int TS_STREAM_TYPE_H265 = 36;
   public static final int TS_STREAM_TYPE_HDMV_DTS = 130;
   public static final int TS_STREAM_TYPE_ID3 = 21;
   public static final int TS_STREAM_TYPE_MPA = 3;
   public static final int TS_STREAM_TYPE_MPA_LSF = 4;
   public static final int TS_STREAM_TYPE_SPLICE_INFO = 134;
   public static final int TS_SYNC_BYTE = 71;
   private int bytesSinceLastSync;
   private final SparseIntArray continuityCounters;
   private final TsDurationReader durationReader;
   private boolean hasOutputSeekMap;
   private TsPayloadReader id3Reader;
   private final int mode;
   private ExtractorOutput output;
   private final TsPayloadReader.Factory payloadReaderFactory;
   private int pcrPid;
   private boolean pendingSeekToStart;
   private int remainingPmts;
   private final List<TimestampAdjuster> timestampAdjusters;
   private final int timestampSearchBytes;
   private final SparseBooleanArray trackIds;
   private final SparseBooleanArray trackPids;
   private boolean tracksEnded;
   private TsBinarySearchSeeker tsBinarySearchSeeker;
   private final ParsableByteArray tsPacketBuffer;
   private final SparseArray<TsPayloadReader> tsPayloadReaders;

   public TsExtractor() {
      this(0);
   }

   public TsExtractor(int var1) {
      this(1, var1, 112800);
   }

   public TsExtractor(int var1, int var2, int var3) {
      this(var1, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory(var2), var3);
   }

   public TsExtractor(int var1, TimestampAdjuster var2, TsPayloadReader.Factory var3) {
      this(var1, var2, var3, 112800);
   }

   public TsExtractor(int var1, TimestampAdjuster var2, TsPayloadReader.Factory var3, int var4) {
      this.payloadReaderFactory = (TsPayloadReader.Factory)Assertions.checkNotNull(var3);
      this.timestampSearchBytes = var4;
      this.mode = var1;
      if (var1 != 1 && var1 != 2) {
         ArrayList var5 = new ArrayList();
         this.timestampAdjusters = var5;
         var5.add(var2);
      } else {
         this.timestampAdjusters = Collections.singletonList(var2);
      }

      this.tsPacketBuffer = new ParsableByteArray(new byte[9400], 0);
      this.trackIds = new SparseBooleanArray();
      this.trackPids = new SparseBooleanArray();
      this.tsPayloadReaders = new SparseArray();
      this.continuityCounters = new SparseIntArray();
      this.durationReader = new TsDurationReader(var4);
      this.output = ExtractorOutput.PLACEHOLDER;
      this.pcrPid = -1;
      this.resetPayloadReaders();
   }

   private boolean fillBufferWithAtLeastOnePacket(ExtractorInput var1) throws IOException {
      byte[] var4 = this.tsPacketBuffer.getData();
      if (9400 - this.tsPacketBuffer.getPosition() < 188) {
         int var2 = this.tsPacketBuffer.bytesLeft();
         if (var2 > 0) {
            System.arraycopy(var4, this.tsPacketBuffer.getPosition(), var4, 0, var2);
         }

         this.tsPacketBuffer.reset(var4, var2);
      }

      while (this.tsPacketBuffer.bytesLeft() < 188) {
         int var3 = this.tsPacketBuffer.limit();
         int var5 = var1.read(var4, var3, 9400 - var3);
         if (var5 == -1) {
            return false;
         }

         this.tsPacketBuffer.setLimit(var3 + var5);
      }

      return true;
   }

   private int findEndOfFirstTsPacketInBuffer() throws ParserException {
      int var4 = this.tsPacketBuffer.getPosition();
      int var3 = this.tsPacketBuffer.limit();
      int var2 = TsUtil.findSyncBytePosition(this.tsPacketBuffer.getData(), var4, var3);
      this.tsPacketBuffer.setPosition(var2);
      int var1 = var2 + 188;
      if (var1 > var3) {
         var2 = this.bytesSinceLastSync + (var2 - var4);
         this.bytesSinceLastSync = var2;
         if (this.mode == 2 && var2 > 376) {
            throw ParserException.createForMalformedContainer("Cannot find sync byte. Most likely not a Transport Stream.", null);
         }
      } else {
         this.bytesSinceLastSync = 0;
      }

      return var1;
   }

   private void maybeOutputSeekMap(long var1) {
      if (!this.hasOutputSeekMap) {
         this.hasOutputSeekMap = true;
         if (this.durationReader.getDurationUs() != -9223372036854775807L) {
            TsBinarySearchSeeker var3 = new TsBinarySearchSeeker(
               this.durationReader.getPcrTimestampAdjuster(), this.durationReader.getDurationUs(), var1, this.pcrPid, this.timestampSearchBytes
            );
            this.tsBinarySearchSeeker = var3;
            this.output.seekMap(var3.getSeekMap());
         } else {
            this.output.seekMap(new SeekMap.Unseekable(this.durationReader.getDurationUs()));
         }
      }
   }

   private void resetPayloadReaders() {
      this.trackIds.clear();
      this.tsPayloadReaders.clear();
      SparseArray var3 = this.payloadReaderFactory.createInitialPayloadReaders();
      int var2 = var3.size();

      for (int var1 = 0; var1 < var2; var1++) {
         this.tsPayloadReaders.put(var3.keyAt(var1), (TsPayloadReader)var3.valueAt(var1));
      }

      this.tsPayloadReaders.put(0, new SectionReader(new TsExtractor.PatReader(this)));
      this.id3Reader = null;
   }

   private boolean shouldConsumePacketPayload(int var1) {
      int var2 = this.mode;
      boolean var3 = false;
      if (var2 == 2 || this.tracksEnded || !this.trackPids.get(var1, false)) {
         var3 = true;
      }

      return var3;
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.output = var1;
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      long var11 = var1.getLength();
      if (this.tracksEnded) {
         boolean var3;
         if (var11 != -1L && this.mode != 2) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (var3 && !this.durationReader.isDurationReadFinished()) {
            return this.durationReader.readDuration(var1, var2, this.pcrPid);
         }

         this.maybeOutputSeekMap(var11);
         if (this.pendingSeekToStart) {
            this.pendingSeekToStart = false;
            this.seek(0L, 0L);
            if (var1.getPosition() != 0L) {
               var2.position = 0L;
               return 1;
            }
         }

         TsBinarySearchSeeker var13 = this.tsBinarySearchSeeker;
         if (var13 != null && var13.isSeeking()) {
            return this.tsBinarySearchSeeker.handlePendingSeek(var1, var2);
         }
      }

      if (!this.fillBufferWithAtLeastOnePacket(var1)) {
         return -1;
      } else {
         int var7 = this.findEndOfFirstTsPacketInBuffer();
         int var6 = this.tsPacketBuffer.limit();
         if (var7 > var6) {
            return 0;
         } else {
            int var9 = this.tsPacketBuffer.readInt();
            if ((8388608 & var9) != 0) {
               this.tsPacketBuffer.setPosition(var7);
               return 0;
            } else {
               byte var15;
               if ((4194304 & var9) != 0) {
                  var15 = 1;
               } else {
                  var15 = 0;
               }

               int var5 = var15 | 0;
               int var8 = (2096896 & var9) >> 8;
               boolean var16;
               if ((var9 & 32) != 0) {
                  var16 = 1;
               } else {
                  var16 = 0;
               }

               boolean var4;
               if ((var9 & 16) != 0) {
                  var4 = 1;
               } else {
                  var4 = 0;
               }

               TsPayloadReader var14;
               if (var4) {
                  var14 = (TsPayloadReader)this.tsPayloadReaders.get(var8);
               } else {
                  var14 = null;
               }

               if (var14 == null) {
                  this.tsPacketBuffer.setPosition(var7);
                  return 0;
               } else {
                  if (this.mode != 2) {
                     var4 = var9 & 15;
                     var9 = this.continuityCounters.get(var8, var4 - 1);
                     this.continuityCounters.put(var8, var4);
                     if (var9 == var4) {
                        this.tsPacketBuffer.setPosition(var7);
                        return 0;
                     }

                     if (var4 != (var9 + 1 & 15)) {
                        var14.seek();
                     }
                  }

                  var4 = var5;
                  if (var16) {
                     var9 = this.tsPacketBuffer.readUnsignedByte();
                     if ((this.tsPacketBuffer.readUnsignedByte() & 64) != 0) {
                        var16 = 2;
                     } else {
                        var16 = 0;
                     }

                     var4 = var5 | var16;
                     this.tsPacketBuffer.skipBytes(var9 - 1);
                  }

                  boolean var10 = this.tracksEnded;
                  if (this.shouldConsumePacketPayload(var8)) {
                     this.tsPacketBuffer.setLimit(var7);
                     var14.consume(this.tsPacketBuffer, var4);
                     this.tsPacketBuffer.setLimit(var6);
                  }

                  if (this.mode != 2 && !var10 && this.tracksEnded && var11 != -1L) {
                     this.pendingSeekToStart = true;
                  }

                  this.tsPacketBuffer.setPosition(var7);
                  return 0;
               }
            }
         }
      }
   }

   @Override
   public void release() {
   }

   @Override
   public void seek(long var1, long var3) {
      boolean var9;
      if (this.mode != 2) {
         var9 = true;
      } else {
         var9 = false;
      }

      Assertions.checkState(var9);
      int var8 = this.timestampAdjusters.size();

      for (int var7 = 0; var7 < var8; var7++) {
         TimestampAdjuster var10 = this.timestampAdjusters.get(var7);
         boolean var6;
         if (var10.getTimestampOffsetUs() == -9223372036854775807L) {
            var6 = true;
         } else {
            var6 = false;
         }

         boolean var5 = var6;
         if (!var6) {
            var1 = var10.getFirstSampleTimestampUs();
            if (var1 != -9223372036854775807L && var1 != 0L && var1 != var3) {
               var5 = true;
            } else {
               var5 = false;
            }
         }

         if (var5) {
            var10.reset(var3);
         }
      }

      if (var3 != 0L) {
         TsBinarySearchSeeker var13 = this.tsBinarySearchSeeker;
         if (var13 != null) {
            var13.setSeekTargetUs(var3);
         }
      }

      this.tsPacketBuffer.reset(0);
      this.continuityCounters.clear();

      for (int var12 = 0; var12 < this.tsPayloadReaders.size(); var12++) {
         ((TsPayloadReader)this.tsPayloadReaders.valueAt(var12)).seek();
      }

      this.bytesSinceLastSync = 0;
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      byte[] var4 = this.tsPacketBuffer.getData();
      var1.peekFully(var4, 0, 940);

      for (int var2 = 0; var2 < 188; var2++) {
         int var3 = 0;

         while (true) {
            if (var3 >= 5) {
               var5 = true;
               break;
            }

            if (var4[var3 * 188 + var2] != 71) {
               var5 = false;
               break;
            }

            var3++;
         }

         if (var5) {
            var1.skipFully(var2);
            return true;
         }
      }

      return false;
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Mode {
   }

   private class PatReader implements SectionPayloadReader {
      private final ParsableBitArray patScratch;
      final TsExtractor this$0;

      public PatReader(TsExtractor var1) {
         this.this$0 = var1;
         this.patScratch = new ParsableBitArray(new byte[4]);
      }

      @Override
      public void consume(ParsableByteArray var1) {
         if (var1.readUnsignedByte() == 0) {
            if ((var1.readUnsignedByte() & 128) != 0) {
               var1.skipBytes(6);
               int var3 = var1.bytesLeft() / 4;

               for (int var2 = 0; var2 < var3; var2++) {
                  var1.readBytes(this.patScratch, 4);
                  int var4 = this.patScratch.readBits(16);
                  this.patScratch.skipBits(3);
                  if (var4 == 0) {
                     this.patScratch.skipBits(13);
                  } else {
                     var4 = this.patScratch.readBits(13);
                     if (this.this$0.tsPayloadReaders.get(var4) == null) {
                        this.this$0.tsPayloadReaders.put(var4, new SectionReader(this.this$0.new PmtReader(this.this$0, var4)));
                        this.this$0.remainingPmts++;
                     }
                  }
               }

               if (this.this$0.mode != 2) {
                  this.this$0.tsPayloadReaders.remove(0);
               }
            }
         }
      }

      @Override
      public void init(TimestampAdjuster var1, ExtractorOutput var2, TsPayloadReader.TrackIdGenerator var3) {
      }
   }

   private class PmtReader implements SectionPayloadReader {
      private static final int TS_PMT_DESC_AC3 = 106;
      private static final int TS_PMT_DESC_AIT = 111;
      private static final int TS_PMT_DESC_DTS = 123;
      private static final int TS_PMT_DESC_DVBSUBS = 89;
      private static final int TS_PMT_DESC_DVB_EXT = 127;
      private static final int TS_PMT_DESC_DVB_EXT_AC4 = 21;
      private static final int TS_PMT_DESC_EAC3 = 122;
      private static final int TS_PMT_DESC_ISO639_LANG = 10;
      private static final int TS_PMT_DESC_REGISTRATION = 5;
      private final int pid;
      private final ParsableBitArray pmtScratch;
      final TsExtractor this$0;
      private final SparseIntArray trackIdToPidScratch;
      private final SparseArray<TsPayloadReader> trackIdToReaderScratch;

      public PmtReader(TsExtractor var1, int var2) {
         this.this$0 = var1;
         this.pmtScratch = new ParsableBitArray(new byte[5]);
         this.trackIdToReaderScratch = new SparseArray();
         this.trackIdToPidScratch = new SparseIntArray();
         this.pid = var2;
      }

      private TsPayloadReader.EsInfo readEsInfo(ParsableByteArray var1, int var2) {
         int var3 = var1.getPosition();
         int var4 = var2 + var3;
         String var9 = null;
         ArrayList var10 = null;
         int var13 = -1;

         while (var1.getPosition() < var4) {
            int var6 = var1.readUnsignedByte();
            int var5 = var1.readUnsignedByte();
            var5 = var1.getPosition() + var5;
            if (var5 > var4) {
               break;
            }

            String var11;
            ArrayList var12;
            label68: {
               label67: {
                  label66: {
                     if (var6 == 5) {
                        long var7 = var1.readUnsignedInt();
                        if (var7 == 1094921523L) {
                           break label66;
                        }

                        if (var7 != 1161904947L) {
                           if (var7 != 1094921524L) {
                              var11 = var9;
                              var12 = var10;
                              if (var7 == 1212503619L) {
                                 var13 = 36;
                                 var11 = var9;
                                 var12 = var10;
                              }
                              break label68;
                           }
                           break label67;
                        }
                     } else {
                        if (var6 == 106) {
                           break label66;
                        }

                        if (var6 != 122) {
                           if (var6 != 127) {
                              if (var6 == 123) {
                                 var13 = 138;
                                 var11 = var9;
                                 var12 = var10;
                              } else if (var6 == 10) {
                                 var11 = var1.readString(3).trim();
                                 var12 = var10;
                              } else if (var6 == 89) {
                                 var12 = new ArrayList();

                                 while (var1.getPosition() < var5) {
                                    String var16 = var1.readString(3).trim();
                                    var13 = var1.readUnsignedByte();
                                    byte[] var17 = new byte[4];
                                    var1.readBytes(var17, 0, 4);
                                    var12.add(new TsPayloadReader.DvbSubtitleInfo(var16, var13, var17));
                                 }

                                 var13 = 89;
                                 var11 = var9;
                              } else {
                                 var11 = var9;
                                 var12 = var10;
                                 if (var6 == 111) {
                                    var13 = 257;
                                    var12 = var10;
                                    var11 = var9;
                                 }
                              }
                              break label68;
                           }

                           var11 = var9;
                           var12 = var10;
                           if (var1.readUnsignedByte() != 21) {
                              break label68;
                           }
                           break label67;
                        }
                     }

                     var13 = 135;
                     var11 = var9;
                     var12 = var10;
                     break label68;
                  }

                  var13 = 129;
                  var11 = var9;
                  var12 = var10;
                  break label68;
               }

               var13 = 172;
               var11 = var9;
               var12 = var10;
            }

            var1.skipBytes(var5 - var1.getPosition());
            var9 = var11;
            var10 = var12;
         }

         var1.setPosition(var4);
         return new TsPayloadReader.EsInfo(var13, var9, var10, Arrays.copyOfRange(var1.getData(), var3, var4));
      }

      @Override
      public void consume(ParsableByteArray var1) {
         if (var1.readUnsignedByte() == 2) {
            TimestampAdjuster var8;
            if (this.this$0.mode != 1 && this.this$0.mode != 2 && this.this$0.remainingPmts != 1) {
               var8 = new TimestampAdjuster(this.this$0.timestampAdjusters.get(0).getFirstSampleTimestampUs());
               this.this$0.timestampAdjusters.add(var8);
            } else {
               var8 = this.this$0.timestampAdjusters.get(0);
            }

            if ((var1.readUnsignedByte() & 128) != 0) {
               var1.skipBytes(1);
               int var6 = var1.readUnsignedShort();
               var1.skipBytes(3);
               var1.readBytes(this.pmtScratch, 2);
               this.pmtScratch.skipBits(3);
               this.this$0.pcrPid = this.pmtScratch.readBits(13);
               var1.readBytes(this.pmtScratch, 2);
               this.pmtScratch.skipBits(4);
               var1.skipBytes(this.pmtScratch.readBits(12));
               if (this.this$0.mode == 2 && this.this$0.id3Reader == null) {
                  TsPayloadReader.EsInfo var10 = new TsPayloadReader.EsInfo(21, null, null, Util.EMPTY_BYTE_ARRAY);
                  TsExtractor var9 = this.this$0;
                  var9.id3Reader = var9.payloadReaderFactory.createPayloadReader(21, var10);
                  if (this.this$0.id3Reader != null) {
                     this.this$0.id3Reader.init(var8, this.this$0.output, new TsPayloadReader.TrackIdGenerator(var6, 21, 8192));
                  }
               }

               this.trackIdToReaderScratch.clear();
               this.trackIdToPidScratch.clear();
               int var3 = var1.bytesLeft();

               while (var3 > 0) {
                  int var2;
                  int var4;
                  int var7;
                  TsPayloadReader.EsInfo var20;
                  label91: {
                     var1.readBytes(this.pmtScratch, 5);
                     int var5 = this.pmtScratch.readBits(8);
                     this.pmtScratch.skipBits(3);
                     var4 = this.pmtScratch.readBits(13);
                     this.pmtScratch.skipBits(4);
                     var7 = this.pmtScratch.readBits(12);
                     var20 = this.readEsInfo(var1, var7);
                     if (var5 != 6) {
                        var2 = var5;
                        if (var5 != 5) {
                           break label91;
                        }
                     }

                     var2 = var20.streamType;
                  }

                  int var18 = var3 - (var7 + 5);
                  if (this.this$0.mode == 2) {
                     var3 = var2;
                  } else {
                     var3 = var4;
                  }

                  if (!this.this$0.trackIds.get(var3)) {
                     TsPayloadReader var21;
                     if (this.this$0.mode == 2 && var2 == 21) {
                        var21 = this.this$0.id3Reader;
                     } else {
                        var21 = this.this$0.payloadReaderFactory.createPayloadReader(var2, var20);
                     }

                     if (this.this$0.mode != 2 || var4 < this.trackIdToPidScratch.get(var3, 8192)) {
                        this.trackIdToPidScratch.put(var3, var4);
                        this.trackIdToReaderScratch.put(var3, var21);
                     }
                  }

                  var3 = var18;
               }

               var3 = this.trackIdToPidScratch.size();

               for (int var13 = 0; var13 < var3; var13++) {
                  int var17 = this.trackIdToPidScratch.keyAt(var13);
                  int var19 = this.trackIdToPidScratch.valueAt(var13);
                  this.this$0.trackIds.put(var17, true);
                  this.this$0.trackPids.put(var19, true);
                  TsPayloadReader var11 = (TsPayloadReader)this.trackIdToReaderScratch.valueAt(var13);
                  if (var11 != null) {
                     if (var11 != this.this$0.id3Reader) {
                        var11.init(var8, this.this$0.output, new TsPayloadReader.TrackIdGenerator(var6, var17, 8192));
                     }

                     this.this$0.tsPayloadReaders.put(var19, var11);
                  }
               }

               if (this.this$0.mode == 2) {
                  if (!this.this$0.tracksEnded) {
                     this.this$0.output.endTracks();
                     this.this$0.remainingPmts = 0;
                     this.this$0.tracksEnded = true;
                  }
               } else {
                  this.this$0.tsPayloadReaders.remove(this.pid);
                  TsExtractor var12 = this.this$0;
                  int var14;
                  if (var12.mode == 1) {
                     var14 = 0;
                  } else {
                     var14 = this.this$0.remainingPmts - 1;
                  }

                  var12.remainingPmts = var14;
                  if (this.this$0.remainingPmts == 0) {
                     this.this$0.output.endTracks();
                     this.this$0.tracksEnded = true;
                  }
               }
            }
         }
      }

      @Override
      public void init(TimestampAdjuster var1, ExtractorOutput var2, TsPayloadReader.TrackIdGenerator var3) {
      }
   }
}
