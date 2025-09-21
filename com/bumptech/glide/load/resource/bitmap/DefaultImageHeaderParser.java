package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.engine.bitmap_recycle.ArrayPool;
import com.bumptech.glide.util.Preconditions;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

public final class DefaultImageHeaderParser implements ImageHeaderParser {
   private static final int[] BYTES_PER_FORMAT = new int[]{0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};
   static final int EXIF_MAGIC_NUMBER = 65496;
   static final int EXIF_SEGMENT_TYPE = 225;
   private static final int GIF_HEADER = 4671814;
   private static final int INTEL_TIFF_MAGIC_NUMBER = 18761;
   private static final String JPEG_EXIF_SEGMENT_PREAMBLE = "Exif\u0000\u0000";
   static final byte[] JPEG_EXIF_SEGMENT_PREAMBLE_BYTES = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
   private static final int MARKER_EOI = 217;
   private static final int MOTOROLA_TIFF_MAGIC_NUMBER = 19789;
   private static final int ORIENTATION_TAG_TYPE = 274;
   private static final int PNG_HEADER = -1991225785;
   private static final int RIFF_HEADER = 1380533830;
   private static final int SEGMENT_SOS = 218;
   static final int SEGMENT_START_ID = 255;
   private static final String TAG = "DfltImageHeaderParser";
   private static final int VP8_HEADER = 1448097792;
   private static final int VP8_HEADER_MASK = -256;
   private static final int VP8_HEADER_TYPE_EXTENDED = 88;
   private static final int VP8_HEADER_TYPE_LOSSLESS = 76;
   private static final int VP8_HEADER_TYPE_MASK = 255;
   private static final int WEBP_EXTENDED_ALPHA_FLAG = 16;
   private static final int WEBP_HEADER = 1464156752;
   private static final int WEBP_LOSSLESS_ALPHA_FLAG = 8;

   private static int calcTagOffset(int var0, int var1) {
      return var0 + 2 + var1 * 12;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private int getOrientation(DefaultImageHeaderParser.Reader var1, ArrayPool var2) throws IOException {
      int var3;
      boolean var4;
      try {
         var3 = var1.getUInt16();
         var4 = handles(var3);
      } catch (DefaultImageHeaderParser.Reader.EndOfFileException var20) {
         boolean var10001 = false;
         return -1;
      }

      if (!var4) {
         try {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
               StringBuilder var21 = new StringBuilder();
               var21.append("Parser doesn't handle magic number: ");
               var21.append(var3);
               Log.d("DfltImageHeaderParser", var21.toString());
            }

            return -1;
         } catch (DefaultImageHeaderParser.Reader.EndOfFileException var15) {
            boolean var24 = false;
         }
      } else {
         try {
            var3 = this.moveToExifSegmentAndGetLength(var1);
         } catch (DefaultImageHeaderParser.Reader.EndOfFileException var19) {
            boolean var25 = false;
            return -1;
         }

         if (var3 == -1) {
            try {
               if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                  Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
               }

               return -1;
            } catch (DefaultImageHeaderParser.Reader.EndOfFileException var16) {
               boolean var26 = false;
            }
         } else {
            byte[] var5;
            try {
               var5 = var2.get(var3, byte[].class);
            } catch (DefaultImageHeaderParser.Reader.EndOfFileException var18) {
               boolean var27 = false;
               return -1;
            }

            try {
               var3 = this.parseExifSegment(var1, var5, var3);
            } finally {
               try {
                  var2.put(var5);
               } catch (DefaultImageHeaderParser.Reader.EndOfFileException var14) {
                  boolean var28 = false;
                  return -1;
               }
            }

            return var3;
         }
      }

