package org.jaudiotagger.audio.aiff;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Date;
import org.jaudiotagger.audio.generic.Utils;

public class CommentsChunk extends Chunk {
   private AiffAudioHeader aiffHeader;

   public CommentsChunk(ChunkHeader var1, RandomAccessFile var2, AiffAudioHeader var3) {
      super(var2, var1);
      this.aiffHeader = var3;
   }

   @Override
   public boolean readChunk() throws IOException {
      int var2 = Utils.readUint16(this.raf);

      for (int var1 = 0; var1 < var2; var1++) {
         Date var4 = AiffUtil.timestampToDate(Utils.readUint32(this.raf));
         Utils.readInt16(this.raf);
         int var3 = Utils.readUint16(this.raf);
         this.bytesLeft -= 8L;
         byte[] var5 = new byte[var3];
         this.raf.read(var5);
         this.bytesLeft -= (long)var3;
         String var6 = new String(var5);
         StringBuilder var8 = new StringBuilder();
         var8.append(var6);
         var8.append(" ");
         var8.append(AiffUtil.formatDate(var4));
         String var7 = var8.toString();
         this.aiffHeader.addComment(var7);
      }

      return true;
   }
}
