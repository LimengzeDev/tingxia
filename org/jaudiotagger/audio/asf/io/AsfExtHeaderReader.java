package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.List;
import org.jaudiotagger.audio.asf.data.AsfExtendedHeader;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

public class AsfExtHeaderReader extends ChunkContainerReader<AsfExtendedHeader> {
   static final boolean $assertionsDisabled = false;
   private static final GUID[] APPLYING = new GUID[]{GUID.GUID_HEADER_EXTENSION};

   public AsfExtHeaderReader(List<Class<? extends ChunkReader>> var1, boolean var2) {
      super(var1, var2);
   }

   @Override
   public boolean canFail() {
      return false;
   }

   protected AsfExtendedHeader createContainer(long var1, BigInteger var3, InputStream var4) throws IOException {
      Utils.readGUID(var4);
      Utils.readUINT16(var4);
      Utils.readUINT32(var4);
      return new AsfExtendedHeader(var1, var3);
   }

   @Override
   public GUID[] getApplyingIds() {
      return (GUID[])APPLYING.clone();
   }
}
