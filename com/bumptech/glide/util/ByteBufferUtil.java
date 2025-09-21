package com.bumptech.glide.util;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileChannel.MapMode;
import java.util.concurrent.atomic.AtomicReference;

public final class ByteBufferUtil {
   private static final AtomicReference<byte[]> BUFFER_REF = new AtomicReference<>();
   private static final int BUFFER_SIZE = 16384;

   private ByteBufferUtil() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ByteBuffer fromFile(File var0) throws IOException {
      FileChannel var5 = null;
      FileChannel var4 = null;

      RandomAccessFile var3;
      label340: {
         Throwable var10000;
         label339: {
            long var1;
            try {
               var1 = var0.length();
            } catch (Throwable var75) {
               var10000 = var75;
               boolean var10001 = false;
               break label339;
            }

            if (var1 <= 2147483647L) {
               label335:
               if (var1 != 0L) {
                  try {
                     var3 = new RandomAccessFile(var0, "r");
                  } catch (Throwable var74) {
                     var10000 = var74;
                     boolean var84 = false;
                     break label335;
                  }

                  FileChannel var76 = var4;

                  label345: {
                     try {
                        var4 = var3.getChannel();
                     } catch (Throwable var71) {
                        var10000 = var71;
                        boolean var85 = false;
                        break label345;
                     }

                     var76 = var4;

                     try {
                        var82 = var4.map(MapMode.READ_ONLY, 0L, var1).load();
                     } catch (Throwable var70) {
                        var10000 = var70;
                        boolean var86 = false;
                        break label345;
                     }

                     if (var4 != null) {
                        try {
                           var4.close();
                        } catch (IOException var69) {
                        }
                     }

                     try {
                        var3.close();
                     } catch (IOException var68) {
                     }

                     return var82;
                  }

                  Throwable var81 = var10000;
                  var5 = var76;
                  var77 = var81;
                  break label340;
               } else {
                  label328:
                  try {
                     IOException var78 = new IOException("File unsuitable for memory mapping");
                     throw var78;
                  } catch (Throwable var72) {
                     var10000 = var72;
                     boolean var87 = false;
                     break label328;
                  }
               }
            } else {
               label330:
               try {
                  IOException var79 = new IOException("File too large to map into memory");
                  throw var79;
               } catch (Throwable var73) {
                  var10000 = var73;
                  boolean var88 = false;
                  break label330;
               }
            }
         }

         var77 = var10000;
         var3 = null;
      }

      if (var5 != null) {
         try {
            var5.close();
         } catch (IOException var67) {
         }
      }

      if (var3 != null) {
         try {
            var3.close();
         } catch (IOException var66) {
         }
      }

      throw var77;
   }

   public static ByteBuffer fromStream(InputStream var0) throws IOException {
      ByteArrayOutputStream var4 = new ByteArrayOutputStream(16384);
      byte[] var3 = BUFFER_REF.getAndSet(null);
      byte[] var2 = var3;
      if (var3 == null) {
         var2 = new byte[16384];
      }

      while (true) {
         int var1 = var0.read(var2);
         if (var1 < 0) {
            BUFFER_REF.set(var2);
            byte[] var5 = var4.toByteArray();
            return (ByteBuffer)((Buffer)ByteBuffer.allocateDirect(var5.length).put(var5)).position(0);
         }

         var4.write(var2, 0, var1);
      }
   }

   private static ByteBufferUtil.SafeArray getSafeArray(ByteBuffer var0) {
      return !var0.isReadOnly() && var0.hasArray() ? new ByteBufferUtil.SafeArray(var0.array(), var0.arrayOffset(), var0.limit()) : null;
   }

