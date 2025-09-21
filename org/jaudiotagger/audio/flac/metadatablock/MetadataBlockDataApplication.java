package org.jaudiotagger.audio.flac.metadatablock;

import java.io.IOException;
import java.io.RandomAccessFile;

public class MetadataBlockDataApplication implements MetadataBlockData {
   private byte[] data;

   public MetadataBlockDataApplication(MetadataBlockHeader var1, RandomAccessFile var2) throws IOException {
      byte[] var3 = new byte[var1.getDataLength()];
      this.data = var3;
      var2.readFully(var3);
   }

   @Override
   public byte[] getBytes() {
      return this.data;
   }

   @Override
   public int getLength() {
      return this.data.length;
   }
}
