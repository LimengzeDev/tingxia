package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;

public final class InitializationChunk extends Chunk {
   private final ChunkExtractor chunkExtractor;
   private volatile boolean loadCanceled;
   private long nextLoadPosition;
   private ChunkExtractor.TrackOutputProvider trackOutputProvider;

   public InitializationChunk(DataSource var1, DataSpec var2, Format var3, int var4, Object var5, ChunkExtractor var6) {
      super(var1, var2, 2, var3, var4, var5, -9223372036854775807L, -9223372036854775807L);
      this.chunkExtractor = var6;
   }

   @Override
   public void cancelLoad() {
      this.loadCanceled = true;
   }

   public void init(ChunkExtractor.TrackOutputProvider var1) {
      this.trackOutputProvider = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void load() throws IOException {
      if (this.nextLoadPosition == 0L) {
         this.chunkExtractor.init(this.trackOutputProvider, -9223372036854775807L, -9223372036854775807L);
      }

      label156: {
         Throwable var10000;
         label155: {
            DefaultExtractorInput var2;
            try {
               DataSpec var3 = this.dataSpec.subrange(this.nextLoadPosition);
               var2 = new DefaultExtractorInput(this.dataSource, var3.position, this.dataSource.open(var3));
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label155;
            }

            while (true) {
               boolean var16 = false /* VF: Semaphore variable */;

               label151: {
                  boolean var1;
                  try {
                     var16 = true;
                     if (this.loadCanceled) {
                        var16 = false;
                        break label151;
                     }

                     var1 = this.chunkExtractor.read(var2);
                     var16 = false;
                  } finally {
                     if (var16) {
                        try {
                           this.nextLoadPosition = var2.getPosition() - this.dataSpec.position;
                        } catch (Throwable var21) {
                           var10000 = var21;
                           boolean var29 = false;
                           break;
                        }
                     }
                  }

                  if (var1) {
                     continue;
                  }
               }

               try {
                  this.nextLoadPosition = var2.getPosition() - this.dataSpec.position;
                  break label156;
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var30 = false;
                  break;
               }
            }
         }

         Throwable var25 = var10000;
         DataSourceUtil.closeQuietly(this.dataSource);
         throw var25;
      }

      DataSourceUtil.closeQuietly(this.dataSource);
   }
}
