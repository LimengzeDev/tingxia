package com.bumptech.glide.gifdecoder;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

public class StandardGifDecoder implements GifDecoder {
   private static final int BYTES_PER_INTEGER = 4;
   private static final int COLOR_TRANSPARENT_BLACK = 0;
   private static final int INITIAL_FRAME_POINTER = -1;
   private static final int MASK_INT_LOWEST_BYTE = 255;
   private static final int MAX_STACK_SIZE = 4096;
   private static final int NULL_CODE = -1;
   private static final String TAG = "StandardGifDecoder";
   private int[] act;
   private Config bitmapConfig;
   private final GifDecoder.BitmapProvider bitmapProvider;
   private byte[] block;
   private int downsampledHeight;
   private int downsampledWidth;
   private int framePointer;
   private GifHeader header;
   private Boolean isFirstFrameTransparent;
   private byte[] mainPixels;
   private int[] mainScratch;
   private GifHeaderParser parser;
   private final int[] pct = new int[256];
   private byte[] pixelStack;
   private short[] prefix;
   private Bitmap previousImage;
   private ByteBuffer rawData;
   private int sampleSize;
   private boolean savePrevious;
   private int status;
   private byte[] suffix;

   public StandardGifDecoder(GifDecoder.BitmapProvider var1) {
      this.bitmapConfig = Config.ARGB_8888;
      this.bitmapProvider = var1;
      this.header = new GifHeader();
   }

   public StandardGifDecoder(GifDecoder.BitmapProvider var1, GifHeader var2, ByteBuffer var3) {
      this(var1, var2, var3, 1);
   }

   public StandardGifDecoder(GifDecoder.BitmapProvider var1, GifHeader var2, ByteBuffer var3, int var4) {
      this(var1);
      this.setData(var2, var3, var4);
   }

   private int averageColorsNear(int var1, int var2, int var3) {
      int var9 = var1;
      int var8 = 0;
      int var7 = 0;
      int var6 = 0;
      int var5 = 0;
      int var4 = 0;

      while (var9 < this.sampleSize + var1) {
         byte[] var16 = this.mainPixels;
         if (var9 >= var16.length || var9 >= var2) {
            break;
         }

         int var10 = var16[var9];
         int var15 = this.act[var10 & 0xFF];
         int var14 = var8;
         int var13 = var7;
         int var12 = var6;
         int var11 = var5;
         var10 = var4;
         if (var15 != 0) {
            var14 = var8 + (var15 >> 24 & 0xFF);
            var13 = var7 + (var15 >> 16 & 0xFF);
            var12 = var6 + (var15 >> 8 & 0xFF);
            var11 = var5 + (var15 & 0xFF);
            var10 = var4 + 1;
         }

         var9++;
         var8 = var14;
         var7 = var13;
         var6 = var12;
         var5 = var11;
         var4 = var10;
      }

      int var26 = var1 + var3;
      var1 = var26;
      int var23 = var8;

      while (var1 < this.sampleSize + var26) {
         byte[] var28 = this.mainPixels;
         if (var1 >= var28.length || var1 >= var2) {
            break;
         }

         int var18 = var28[var1];
         int var27 = this.act[var18 & 0xFF];
         int var25 = var23;
         int var24 = var7;
         var9 = var6;
         var8 = var5;
         var18 = var4;
         if (var27 != 0) {
            var25 = var23 + (var27 >> 24 & 0xFF);
            var24 = var7 + (var27 >> 16 & 0xFF);
            var9 = var6 + (var27 >> 8 & 0xFF);
            var8 = var5 + (var27 & 0xFF);
            var18 = var4 + 1;
         }

         var1++;
         var23 = var25;
         var7 = var24;
         var6 = var9;
         var5 = var8;
         var4 = var18;
      }

      return var4 == 0 ? 0 : var23 / var4 << 24 | var7 / var4 << 16 | var6 / var4 << 8 | var5 / var4;
   }

