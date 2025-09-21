package com.google.android.exoplayer2.extractor.ts;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Collections;

public final class H262Reader implements ElementaryStreamReader {
   private static final double[] FRAME_RATE_VALUES = new double[]{23.976023976023978, 24.0, 25.0, 29.97002997002997, 30.0, 50.0, 59.94005994005994, 60.0};
   private static final int START_EXTENSION = 181;
   private static final int START_GROUP = 184;
   private static final int START_PICTURE = 0;
   private static final int START_SEQUENCE_HEADER = 179;
   private static final int START_USER_DATA = 178;
   private final H262Reader.CsdBuffer csdBuffer;
   private String formatId;
   private long frameDurationUs;
   private boolean hasOutputFormat;
   private TrackOutput output;
   private long pesTimeUs;
   private final boolean[] prefixFlags;
   private boolean sampleHasPicture;
   private boolean sampleIsKeyframe;
   private long samplePosition;
   private long sampleTimeUs;
   private boolean startedFirstSample;
   private long totalBytesWritten;
   private final NalUnitTargetBuffer userData;
   private final ParsableByteArray userDataParsable;
   private final UserDataReader userDataReader;

   public H262Reader() {
      this(null);
   }

   H262Reader(UserDataReader var1) {
      this.userDataReader = var1;
      this.prefixFlags = new boolean[4];
      this.csdBuffer = new H262Reader.CsdBuffer(128);
      if (var1 != null) {
         this.userData = new NalUnitTargetBuffer(178, 128);
         this.userDataParsable = new ParsableByteArray();
      } else {
         this.userData = null;
         this.userDataParsable = null;
      }

      this.pesTimeUs = -9223372036854775807L;
      this.sampleTimeUs = -9223372036854775807L;
   }

   private static Pair<Format, Long> parseCsdBuffer(H262Reader.CsdBuffer var0, String var1) {
      byte[] var14;
      float var17;
      int var22;
      int var25;
      label28: {
         var14 = Arrays.copyOf(var0.data, var0.length);
         byte var8 = var14[4];
         var25 = var14[5] & 255;
         int var7 = var14[6];
         var22 = (var8 & 255) << 4 | var25 >> 4;
         var25 = (var25 & 15) << 8 | var7 & 0xFF;
         var7 = (var14[7] & 240) >> 4;
         if (var7 != 2) {
            if (var7 != 3) {
               if (var7 != 4) {
                  var17 = 1.0F;
                  break label28;
               }

               var17 = (float)(var25 * 121);
               var7 = var22 * 100;
            } else {
               var17 = (float)(var25 * 16);
               var7 = var22 * 9;
            }
         } else {
            var17 = (float)(var25 * 4);
            var7 = var22 * 3;
         }

         var17 /= (float)var7;
      }

      Format var15 = new Format.Builder()
         .setId(var1)
         .setSampleMimeType("video/mpeg2")
         .setWidth(var22)
         .setHeight(var25)
         .setPixelWidthHeightRatio(var17)
         .setInitializationData(Collections.singletonList(var14))
         .build();
      long var12 = 0L;
      int var20 = (var14[7] & 15) - 1;
      long var10 = var12;
      if (var20 >= 0) {
         double[] var16 = FRAME_RATE_VALUES;
         var10 = var12;
         if (var20 < var16.length) {
            double var4 = var16[var20];
            var22 = var0.sequenceExtensionPosition + 9;
            var20 = (var14[var22] & 96) >> 5;
            var22 = var14[var22] & 31;
            double var2 = var4;
            if (var20 != var22) {
               var2 = var4 * (((double)var20 + 1.0) / (double)(var22 + 1));
            }

            var10 = (long)(1000000.0 / var2);
         }
      }

      return Pair.create(var15, var10);
   }

