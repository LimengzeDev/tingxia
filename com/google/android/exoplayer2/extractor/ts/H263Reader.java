package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Collections;

public final class H263Reader implements ElementaryStreamReader {
   private static final float[] PIXEL_WIDTH_HEIGHT_RATIO_BY_ASPECT_RATIO_INFO = new float[]{1.0F, 1.0F, 1.0909091F, 0.90909094F, 1.4545455F, 1.2121212F, 1.0F};
   private static final int START_CODE_VALUE_GROUP_OF_VOP = 179;
   private static final int START_CODE_VALUE_MAX_VIDEO_OBJECT = 31;
   private static final int START_CODE_VALUE_UNSET = -1;
   private static final int START_CODE_VALUE_USER_DATA = 178;
   private static final int START_CODE_VALUE_VISUAL_OBJECT = 181;
   private static final int START_CODE_VALUE_VISUAL_OBJECT_SEQUENCE = 176;
   private static final int START_CODE_VALUE_VOP = 182;
   private static final String TAG = "H263Reader";
   private static final int VIDEO_OBJECT_LAYER_SHAPE_RECTANGULAR = 0;
   private final H263Reader.CsdBuffer csdBuffer;
   private String formatId;
   private boolean hasOutputFormat;
   private TrackOutput output;
   private long pesTimeUs;
   private final boolean[] prefixFlags;
   private H263Reader.SampleReader sampleReader;
   private long totalBytesWritten;
   private final NalUnitTargetBuffer userData;
   private final ParsableByteArray userDataParsable;
   private final UserDataReader userDataReader;

   public H263Reader() {
      this(null);
   }

   H263Reader(UserDataReader var1) {
      this.userDataReader = var1;
      this.prefixFlags = new boolean[4];
      this.csdBuffer = new H263Reader.CsdBuffer(128);
      this.pesTimeUs = -9223372036854775807L;
      if (var1 != null) {
         this.userData = new NalUnitTargetBuffer(178, 128);
         this.userDataParsable = new ParsableByteArray();
      } else {
         this.userData = null;
         this.userDataParsable = null;
      }
   }

   private static Format parseCsdBuffer(H263Reader.CsdBuffer var0, int var1, String var2) {
      byte[] var6 = Arrays.copyOf(var0.data, var0.length);
      ParsableBitArray var7 = new ParsableBitArray(var6);
      var7.skipBytes(var1);
      var7.skipBytes(4);
      var7.skipBit();
      var7.skipBits(8);
      if (var7.readBit()) {
         var7.skipBits(4);
         var7.skipBits(3);
      }

      var1 = var7.readBits(4);
      float var3 = 1.0F;
      if (var1 == 15) {
         var1 = var7.readBits(8);
         int var4 = var7.readBits(8);
         if (var4 == 0) {
            Log.w("H263Reader", "Invalid aspect ratio");
         } else {
            var3 = (float)var1 / (float)var4;
         }
      } else {
         float[] var5 = PIXEL_WIDTH_HEIGHT_RATIO_BY_ASPECT_RATIO_INFO;
         if (var1 < var5.length) {
            var3 = var5[var1];
         } else {
            Log.w("H263Reader", "Invalid aspect ratio");
         }
      }

      if (var7.readBit()) {
         var7.skipBits(2);
         var7.skipBits(1);
         if (var7.readBit()) {
            var7.skipBits(15);
            var7.skipBit();
            var7.skipBits(15);
            var7.skipBit();
            var7.skipBits(15);
            var7.skipBit();
            var7.skipBits(3);
            var7.skipBits(11);
            var7.skipBit();
            var7.skipBits(15);
            var7.skipBit();
         }
      }

      if (var7.readBits(2) != 0) {
         Log.w("H263Reader", "Unhandled video object layer shape");
      }

      var7.skipBit();
      var1 = var7.readBits(16);
      var7.skipBit();
      if (var7.readBit()) {
         if (var1 == 0) {
            Log.w("H263Reader", "Invalid vop_increment_time_resolution");
         } else {
            var1--;

            int var13;
            for (var13 = 0; var1 > 0; var1 >>= 1) {
               var13++;
            }

            var7.skipBits(var13);
         }
      }

      var7.skipBit();
      var1 = var7.readBits(13);
      var7.skipBit();
      int var14 = var7.readBits(13);
      var7.skipBit();
      var7.skipBit();
      return new Format.Builder()
         .setId(var2)
         .setSampleMimeType("video/mp4v-es")
         .setWidth(var1)
         .setHeight(var14)
         .setPixelWidthHeightRatio(var3)
         .setInitializationData(Collections.singletonList(var6))
         .build();
   }

