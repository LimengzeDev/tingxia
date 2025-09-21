package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

public final class Ac4Extractor implements Extractor {
   public static final ExtractorsFactory FACTORY = Ac4Extractor$$ExternalSyntheticLambda0.INSTANCE;
   private static final int FRAME_HEADER_SIZE = 7;
   private static final int MAX_SNIFF_BYTES = 8192;
   private static final int READ_BUFFER_SIZE = 16384;
   private final Ac4Reader reader = new Ac4Reader();
   private final ParsableByteArray sampleData = new ParsableByteArray(16384);
   private boolean startedPacket;

   @Override
   public void init(ExtractorOutput var1) {
      this.reader.createTracks(var1, new TsPayloadReader.TrackIdGenerator(0, 1));
      var1.endTracks();
      var1.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      int var3 = var1.read(this.sampleData.getData(), 0, 16384);
      if (var3 == -1) {
         return -1;
      } else {
         this.sampleData.setPosition(0);
         this.sampleData.setLimit(var3);
         if (!this.startedPacket) {
            this.reader.packetStarted(0L, 4);
            this.startedPacket = true;
         }

         this.reader.consume(this.sampleData);
         return 0;
      }
   }

   @Override
   public void release() {
   }

   @Override
   public void seek(long var1, long var3) {
      this.startedPacket = false;
      this.reader.seek();
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      ParsableByteArray var6 = new ParsableByteArray(10);
      int var2 = 0;

      while (true) {
         var1.peekFully(var6.getData(), 0, 10);
         var6.setPosition(0);
         if (var6.readUnsignedInt24() != 4801587) {
            var1.resetPeekPosition();
            var1.advancePeekPosition(var2);
            int var7 = var2;

            while (true) {
               int var4 = 0;

               while (true) {
                  var1.peekFully(var6.getData(), 0, 7);
                  var6.setPosition(0);
                  int var5 = var6.readUnsignedShort();
                  if (var5 != 44096 && var5 != 44097) {
                     var1.resetPeekPosition();
                     if (++var7 - var2 >= 8192) {
                        return false;
                     }

                     var1.advancePeekPosition(var7);
                     break;
                  }

                  if (++var4 >= 4) {
                     return true;
                  }

                  var5 = Ac4Util.parseAc4SyncframeSize(var6.getData(), var5);
                  if (var5 == -1) {
                     return false;
                  }

                  var1.advancePeekPosition(var5 - 7);
               }
            }
         }

         var6.skipBytes(3);
         int var3 = var6.readSynchSafeInt();
         var2 += var3 + 10;
         var1.advancePeekPosition(var3);
      }
   }
}