   private void copyCopyIntoScratchRobust(GifFrame var1) {
      int[] var26 = this.mainScratch;
      int var10 = var1.ih / this.sampleSize;
      int var3 = var1.iy / this.sampleSize;
      int var5 = var1.iw / this.sampleSize;
      int var2 = var1.ix;
      int var17 = this.sampleSize;
      int var18 = var2 / var17;
      var2 = this.framePointer;
      Boolean var24 = true;
      boolean var9;
      if (var2 == 0) {
         var9 = true;
      } else {
         var9 = false;
      }

      int var19 = this.downsampledWidth;
      int var20 = this.downsampledHeight;
      byte[] var25 = this.mainPixels;
      int[] var27 = this.act;
      Boolean var22 = this.isFirstFrameTransparent;
      byte var6 = 8;
      int var7 = 0;
      int var4 = 0;
      var2 = 1;

      while (var7 < var10) {
         int var8;
         int var11;
         int var12;
         if (var1.interlace) {
            if (var4 >= var10) {
               if (++var2 != 2) {
                  if (var2 != 3) {
                     if (var2 == 4) {
                        var4 = 1;
                        var6 = 2;
                     }
                  } else {
                     var4 = 2;
                     var6 = 4;
                  }
               } else {
                  var4 = 4;
               }
            }

            var8 = var4 + var6;
            var12 = var4;
            var11 = var2;
         } else {
            var12 = var7;
            var11 = var2;
            var8 = var4;
         }

         var4 = var12 + var3;
         boolean var30;
         if (var17 == 1) {
            var30 = 1;
         } else {
            var30 = 0;
         }

         Boolean var23;
         label91: {
            if (var4 < var20) {
               var12 = var4 * var19;
               int var13 = var12 + var18;
               var4 = var13 + var5;
               int var14 = var12 + var19;
               var12 = var4;
               if (var14 < var4) {
                  var12 = var14;
               }

               var14 = var7 * var17 * var1.iw;
               if (!var30) {
                  int var15 = var3;
                  var30 = var14;
                  var3 = var5;
                  var5 = var13;

                  while (true) {
                     var4 = var15;
                     var23 = var22;
                     var30 = var3;
                     if (var5 >= var12) {
                        break label91;
                     }

                     var30 = this.averageColorsNear(var30, (var12 - var13) * var17 + var14, var1.iw);
                     if (var30 != 0) {
                        var26[var5] = var30;
                        var23 = var22;
                     } else {
                        var23 = var22;
                        if (var9) {
                           var23 = var22;
                           if (var22 == null) {
                              var23 = var24;
                           }
                        }
                     }

                     var30 += var17;
                     var5++;
                     var22 = var23;
                  }
               }

               var4 = var13;

               while (true) {
                  var30 = var3;
                  var23 = var22;
                  if (var4 >= var12) {
                     break;
                  }

                  var30 = var27[var25[var14] & 255];
                  if (var30 != 0) {
                     var26[var4] = var30;
                     var23 = var22;
                  } else {
                     var23 = var22;
                     if (var9) {
                        var23 = var22;
                        if (var22 == null) {
                           var23 = var24;
                        }
                     }
                  }

                  var14 += var17;
                  var4++;
                  var22 = var23;
               }
            } else {
               var23 = var22;
               var30 = var3;
            }

            var4 = var30;
            var30 = var5;
         }

         var22 = var23;
         var7++;
         var3 = var4;
         var4 = var8;
         var5 = var30;
         var2 = var11;
      }

      if (this.isFirstFrameTransparent == null) {
         boolean var21;
         if (var22 == null) {
            var21 = false;
         } else {
            var21 = var22;
         }

         this.isFirstFrameTransparent = var21;
      }
   }

