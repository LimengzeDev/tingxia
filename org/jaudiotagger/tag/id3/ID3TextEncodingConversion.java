package org.jaudiotagger.tag.id3;

import java.util.logging.Logger;
import org.jaudiotagger.tag.TagOptionSingleton;

public class ID3TextEncodingConversion {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.tag.id3");

   private static byte convertV24textEncodingToV23textEncoding(byte var0) {
      if (var0 == 2) {
         return 1;
      } else {
         byte var1 = var0;
         if (var0 == 3) {
            var1 = 0;
         }

         return var1;
      }
   }

   public static byte getTextEncoding(AbstractTagFrame var0, byte var1) {
      if (var0 == null) {
         logger.warning("Header has not yet been set for this framebody");
         return TagOptionSingleton.getInstance().isResetTextEncodingForExistingFrames()
            ? TagOptionSingleton.getInstance().getId3v23DefaultTextEncoding()
            : convertV24textEncodingToV23textEncoding(var1);
      } else if (var0 instanceof ID3v24Frame) {
         return TagOptionSingleton.getInstance().isResetTextEncodingForExistingFrames()
            ? TagOptionSingleton.getInstance().getId3v24DefaultTextEncoding()
            : var1;
      } else {
         return TagOptionSingleton.getInstance().isResetTextEncodingForExistingFrames()
            ? TagOptionSingleton.getInstance().getId3v23DefaultTextEncoding()
            : convertV24textEncodingToV23textEncoding(var1);
      }
   }

   public static byte getUnicodeTextEncoding(AbstractTagFrame var0) {
      if (var0 == null) {
         logger.warning("Header has not yet been set for this framebody");
         return 1;
      } else {
         return var0 instanceof ID3v24Frame ? TagOptionSingleton.getInstance().getId3v24UnicodeTextEncoding() : 1;
      }
   }
}