   @Override
   public void consume(ParsableByteArray var1) {
      Assertions.checkStateNotNull(this.sampleReader);
      Assertions.checkStateNotNull(this.output);
      int var2 = var1.getPosition();
      int var6 = var1.limit();
      byte[] var15 = var1.getData();
      this.totalBytesWritten = this.totalBytesWritten + (long)var1.bytesLeft();
      this.output.sampleData(var1, var1.bytesLeft());

      while (true) {
         int var8 = NalUnitUtil.findNalUnit(var15, var2, var6, this.prefixFlags);
         if (var8 == var6) {
            if (!this.hasOutputFormat) {
               this.csdBuffer.onData(var15, var2, var6);
            }

            this.sampleReader.onData(var15, var2, var6);
            NalUnitTargetBuffer var18 = this.userData;
            if (var18 != null) {
               var18.appendToNalUnit(var15, var2, var6);
            }

            return;
         }

         byte[] var16 = var1.getData();
         int var4 = var8 + 3;
         int var7 = var16[var4] & 255;
         int var9 = var8 - var2;
         boolean var14 = this.hasOutputFormat;
         byte var5 = 0;
         if (!var14) {
            if (var9 > 0) {
               this.csdBuffer.onData(var15, var2, var8);
            }

            int var3;
            if (var9 < 0) {
               var3 = -var9;
            } else {
               var3 = 0;
            }

            if (this.csdBuffer.onStartCode(var7, var3)) {
               TrackOutput var17 = this.output;
               H263Reader.CsdBuffer var22 = this.csdBuffer;
               var17.format(parseCsdBuffer(var22, var22.volStartPosition, (String)Assertions.checkNotNull(this.formatId)));
               this.hasOutputFormat = true;
            }
         }

         this.sampleReader.onData(var15, var2, var8);
         NalUnitTargetBuffer var23 = this.userData;
         if (var23 != null) {
            if (var9 > 0) {
               var23.appendToNalUnit(var15, var2, var8);
               var2 = var5;
            } else {
               var2 = -var9;
            }

            if (this.userData.endNalUnit(var2)) {
               var2 = NalUnitUtil.unescapeStream(this.userData.nalData, this.userData.nalLength);
               ((ParsableByteArray)Util.castNonNull(this.userDataParsable)).reset(this.userData.nalData, var2);
               ((UserDataReader)Util.castNonNull(this.userDataReader)).consume(this.pesTimeUs, this.userDataParsable);
            }

            if (var7 == 178 && var1.getData()[var8 + 2] == 1) {
               this.userData.startNalUnit(var7);
            }
         }

         var2 = var6 - var8;
         long var10 = this.totalBytesWritten;
         long var12 = (long)var2;
         this.sampleReader.onDataEnd(var10 - var12, var2, this.hasOutputFormat);
         this.sampleReader.onStartCode(var7, this.pesTimeUs);
         var2 = var4;
      }
   }

   @Override
   public void createTracks(ExtractorOutput var1, TsPayloadReader.TrackIdGenerator var2) {
      var2.generateNewId();
      this.formatId = var2.getFormatId();
      TrackOutput var3 = var1.track(var2.getTrackId(), 2);
      this.output = var3;
      this.sampleReader = new H263Reader.SampleReader(var3);
      UserDataReader var4 = this.userDataReader;
      if (var4 != null) {
         var4.createTracks(var1, var2);
      }
   }

   @Override
   public void packetFinished() {
   }

   @Override
   public void packetStarted(long var1, int var3) {
      if (var1 != -9223372036854775807L) {
         this.pesTimeUs = var1;
      }
   }

   @Override
   public void seek() {
      NalUnitUtil.clearPrefixFlags(this.prefixFlags);
      this.csdBuffer.reset();
      H263Reader.SampleReader var1 = this.sampleReader;
      if (var1 != null) {
         var1.reset();
      }

      NalUnitTargetBuffer var2 = this.userData;
      if (var2 != null) {
         var2.reset();
      }

      this.totalBytesWritten = 0L;
      this.pesTimeUs = -9223372036854775807L;
   }

