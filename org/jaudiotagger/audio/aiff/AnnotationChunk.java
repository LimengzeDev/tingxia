package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.io.RandomAccessFile;

public class AnnotationChunk extends TextChunk {
   private AiffAudioHeader aiffHeader;

   public AnnotationChunk(ChunkHeader var1, RandomAccessFile var2, AiffAudioHeader var3) {
      super(var1, var2);
      this.aiffHeader = var3;
   }

   @Override
   public boolean readChunk() throws IOException {
      if (!super.readChunk()) {
         return false;
      } else {
         this.aiffHeader.addAnnotation(this.chunkText);
         return true;
      }
   }
}
