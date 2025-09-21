package org.jaudiotagger.tag.asf;

import org.jaudiotagger.audio.asf.data.ContainerType;
import org.jaudiotagger.audio.asf.data.MetadataDescriptor;

public class AsfTagBannerField extends AbstractAsfTagImageField {
   static final boolean $assertionsDisabled = false;

   public AsfTagBannerField() {
      super(AsfFieldKey.BANNER_IMAGE);
   }

   public AsfTagBannerField(MetadataDescriptor var1) {
      super(var1);
   }

   public AsfTagBannerField(byte[] var1) {
      super(new MetadataDescriptor(ContainerType.CONTENT_BRANDING, AsfFieldKey.BANNER_IMAGE.getFieldName(), 1));
      this.toWrap.setBinaryValue(var1);
   }

   @Override
   public int getImageDataSize() {
      return this.toWrap.getRawDataSize();
   }

   @Override
   public byte[] getRawImageData() {
      return this.getRawContent();
   }
}
