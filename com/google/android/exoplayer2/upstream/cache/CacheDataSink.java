package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSink;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public final class CacheDataSink implements DataSink {
   public static final int DEFAULT_BUFFER_SIZE = 20480;
   public static final long DEFAULT_FRAGMENT_SIZE = 5242880L;
   private static final long MIN_RECOMMENDED_FRAGMENT_SIZE = 2097152L;
   private static final String TAG = "CacheDataSink";
   private final int bufferSize;
   private ReusableBufferedOutputStream bufferedOutputStream;
   private final Cache cache;
   private DataSpec dataSpec;
   private long dataSpecBytesWritten;
   private long dataSpecFragmentSize;
   private File file;
   private final long fragmentSize;
   private OutputStream outputStream;
   private long outputStreamBytesWritten;

   public CacheDataSink(Cache var1, long var2) {
      this(var1, var2, 20480);
   }

   public CacheDataSink(Cache var1, long var2, int var4) {
      boolean var6;
      if (var2 <= 0L && var2 != -1L) {
         var6 = false;
      } else {
         var6 = true;
      }

      Assertions.checkState(var6, "fragmentSize must be positive or C.LENGTH_UNSET.");
      long var7;
      int var5 = (var7 = var2 - -1L) == 0L ? 0 : (var7 < 0L ? -1 : 1);
      if (var5 && var2 < 2097152L) {
         Log.w("CacheDataSink", "fragmentSize is below the minimum recommended value of 2097152. This may cause poor cache performance.");
      }

      this.cache = Assertions.checkNotNull(var1);
      if (!var5) {
         var2 = Long.MAX_VALUE;
      }

      this.fragmentSize = var2;
      this.bufferSize = var4;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void closeCurrentOutputStream() throws IOException {
      OutputStream var1 = this.outputStream;
      if (var1 != null) {
         boolean var4 = false /* VF: Semaphore variable */;

         try {
            var4 = true;
            var1.flush();
            var4 = false;
         } finally {
            if (var4) {
               Util.closeQuietly(this.outputStream);
               this.outputStream = null;
               File var6 = Util.castNonNull(this.file);
               this.file = null;
               var6.delete();
            }
         }

         Util.closeQuietly(this.outputStream);
         this.outputStream = null;
         File var7 = Util.castNonNull(this.file);
         this.file = null;
         this.cache.commitFile(var7, this.outputStreamBytesWritten);
      }
   }

   private void openNextOutputStream(DataSpec var1) throws IOException {
      long var4 = var1.length;
      long var2 = -1L;
      if (var4 != -1L) {
         var2 = Math.min(var1.length - this.dataSpecBytesWritten, this.dataSpecFragmentSize);
      }

      this.file = this.cache.startFile(Util.castNonNull(var1.key), var1.position + this.dataSpecBytesWritten, var2);
      FileOutputStream var7 = new FileOutputStream(this.file);
      if (this.bufferSize > 0) {
         ReusableBufferedOutputStream var6 = this.bufferedOutputStream;
         if (var6 == null) {
            this.bufferedOutputStream = new ReusableBufferedOutputStream(var7, this.bufferSize);
         } else {
            var6.reset(var7);
         }

         this.outputStream = this.bufferedOutputStream;
      } else {
         this.outputStream = var7;
      }

      this.outputStreamBytesWritten = 0L;
   }

   @Override
   public void close() throws CacheDataSink.CacheDataSinkException {
      if (this.dataSpec != null) {
         try {
            this.closeCurrentOutputStream();
         } catch (IOException var2) {
            throw new CacheDataSink.CacheDataSinkException(var2);
         }
      }
   }

   @Override
   public void open(DataSpec var1) throws CacheDataSink.CacheDataSinkException {
      Assertions.checkNotNull(var1.key);
      if (var1.length == -1L && var1.isFlagSet(2)) {
         this.dataSpec = null;
      } else {
         this.dataSpec = var1;
         long var2;
         if (var1.isFlagSet(4)) {
            var2 = this.fragmentSize;
         } else {
            var2 = Long.MAX_VALUE;
         }

         this.dataSpecFragmentSize = var2;
         this.dataSpecBytesWritten = 0L;

         try {
            this.openNextOutputStream(var1);
         } catch (IOException var4) {
            throw new CacheDataSink.CacheDataSinkException(var4);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void write(byte[] var1, int var2, int var3) throws CacheDataSink.CacheDataSinkException {
      DataSpec var10 = this.dataSpec;
      if (var10 != null) {
         int var4 = 0;

         while (var4 < var3) {
            IOException var10000;
            label53: {
               try {
                  if (this.outputStreamBytesWritten == this.dataSpecFragmentSize) {
                     this.closeCurrentOutputStream();
                     this.openNextOutputStream(var10);
                  }
               } catch (IOException var14) {
                  var10000 = var14;
                  boolean var10001 = false;
                  break label53;
               }

               int var5;
               try {
                  var5 = (int)Math.min((long)(var3 - var4), this.dataSpecFragmentSize - this.outputStreamBytesWritten);
                  Util.castNonNull(this.outputStream).write(var1, var2 + var4, var5);
               } catch (IOException var13) {
                  var10000 = var13;
                  boolean var16 = false;
                  break label53;
               }

               var4 += var5;

               long var8;
               try {
                  var8 = this.outputStreamBytesWritten;
               } catch (IOException var12) {
                  var10000 = var12;
                  boolean var17 = false;
                  break label53;
               }

               long var6 = (long)var5;

               try {
                  this.outputStreamBytesWritten = var8 + var6;
                  this.dataSpecBytesWritten += var6;
                  continue;
               } catch (IOException var11) {
                  var10000 = var11;
                  boolean var18 = false;
               }
            }

            IOException var15 = var10000;
            throw new CacheDataSink.CacheDataSinkException(var15);
         }
      }
   }

   public static final class CacheDataSinkException extends Cache.CacheException {
      public CacheDataSinkException(IOException var1) {
         super(var1);
      }
   }

   public static final class Factory implements DataSink.Factory {
      private int bufferSize;
      private Cache cache;
      private long fragmentSize = 5242880L;

      public Factory() {
         this.bufferSize = 20480;
      }

      @Override
      public DataSink createDataSink() {
         return new CacheDataSink(Assertions.checkNotNull(this.cache), this.fragmentSize, this.bufferSize);
      }

      public CacheDataSink.Factory setBufferSize(int var1) {
         this.bufferSize = var1;
         return this;
      }

      public CacheDataSink.Factory setCache(Cache var1) {
         this.cache = var1;
         return this;
      }

      public CacheDataSink.Factory setFragmentSize(long var1) {
         this.fragmentSize = var1;
         return this;
      }
   }
}
