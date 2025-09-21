package com.google.android.exoplayer2.text;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.IndexSeekMap;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

public class SubtitleExtractor implements Extractor {
   private static final int DEFAULT_BUFFER_SIZE = 1024;
   private static final int STATE_CREATED = 0;
   private static final int STATE_EXTRACTING = 2;
   private static final int STATE_FINISHED = 4;
   private static final int STATE_INITIALIZED = 1;
   private static final int STATE_RELEASED = 5;
   private static final int STATE_SEEKING = 3;
   private int bytesRead;
   private final CueEncoder cueEncoder;
   private ExtractorOutput extractorOutput;
   private final Format format;
   private final List<ParsableByteArray> samples;
   private long seekTimeUs;
   private int state;
   private final ParsableByteArray subtitleData;
   private final SubtitleDecoder subtitleDecoder;
   private final List<Long> timestamps;
   private TrackOutput trackOutput;

   public SubtitleExtractor(SubtitleDecoder var1, Format var2) {
      this.subtitleDecoder = var1;
      this.cueEncoder = new CueEncoder();
      this.subtitleData = new ParsableByteArray();
      this.format = var2.buildUpon().setSampleMimeType("text/x-exoplayer-cues").setCodecs(var2.sampleMimeType).build();
      this.timestamps = new ArrayList<>();
      this.samples = new ArrayList<>();
      this.state = 0;
      this.seekTimeUs = -9223372036854775807L;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void decode() throws IOException {
      label81: {
         SubtitleDecoderException var10000;
         label80: {
            SubtitleInputBuffer var3;
            try {
               var3 = this.subtitleDecoder.dequeueInputBuffer();
            } catch (InterruptedException var19) {
               boolean var27 = false;
               break label81;
            } catch (SubtitleDecoderException var20) {
               var10000 = var20;
               boolean var10001 = false;
               break label80;
            }

            label79:
            while (true) {
               if (var3 != null) {
                  int var1;
                  ByteBuffer var4;
                  byte[] var5;
                  try {
                     var3.ensureSpaceForWrite(this.bytesRead);
                     var4 = var3.data;
                     var5 = this.subtitleData.getData();
                     var1 = this.bytesRead;
                  } catch (InterruptedException var15) {
                     boolean var31 = false;
                     break label81;
                  } catch (SubtitleDecoderException var16) {
                     var10000 = var16;
                     boolean var30 = false;
                     break;
                  }

                  byte var2 = 0;

                  try {
                     var4.put(var5, 0, var1);
                     ((Buffer)var3.data).limit(this.bytesRead);
                     this.subtitleDecoder.queueInputBuffer(var3);
                     var22 = this.subtitleDecoder.dequeueOutputBuffer();
                  } catch (InterruptedException var11) {
                     boolean var33 = false;
                     break label81;
                  } catch (SubtitleDecoderException var12) {
                     var10000 = var12;
                     boolean var32 = false;
                     break;
                  }

                  while (true) {
                     var1 = var2;
                     if (var22 != null) {
                        while (true) {
                           try {
                              if (var1 >= var22.getEventTimeCount()) {
                                 break;
                              }

                              List var24 = var22.getCues(var22.getEventTime(var1));
                              byte[] var6 = this.cueEncoder.encode(var24);
                              this.timestamps.add(var22.getEventTime(var1));
                              List var26 = this.samples;
                              ParsableByteArray var25 = new ParsableByteArray(var6);
                              var26.add(var25);
                           } catch (InterruptedException var13) {
                              boolean var37 = false;
                              break label81;
                           } catch (SubtitleDecoderException var14) {
                              var10000 = var14;
                              boolean var36 = false;
                              break label79;
                           }

                           var1++;
                        }

                        try {
                           var22.release();
                           return;
                        } catch (InterruptedException var7) {
                           boolean var39 = false;
                           break label81;
                        } catch (SubtitleDecoderException var8) {
                           var10000 = var8;
                           boolean var38 = false;
                           break label79;
                        }
                     }

                     try {
                        Thread.sleep(5L);
                        var22 = this.subtitleDecoder.dequeueOutputBuffer();
                     } catch (InterruptedException var9) {
                        boolean var35 = false;
                        break label81;
                     } catch (SubtitleDecoderException var10) {
                        var10000 = var10;
                        boolean var34 = false;
                        break label79;
                     }
                  }
               }

               try {
                  Thread.sleep(5L);
                  var3 = this.subtitleDecoder.dequeueInputBuffer();
               } catch (InterruptedException var17) {
                  boolean var29 = false;
                  break label81;
               } catch (SubtitleDecoderException var18) {
                  var10000 = var18;
                  boolean var28 = false;
                  break;
               }
            }
         }

         SubtitleDecoderException var23 = var10000;
         throw ParserException.createForMalformedContainer("SubtitleDecoder failed.", var23);
      }

      Thread.currentThread().interrupt();
      throw new InterruptedIOException();
   }

   private boolean readFromInput(ExtractorInput var1) throws IOException {
      int var2 = this.subtitleData.capacity();
      int var3 = this.bytesRead;
      if (var2 == var3) {
         this.subtitleData.ensureCapacity(var3 + 1024);
      }

      var2 = var1.read(this.subtitleData.getData(), this.bytesRead, this.subtitleData.capacity() - this.bytesRead);
      if (var2 != -1) {
         this.bytesRead += var2;
      }

      long var5 = var1.getLength();
      boolean var4;
      if ((var5 == -1L || (long)this.bytesRead != var5) && var2 != -1) {
         var4 = false;
      } else {
         var4 = true;
      }

      return var4;
   }

   private boolean skipInput(ExtractorInput var1) throws IOException {
      int var2;
      if (var1.getLength() != -1L) {
         var2 = Ints.checkedCast(var1.getLength());
      } else {
         var2 = 1024;
      }

      boolean var3;
      if (var1.skip(var2) == -1) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   private void writeToOutput() {
      Assertions.checkStateNotNull(this.trackOutput);
      boolean var3;
      if (this.timestamps.size() == this.samples.size()) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkState(var3);
      long var4 = this.seekTimeUs;
      int var1;
      if (var4 == -9223372036854775807L) {
         var1 = 0;
      } else {
         var1 = Util.binarySearchFloor(this.timestamps, var4, true, true);
      }

      while (var1 < this.samples.size()) {
         ParsableByteArray var6 = this.samples.get(var1);
         var6.setPosition(0);
         int var2 = var6.getData().length;
         this.trackOutput.sampleData(var6, var2);
         this.trackOutput.sampleMetadata(this.timestamps.get(var1), 1, var2, 0, null);
         var1++;
      }
   }

   @Override
   public void init(ExtractorOutput var1) {
      boolean var2;
      if (this.state == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      this.extractorOutput = var1;
      this.trackOutput = var1.track(0, 3);
      this.extractorOutput.endTracks();
      this.extractorOutput.seekMap(new IndexSeekMap(new long[]{0L}, new long[]{0L}, -9223372036854775807L));
      this.trackOutput.format(this.format);
      this.state = 1;
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      int var3 = this.state;
      boolean var4;
      if (var3 != 0 && var3 != 5) {
         var4 = true;
      } else {
         var4 = false;
      }

      Assertions.checkState(var4);
      if (this.state == 1) {
         ParsableByteArray var5 = this.subtitleData;
         if (var1.getLength() != -1L) {
            var3 = Ints.checkedCast(var1.getLength());
         } else {
            var3 = 1024;
         }

         var5.reset(var3);
         this.bytesRead = 0;
         this.state = 2;
      }

      if (this.state == 2 && this.readFromInput(var1)) {
         this.decode();
         this.writeToOutput();
         this.state = 4;
      }

      if (this.state == 3 && this.skipInput(var1)) {
         this.writeToOutput();
         this.state = 4;
      }

      return this.state == 4 ? -1 : 0;
   }

   @Override
   public void release() {
      if (this.state != 5) {
         this.subtitleDecoder.release();
         this.state = 5;
      }
   }

   @Override
   public void seek(long var1, long var3) {
      int var5 = this.state;
      boolean var6;
      if (var5 != 0 && var5 != 5) {
         var6 = true;
      } else {
         var6 = false;
      }

      Assertions.checkState(var6);
      this.seekTimeUs = var3;
      if (this.state == 2) {
         this.state = 1;
      }

      if (this.state == 4) {
         this.state = 3;
      }
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      return true;
   }
}
