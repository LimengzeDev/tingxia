package org.jaudiotagger.test;

import java.io.File;
import java.io.PrintStream;
import javax.swing.filechooser.FileFilter;
import org.jaudiotagger.audio.mp3.MP3File;

public class ExtractID3TagFromFile {
   public static final String IDENT = "$Id$";

   public static void main(String[] var0) {
      new ExtractID3TagFromFile();
      if (var0.length != 2) {
         System.err.println("usage ExtractID3TagFromFile Filename FilenameOut");
         System.err.println("      You must enter the file to extract the tag from and where to extract to");
         System.exit(1);
      }

      File var1 = new File(var0[0]);
      File var2 = new File(var0[1]);
      if (!var1.isFile()) {
         System.err.println("usage ExtractID3TagFromFile Filename FilenameOut");
         PrintStream var3 = System.err;
         StringBuilder var4 = new StringBuilder();
         var4.append("      File ");
         var4.append(var0[0]);
         var4.append(" could not be found");
         var3.println(var4.toString());
         System.exit(1);
      }

      try {
         MP3File var6 = new MP3File(var1);
         var6.extractID3v2TagDataIntoFile(var2);
      } catch (Exception var5) {
         System.err.println("Unable to extract tag");
         System.exit(1);
      }
   }

   final class MP3FileFilter extends FileFilter implements java.io.FileFilter {
      private final boolean allowDirectories;
      final ExtractID3TagFromFile this$0;

      public MP3FileFilter(ExtractID3TagFromFile var1) {
         this(var1, false);
      }

      private MP3FileFilter(ExtractID3TagFromFile var1, boolean var2) {
         this.this$0 = var1;
         this.allowDirectories = var2;
      }

      @Override
      public final boolean accept(File var1) {
         boolean var2;
         if (var1.getName().toLowerCase().endsWith(".mp3") || var1.isDirectory() && this.allowDirectories) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public final String getDescription() {
         return ".mp3 Files";
      }
   }
}
