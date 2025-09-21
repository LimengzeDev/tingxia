package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.EncodingChunk;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

class EncodingChunkReader implements ChunkReader {
   private static final GUID[] APPLYING = new GUID[]{GUID.GUID_ENCODING};

   protected EncodingChunkReader() {
   }

   @Override
   public boolean canFail() {
      return false;
   }

   @Override
   public GUID[] getApplyingIds() {
      return (GUID[])APPLYING.clone();
   }

   @Override
   public Chunk read(GUID var1, InputStream var2, long var3) throws IOException {
      BigInteger var8 = Utils.readBig64(var2);
      EncodingChunk var10 = new EncodingChunk(var8);
      var2.skip(20L);
      int var7 = Utils.readUINT16(var2);
      int var6 = 46;

      for (int var5 = 0; var5 < var7; var5++) {
         String var9 = Utils.readCharacterSizedString(var2);
         var10.addString(var9);
         var6 += var9.length() * 2 + 4;
      }

      var2.skip(var8.longValue() - (long)var6);
      var10.setPosition(var3);
      return var10;
   }
}
