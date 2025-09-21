package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

final class ChunkHeaderReader implements ChunkReader {
   private static final GUID[] APPLYING = new GUID[]{GUID.GUID_UNSPECIFIED};
   private static final ChunkHeaderReader INSTANCE = new ChunkHeaderReader();

   private ChunkHeaderReader() {
   }

   public static ChunkHeaderReader getInstance() {
      return INSTANCE;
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
      BigInteger var5 = Utils.readBig64(var2);
      var2.skip(var5.longValue() - 24L);
      return new Chunk(var1, var3, var5);
   }
}
