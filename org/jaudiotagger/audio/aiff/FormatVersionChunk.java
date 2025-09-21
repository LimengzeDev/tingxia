package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Date;
import org.jaudiotagger.audio.generic.Utils;

public class FormatVersionChunk extends Chunk {
   private AiffAudioHeader aiffHeader;

   public FormatVersionChunk(ChunkHeader var1, RandomAccessFile var2, AiffAudioHeader var3) {
      super(var2, var1);
      this.aiffHeader = var3;
   }

   @Override
   public boolean readChunk() throws IOException {
      Date var1 = AiffUtil.timestampToDate(Utils.readUint32(this.raf));
      this.aiffHeader.setTimestamp(var1);
      return true;
   }
}
