package org.jaudiotagger.audio;

import java.io.File;
import java.io.FileFilter;
import org.jaudiotagger.audio.generic.Utils;

public class AudioFileFilter implements FileFilter {
   private final boolean allowDirectories;

   public AudioFileFilter() {
      this(true);
   }

   public AudioFileFilter(boolean var1) {
      this.allowDirectories = var1;
   }

   @Override
   public boolean accept(File var1) {
      if (!var1.isHidden() && var1.canRead()) {
         if (var1.isDirectory()) {
            return this.allowDirectories;
         }

         String var3 = Utils.getExtension(var1);

         try {
            var4 = SupportedFileFormat.valueOf(var3.toUpperCase());
         } catch (IllegalArgumentException var2) {
            return false;
         }

         if (var4 != null) {
            return true;
         }
      }

      return false;
   }
}