   private void copyIntoScratchFast(GifFrame var1) {
      int[] var19 = this.mainScratch;
      int var5 = var1.ih;
      int var13 = var1.iy;
      int var11 = var1.iw;
      int var12 = var1.ix;
      boolean var2;
      if (this.framePointer == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      int var14 = this.downsampledWidth;
      byte[] var17 = this.mainPixels;
      int[] var18 = this.act;
      int var3 = 0;

      byte var6;
      for (var6 = -1; var3 < var5; var3++) {
         int var4 = (var3 + var13) * var14;
         int var7 = var4 + var12;
         int var8 = var7 + var11;
         int var9 = var4 + var14;
         var4 = var8;
         if (var9 < var8) {
            var4 = var9;
         }

         var8 = var1.iw * var3;

         while (var7 < var4) {
            byte var10 = var17[var8];
            int var15 = var10 & 255;
            int var23 = var6;
            if (var15 != var6) {
               var23 = var18[var15];
               if (var23 != 0) {
                  var19[var7] = var23;
                  var23 = var6;
               } else {
                  var23 = var10;
               }
            }

            var8++;
            var7++;
            var6 = (byte)var23;
         }
      }

      Boolean var20 = this.isFirstFrameTransparent;
      boolean var16;
      if ((var20 == null || !var20) && (this.isFirstFrameTransparent != null || !var2 || var6 == -1)) {
         var16 = false;
      } else {
         var16 = true;
      }

      this.isFirstFrameTransparent = var16;
   }

   private void decodeBitmapData(GifFrame var1) {
      if (var1 != null) {
         ((Buffer)this.rawData).position(var1.bufferFrameStart);
      }

      int var16;
      if (var1 == null) {
         var16 = this.header.width * this.header.height;
      } else {
         int var3 = var1.iw;
         var16 = var1.ih * var3;
      }

      byte[] var29 = this.mainPixels;
      if (var29 == null || var29.length < var16) {
         this.mainPixels = this.bitmapProvider.obtainByteArray(var16);
      }

      byte[] var27 = this.mainPixels;
      if (this.prefix == null) {
         this.prefix = new short[4096];
      }

      short[] var25 = this.prefix;
      if (this.suffix == null) {
         this.suffix = new byte[4096];
      }

      byte[] var26 = this.suffix;
      if (this.pixelStack == null) {
         this.pixelStack = new byte[4097];
      }

      byte[] var30 = this.pixelStack;
      int var31 = this.readByte();
      int var24 = 1 << var31;
      int var7 = var24 + 2;
      int var9 = var31 + 1;
      int var17 = (1 << var9) - 1;
      int var18 = 0;

      for (int var32 = 0; var32 < var24; var32++) {
         var25[var32] = 0;
         var26[var32] = (byte)var32;
      }

      byte[] var28 = this.block;
      var31 = var9;
      int var5 = var7;
      int var12 = var17;
      int var11 = 0;
      int var14 = 0;
      int var8 = 0;
      int var15 = 0;
      int var10 = 0;
      int var6 = -1;
      int var4 = 0;
      int var13 = 0;

      label93:
      while (var18 < var16) {
         int var19 = var11;
         if (var11 == 0) {
            var19 = this.readBlock();
            if (var19 <= 0) {
               this.status = 3;
               break;
            }

            var14 = 0;
         }

         var15 += (var28[var14] & 255) << var8;
         int var21 = var14 + 1;
         int var22 = var19 - 1;
         var19 = var8 + 8;
         int var37 = var31;
         var31 = var6;
         var11 = var18;
         int var36 = var7;
         var6 = var5;
         var7 = var4;
         var8 = var19;

         while (var8 >= var37) {
            var14 = var15 & var12;
            var15 >>= var37;
            var8 -= var37;
            if (var14 == var24) {
               var12 = var17;
               var37 = var9;
               var31 = -1;
               var6 = var36;
               var36 = var36;
            } else {
               if (var14 == var24 + 1) {
                  var6 = var31;
                  var31 = var37;
                  var7 = var36;
                  var18 = var11;
                  var11 = var22;
                  var14 = var21;
                  var5 = var6;
                  var4 = var7;
                  continue label93;
               }

               if (var31 == -1) {
                  var27[var10] = var26[var14];
                  var10++;
                  var11++;
                  var31 = var14;
                  var7 = var14;
               } else {
                  if (var14 >= var6) {
                     var30[var13] = (byte)var7;
                     var7 = var13 + 1;
                     var13 = var31;
                  } else {
                     var7 = var13;
                     var13 = var14;
                  }

                  while (var13 >= var24) {
                     var30[var7] = var26[var13];
                     var7++;
                     var13 = var25[var13];
                  }

                  int var23 = var26[var13] & 255;
                  byte var2 = (byte)var23;
                  var27[var10] = var2;
                  var13 = var7;

                  while (true) {
                     var10++;
                     var11++;
                     if (var13 <= 0) {
                        int var20 = var6;
                        var19 = var37;
                        var18 = var12;
                        if (var6 < 4096) {
                           var25[var6] = (short)var31;
                           var26[var6] = var2;
                           var31 = var6 + 1;
                           var20 = var31;
                           var19 = var37;
                           var18 = var12;
                           if ((var31 & var12) == 0) {
                              var20 = var31;
                              var19 = var37;
                              var18 = var12;
                              if (var31 < 4096) {
                                 var19 = var37 + 1;
                                 var18 = var12 + var31;
                                 var20 = var31;
                              }
                           }
                        }

                        var31 = var14;
                        var7 = var23;
                        var6 = var20;
                        var37 = var19;
                        var12 = var18;
                        break;
                     }

                     var27[var10] = var30[--var13];
                  }
               }
            }
         }

         var31 = var37;
         var7 = var36;
         var18 = var11;
         var11 = var22;
         var14 = var21;
         var5 = var6;
         var6 = var31;
         var4 = var7;
      }

      Arrays.fill(var27, var10, var16, (byte)0);
   }

   private GifHeaderParser getHeaderParser() {
      if (this.parser == null) {
         this.parser = new GifHeaderParser();
      }

      return this.parser;
   }

   private Bitmap getNextBitmap() {
      Boolean var1 = this.isFirstFrameTransparent;
      Config var2;
      if (var1 != null && !var1) {
         var2 = this.bitmapConfig;
      } else {
         var2 = Config.ARGB_8888;
      }

      Bitmap var3 = this.bitmapProvider.obtain(this.downsampledWidth, this.downsampledHeight, var2);
      var3.setHasAlpha(true);
      return var3;
   }

   private int readBlock() {
      int var1 = this.readByte();
      if (var1 <= 0) {
         return var1;
      } else {
         ByteBuffer var2 = this.rawData;
         var2.get(this.block, 0, Math.min(var1, var2.remaining()));
         return var1;
      }
   }

   private int readByte() {
      return this.rawData.get() & 0xFF;
   }

   private Bitmap setPixels(GifFrame var1, GifFrame var2) {
      int[] var10 = this.mainScratch;
      int var3 = 0;
      if (var2 == null) {
         Bitmap var11 = this.previousImage;
         if (var11 != null) {
            this.bitmapProvider.release(var11);
         }

         this.previousImage = null;
         Arrays.fill(var10, 0);
      }

      if (var2 != null && var2.dispose == 3 && this.previousImage == null) {
         Arrays.fill(var10, 0);
      }

      if (var2 != null && var2.dispose > 0) {
         if (var2.dispose == 2) {
            int var4 = var3;
            if (!var1.transparency) {
               var4 = this.header.bgColor;
               if (var1.lct != null && this.header.bgIndex == var1.transIndex) {
                  var4 = var3;
               }
            }

            int var9 = var2.ih / this.sampleSize;
            int var5 = var2.iy / this.sampleSize;
            int var7 = var2.iw / this.sampleSize;
            var3 = var2.ix / this.sampleSize;
            int var8 = this.downsampledWidth;
            int var6 = var5 * var8 + var3;

            for (int var16 = var6; var16 < var9 * var8 + var6; var16 += this.downsampledWidth) {
               for (int var20 = var16; var20 < var16 + var7; var20++) {
                  var10[var20] = var4;
               }
            }
         } else if (var2.dispose == 3) {
            Bitmap var14 = this.previousImage;
            if (var14 != null) {
               var3 = this.downsampledWidth;
               var14.getPixels(var10, 0, var3, 0, 0, var3, this.downsampledHeight);
            }
         }
      }

      this.decodeBitmapData(var1);
      if (!var1.interlace && this.sampleSize == 1) {
         this.copyIntoScratchFast(var1);
      } else {
         this.copyCopyIntoScratchRobust(var1);
      }

      if (this.savePrevious && (var1.dispose == 0 || var1.dispose == 1)) {
         if (this.previousImage == null) {
            this.previousImage = this.getNextBitmap();
         }

         Bitmap var12 = this.previousImage;
         var3 = this.downsampledWidth;
         var12.setPixels(var10, 0, var3, 0, 0, var3, this.downsampledHeight);
      }

      Bitmap var13 = this.getNextBitmap();
      var3 = this.downsampledWidth;
      var13.setPixels(var10, 0, var3, 0, 0, var3, this.downsampledHeight);
      return var13;
   }

   @Override
   public void advance() {
      this.framePointer = (this.framePointer + 1) % this.header.frameCount;
   }

   @Override
   public void clear() {
      this.header = null;
      byte[] var1 = this.mainPixels;
      if (var1 != null) {
         this.bitmapProvider.release(var1);
      }

      int[] var2 = this.mainScratch;
      if (var2 != null) {
         this.bitmapProvider.release(var2);
      }

      Bitmap var3 = this.previousImage;
      if (var3 != null) {
         this.bitmapProvider.release(var3);
      }

      this.previousImage = null;
      this.rawData = null;
      this.isFirstFrameTransparent = null;
      var1 = this.block;
      if (var1 != null) {
         this.bitmapProvider.release(var1);
      }
   }

   @Override
   public int getByteSize() {
      return this.rawData.limit() + this.mainPixels.length + this.mainScratch.length * 4;
   }

   @Override
   public int getCurrentFrameIndex() {
      return this.framePointer;
   }

   @Override
   public ByteBuffer getData() {
      return this.rawData;
   }

   @Override
   public int getDelay(int var1) {
      if (var1 >= 0 && var1 < this.header.frameCount) {
         var1 = this.header.frames.get(var1).delay;
      } else {
         var1 = -1;
      }

      return var1;
   }

   @Override
   public int getFrameCount() {
      return this.header.frameCount;
   }

   @Override
   public int getHeight() {
      return this.header.height;
   }

   @Deprecated
   @Override
   public int getLoopCount() {
      return this.header.loopCount == -1 ? 1 : this.header.loopCount;
   }

   @Override
   public int getNetscapeLoopCount() {
      return this.header.loopCount;
   }

   @Override
   public int getNextDelay() {
      if (this.header.frameCount > 0) {
         int var1 = this.framePointer;
         if (var1 >= 0) {
            return this.getDelay(var1);
         }
      }

      return 0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public Bitmap getNextFrame() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label1472: {
         label1473: {
            try {
               if (this.header.frameCount > 0 && this.framePointer >= 0) {
                  break label1473;
               }
            } catch (Throwable var243) {
               var10000 = var243;
               boolean var10001 = false;
               break label1472;
            }

            try {
               String var3 = TAG;
               if (Log.isLoggable(var3, 3)) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("Unable to decode frame, frameCount=");
                  var2.append(this.header.frameCount);
                  var2.append(", framePointer=");
                  var2.append(this.framePointer);
                  Log.d(var3, var2.toString());
               }
            } catch (Throwable var244) {
               var10000 = var244;
               boolean var256 = false;
               break label1472;
            }

            try {
               this.status = 1;
            } catch (Throwable var242) {
               var10000 = var242;
               boolean var257 = false;
               break label1472;
            }
         }

         int var1;
         try {
            var1 = this.status;
         } catch (Throwable var241) {
            var10000 = var241;
            boolean var258 = false;
            break label1472;
         }

         label1450:
         if (var1 != 1 && var1 != 2) {
            try {
               this.status = 0;
               if (this.block == null) {
                  this.block = this.bitmapProvider.obtainByteArray(255);
               }
            } catch (Throwable var239) {
               var10000 = var239;
               boolean var260 = false;
               break label1450;
            }

            GifFrame var4;
            try {
               var4 = this.header.frames.get(this.framePointer);
               var1 = this.framePointer - 1;
            } catch (Throwable var238) {
               var10000 = var238;
               boolean var261 = false;
               break label1450;
            }

            GifFrame var247;
            if (var1 >= 0) {
               try {
                  var247 = this.header.frames.get(var1);
               } catch (Throwable var237) {
                  var10000 = var237;
                  boolean var262 = false;
                  break label1450;
               }
            } else {
               var247 = null;
            }

            int[] var252;
            label1431: {
               try {
                  if (var4.lct != null) {
                     var252 = var4.lct;
                     break label1431;
                  }
               } catch (Throwable var236) {
                  var10000 = var236;
                  boolean var263 = false;
                  break label1450;
               }

               try {
                  var252 = this.header.gct;
               } catch (Throwable var235) {
                  var10000 = var235;
                  boolean var264 = false;
                  break label1450;
               }
            }

            try {
               this.act = var252;
            } catch (Throwable var234) {
               var10000 = var234;
               boolean var265 = false;
               break label1450;
            }

            label1419:
            if (var252 == null) {
               try {
                  String var253 = TAG;
                  if (Log.isLoggable(var253, 3)) {
                     StringBuilder var248 = new StringBuilder();
                     var248.append("No valid color table found for frame #");
                     var248.append(this.framePointer);
                     Log.d(var253, var248.toString());
                  }
               } catch (Throwable var231) {
                  var10000 = var231;
                  boolean var266 = false;
                  break label1419;
               }

               try {
                  this.status = 1;
               } catch (Throwable var230) {
                  var10000 = var230;
                  boolean var267 = false;
                  break label1419;
               }

               // $VF: monitorexit
               return null;
            } else {
               label1476: {
                  try {
                     if (var4.transparency) {
                        var252 = this.act;
                        System.arraycopy(var252, 0, this.pct, 0, var252.length);
                        var252 = this.pct;
                        this.act = var252;
                        var252[var4.transIndex] = 0;
                        if (var4.dispose == 2 && this.framePointer == 0) {
                           this.isFirstFrameTransparent = true;
                        }
                     }
                  } catch (Throwable var233) {
                     var10000 = var233;
                     boolean var268 = false;
                     break label1476;
                  }

                  try {
                     var250 = this.setPixels(var4, var247);
                  } catch (Throwable var232) {
                     var10000 = var232;
                     boolean var269 = false;
                     break label1476;
                  }

                  // $VF: monitorexit
                  return var250;
               }
            }
         } else {
            label1478: {
               try {
                  String var251 = TAG;
                  if (Log.isLoggable(var251, 3)) {
                     StringBuilder var246 = new StringBuilder();
                     var246.append("Unable to decode frame, status=");
                     var246.append(this.status);
                     Log.d(var251, var246.toString());
                  }
               } catch (Throwable var240) {
                  var10000 = var240;
                  boolean var259 = false;
                  break label1478;
               }

               // $VF: monitorexit
               return null;
            }
         }
      }

      Throwable var249 = var10000;
      // $VF: monitorexit
      throw var249;
   }

