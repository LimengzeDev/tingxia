package com.bumptech.glide.provider;

import com.bumptech.glide.load.ImageHeaderParser;
import java.util.ArrayList;
import java.util.List;

public final class ImageHeaderParserRegistry {
   private final List<ImageHeaderParser> parsers = new ArrayList<>();

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void add(ImageHeaderParser var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.parsers.add(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public List<ImageHeaderParser> getParsers() {
      synchronized (this){} // $VF: monitorenter 

      List var1;
      try {
         var1 = this.parsers;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }
}
