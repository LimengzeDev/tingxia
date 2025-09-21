package com.google.android.exoplayer2.source.chunk;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSourceUtil;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.io.IOException;

public final class SingleSampleMediaChunk extends BaseMediaChunk {
   private boolean loadCompleted;
   private long nextLoadPosition;
   private final Format sampleFormat;
   private final int trackType;

   public SingleSampleMediaChunk(DataSource var1, DataSpec var2, Format var3, int var4, Object var5, long var6, long var8, long var10, int var12, Format var13) {
      super(var1, var2, var3, var4, var5, var6, var8, -9223372036854775807L, -9223372036854775807L, var10);
      this.trackType = var12;
      this.sampleFormat = var13;
   }

   @Override
   public void cancelLoad() {
   }

   @Override
   public boolean isLoadCompleted() {
      return this.loadCompleted;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void load() throws IOException {
      BaseMediaChunkOutput var7 = this.getOutput();
      var7.setSampleOffsetUs(0L);
      int var2 = this.trackType;
      int var1 = 0;
      TrackOutput var40 = var7.track(0, var2);
      var40.format(this.sampleFormat);

      label180: {
         Throwable var10000;
         label184: {
            long var5;
            try {
               DataSpec var8 = this.dataSpec.subrange(this.nextLoadPosition);
               var5 = this.dataSource.open(var8);
            } catch (Throwable var38) {
               var10000 = var38;
               boolean var10001 = false;
               break label184;
            }

            long var3 = var5;
            if (var5 != -1L) {
               try {
                  var3 = var5 + this.nextLoadPosition;
               } catch (Throwable var37) {
                  var10000 = var37;
                  boolean var43 = false;
                  break label184;
               }
            }

            DefaultExtractorInput var42;
            try {
               var42 = new DefaultExtractorInput(this.dataSource, this.nextLoadPosition, var3);
            } catch (Throwable var36) {
               var10000 = var36;
               boolean var44 = false;
               break label184;
            }

            while (var1 != -1) {
               try {
                  this.nextLoadPosition += (long)var1;
                  var1 = var40.sampleData(var42, Integer.MAX_VALUE, true);
               } catch (Throwable var35) {
                  var10000 = var35;
                  boolean var45 = false;
                  break label184;
               }
            }

            label163:
            try {
               var1 = (int)this.nextLoadPosition;
               var40.sampleMetadata(this.startTimeUs, 1, var1, 0, null);
               break label180;
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var46 = false;
               break label163;
            }
         }

         Throwable var41 = var10000;
         DataSourceUtil.closeQuietly(this.dataSource);
         throw var41;
      }

      DataSourceUtil.closeQuietly(this.dataSource);
      this.loadCompleted = true;
   }
}
