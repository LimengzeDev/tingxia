package org.jaudiotagger.audio.flac.metadatablock;

public class MetadataBlock {
   private MetadataBlockData mbd;
   private MetadataBlockHeader mbh;

   public MetadataBlock(MetadataBlockHeader var1, MetadataBlockData var2) {
      this.mbh = var1;
      this.mbd = var2;
   }

   public MetadataBlockData getData() {
      return this.mbd;
   }

   public MetadataBlockHeader getHeader() {
      return this.mbh;
   }

   public int getLength() {
      return this.mbh.getDataLength() + 4;
   }
}