      return -1;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private ImageHeaderParser.ImageType getType(DefaultImageHeaderParser.Reader var1) throws IOException {
      int var2;
      try {
         var2 = var1.getUInt16();
      } catch (DefaultImageHeaderParser.Reader.EndOfFileException var22) {
         boolean var10001 = false;
         return ImageHeaderParser.ImageType.UNKNOWN;
      }

      if (var2 == 65496) {
         try {
            return ImageHeaderParser.ImageType.JPEG;
         } catch (DefaultImageHeaderParser.Reader.EndOfFileException var4) {
            boolean var50 = false;
         }
      } else {
         try {
            var2 = var2 << 8 | var1.getUInt8();
         } catch (DefaultImageHeaderParser.Reader.EndOfFileException var21) {
            boolean var31 = false;
            return ImageHeaderParser.ImageType.UNKNOWN;
         }

         if (var2 == 4671814) {
            try {
               return ImageHeaderParser.ImageType.GIF;
            } catch (DefaultImageHeaderParser.Reader.EndOfFileException var5) {
               boolean var49 = false;
            }
         } else {
            try {
               var2 = var2 << 8 | var1.getUInt8();
            } catch (DefaultImageHeaderParser.Reader.EndOfFileException var20) {
               boolean var32 = false;
               return ImageHeaderParser.ImageType.UNKNOWN;
            }

            if (var2 == -1991225785) {
               try {
                  var1.skip(21L);
               } catch (DefaultImageHeaderParser.Reader.EndOfFileException var9) {
                  boolean var44 = false;
                  return ImageHeaderParser.ImageType.UNKNOWN;
               }

               label100: {
                  label99: {
                     try {
                        if (var1.getUInt8() >= 3) {
                           var26 = ImageHeaderParser.ImageType.PNG_A;
                           break label99;
                        }
                     } catch (DefaultImageHeaderParser.Reader.EndOfFileException var8) {
                        boolean var45 = false;
                        break label100;
                     }

                     try {
                        var26 = ImageHeaderParser.ImageType.PNG;
                     } catch (DefaultImageHeaderParser.Reader.EndOfFileException var7) {
                        boolean var46 = false;
                        break label100;
                     }
                  }

                  try {
                     return var26;
                  } catch (DefaultImageHeaderParser.Reader.EndOfFileException var6) {
                     boolean var47 = false;
                  }
               }

               try {
                  return ImageHeaderParser.ImageType.PNG;
               } catch (DefaultImageHeaderParser.Reader.EndOfFileException var3) {
                  boolean var48 = false;
               }
            } else if (var2 != 1380533830) {
               try {
                  return ImageHeaderParser.ImageType.UNKNOWN;
               } catch (DefaultImageHeaderParser.Reader.EndOfFileException var10) {
                  boolean var43 = false;
               }
            } else {
               try {
                  var1.skip(4L);
                  if ((var1.getUInt16() << 16 | var1.getUInt16()) != 1464156752) {
                     return ImageHeaderParser.ImageType.UNKNOWN;
                  }
               } catch (DefaultImageHeaderParser.Reader.EndOfFileException var23) {
                  boolean var33 = false;
                  return ImageHeaderParser.ImageType.UNKNOWN;
               }

               try {
                  var2 = var1.getUInt16() << 16 | var1.getUInt16();
               } catch (DefaultImageHeaderParser.Reader.EndOfFileException var19) {
                  boolean var34 = false;
                  return ImageHeaderParser.ImageType.UNKNOWN;
               }

               if ((var2 & -256) != 1448097792) {
                  try {
                     return ImageHeaderParser.ImageType.UNKNOWN;
                  } catch (DefaultImageHeaderParser.Reader.EndOfFileException var11) {
                     boolean var35 = false;
                  }
               } else {
                  var2 &= 255;
                  if (var2 == 88) {
                     label118: {
                        try {
                           var1.skip(4L);
                           if ((var1.getUInt8() & 16) != 0) {
                              var24 = ImageHeaderParser.ImageType.WEBP_A;
                              break label118;
                           }
                        } catch (DefaultImageHeaderParser.Reader.EndOfFileException var14) {
                           boolean var36 = false;
                           return ImageHeaderParser.ImageType.UNKNOWN;
                        }

                        try {
                           var24 = ImageHeaderParser.ImageType.WEBP;
                        } catch (DefaultImageHeaderParser.Reader.EndOfFileException var13) {
                           boolean var37 = false;
                           return ImageHeaderParser.ImageType.UNKNOWN;
                        }
                     }

                     try {
                        return var24;
                     } catch (DefaultImageHeaderParser.Reader.EndOfFileException var12) {
                        boolean var38 = false;
                     }
                  } else if (var2 == 76) {
                     label129: {
                        try {
                           var1.skip(4L);
                           if ((var1.getUInt8() & 8) != 0) {
                              var25 = ImageHeaderParser.ImageType.WEBP_A;
                              break label129;
                           }
                        } catch (DefaultImageHeaderParser.Reader.EndOfFileException var17) {
                           boolean var39 = false;
                           return ImageHeaderParser.ImageType.UNKNOWN;
                        }

                        try {
                           var25 = ImageHeaderParser.ImageType.WEBP;
                        } catch (DefaultImageHeaderParser.Reader.EndOfFileException var16) {
                           boolean var40 = false;
                           return ImageHeaderParser.ImageType.UNKNOWN;
                        }
                     }

                     try {
                        return var25;
                     } catch (DefaultImageHeaderParser.Reader.EndOfFileException var15) {
                        boolean var41 = false;
                     }
                  } else {
                     try {
                        return ImageHeaderParser.ImageType.WEBP;
                     } catch (DefaultImageHeaderParser.Reader.EndOfFileException var18) {
                        boolean var42 = false;
                     }
                  }
               }
            }
         }
      }

      return ImageHeaderParser.ImageType.UNKNOWN;
   }

