package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.io.RandomAccessFile;

public abstract class TextChunk extends Chunk {
   private AiffAudioHeader aiffHeader;
   protected String chunkText;

   public TextChunk(ChunkHeader var1, RandomAccessFile var2) {
      super(var2, var1);
   }

   @Override
   public boolean readChunk() throws IOException {
      byte[] var1 = new byte[(int)this.bytesLeft];
      this.raf.read(var1);
      this.chunkText = new String(var1, "ISO-8859-1");
      return true;
   }
}
