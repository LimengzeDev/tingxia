package com.google.android.exoplayer2.decoder;

import com.google.android.exoplayer2.Format;
import java.nio.ByteBuffer;

public class VideoDecoderOutputBuffer extends DecoderOutputBuffer {
   public static final int COLORSPACE_BT2020 = 3;
   public static final int COLORSPACE_BT601 = 1;
   public static final int COLORSPACE_BT709 = 2;
   public static final int COLORSPACE_UNKNOWN = 0;
   public int colorspace;
   public ByteBuffer data;
   public int decoderPrivate;
   public Format format;
   public int height;
   public int mode;
   private final DecoderOutputBuffer.Owner<VideoDecoderOutputBuffer> owner;
   public ByteBuffer supplementalData;
   public int width;
   public ByteBuffer[] yuvPlanes;
   public int[] yuvStrides;

   public VideoDecoderOutputBuffer(DecoderOutputBuffer.Owner<VideoDecoderOutputBuffer> var1) {
      this.owner = var1;
   }

   private static boolean isSafeToMultiply(int var0, int var1) {
      boolean var2;
      if (var0 < 0 || var1 < 0 || var1 > 0 && var0 >= Integer.MAX_VALUE / var1) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public void init(long var1, int var3, ByteBuffer var4) {
      this.timeUs = var1;
      this.mode = var3;
      if (var4 != null && var4.hasRemaining()) {
         this.addFlag(268435456);
         var3 = var4.limit();
         ByteBuffer var5 = this.supplementalData;
         if (var5 != null && var5.capacity() >= var3) {
            ((java.nio.Buffer)this.supplementalData).clear();
         } else {
            this.supplementalData = ByteBuffer.allocate(var3);
         }

         this.supplementalData.put(var4);
         ((java.nio.Buffer)this.supplementalData).flip();
         ((java.nio.Buffer)var4).position(0);
      } else {
         this.supplementalData = null;
      }
   }

   public void initForPrivateFrame(int var1, int var2) {
      this.width = var1;
      this.height = var2;
   }

   public boolean initForYuvFrame(int var1, int var2, int var3, int var4, int var5) {
      this.width = var1;
      this.height = var2;
      this.colorspace = var5;
      var5 = (int)(((long)var2 + 1L) / 2L);
      if (isSafeToMultiply(var3, var2) && isSafeToMultiply(var4, var5)) {
         var1 = var2 * var3;
         var5 *= var4;
         var2 = var5 * 2 + var1;
         if (isSafeToMultiply(var5, 2) && var2 >= var1) {
            ByteBuffer var6 = this.data;
            if (var6 != null && var6.capacity() >= var2) {
               ((java.nio.Buffer)this.data).position(0);
               ((java.nio.Buffer)this.data).limit(var2);
            } else {
               this.data = ByteBuffer.allocateDirect(var2);
            }

            if (this.yuvPlanes == null) {
               this.yuvPlanes = new ByteBuffer[3];
            }

            var6 = this.data;
            ByteBuffer[] var7 = this.yuvPlanes;
            var7[0] = var6.slice();
            ((java.nio.Buffer)var7[0]).limit(var1);
            ((java.nio.Buffer)var6).position(var1);
            var7[1] = var6.slice();
            ((java.nio.Buffer)var7[1]).limit(var5);
            ((java.nio.Buffer)var6).position(var1 + var5);
            var7[2] = var6.slice();
            ((java.nio.Buffer)var7[2]).limit(var5);
            if (this.yuvStrides == null) {
               this.yuvStrides = new int[3];
            }

            int[] var13 = this.yuvStrides;
            var13[0] = var3;
            var13[1] = var4;
            var13[2] = var4;
            return true;
         }
      }

      return false;
   }

   @Override
   public void release() {
      this.owner.releaseOutputBuffer(this);
   }
}
