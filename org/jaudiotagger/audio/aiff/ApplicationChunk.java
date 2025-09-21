package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.io.RandomAccessFile;
import org.jaudiotagger.audio.generic.Utils;

public class ApplicationChunk extends Chunk {
   private AiffAudioHeader aiffHeader;

   public ApplicationChunk(ChunkHeader var1, RandomAccessFile var2, AiffAudioHeader var3) {
      super(var2, var1);
      this.aiffHeader = var3;
   }

   @Override
   public boolean readChunk() throws IOException {
      String var2 = Utils.readString(this.raf, 4);
      byte[] var1 = new byte[(int)(this.bytesLeft - 4L)];
      this.raf.readFully(var1);
      String var5;
      if (!"stoc".equals(var2) && !"pdos".equals(var2)) {
         var5 = null;
      } else {
         var5 = AiffUtil.bytesToPascalString(var1);
      }

      AiffAudioHeader var3 = this.aiffHeader;
      StringBuilder var4 = new StringBuilder();
      var4.append(var2);
      var4.append(": ");
      var4.append(var5);
      var3.addApplicationIdentifier(var4.toString());
      return true;
   }
}
