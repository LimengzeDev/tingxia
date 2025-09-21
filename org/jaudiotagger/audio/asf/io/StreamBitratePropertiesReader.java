package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.data.StreamBitratePropertiesChunk;
import org.jaudiotagger.audio.asf.util.Utils;

public class StreamBitratePropertiesReader implements ChunkReader {
   private static final GUID[] APPLYING = new GUID[]{GUID.GUID_STREAM_BITRATE_PROPERTIES};

   protected StreamBitratePropertiesReader() {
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
      StreamBitratePropertiesChunk var8 = new StreamBitratePropertiesChunk(Utils.readBig64(var2));
      long var6 = (long)Utils.readUINT16(var2);

      for (int var5 = 0; (long)var5 < var6; var5++) {
         var8.addBitrateRecord(Utils.readUINT16(var2) & 0xFF, Utils.readUINT32(var2));
      }

      var8.setPosition(var3);
      return var8;
   }
}
