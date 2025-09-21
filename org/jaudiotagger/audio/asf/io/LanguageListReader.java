package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.data.LanguageList;
import org.jaudiotagger.audio.asf.util.Utils;

public class LanguageListReader implements ChunkReader {
   static final boolean $assertionsDisabled = false;
   private static final GUID[] APPLYING = new GUID[]{GUID.GUID_LANGUAGE_LIST};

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
      int var6 = Utils.readUINT16(var2);
      LanguageList var8 = new LanguageList(var3, var7);

      for (int var5 = 0; var5 < var6; var5++) {
         var8.addLanguage(Utils.readFixedSizeUTF16Str(var2, var2.read() & 0xFF));
      }

      return var8;
   }
}