   private static boolean handles(int var0) {
      boolean var1;
      if ((var0 & 65496) != 65496 && var0 != 19789 && var0 != 18761) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean hasJpegExifPreamble(byte[] var1, int var2) {
      boolean var4 = false;
      boolean var3;
      if (var1 != null && var2 > JPEG_EXIF_SEGMENT_PREAMBLE_BYTES.length) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         var2 = 0;

         while (true) {
            byte[] var5 = JPEG_EXIF_SEGMENT_PREAMBLE_BYTES;
            if (var2 >= var5.length) {
               break;
            }

            if (var1[var2] != var5[var2]) {
               var3 = var4;
               break;
            }

            var2++;
         }
      }

      return var3;
   }

   private int moveToExifSegmentAndGetLength(DefaultImageHeaderParser.Reader var1) throws IOException {
      while (true) {
         int var2 = var1.getUInt8();
         if (var2 != 255) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
               StringBuilder var9 = new StringBuilder();
               var9.append("Unknown segmentId=");
               var9.append(var2);
               Log.d("DfltImageHeaderParser", var9.toString());
            }

            return -1;
         }

         short var3 = var1.getUInt8();
         if (var3 == 218) {
            return -1;
         }

         if (var3 == 217) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
               Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
            }

            return -1;
         }

         var2 = var1.getUInt16() - 2;
         if (var3 != 225) {
            long var6 = (long)var2;
            long var4 = var1.skip(var6);
            if (var4 == var6) {
               continue;
            }

            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
               StringBuilder var8 = new StringBuilder();
               var8.append("Unable to skip enough data, type: ");
               var8.append((int)var3);
               var8.append(", wanted to skip: ");
               var8.append(var2);
               var8.append(", but actually skipped: ");
               var8.append(var4);
               Log.d("DfltImageHeaderParser", var8.toString());
            }

            return -1;
         }

         return var2;
      }
   }

   private static int parseExifSegment(DefaultImageHeaderParser.RandomAccessReader var0) {
      short var1 = var0.getInt16(6);
      ByteOrder var12;
      if (var1 != 18761) {
         if (var1 != 19789) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
               StringBuilder var8 = new StringBuilder();
               var8.append("Unknown endianness = ");
               var8.append((int)var1);
               Log.d("DfltImageHeaderParser", var8.toString());
            }

            var12 = ByteOrder.BIG_ENDIAN;
         } else {
            var12 = ByteOrder.BIG_ENDIAN;
         }
      } else {
         var12 = ByteOrder.LITTLE_ENDIAN;
      }

      var0.order(var12);
      int var2 = var0.getInt32(10) + 6;
      short var3 = var0.getInt16(var2);

      for (int var9 = 0; var9 < var3; var9++) {
         int var7 = calcTagOffset(var2, var9);
         short var4 = var0.getInt16(var7);
         if (var4 == 274) {
            int var6 = var0.getInt16(var7 + 2);
            if (var6 >= 1 && var6 <= 12) {
               int var5 = var0.getInt32(var7 + 4);
               if (var5 < 0) {
                  if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                     Log.d("DfltImageHeaderParser", "Negative tiff component count");
                  }
               } else {
                  if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                     StringBuilder var14 = new StringBuilder();
                     var14.append("Got tagIndex=");
                     var14.append(var9);
                     var14.append(" tagType=");
                     var14.append((int)var4);
                     var14.append(" formatCode=");
                     var14.append(var6);
                     var14.append(" componentCount=");
                     var14.append(var5);
                     Log.d("DfltImageHeaderParser", var14.toString());
                  }

                  var5 += BYTES_PER_FORMAT[var6];
                  if (var5 > 4) {
                     if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        StringBuilder var15 = new StringBuilder();
                        var15.append("Got byte count > 4, not orientation, continuing, formatCode=");
                        var15.append(var6);
                        Log.d("DfltImageHeaderParser", var15.toString());
                     }
                  } else {
                     var6 = var7 + 8;
                     if (var6 >= 0 && var6 <= var0.length()) {
                        if (var5 >= 0 && var5 + var6 <= var0.length()) {
                           return var0.getInt16(var6);
                        }

                        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                           StringBuilder var17 = new StringBuilder();
                           var17.append("Illegal number of bytes for TI tag data tagType=");
                           var17.append((int)var4);
                           Log.d("DfltImageHeaderParser", var17.toString());
                        }
                     } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        StringBuilder var16 = new StringBuilder();
                        var16.append("Illegal tagValueOffset=");
                        var16.append(var6);
                        var16.append(" tagType=");
                        var16.append((int)var4);
                        Log.d("DfltImageHeaderParser", var16.toString());
                     }
                  }
               }
            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
               StringBuilder var13 = new StringBuilder();
               var13.append("Got invalid format code = ");
               var13.append(var6);
               Log.d("DfltImageHeaderParser", var13.toString());
            }
         }
      }

      return -1;
   }

   private int parseExifSegment(DefaultImageHeaderParser.Reader var1, byte[] var2, int var3) throws IOException {
      int var4 = var1.read(var2, var3);
      if (var4 != var3) {
         if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Unable to read exif segment data, length: ");
            var5.append(var3);
            var5.append(", actually read: ");
            var5.append(var4);
            Log.d("DfltImageHeaderParser", var5.toString());
         }

         return -1;
      } else if (this.hasJpegExifPreamble(var2, var3)) {
         return parseExifSegment(new DefaultImageHeaderParser.RandomAccessReader(var2, var3));
      } else {
         if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
         }

         return -1;
      }
   }

   @Override
   public int getOrientation(InputStream var1, ArrayPool var2) throws IOException {
      return this.getOrientation(new DefaultImageHeaderParser.StreamReader(Preconditions.checkNotNull(var1)), Preconditions.checkNotNull(var2));
   }

   @Override
   public int getOrientation(ByteBuffer var1, ArrayPool var2) throws IOException {
      return this.getOrientation(new DefaultImageHeaderParser.ByteBufferReader(Preconditions.checkNotNull(var1)), Preconditions.checkNotNull(var2));
   }

   @Override
   public ImageHeaderParser.ImageType getType(InputStream var1) throws IOException {
      return this.getType(new DefaultImageHeaderParser.StreamReader(Preconditions.checkNotNull(var1)));
   }

   @Override
   public ImageHeaderParser.ImageType getType(ByteBuffer var1) throws IOException {
      return this.getType(new DefaultImageHeaderParser.ByteBufferReader(Preconditions.checkNotNull(var1)));
   }

   private static final class ByteBufferReader implements DefaultImageHeaderParser.Reader {
      private final ByteBuffer byteBuffer;

      ByteBufferReader(ByteBuffer var1) {
         this.byteBuffer = var1;
         var1.order(ByteOrder.BIG_ENDIAN);
      }

      @Override
      public int getUInt16() throws DefaultImageHeaderParser.Reader.EndOfFileException {
         return this.getUInt8() << 8 | this.getUInt8();
      }

      @Override
      public short getUInt8() throws DefaultImageHeaderParser.Reader.EndOfFileException {
         if (this.byteBuffer.remaining() >= 1) {
            return (short)(this.byteBuffer.get() & 255);
         } else {
            throw new DefaultImageHeaderParser.Reader.EndOfFileException();
         }
      }

      @Override
      public int read(byte[] var1, int var2) {
         var2 = Math.min(var2, this.byteBuffer.remaining());
         if (var2 == 0) {
            return -1;
         } else {
            this.byteBuffer.get(var1, 0, var2);
            return var2;
         }
      }

      @Override
      public long skip(long var1) {
         int var3 = (int)Math.min((long)this.byteBuffer.remaining(), var1);
         ByteBuffer var4 = this.byteBuffer;
         ((Buffer)var4).position(var4.position() + var3);
         return (long)var3;
      }
   }

   private static final class RandomAccessReader {
      private final ByteBuffer data;

      RandomAccessReader(byte[] var1, int var2) {
         this.data = (ByteBuffer)((Buffer)ByteBuffer.wrap(var1).order(ByteOrder.BIG_ENDIAN)).limit(var2);
      }

      private boolean isAvailable(int var1, int var2) {
         boolean var3;
         if (this.data.remaining() - var1 >= var2) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      short getInt16(int var1) {
         short var2;
         if (this.isAvailable(var1, 2)) {
            var2 = this.data.getShort(var1);
         } else {
            var2 = -1;
         }

         return var2;
      }

      int getInt32(int var1) {
         if (this.isAvailable(var1, 4)) {
            var1 = this.data.getInt(var1);
         } else {
            var1 = -1;
         }

         return var1;
      }

      int length() {
         return this.data.remaining();
      }

      void order(ByteOrder var1) {
         this.data.order(var1);
      }
   }

   private interface Reader {
      int getUInt16() throws IOException;

      short getUInt8() throws IOException;

      int read(byte[] var1, int var2) throws IOException;

      long skip(long var1) throws IOException;

      public static final class EndOfFileException extends IOException {
         private static final long serialVersionUID = 1L;

         EndOfFileException() {
            super("Unexpectedly reached end of a file");
         }
      }
   }

   private static final class StreamReader implements DefaultImageHeaderParser.Reader {
      private final InputStream is;

      StreamReader(InputStream var1) {
         this.is = var1;
      }

      @Override
      public int getUInt16() throws IOException {
         return this.getUInt8() << 8 | this.getUInt8();
      }

      @Override
      public short getUInt8() throws IOException {
         int var1 = this.is.read();
         if (var1 != -1) {
            return (short)var1;
         } else {
            throw new DefaultImageHeaderParser.Reader.EndOfFileException();
         }
      }

      @Override
      public int read(byte[] var1, int var2) throws IOException {
         int var4 = 0;
         int var3 = 0;

         int var5;
         while (true) {
            var5 = var3;
            if (var4 >= var2) {
               break;
            }

            var3 = this.is.read(var1, var4, var2 - var4);
            var5 = var3;
            if (var3 == -1) {
               break;
            }

            var4 += var3;
         }

         if (var4 == 0 && var5 == -1) {
            throw new DefaultImageHeaderParser.Reader.EndOfFileException();
         } else {
            return var4;
         }
      }

      @Override
      public long skip(long var1) throws IOException {
         if (var1 < 0L) {
            return 0L;
         } else {
            long var3 = var1;

            while (var3 > 0L) {
               long var5 = this.is.skip(var3);
               if (var5 <= 0L) {
                  if (this.is.read() == -1) {
                     break;
                  }

                  var5 = 1L;
               }

               var3 -= var5;
            }

            return var1 - var3;
         }
      }
   }
}