   private static final class CsdBuffer {
      private static final byte[] START_CODE = new byte[]{0, 0, 1};
      private static final int STATE_EXPECT_VIDEO_OBJECT_LAYER_START = 3;
      private static final int STATE_EXPECT_VIDEO_OBJECT_START = 2;
      private static final int STATE_EXPECT_VISUAL_OBJECT_START = 1;
      private static final int STATE_SKIP_TO_VISUAL_OBJECT_SEQUENCE_START = 0;
      private static final int STATE_WAIT_FOR_VOP_START = 4;
      public byte[] data;
      private boolean isFilling;
      public int length;
      private int state;
      public int volStartPosition;

      public CsdBuffer(int var1) {
         this.data = new byte[var1];
      }

      public void onData(byte[] var1, int var2, int var3) {
         if (this.isFilling) {
            int var5 = var3 - var2;
            byte[] var6 = this.data;
            var3 = var6.length;
            int var4 = this.length;
            if (var3 < var4 + var5) {
               this.data = Arrays.copyOf(var6, (var4 + var5) * 2);
            }

            System.arraycopy(var1, var2, this.data, this.length, var5);
            this.length += var5;
         }
      }

      public boolean onStartCode(int var1, int var2) {
         int var3 = this.state;
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 != 3) {
                     if (var3 != 4) {
                        throw new IllegalStateException();
                     }

                     if (var1 == 179 || var1 == 181) {
                        this.length -= var2;
                        this.isFilling = false;
                        return true;
                     }
                  } else if ((var1 & 240) != 32) {
                     Log.w("H263Reader", "Unexpected start code value");
                     this.reset();
                  } else {
                     this.volStartPosition = this.length;
                     this.state = 4;
                  }
               } else if (var1 > 31) {
                  Log.w("H263Reader", "Unexpected start code value");
                  this.reset();
               } else {
                  this.state = 3;
               }
            } else if (var1 != 181) {
               Log.w("H263Reader", "Unexpected start code value");
               this.reset();
            } else {
               this.state = 2;
            }
         } else if (var1 == 176) {
            this.state = 1;
            this.isFilling = true;
         }

         byte[] var4 = START_CODE;
         this.onData(var4, 0, var4.length);
         return false;
      }

      public void reset() {
         this.isFilling = false;
         this.length = 0;
         this.state = 0;
      }
   }

   private static final class SampleReader {
      private static final int OFFSET_VOP_CODING_TYPE = 1;
      private static final int VOP_CODING_TYPE_INTRA = 0;
      private boolean lookingForVopCodingType;
      private final TrackOutput output;
      private boolean readingSample;
      private boolean sampleIsKeyframe;
      private long samplePosition;
      private long sampleTimeUs;
      private int startCodeValue;
      private int vopBytesRead;

      public SampleReader(TrackOutput var1) {
         this.output = var1;
      }

      public void onData(byte[] var1, int var2, int var3) {
         if (this.lookingForVopCodingType) {
            int var4 = this.vopBytesRead;
            int var5 = var2 + 1 - var4;
            if (var5 < var3) {
               boolean var6;
               if ((var1[var5] & 192) >> 6 == 0) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               this.sampleIsKeyframe = var6;
               this.lookingForVopCodingType = false;
            } else {
               this.vopBytesRead = var4 + (var3 - var2);
            }
         }
      }

      public void onDataEnd(long var1, int var3, boolean var4) {
         if (this.startCodeValue == 182 && var4 && this.readingSample) {
            long var7 = this.sampleTimeUs;
            if (var7 != -9223372036854775807L) {
               int var6 = (int)(var1 - this.samplePosition);
               byte var5 = this.sampleIsKeyframe;
               this.output.sampleMetadata(var7, var5, var6, var3, null);
            }
         }

         if (this.startCodeValue != 179) {
            this.samplePosition = var1;
         }
      }

      public void onStartCode(int var1, long var2) {
         this.startCodeValue = var1;
         this.sampleIsKeyframe = false;
         boolean var5 = true;
         boolean var4;
         if (var1 != 182 && var1 != 179) {
            var4 = false;
         } else {
            var4 = true;
         }

         this.readingSample = var4;
         if (var1 == 182) {
            var4 = var5;
         } else {
            var4 = false;
         }

         this.lookingForVopCodingType = var4;
         this.vopBytesRead = 0;
         this.sampleTimeUs = var2;
      }

      public void reset() {
         this.readingSample = false;
         this.lookingForVopCodingType = false;
         this.sampleIsKeyframe = false;
         this.startCodeValue = -1;
      }
   }
}
