package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class ExifOrientationStream extends FilterInputStream {
   private static final byte[] EXIF_SEGMENT;
   private static final int ORIENTATION_POSITION;
   private static final int SEGMENT_LENGTH;
   private static final int SEGMENT_START_POSITION = 2;
   private final byte orientation;
   private int position;

   static {
      byte[] var1 = new byte[]{-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};
      EXIF_SEGMENT = var1;
      int var0 = var1.length;
      SEGMENT_LENGTH = var0;
      ORIENTATION_POSITION = var0 + 2;
   }

   public ExifOrientationStream(InputStream var1, int var2) {
      super(var1);
      if (var2 >= -1 && var2 <= 8) {
         this.orientation = (byte)var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Cannot add invalid orientation: ");
         var3.append(var2);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   @Override
   public void mark(int var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public boolean markSupported() {
      return false;
   }

   @Override
   public int read() throws IOException {
      int var3;
      label20: {
         var3 = this.position;
         if (var3 >= 2) {
            int var2 = ORIENTATION_POSITION;
            if (var3 <= var2) {
               if (var3 == var2) {
                  var3 = this.orientation;
               } else {
                  var3 = EXIF_SEGMENT[var3 - 2] & 255;
               }
               break label20;
            }
         }

         var3 = super.read();
      }

      if (var3 != -1) {
         this.position++;
      }

      return var3;
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws IOException {
      int var5 = this.position;
      int var4 = ORIENTATION_POSITION;
      if (var5 > var4) {
         var2 = super.read(var1, var2, var3);
      } else if (var5 == var4) {
         var1[var2] = this.orientation;
         var2 = 1;
      } else if (var5 < 2) {
         var2 = super.read(var1, var2, 2 - var5);
      } else {
         var3 = Math.min(var4 - var5, var3);
         System.arraycopy(EXIF_SEGMENT, this.position - 2, var1, var2, var3);
         var2 = var3;
      }

      if (var2 > 0) {
         this.position += var2;
      }

      return var2;
   }

   @Override
   public void reset() throws IOException {
      throw new UnsupportedOperationException();
   }

   @Override
   public long skip(long var1) throws IOException {
      var1 = super.skip(var1);
      if (var1 > 0L) {
         this.position = (int)((long)this.position + var1);
      }

      return var1;
   }
}