   @Override
   public int getStatus() {
      return this.status;
   }

   @Override
   public int getTotalIterationCount() {
      if (this.header.loopCount == -1) {
         return 1;
      } else {
         return this.header.loopCount == 0 ? 0 : this.header.loopCount + 1;
      }
   }

   @Override
   public int getWidth() {
      return this.header.width;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public int read(InputStream var1, int var2) {
      label51:
      if (var1 != null) {
         if (var2 > 0) {
            var2 += 4096;
         } else {
            var2 = 16384;
         }

         IOException var10000;
         label48: {
            byte[] var3;
            ByteArrayOutputStream var4;
            try {
               var4 = new ByteArrayOutputStream(var2);
               var3 = new byte[16384];
            } catch (IOException var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label48;
            }

            while (true) {
               try {
                  var2 = var1.read(var3, 0, 16384);
               } catch (IOException var7) {
                  var10000 = var7;
                  boolean var13 = false;
                  break;
               }

               if (var2 == -1) {
                  try {
                     var4.flush();
                     this.read(var4.toByteArray());
                     break label51;
                  } catch (IOException var6) {
                     var10000 = var6;
                     boolean var15 = false;
                     break;
                  }
               }

               try {
                  var4.write(var3, 0, var2);
               } catch (IOException var8) {
                  var10000 = var8;
                  boolean var14 = false;
                  break;
               }
            }
         }

         IOException var12 = var10000;
         Log.w(TAG, "Error reading data from stream", var12);
      } else {
         this.status = 2;
      }

      if (var1 != null) {
         try {
            var1.close();
         } catch (IOException var5) {
            Log.w(TAG, "Error closing stream", var5);
         }
      }

      return this.status;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public int read(byte[] var1) {
      synchronized (this){} // $VF: monitorenter 

      int var2;
      label82: {
         Throwable var10000;
         label86: {
            GifHeader var3;
            try {
               var3 = this.getHeaderParser().setData(var1).parseHeader();
               this.header = var3;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label86;
            }

            if (var1 != null) {
               try {
                  this.setData(var3, var1);
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var17 = false;
                  break label86;
               }
            }

            label74:
            try {
               var2 = this.status;
               break label82;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var18 = false;
               break label74;
            }
         }

         Throwable var16 = var10000;
         // $VF: monitorexit
         throw var16;
      }

      // $VF: monitorexit
      return var2;
   }

   @Override
   public void resetFrameIndex() {
      this.framePointer = -1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void setData(GifHeader var1, ByteBuffer var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.setData(var1, var2, 1);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void setData(GifHeader var1, ByteBuffer var2, int var3) {
      Throwable var10000;
      synchronized (this){} // $VF: monitorenter 
      label136:
      if (var3 > 0) {
         try {
            var3 = Integer.highestOneBit(var3);
            this.status = 0;
            this.header = var1;
            this.framePointer = -1;
            var2 = var2.asReadOnlyBuffer();
            this.rawData = var2;
            ((Buffer)var2).position(0);
            this.rawData.order(ByteOrder.LITTLE_ENDIAN);
            this.savePrevious = false;
            var27 = var1.frames.iterator();
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label136;
         }

         try {
            while (var27.hasNext()) {
               if (((GifFrame)var27.next()).dispose == 3) {
                  this.savePrevious = true;
                  break;
               }
            }
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var30 = false;
            break label136;
         }

         try {
            this.sampleSize = var3;
            this.downsampledWidth = var1.width / var3;
            this.downsampledHeight = var1.height / var3;
            this.mainPixels = this.bitmapProvider.obtainByteArray(var1.width * var1.height);
            this.mainScratch = this.bitmapProvider.obtainIntArray(this.downsampledWidth * this.downsampledHeight);
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var31 = false;
            break label136;
         }

         // $VF: monitorexit
         return;
      } else {
         label135:
         try {
            StringBuilder var25 = new StringBuilder();
            var25.append("Sample size must be >=0, not: ");
            var25.append(var3);
            IllegalArgumentException var28 = new IllegalArgumentException(var25.toString());
            throw var28;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var32 = false;
            break label135;
         }
      }

      Throwable var24 = var10000;
      // $VF: monitorexit
      throw var24;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void setData(GifHeader var1, byte[] var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.setData(var1, ByteBuffer.wrap(var2));
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public void setDefaultBitmapConfig(Config var1) {
      if (var1 != Config.ARGB_8888 && var1 != Config.RGB_565) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Unsupported format: ");
         var2.append(var1);
         var2.append(", must be one of ");
         var2.append(Config.ARGB_8888);
         var2.append(" or ");
         var2.append(Config.RGB_565);
         throw new IllegalArgumentException(var2.toString());
      } else {
         this.bitmapConfig = var1;
      }
   }
}
