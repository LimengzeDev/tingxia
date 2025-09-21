package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class AdtsReader implements ElementaryStreamReader {
   private static final int CRC_SIZE = 2;
   private static final int HEADER_SIZE = 5;
   private static final int ID3_HEADER_SIZE = 10;
   private static final byte[] ID3_IDENTIFIER = new byte[]{73, 68, 51};
   private static final int ID3_SIZE_OFFSET = 6;
   private static final int MATCH_STATE_FF = 512;
   private static final int MATCH_STATE_I = 768;
   private static final int MATCH_STATE_ID = 1024;
   private static final int MATCH_STATE_START = 256;
   private static final int MATCH_STATE_VALUE_SHIFT = 8;
   private static final int STATE_CHECKING_ADTS_HEADER = 1;
   private static final int STATE_FINDING_SAMPLE = 0;
   private static final int STATE_READING_ADTS_HEADER = 3;
   private static final int STATE_READING_ID3_HEADER = 2;
   private static final int STATE_READING_SAMPLE = 4;
   private static final String TAG = "AdtsReader";
   private static final int VERSION_UNSET = -1;
   private final ParsableBitArray adtsScratch = new ParsableBitArray(new byte[7]);
   private int bytesRead;
   private int currentFrameVersion;
   private TrackOutput currentOutput;
   private long currentSampleDuration;
   private final boolean exposeId3;
   private int firstFrameSampleRateIndex;
   private int firstFrameVersion;
   private String formatId;
   private boolean foundFirstFrame;
   private boolean hasCrc;
   private boolean hasOutputFormat;
   private final ParsableByteArray id3HeaderBuffer = new ParsableByteArray(Arrays.copyOf(ID3_IDENTIFIER, 10));
   private TrackOutput id3Output;
   private final String language;
   private int matchState;
   private TrackOutput output;
   private long sampleDurationUs;
   private int sampleSize;
   private int state;
   private long timeUs;

   public AdtsReader(boolean var1) {
      this(var1, null);
   }

   public AdtsReader(boolean var1, String var2) {
      this.setFindingSampleState();
      this.firstFrameVersion = -1;
      this.firstFrameSampleRateIndex = -1;
      this.sampleDurationUs = -9223372036854775807L;
      this.timeUs = -9223372036854775807L;
      this.exposeId3 = var1;
      this.language = var2;
   }

   @EnsuresNonNull({"output", "currentOutput", "id3Output"})
   private void assertTracksCreated() {
      Assertions.checkNotNull(this.output);
      Util.castNonNull(this.currentOutput);
      Util.castNonNull(this.id3Output);
   }

   private void checkAdtsHeader(ParsableByteArray var1) {
      if (var1.bytesLeft() != 0) {
         this.adtsScratch.data[0] = var1.getData()[var1.getPosition()];
         this.adtsScratch.setPosition(2);
         int var2 = this.adtsScratch.readBits(4);
         int var3 = this.firstFrameSampleRateIndex;
         if (var3 != -1 && var2 != var3) {
            this.resetSync();
         } else {
            if (!this.foundFirstFrame) {
               this.foundFirstFrame = true;
               this.firstFrameVersion = this.currentFrameVersion;
               this.firstFrameSampleRateIndex = var2;
            }

            this.setReadingAdtsHeaderState();
         }
      }
   }

   private boolean checkSyncPositionValid(ParsableByteArray var1, int var2) {
      var1.setPosition(var2 + 1);
      byte[] var8 = this.adtsScratch.data;
      boolean var6 = true;
      boolean var7 = true;
      if (!this.tryRead(var1, var8, 1)) {
         return false;
      } else {
         this.adtsScratch.setPosition(4);
         int var4 = this.adtsScratch.readBits(1);
         int var3 = this.firstFrameVersion;
         if (var3 != -1 && var4 != var3) {
            return false;
         } else {
            if (this.firstFrameSampleRateIndex != -1) {
               if (!this.tryRead(var1, this.adtsScratch.data, 1)) {
                  return true;
               }

               this.adtsScratch.setPosition(2);
               if (this.adtsScratch.readBits(4) != this.firstFrameSampleRateIndex) {
                  return false;
               }

               var1.setPosition(var2 + 2);
            }

            if (!this.tryRead(var1, this.adtsScratch.data, 4)) {
               return true;
            } else {
               this.adtsScratch.setPosition(14);
               int var5 = this.adtsScratch.readBits(13);
               if (var5 < 7) {
                  return false;
               } else {
                  var8 = var1.getData();
                  var3 = var1.limit();
                  var2 += var5;
                  if (var2 >= var3) {
                     return true;
                  } else if (var8[var2] == -1) {
                     if (++var2 == var3) {
                        return true;
                     } else {
                        if (this.isAdtsSyncBytes((byte)-1, var8[var2]) && (var8[var2] & 8) >> 3 == var4) {
                           var6 = var7;
                        } else {
                           var6 = false;
                        }

                        return var6;
                     }
                  } else if (var8[var2] != 73) {
                     return false;
                  } else {
                     var4 = var2 + 1;
                     if (var4 == var3) {
                        return true;
                     } else if (var8[var4] != 68) {
                        return false;
                     } else {
                        var2 += 2;
                        if (var2 == var3) {
                           return true;
                        } else {
                           if (var8[var2] != 51) {
                              var6 = false;
                           }

                           return var6;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private boolean continueRead(ParsableByteArray var1, byte[] var2, int var3) {
      int var4 = Math.min(var1.bytesLeft(), var3 - this.bytesRead);
      var1.readBytes(var2, this.bytesRead, var4);
      var4 = this.bytesRead + var4;
      this.bytesRead = var4;
      boolean var5;
      if (var4 == var3) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   private void findNextSample(ParsableByteArray var1) {
      byte[] var7 = var1.getData();
      int var2 = var1.getPosition();
      int var4 = var1.limit();

      while (var2 < var4) {
         int var3 = var2 + 1;
         var2 = var7[var2] & 255;
         if (this.matchState == 512 && this.isAdtsSyncBytes((byte)-1, (byte)var2) && (this.foundFirstFrame || this.checkSyncPositionValid(var1, var3 - 2))) {
            this.currentFrameVersion = (var2 & 8) >> 3;
            boolean var6 = true;
            if ((var2 & 1) != 0) {
               var6 = false;
            }

            this.hasCrc = var6;
            if (!this.foundFirstFrame) {
               this.setCheckingAdtsHeaderState();
            } else {
               this.setReadingAdtsHeaderState();
            }

            var1.setPosition(var3);
            return;
         }

         int var5 = this.matchState;
         var2 |= var5;
         if (var2 != 329) {
            if (var2 != 511) {
               if (var2 != 836) {
                  if (var2 == 1075) {
                     this.setReadingId3HeaderState();
                     var1.setPosition(var3);
                     return;
                  }

                  var2 = var3;
                  if (var5 != 256) {
                     this.matchState = 256;
                     var2 = var3 - 1;
                  }
               } else {
                  this.matchState = 1024;
                  var2 = var3;
               }
            } else {
               this.matchState = 512;
               var2 = var3;
            }
         } else {
            this.matchState = 768;
            var2 = var3;
         }
      }

      var1.setPosition(var2);
   }

   private boolean isAdtsSyncBytes(byte var1, byte var2) {
      return isAdtsSyncWord((var1 & 255) << 8 | var2 & 255);
   }

   public static boolean isAdtsSyncWord(int var0) {
      boolean var1;
      if ((var0 & 65526) == 65520) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @RequiresNonNull({"output"})
   private void parseAdtsHeader() throws ParserException {
      this.adtsScratch.setPosition(0);
      if (!this.hasOutputFormat) {
         int var2 = this.adtsScratch.readBits(2) + 1;
         int var1 = var2;
         if (var2 != 2) {
            StringBuilder var3 = new StringBuilder(61);
            var3.append("Detected audio object type: ");
            var3.append(var2);
            var3.append(", but assuming AAC LC.");
            Log.w("AdtsReader", var3.toString());
            var1 = 2;
         }

         this.adtsScratch.skipBits(5);
         var2 = this.adtsScratch.readBits(3);
         byte[] var4 = AacUtil.buildAudioSpecificConfig(var1, this.firstFrameSampleRateIndex, var2);
         AacUtil.Config var8 = AacUtil.parseAudioSpecificConfig(var4);
         Format var9 = new Format.Builder()
            .setId(this.formatId)
            .setSampleMimeType("audio/mp4a-latm")
            .setCodecs(var8.codecs)
            .setChannelCount(var8.channelCount)
            .setSampleRate(var8.sampleRateHz)
            .setInitializationData(Collections.singletonList(var4))
            .setLanguage(this.language)
            .build();
         this.sampleDurationUs = 1024000000L / (long)var9.sampleRate;
         this.output.format(var9);
         this.hasOutputFormat = true;
      } else {
         this.adtsScratch.skipBits(10);
      }

      this.adtsScratch.skipBits(4);
      int var7 = this.adtsScratch.readBits(13) - 2 - 5;
      int var5 = var7;
      if (this.hasCrc) {
         var5 = var7 - 2;
      }

      this.setReadingSampleState(this.output, this.sampleDurationUs, 0, var5);
   }

   @RequiresNonNull({"id3Output"})
   private void parseId3Header() {
      this.id3Output.sampleData(this.id3HeaderBuffer, 10);
      this.id3HeaderBuffer.setPosition(6);
      this.setReadingSampleState(this.id3Output, 0L, 10, this.id3HeaderBuffer.readSynchSafeInt() + 10);
   }

   @RequiresNonNull({"currentOutput"})
   private void readSample(ParsableByteArray var1) {
      int var2 = Math.min(var1.bytesLeft(), this.sampleSize - this.bytesRead);
      this.currentOutput.sampleData(var1, var2);
      var2 = this.bytesRead + var2;
      this.bytesRead = var2;
      int var3 = this.sampleSize;
      if (var2 == var3) {
         long var4 = this.timeUs;
         if (var4 != -9223372036854775807L) {
            this.currentOutput.sampleMetadata(var4, 1, var3, 0, null);
            this.timeUs = this.timeUs + this.currentSampleDuration;
         }

         this.setFindingSampleState();
      }
   }

   private void resetSync() {
      this.foundFirstFrame = false;
      this.setFindingSampleState();
   }

   private void setCheckingAdtsHeaderState() {
      this.state = 1;
      this.bytesRead = 0;
   }

   private void setFindingSampleState() {
      this.state = 0;
      this.bytesRead = 0;
      this.matchState = 256;
   }

   private void setReadingAdtsHeaderState() {
      this.state = 3;
      this.bytesRead = 0;
   }

   private void setReadingId3HeaderState() {
      this.state = 2;
      this.bytesRead = ID3_IDENTIFIER.length;
      this.sampleSize = 0;
      this.id3HeaderBuffer.setPosition(0);
   }

   private void setReadingSampleState(TrackOutput var1, long var2, int var4, int var5) {
      this.state = 4;
      this.bytesRead = var4;
      this.currentOutput = var1;
      this.currentSampleDuration = var2;
      this.sampleSize = var5;
   }

   private boolean tryRead(ParsableByteArray var1, byte[] var2, int var3) {
      if (var1.bytesLeft() < var3) {
         return false;
      } else {
         var1.readBytes(var2, 0, var3);
         return true;
      }
   }

   @Override
   public void consume(ParsableByteArray var1) throws ParserException {
      this.assertTracksCreated();

      while (var1.bytesLeft() > 0) {
         int var2 = this.state;
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  if (var2 != 3) {
                     if (var2 != 4) {
                        throw new IllegalStateException();
                     }

                     this.readSample(var1);
                  } else {
                     byte var3;
                     if (this.hasCrc) {
                        var3 = 7;
                     } else {
                        var3 = 5;
                     }

                     if (this.continueRead(var1, this.adtsScratch.data, var3)) {
                        this.parseAdtsHeader();
                     }
                  }
               } else if (this.continueRead(var1, this.id3HeaderBuffer.getData(), 10)) {
                  this.parseId3Header();
               }
            } else {
               this.checkAdtsHeader(var1);
            }
         } else {
            this.findNextSample(var1);
         }
      }
   }

   @Override
   public void createTracks(ExtractorOutput var1, TsPayloadReader.TrackIdGenerator var2) {
      var2.generateNewId();
      this.formatId = var2.getFormatId();
      TrackOutput var3 = var1.track(var2.getTrackId(), 1);
      this.output = var3;
      this.currentOutput = var3;
      if (this.exposeId3) {
         var2.generateNewId();
         TrackOutput var4 = var1.track(var2.getTrackId(), 5);
         this.id3Output = var4;
         var4.format(new Format.Builder().setId(var2.getFormatId()).setSampleMimeType("application/id3").build());
      } else {
         this.id3Output = new DummyTrackOutput();
      }
   }

   public long getSampleDurationUs() {
      return this.sampleDurationUs;
   }

   @Override
   public void packetFinished() {
   }

   @Override
   public void packetStarted(long var1, int var3) {
      if (var1 != -9223372036854775807L) {
         this.timeUs = var1;
      }
   }

   @Override
   public void seek() {
      this.timeUs = -9223372036854775807L;
      this.resetSync();
   }
}
