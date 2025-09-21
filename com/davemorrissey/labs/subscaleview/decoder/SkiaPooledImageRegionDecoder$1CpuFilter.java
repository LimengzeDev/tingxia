package com.davemorrissey.labs.subscaleview.decoder;

import java.io.File;
import java.io.FileFilter;
import java.util.regex.Pattern;

class SkiaPooledImageRegionDecoder$1CpuFilter implements FileFilter {
   final SkiaPooledImageRegionDecoder this$0;

   SkiaPooledImageRegionDecoder$1CpuFilter(SkiaPooledImageRegionDecoder var1) {
      this.this$0 = var1;
   }

   @Override
   public boolean accept(File var1) {
      return Pattern.matches("cpu[0-9]+", var1.getName());
   }
}
