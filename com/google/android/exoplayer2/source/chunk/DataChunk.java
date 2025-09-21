package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.Arrays;

public abstract class DataChunk extends Chunk {
   private static final int READ_GRANULARITY = 16384;
   private byte[] data;
   private volatile boolean loadCanceled;

   public DataChunk(DataSource var1, DataSpec var2, int var3, Format var4, int var5, Object var6, byte[] var7) {
      super(var1, var2, var3, var4, var5, var6, -9223372036854775807L, -9223372036854775807L);
      if (var7 == null) {
         var7 = Util.EMPTY_BYTE_ARRAY;
      }

      this.data = var7;
   }

   private void maybeExpandData(int var1) {
      byte[] var2 = this.data;
      if (var2.length < var1 + 16384) {
         this.data = Arrays.copyOf(var2, var2.length + 16384);
      }
   }

   @Override
   public final void cancelLoad() {
      this.loadCanceled = true;
   }

   protected abstract void consume(byte[] var1, int var2) throws IOException;

   public byte[] getDataHolder() {
      return this.data;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void load() throws IOException {
      label127: {
         Throwable var10000;
         label129: {
            try {
               this.dataSource.open(this.dataSpec);
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var10001 = false;
               break label129;
            }

            int var2 = 0;
            int var1 = 0;

            while (var2 != -1) {
               int var3;
               try {
                  if (this.loadCanceled) {
                     break;
                  }

                  this.maybeExpandData(var1);
                  var3 = this.dataSource.read(this.data, var1, 16384);
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var17 = false;
                  break label129;
               }

               var2 = var3;
               if (var3 != -1) {
                  var1 += var3;
                  var2 = var3;
               }
            }

            label112:
            try {
               if (!this.loadCanceled) {
                  this.consume(this.data, var1);
               }
               break label127;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var18 = false;
               break label112;
            }
         }

         Throwable var4 = var10000;
         DataSourceUtil.closeQuietly(this.dataSource);
         throw var4;
      }

      DataSourceUtil.closeQuietly(this.dataSource);
   }
}
