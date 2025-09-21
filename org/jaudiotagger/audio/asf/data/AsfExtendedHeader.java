package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;

public final class AsfExtendedHeader extends ChunkContainer {
   public AsfExtendedHeader(long var1, BigInteger var3) {
      super(GUID.GUID_HEADER_EXTENSION, var1, var3);
   }

   public ContentDescription getContentDescription() {
      return (ContentDescription)this.getFirst(GUID.GUID_CONTENTDESCRIPTION, ContentDescription.class);
   }

   public MetadataContainer getExtendedContentDescription() {
      return (MetadataContainer)this.getFirst(GUID.GUID_EXTENDED_CONTENT_DESCRIPTION, MetadataContainer.class);
   }

   public LanguageList getLanguageList() {
      return (LanguageList)this.getFirst(GUID.GUID_LANGUAGE_LIST, LanguageList.class);
   }

   public MetadataContainer getMetadataLibraryObject() {
      return (MetadataContainer)this.getFirst(GUID.GUID_METADATA_LIBRARY, MetadataContainer.class);
   }

   public MetadataContainer getMetadataObject() {
      return (MetadataContainer)this.getFirst(GUID.GUID_METADATA, MetadataContainer.class);
   }
}
