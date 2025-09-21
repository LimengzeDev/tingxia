package net.sourceforge.pinyin4j;

import java.io.BufferedInputStream;

class ResourceHelper {
   static BufferedInputStream getResourceInputStream(String var0) {
      return new BufferedInputStream(ResourceHelper.class.getResourceAsStream(var0));
   }
}
