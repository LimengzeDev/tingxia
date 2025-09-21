package org.jaudiotagger.audio.flac.metadatablock;

public class MetadataBlockDataPadding implements MetadataBlockData {
   private int length;

   public MetadataBlockDataPadding(int var1) {
      this.length = var1;
   }

   @Override
   public byte[] getBytes() {
      byte[] var2 = new byte[this.length];

      for (int var1 = 0; var1 < this.length; var1++) {
         var2[var1] = 0;
      }

      return var2;
   }

   @Override
   public int getLength() {
      return this.length;
   }
}
