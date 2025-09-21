package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.FileHeader;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

public class FileHeaderReader implements ChunkReader {
   private static final GUID[] APPLYING = new GUID[]{GUID.GUID_FILE};

   protected FileHeaderReader() {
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
      BigInteger var7 = Utils.readBig64(var2);
      var2.skip(16L);
      BigInteger var9 = Utils.readBig64(var2);
      BigInteger var8 = Utils.readBig64(var2);
      BigInteger var6 = Utils.readBig64(var2);
      BigInteger var5 = Utils.readBig64(var2);
      FileHeader var10 = new FileHeader(
         var7,
         var9,
         var8,
         var6,
         Utils.readBig64(var2),
         Utils.readBig64(var2),
         var5,
         Utils.readUINT32(var2),
         Utils.readUINT32(var2),
         Utils.readUINT32(var2),
         Utils.readUINT32(var2)
      );
      var10.setPosition(var3);
      return var10;
   }
}
