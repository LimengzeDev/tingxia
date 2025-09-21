package org.jaudiotagger.tag.images;

import java.awt.image.BufferedImage;
import java.io.IOException;

public class Images {
   public static BufferedImage getImage(Artwork var0) throws IOException {
      return (BufferedImage)var0.getImage();
   }
}
