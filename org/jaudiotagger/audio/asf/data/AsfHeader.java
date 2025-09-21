package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.List;
import org.jaudiotagger.audio.asf.util.Utils;

public final class AsfHeader extends ChunkContainer {
   public static final Charset ASF_CHARSET = Charset.forName("UTF-16LE");
   public static final byte[] ZERO_TERM = new byte[]{0, 0};
   private final long chunkCount;

   static {
      new HashSet<GUID>().add(GUID.GUID_STREAM);
   }

   public AsfHeader(long var1, BigInteger var3, long var4) {
      super(GUID.GUID_HEADER, var1, var3);
      this.chunkCount = var4;
   }

   public ContentDescription findContentDescription() {
      ContentDescription var2 = this.getContentDescription();
      ContentDescription var1 = var2;
      if (var2 == null) {
         var1 = var2;
         if (this.getExtendedHeader() != null) {
            var1 = this.getExtendedHeader().getContentDescription();
         }
      }

      return var1;
   }

   public MetadataContainer findExtendedContentDescription() {
      MetadataContainer var2 = this.getExtendedContentDescription();
      MetadataContainer var1 = var2;
      if (var2 == null) {
         var1 = var2;
         if (this.getExtendedHeader() != null) {
            var1 = this.getExtendedHeader().getExtendedContentDescription();
         }
      }

      return var1;
   }

   public MetadataContainer findMetadataContainer(ContainerType var1) {
      MetadataContainer var3 = (MetadataContainer)this.getFirst(var1.getContainerGUID(), MetadataContainer.class);
      MetadataContainer var2 = var3;
      if (var3 == null) {
         var2 = (MetadataContainer)this.getExtendedHeader().getFirst(var1.getContainerGUID(), MetadataContainer.class);
      }

      return var2;
   }

   public AudioStreamChunk getAudioStreamChunk() {
      List var3 = this.assertChunkList(GUID.GUID_STREAM);
      AudioStreamChunk var2 = null;

      for (int var1 = 0; var1 < var3.size() && var2 == null; var1++) {
         if (var3.get(var1) instanceof AudioStreamChunk) {
            var2 = (AudioStreamChunk)var3.get(var1);
         }
      }

      return var2;
   }

   public long getChunkCount() {
      return this.chunkCount;
   }

   public ContentDescription getContentDescription() {
      return (ContentDescription)this.getFirst(GUID.GUID_CONTENTDESCRIPTION, ContentDescription.class);
   }

   public EncodingChunk getEncodingChunk() {
      return (EncodingChunk)this.getFirst(GUID.GUID_ENCODING, EncodingChunk.class);
   }

   public EncryptionChunk getEncryptionChunk() {
      return (EncryptionChunk)this.getFirst(GUID.GUID_CONTENT_ENCRYPTION, EncryptionChunk.class);
   }

   public MetadataContainer getExtendedContentDescription() {
      return (MetadataContainer)this.getFirst(GUID.GUID_EXTENDED_CONTENT_DESCRIPTION, MetadataContainer.class);
   }

   public AsfExtendedHeader getExtendedHeader() {
      return (AsfExtendedHeader)this.getFirst(GUID.GUID_HEADER_EXTENSION, AsfExtendedHeader.class);
   }

   public FileHeader getFileHeader() {
      return (FileHeader)this.getFirst(GUID.GUID_FILE, FileHeader.class);
   }

   public StreamBitratePropertiesChunk getStreamBitratePropertiesChunk() {
      return (StreamBitratePropertiesChunk)this.getFirst(GUID.GUID_STREAM_BITRATE_PROPERTIES, StreamBitratePropertiesChunk.class);
   }

   @Override
   public String prettyPrint(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var1);
      var2.append("  | : Contains: \"");
      var2.append(this.getChunkCount());
      var2.append("\" chunks");
      var2.append(Utils.LINE_SEPARATOR);
      return super.prettyPrint(var1, var2.toString());
   }
}
