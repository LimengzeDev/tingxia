package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;

public class ContainerMediaChunk extends BaseMediaChunk {
   private final int chunkCount;
   private final ChunkExtractor chunkExtractor;
   private volatile boolean loadCanceled;
   private boolean loadCompleted;
   private long nextLoadPosition;
   private final long sampleOffsetUs;

   public ContainerMediaChunk(
      DataSource var1,
      DataSpec var2,
      Format var3,
      int var4,
      Object var5,
      long var6,
      long var8,
      long var10,
      long var12,
      long var14,
      int var16,
      long var17,
      ChunkExtractor var19
   ) {
      super(var1, var2, var3, var4, var5, var6, var8, var10, var12, var14);
      this.chunkCount = var16;
      this.sampleOffsetUs = var17;
      this.chunkExtractor = var19;
   }

   @Override
   public final void cancelLoad() {
      this.loadCanceled = true;
   }

   @Override
   public long getNextChunkIndex() {
      return this.chunkIndex + (long)this.chunkCount;
   }

   protected ChunkExtractor.TrackOutputProvider getTrackOutputProvider(BaseMediaChunkOutput var1) {
      return var1;
   }

   @Override
   public boolean isLoadCompleted() {
      return this.loadCompleted;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void load() throws IOException {
      if (this.nextLoadPosition == 0L) {
         BaseMediaChunkOutput var7 = this.getOutput();
         var7.setSampleOffsetUs(this.sampleOffsetUs);
         ChunkExtractor var6 = this.chunkExtractor;
         ChunkExtractor.TrackOutputProvider var32 = this.getTrackOutputProvider(var7);
         long var1 = this.clippedStartTimeUs;
         long var3 = -9223372036854775807L;
         if (var1 == -9223372036854775807L) {
            var1 = -9223372036854775807L;
         } else {
            var1 = this.clippedStartTimeUs - this.sampleOffsetUs;
         }

         if (this.clippedEndTimeUs != -9223372036854775807L) {
            var3 = this.clippedEndTimeUs - this.sampleOffsetUs;
         }

         var6.init(var32, var1, var3);
      }

      label186: {
         Throwable var10000;
         label185: {
            DefaultExtractorInput var30;
            try {
               DataSpec var33 = this.dataSpec.subrange(this.nextLoadPosition);
               var30 = new DefaultExtractorInput(this.dataSource, var33.position, this.dataSource.open(var33));
            } catch (Throwable var27) {
               var10000 = var27;
               boolean var10001 = false;
               break label185;
            }

            while (true) {
               boolean var20 = false /* VF: Semaphore variable */;

               label181: {
                  boolean var5;
                  try {
                     var20 = true;
                     if (this.loadCanceled) {
                        var20 = false;
                        break label181;
                     }

                     var5 = this.chunkExtractor.read(var30);
                     var20 = false;
                  } finally {
                     if (var20) {
                        try {
                           this.nextLoadPosition = var30.getPosition() - this.dataSpec.position;
                        } catch (Throwable var25) {
                           var10000 = var25;
                           boolean var37 = false;
                           break;
                        }
                     }
                  }

                  if (var5) {
                     continue;
                  }
               }

               try {
                  this.nextLoadPosition = var30.getPosition() - this.dataSpec.position;
                  break label186;
               } catch (Throwable var26) {
                  var10000 = var26;
                  boolean var38 = false;
                  break;
               }
            }
         }

         Throwable var31 = var10000;
         DataSourceUtil.closeQuietly(this.dataSource);
         throw var31;
      }

      DataSourceUtil.closeQuietly(this.dataSource);
      this.loadCompleted = this.loadCanceled ^ true;
   }
}
