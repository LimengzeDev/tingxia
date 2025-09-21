package org.jaudiotagger.tag.asf;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import org.jaudiotagger.audio.asf.data.MetadataDescriptor;

abstract class AbstractAsfTagImageField extends AsfTagField {
   public AbstractAsfTagImageField(String var1) {
      super(var1);
   }

   public AbstractAsfTagImageField(MetadataDescriptor var1) {
      super(var1);
   }

   public AbstractAsfTagImageField(AsfFieldKey var1) {
      super(var1);
   }

   public BufferedImage getImage() throws IOException {
      return ImageIO.read(new ByteArrayInputStream(this.getRawImageData()));
   }

   public abstract int getImageDataSize();

   public abstract byte[] getRawImageData();
}