   public static byte[] toBytes(ByteBuffer var0) {
      ByteBufferUtil.SafeArray var1 = getSafeArray(var0);
      byte[] var2;
      if (var1 != null && var1.offset == 0 && var1.limit == var1.data.length) {
         var2 = var0.array();
      } else {
         ByteBuffer var3 = var0.asReadOnlyBuffer();
         var2 = new byte[var3.limit()];
         ((Buffer)var3).position(0);
         var3.get(var2);
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void toFile(ByteBuffer var0, File var1) throws IOException {
      ((Buffer)var0).position(0);
      FileChannel var2 = null;
      Object var4 = null;

      RandomAccessFile var3;
      try {
         var3 = new RandomAccessFile(var1, "rw");
      } finally {
         ;
      }

      FileChannel var76 = (FileChannel)var4;

      label338: {
         Throwable var10000;
         label339: {
            try {
               var2 = var3.getChannel();
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var10001 = false;
               break label339;
            }

            var76 = var2;

            try {
               var2.write(var0);
            } catch (Throwable var73) {
               var10000 = var73;
               boolean var80 = false;
               break label339;
            }

            var76 = var2;

            try {
               var2.force(false);
            } catch (Throwable var72) {
               var10000 = var72;
               boolean var81 = false;
               break label339;
            }

            var76 = var2;

            try {
               var2.close();
            } catch (Throwable var71) {
               var10000 = var71;
               boolean var82 = false;
               break label339;
            }

            var76 = var2;

            label317:
            try {
               var3.close();
               break label338;
            } catch (Throwable var70) {
               var10000 = var70;
               boolean var83 = false;
               break label317;
            }
         }

         Throwable var75 = var10000;
         var2 = var76;
         RandomAccessFile var77 = var3;
         if (var76 != null) {
            try {
               var2.close();
            } catch (IOException var66) {
            }
         }

         if (var3 != null) {
            try {
               var77.close();
            } catch (IOException var65) {
            }
         }

         throw var75;
      }

      if (var2 != null) {
         try {
            var2.close();
         } catch (IOException var68) {
         }
      }

      try {
         var3.close();
      } catch (IOException var67) {
      }
   }

   public static InputStream toStream(ByteBuffer var0) {
      return new ByteBufferUtil.ByteBufferStream(var0);
   }

   public static void toStream(ByteBuffer var0, OutputStream var1) throws IOException {
      ByteBufferUtil.SafeArray var3 = getSafeArray(var0);
      if (var3 != null) {
         var1.write(var3.data, var3.offset, var3.offset + var3.limit);
      } else {
         byte[] var4 = BUFFER_REF.getAndSet(null);
         byte[] var5 = var4;
         if (var4 == null) {
            var5 = new byte[16384];
         }

         while (var0.remaining() > 0) {
            int var2 = Math.min(var0.remaining(), var5.length);
            var0.get(var5, 0, var2);
            var1.write(var5, 0, var2);
         }

         BUFFER_REF.set(var5);
      }
   }

   private static class ByteBufferStream extends InputStream {
      private static final int UNSET = -1;
      private final ByteBuffer byteBuffer;
      private int markPos = -1;

      ByteBufferStream(ByteBuffer var1) {
         this.byteBuffer = var1;
      }

      @Override
      public int available() {
         return this.byteBuffer.remaining();
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void mark(int var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.markPos = this.byteBuffer.position();
         } finally {
            // $VF: monitorexit
         }
      }

      @Override
      public boolean markSupported() {
         return true;
      }

      @Override
      public int read() {
         return !this.byteBuffer.hasRemaining() ? -1 : this.byteBuffer.get() & 0xFF;
      }

      @Override
      public int read(byte[] var1, int var2, int var3) throws IOException {
         if (!this.byteBuffer.hasRemaining()) {
            return -1;
         } else {
            var3 = Math.min(var3, this.available());
            this.byteBuffer.get(var1, var2, var3);
            return var3;
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void reset() throws IOException {
         synchronized (this){} // $VF: monitorenter 

         Throwable var10000;
         label75: {
            int var1;
            try {
               var1 = this.markPos;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label75;
            }

            label72:
            if (var1 != -1) {
               try {
                  ((Buffer)this.byteBuffer).position(var1);
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var16 = false;
                  break label72;
               }

               // $VF: monitorexit
               return;
            } else {
               label71:
               try {
                  IOException var15 = new IOException("Cannot reset to unset mark position");
                  throw var15;
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var17 = false;
                  break label71;
               }
            }
         }

         Throwable var2 = var10000;
         // $VF: monitorexit
         throw var2;
      }

      @Override
      public long skip(long var1) throws IOException {
         if (!this.byteBuffer.hasRemaining()) {
            return -1L;
         } else {
            var1 = Math.min(var1, (long)this.available());
            ByteBuffer var3 = this.byteBuffer;
            ((Buffer)var3).position((int)((long)var3.position() + var1));
            return var1;
         }
      }
   }

   static final class SafeArray {
      final byte[] data;
      final int limit;
      final int offset;

      SafeArray(byte[] var1, int var2, int var3) {
         this.data = var1;
         this.offset = var2;
         this.limit = var3;
      }
   }
}
