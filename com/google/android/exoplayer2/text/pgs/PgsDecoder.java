package com.google.android.exoplayer2.text.pgs;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.zip.Inflater;

public final class PgsDecoder extends SimpleSubtitleDecoder {
   private static final byte INFLATE_HEADER = 120;
   private static final int SECTION_TYPE_BITMAP_PICTURE = 21;
   private static final int SECTION_TYPE_END = 128;
   private static final int SECTION_TYPE_IDENTIFIER = 22;
   private static final int SECTION_TYPE_PALETTE = 20;
   private final ParsableByteArray buffer = new ParsableByteArray();
   private final PgsDecoder.CueBuilder cueBuilder;
   private final ParsableByteArray inflatedBuffer = new ParsableByteArray();
   private Inflater inflater;

   public PgsDecoder() {
      super("PgsDecoder");
      this.cueBuilder = new PgsDecoder.CueBuilder();
   }

   private void maybeInflateData(ParsableByteArray var1) {
      if (var1.bytesLeft() > 0 && var1.peekUnsignedByte() == 120) {
         if (this.inflater == null) {
            this.inflater = new Inflater();
         }

         if (Util.inflate(var1, this.inflatedBuffer, this.inflater)) {
            var1.reset(this.inflatedBuffer.getData(), this.inflatedBuffer.limit());
         }
      }
   }

   private static Cue readNextSection(ParsableByteArray var0, PgsDecoder.CueBuilder var1) {
      int var3 = var0.limit();
      int var2 = var0.readUnsignedByte();
      int var5 = var0.readUnsignedShort();
      int var4 = var0.getPosition() + var5;
      Object var6 = null;
      if (var4 > var3) {
         var0.setPosition(var3);
         return null;
      } else {
         Cue var7;
         if (var2 != 128) {
            switch (var2) {
               case 20:
                  var1.parsePaletteSection(var0, var5);
                  var7 = (Cue)var6;
                  break;
               case 21:
                  var1.parseBitmapSection(var0, var5);
                  var7 = (Cue)var6;
                  break;
               case 22:
                  var1.parseIdentifierSection(var0, var5);
                  var7 = (Cue)var6;
                  break;
               default:
                  var7 = (Cue)var6;
            }
         } else {
            var6 = var1.build();
            var1.reset();
            var7 = (Cue)var6;
         }

         var0.setPosition(var4);
         return var7;
      }
   }

   @Override
   protected Subtitle decode(byte[] var1, int var2, boolean var3) throws SubtitleDecoderException {
      this.buffer.reset(var1, var2);
      this.maybeInflateData(this.buffer);
      this.cueBuilder.reset();
      ArrayList var5 = new ArrayList();

      while (this.buffer.bytesLeft() >= 3) {
         Cue var4 = readNextSection(this.buffer, this.cueBuilder);
         if (var4 != null) {
            var5.add(var4);
         }
      }

      return new PgsSubtitle(Collections.unmodifiableList(var5));
   }

   private static final class CueBuilder {
      private final ParsableByteArray bitmapData = new ParsableByteArray();
      private int bitmapHeight;
      private int bitmapWidth;
      private int bitmapX;
      private int bitmapY;
      private final int[] colors = new int[256];
      private boolean colorsSet;
      private int planeHeight;
      private int planeWidth;

      public CueBuilder() {
      }

      private void parseBitmapSection(ParsableByteArray var1, int var2) {
         if (var2 >= 4) {
            var1.skipBytes(3);
            boolean var3;
            if ((var1.readUnsignedByte() & 128) != 0) {
               var3 = 1;
            } else {
               var3 = 0;
            }

            int var4 = var2 - 4;
            var2 = var4;
            if (var3) {
               if (var4 < 7) {
                  return;
               }

               var2 = var1.readUnsignedInt24();
               if (var2 < 4) {
                  return;
               }

               this.bitmapWidth = var1.readUnsignedShort();
               this.bitmapHeight = var1.readUnsignedShort();
               this.bitmapData.reset(var2 - 4);
               var2 = var4 - 7;
            }

            var3 = this.bitmapData.getPosition();
            var4 = this.bitmapData.limit();
            if (var3 < var4 && var2 > 0) {
               var2 = Math.min(var2, var4 - var3);
               var1.readBytes(this.bitmapData.getData(), var3, var2);
               this.bitmapData.setPosition(var3 + var2);
            }
         }
      }

