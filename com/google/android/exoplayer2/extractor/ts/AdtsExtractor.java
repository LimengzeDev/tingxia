package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ConstantBitrateSeekMap;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.EOFException;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class AdtsExtractor implements Extractor {
   public static final ExtractorsFactory FACTORY = AdtsExtractor$$ExternalSyntheticLambda0.INSTANCE;
   public static final int FLAG_ENABLE_CONSTANT_BITRATE_SEEKING = 1;
   public static final int FLAG_ENABLE_CONSTANT_BITRATE_SEEKING_ALWAYS = 2;
   private static final int MAX_PACKET_SIZE = 2048;
   private static final int MAX_SNIFF_BYTES = 8192;
   private static final int NUM_FRAMES_FOR_AVERAGE_FRAME_SIZE = 1000;
   private int averageFrameSize;
   private ExtractorOutput extractorOutput;
   private long firstFramePosition;
   private long firstSampleTimestampUs;
   private final int flags;
   private boolean hasCalculatedAverageFrameSize;
   private boolean hasOutputSeekMap;
   private final ParsableByteArray packetBuffer;
   private final AdtsReader reader;
   private final ParsableByteArray scratch;
   private final ParsableBitArray scratchBits;
   private boolean startedPacket;

   public AdtsExtractor() {
      this(0);
   }

   public AdtsExtractor(int var1) {
      int var2 = var1;
      if ((var1 & 2) != 0) {
         var2 = var1 | 1;
      }

      this.flags = var2;
      this.reader = new AdtsReader(true);
      this.packetBuffer = new ParsableByteArray(2048);
      this.averageFrameSize = -1;
      this.firstFramePosition = -1L;
      ParsableByteArray var3 = new ParsableByteArray(10);
      this.scratch = var3;
      this.scratchBits = new ParsableBitArray(var3.getData());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void calculateAverageFrameSize(ExtractorInput var1) throws IOException {
      if (!this.hasCalculatedAverageFrameSize) {
         this.averageFrameSize = -1;
         var1.resetPeekPosition();
         long var9 = var1.getPosition();
         long var7 = 0L;
         if (var9 == 0L) {
            this.peekId3Header(var1);
         }

         byte var5 = 0;
         int var2 = 0;

         while (true) {
            int var3 = var2;
            var9 = var7;
            int var4 = var2;
            long var11 = var7;

            label110: {
               label109: {
                  label108: {
                     label107: {
                        label117: {
                           try {
                              if (!var1.peekFully(this.scratch.getData(), 0, 2, true)) {
                                 break label108;
                              }
                           } catch (EOFException var22) {
                              boolean var10001 = false;
                              break label117;
                           }

                           var4 = var2;
                           var11 = var7;

                           try {
                              this.scratch.setPosition(0);
                           } catch (EOFException var21) {
                              boolean var25 = false;
                              break label117;
                           }

                           var4 = var2;
                           var11 = var7;

                           try {
                              if (!AdtsReader.isAdtsSyncWord(this.scratch.readUnsignedShort())) {
                                 break label109;
                              }
                           } catch (EOFException var20) {
                              boolean var26 = false;
                              break label117;
                           }

                           var4 = var2;
                           var11 = var7;

                           try {
                              if (!var1.peekFully(this.scratch.getData(), 0, 4, true)) {
                                 break label107;
                              }
                           } catch (EOFException var19) {
                              boolean var27 = false;
                              break label117;
                           }

                           var4 = var2;
                           var11 = var7;

                           try {
                              this.scratchBits.setPosition(14);
                           } catch (EOFException var18) {
                              boolean var28 = false;
                              break label117;
                           }

                           var4 = var2;
                           var11 = var7;

                           int var6;
                           try {
                              var6 = this.scratchBits.readBits(13);
                           } catch (EOFException var17) {
                              boolean var29 = false;
                              break label117;
                           }

                           if (var6 > 6) {
                              var9 = var7 + (long)var6;
                              var3 = var2 + 1;
                              if (var3 == 1000) {
                                 break label108;
                              }

                              var2 = var3;
                              var7 = var9;
                              var4 = var3;
                              var11 = var9;

                              try {
                                 if (var1.advancePeekPosition(var6 - 6, true)) {
                                    continue;
                                 }
                                 break label108;
                              } catch (EOFException var16) {
                                 boolean var30 = false;
                              }
                           } else {
                              label119: {
                                 var4 = var2;
                                 var11 = var7;

                                 try {
                                    this.hasCalculatedAverageFrameSize = true;
                                 } catch (EOFException var15) {
                                    boolean var31 = false;
                                    break label119;
                                 }

                                 var4 = var2;
                                 var11 = var7;

                                 try {
                                    throw ParserException.createForMalformedContainer("Malformed ADTS stream", null);
                                 } catch (EOFException var14) {
                                    boolean var32 = false;
                                 }
                              }
                           }
                        }

                        var3 = var4;
                        var9 = var11;
                        break label108;
                     }

                     var3 = var2;
                     var9 = var7;
                  }

                  var2 = var3;
                  var7 = var9;
                  break label110;
               }

               var2 = var5;
            }

            var1.resetPeekPosition();
            if (var2 > 0) {
               this.averageFrameSize = (int)(var7 / (long)var2);
            } else {
               this.averageFrameSize = -1;
            }

            this.hasCalculatedAverageFrameSize = true;
            return;
         }
      }
   }

   private static int getBitrateFromFrameSize(int var0, long var1) {
      return (int)((long)(var0 * 8) * 1000000L / var1);
   }

   private SeekMap getConstantBitrateSeekMap(long var1, boolean var3) {
      int var4 = getBitrateFromFrameSize(this.averageFrameSize, this.reader.getSampleDurationUs());
      return new ConstantBitrateSeekMap(var1, this.firstFramePosition, var4, this.averageFrameSize, var3);
   }

   @RequiresNonNull({"extractorOutput"})
   private void maybeOutputSeekMap(long var1, boolean var3) {
      if (!this.hasOutputSeekMap) {
         int var4 = this.flags;
         boolean var5 = false;
         boolean var8;
         if ((var4 & 1) != 0 && this.averageFrameSize > 0) {
            var8 = true;
         } else {
            var8 = false;
         }

         if (!var8 || this.reader.getSampleDurationUs() != -9223372036854775807L || var3) {
            if (var8 && this.reader.getSampleDurationUs() != -9223372036854775807L) {
               ExtractorOutput var6 = this.extractorOutput;
               var3 = var5;
               if ((this.flags & 2) != 0) {
                  var3 = true;
               }

               var6.seekMap(this.getConstantBitrateSeekMap(var1, var3));
            } else {
               this.extractorOutput.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
            }

            this.hasOutputSeekMap = true;
         }
      }
   }

   private int peekId3Header(ExtractorInput var1) throws IOException {
      int var2 = 0;

      while (true) {
         var1.peekFully(this.scratch.getData(), 0, 10);
         this.scratch.setPosition(0);
         if (this.scratch.readUnsignedInt24() != 4801587) {
            var1.resetPeekPosition();
            var1.advancePeekPosition(var2);
            if (this.firstFramePosition == -1L) {
               this.firstFramePosition = (long)var2;
            }

            return var2;
         }

         this.scratch.skipBytes(3);
         int var3 = this.scratch.readSynchSafeInt();
         var2 += var3 + 10;
         var1.advancePeekPosition(var3);
      }
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.extractorOutput = var1;
      this.reader.createTracks(var1, new TsPayloadReader.TrackIdGenerator(0, 1));
      var1.endTracks();
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      Assertions.checkStateNotNull(this.extractorOutput);
      long var5 = var1.getLength();
      int var3 = this.flags;
      boolean var7;
      if ((var3 & 2) != 0 || (var3 & 1) != 0 && var5 != -1L) {
         var7 = 1;
      } else {
         var7 = 0;
      }

      if (var7) {
         this.calculateAverageFrameSize(var1);
      }

      var7 = var1.read(this.packetBuffer.getData(), 0, 2048);
      boolean var4;
      if (var7 == -1) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.maybeOutputSeekMap(var5, var4);
      if (var4) {
         return -1;
      } else {
         this.packetBuffer.setPosition(0);
         this.packetBuffer.setLimit(var7);
         if (!this.startedPacket) {
            this.reader.packetStarted(this.firstSampleTimestampUs, 4);
            this.startedPacket = true;
         }

         this.reader.consume(this.packetBuffer);
         return 0;
      }
   }

   @Override
   public void release() {
   }

   @Override
   public void seek(long var1, long var3) {
      this.startedPacket = false;
      this.reader.seek();
      this.firstSampleTimestampUs = var3;
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      int var6 = this.peekId3Header(var1);
      int var3 = var6;
      int var5 = 0;
      int var2 = 0;

      int var9;
      do {
         label24: {
            var1.peekFully(this.scratch.getData(), 0, 2);
            this.scratch.setPosition(0);
            if (!AdtsReader.isAdtsSyncWord(this.scratch.readUnsignedShort())) {
               var2 = var3 + 1;
               var1.resetPeekPosition();
               var1.advancePeekPosition(var2);
            } else {
               if (++var5 >= 4 && var2 > 188) {
                  return true;
               }

               var1.peekFully(this.scratch.getData(), 0, 4);
               this.scratchBits.setPosition(14);
               var9 = this.scratchBits.readBits(13);
               if (var9 > 6) {
                  var1.advancePeekPosition(var9 - 6);
                  var2 += var9;
                  var9 = var3;
                  var3 = var5;
                  break label24;
               }

               var2 = var3 + 1;
               var1.resetPeekPosition();
               var1.advancePeekPosition(var2);
            }

            var3 = 0;
            byte var11 = 0;
            var9 = var2;
            var2 = var11;
         }

         var5 = var3;
         var3 = var9;
      } while (var9 - var6 < 8192);

      return false;
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Flags {
   }
}