   @Override
   public void consume(ParsableByteArray var1) {
      Assertions.checkStateNotNull(this.output);
      int var2 = var1.getPosition();
      int var5 = var1.limit();
      byte[] var13 = var1.getData();
      this.totalBytesWritten = this.totalBytesWritten + (long)var1.bytesLeft();
      this.output.sampleData(var1, var1.bytesLeft());

      while (true) {
         int var7 = NalUnitUtil.findNalUnit(var13, var2, var5, this.prefixFlags);
         if (var7 == var5) {
            if (!this.hasOutputFormat) {
               this.csdBuffer.onData(var13, var2, var5);
            }

            NalUnitTargetBuffer var15 = this.userData;
            if (var15 != null) {
               var15.appendToNalUnit(var13, var2, var5);
            }

            return;
         }

         byte[] var14 = var1.getData();
         int var4 = var7 + 3;
         int var6 = var14[var4] & 255;
         int var8 = var7 - var2;
         boolean var12 = this.hasOutputFormat;
         boolean var11 = false;
         if (!var12) {
            if (var8 > 0) {
               this.csdBuffer.onData(var13, var2, var7);
            }

            int var3;
            if (var8 < 0) {
               var3 = -var8;
            } else {
               var3 = 0;
            }

            if (this.csdBuffer.onStartCode(var6, var3)) {
               Pair var23 = parseCsdBuffer(this.csdBuffer, (String)Assertions.checkNotNull(this.formatId));
               this.output.format((Format)var23.first);
               this.frameDurationUs = (Long)var23.second;
               this.hasOutputFormat = true;
            }
         }

         NalUnitTargetBuffer var24 = this.userData;
         if (var24 != null) {
            if (var8 > 0) {
               var24.appendToNalUnit(var13, var2, var7);
               var2 = 0;
            } else {
               var2 = -var8;
            }

            if (this.userData.endNalUnit(var2)) {
               var2 = NalUnitUtil.unescapeStream(this.userData.nalData, this.userData.nalLength);
               ((ParsableByteArray)Util.castNonNull(this.userDataParsable)).reset(this.userData.nalData, var2);
               ((UserDataReader)Util.castNonNull(this.userDataReader)).consume(this.sampleTimeUs, this.userDataParsable);
            }

            if (var6 == 178 && var1.getData()[var7 + 2] == 1) {
               this.userData.startNalUnit(var6);
            }
         }

         if (var6 == 0 || var6 == 179) {
            var2 = var5 - var7;
            if (this.sampleHasPicture && this.hasOutputFormat) {
               long var9 = this.sampleTimeUs;
               if (var9 != -9223372036854775807L) {
                  byte var20 = this.sampleIsKeyframe;
                  int var19 = (int)(this.totalBytesWritten - this.samplePosition);
                  this.output.sampleMetadata(var9, var20, var19 - var2, var2, null);
               }
            }

            if (!this.startedFirstSample || this.sampleHasPicture) {
               this.samplePosition = this.totalBytesWritten - (long)var2;
               long var21 = this.pesTimeUs;
               if (var21 == -9223372036854775807L) {
                  var21 = this.sampleTimeUs;
                  if (var21 != -9223372036854775807L) {
                     var21 += this.frameDurationUs;
                  } else {
                     var21 = -9223372036854775807L;
                  }
               }

               this.sampleTimeUs = var21;
               this.sampleIsKeyframe = false;
               this.pesTimeUs = -9223372036854775807L;
               this.startedFirstSample = true;
            }

            if (var6 == 0) {
               var11 = true;
            }

            this.sampleHasPicture = var11;
         } else if (var6 == 184) {
            this.sampleIsKeyframe = true;
         }

         var2 = var4;
      }
   }

   @Override
   public void createTracks(ExtractorOutput var1, TsPayloadReader.TrackIdGenerator var2) {
      var2.generateNewId();
      this.formatId = var2.getFormatId();
      this.output = var1.track(var2.getTrackId(), 2);
      UserDataReader var3 = this.userDataReader;
      if (var3 != null) {
         var3.createTracks(var1, var2);
      }
   }

   @Override
   public void packetFinished() {
   }

   @Override
   public void packetStarted(long var1, int var3) {
      this.pesTimeUs = var1;
   }

   @Override
   public void seek() {
      NalUnitUtil.clearPrefixFlags(this.prefixFlags);
      this.csdBuffer.reset();
      NalUnitTargetBuffer var1 = this.userData;
      if (var1 != null) {
         var1.reset();
      }

      this.totalBytesWritten = 0L;
      this.startedFirstSample = false;
      this.pesTimeUs = -9223372036854775807L;
      this.sampleTimeUs = -9223372036854775807L;
   }

   private static final class CsdBuffer {
      private static final byte[] START_CODE = new byte[]{0, 0, 1};
      public byte[] data;
      private boolean isFilling;
      public int length;
      public int sequenceExtensionPosition;

      public CsdBuffer(int var1) {
         this.data = new byte[var1];
      }

      public void onData(byte[] var1, int var2, int var3) {
         if (this.isFilling) {
            var3 -= var2;
            byte[] var6 = this.data;
            int var5 = var6.length;
            int var4 = this.length;
            if (var5 < var4 + var3) {
               this.data = Arrays.copyOf(var6, (var4 + var3) * 2);
            }

            System.arraycopy(var1, var2, this.data, this.length, var3);
            this.length += var3;
         }
      }

      public boolean onStartCode(int var1, int var2) {
         if (this.isFilling) {
            var2 = this.length - var2;
            this.length = var2;
            if (this.sequenceExtensionPosition != 0 || var1 != 181) {
               this.isFilling = false;
               return true;
            }

            this.sequenceExtensionPosition = var2;
         } else if (var1 == 179) {
            this.isFilling = true;
         }

         byte[] var3 = START_CODE;
         this.onData(var3, 0, var3.length);
         return false;
      }

      public void reset() {
         this.isFilling = false;
         this.length = 0;
         this.sequenceExtensionPosition = 0;
      }
   }
}