      private void parseIdentifierSection(ParsableByteArray var1, int var2) {
         if (var2 >= 19) {
            this.planeWidth = var1.readUnsignedShort();
            this.planeHeight = var1.readUnsignedShort();
            var1.skipBytes(11);
            this.bitmapX = var1.readUnsignedShort();
            this.bitmapY = var1.readUnsignedShort();
         }
      }

      private void parsePaletteSection(ParsableByteArray var1, int var2) {
         if (var2 % 5 == 2) {
            var1.skipBytes(2);
            Arrays.fill(this.colors, 0);
            int var9 = var2 / 5;

            for (int var16 = 0; var16 < var9; var16++) {
               int var11 = var1.readUnsignedByte();
               int var14 = var1.readUnsignedByte();
               int var13 = var1.readUnsignedByte();
               int var12 = var1.readUnsignedByte();
               int var10 = var1.readUnsignedByte();
               double var7 = (double)var14;
               double var3 = (double)(var13 - 128);
               var14 = (int)(1.402 * var3 + var7);
               double var5 = (double)(var12 - 128);
               var13 = (int)(var7 - 0.34414 * var5 - var3 * 0.71414);
               var12 = (int)(var7 + var5 * 1.772);
               int[] var15 = this.colors;
               var14 = Util.constrainValue(var14, 0, 255);
               var13 = Util.constrainValue(var13, 0, 255);
               var15[var11] = Util.constrainValue(var12, 0, 255) | var13 << 8 | var10 << 24 | var14 << 16;
            }

            this.colorsSet = true;
         }
      }

      public Cue build() {
         if (this.planeWidth != 0
            && this.planeHeight != 0
            && this.bitmapWidth != 0
            && this.bitmapHeight != 0
            && this.bitmapData.limit() != 0
            && this.bitmapData.getPosition() == this.bitmapData.limit()
            && this.colorsSet) {
            this.bitmapData.setPosition(0);
            int var4 = this.bitmapWidth * this.bitmapHeight;
            int[] var5 = new int[var4];
            int var1 = 0;

            while (var1 < var4) {
               int var3 = this.bitmapData.readUnsignedByte();
               if (var3 != 0) {
                  int var2 = var1 + 1;
                  var5[var1] = this.colors[var3];
                  var1 = var2;
               } else {
                  var3 = this.bitmapData.readUnsignedByte();
                  if (var3 != 0) {
                     int var6;
                     if ((var3 & 64) == 0) {
                        var6 = var3 & 63;
                     } else {
                        var6 = (var3 & 63) << 8 | this.bitmapData.readUnsignedByte();
                     }

                     if ((var3 & 128) == 0) {
                        var3 = 0;
                     } else {
                        var3 = this.colors[this.bitmapData.readUnsignedByte()];
                     }

                     var6 += var1;
                     Arrays.fill(var5, var1, var6, var3);
                     var1 = var6;
                  }
               }
            }

            Bitmap var10 = Bitmap.createBitmap(var5, this.bitmapWidth, this.bitmapHeight, Config.ARGB_8888);
            return new Cue.Builder()
               .setBitmap(var10)
               .setPosition((float)this.bitmapX / (float)this.planeWidth)
               .setPositionAnchor(0)
               .setLine((float)this.bitmapY / (float)this.planeHeight, 0)
               .setLineAnchor(0)
               .setSize((float)this.bitmapWidth / (float)this.planeWidth)
               .setBitmapHeight((float)this.bitmapHeight / (float)this.planeHeight)
               .build();
         } else {
            return null;
         }
      }

      public void reset() {
         this.planeWidth = 0;
         this.planeHeight = 0;
         this.bitmapX = 0;
         this.bitmapY = 0;
         this.bitmapWidth = 0;
         this.bitmapHeight = 0;
         this.bitmapData.reset(0);
         this.colorsSet = false;
      }
   }
}
