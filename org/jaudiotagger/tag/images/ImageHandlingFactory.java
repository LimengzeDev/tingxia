package org.jaudiotagger.tag.images;

import org.jaudiotagger.tag.TagOptionSingleton;

public class ImageHandlingFactory {
   private static AndroidImageHandler androidImageHandler;
   private static StandardImageHandler standardImageHandler;

   public static ImageHandler getInstance() {
      if (!TagOptionSingleton.getInstance().isAndroid()) {
         if (standardImageHandler == null) {
            standardImageHandler = StandardImageHandler.getInstanceOf();
         }

         return standardImageHandler;
      } else {
         if (androidImageHandler == null) {
            androidImageHandler = AndroidImageHandler.getInstanceOf();
         }

         return androidImageHandler;
      }
   }
}
