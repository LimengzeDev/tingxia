package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.EncryptionChunk;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

class EncryptionChunkReader implements ChunkReader {
   private static final GUID[] APPLYING = new GUID[]{GUID.GUID_CONTENT_ENCRYPTION};

   protected EncryptionChunkReader() {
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
      EncryptionChunk var10 = new EncryptionChunk(Utils.readBig64(var2));
      int var5 = (int)Utils.readUINT32(var2);
      byte[] var9 = new byte[var5 + 1];
      var2.read(var9, 0, var5);
      var9[var5] = 0;
      var5 = (int)Utils.readUINT32(var2);
      byte[] var6 = new byte[var5 + 1];
      var2.read(var6, 0, var5);
      var6[var5] = 0;
      var5 = (int)Utils.readUINT32(var2);
      byte[] var8 = new byte[var5 + 1];
      var2.read(var8, 0, var5);
      var8[var5] = 0;
      var5 = (int)Utils.readUINT32(var2);
      byte[] var7 = new byte[var5 + 1];
      var2.read(var7, 0, var5);
      var7[var5] = 0;
      var10.setSecretData(new String(var9));
      var10.setProtectionType(new String(var6));
      var10.setKeyID(new String(var8));
      var10.setLicenseURL(new String(var7));
      var10.setPosition(var3);
      return var10;
   }
}
