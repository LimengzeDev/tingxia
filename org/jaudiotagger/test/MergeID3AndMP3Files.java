package org.jaudiotagger.test;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.text.DateFormat;
import java.util.Date;

public class MergeID3AndMP3Files {
   private static int count;
   private static int failed;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static boolean append(File var0, File var1, File var2) {
      IOException var10000;
      label51: {
         BufferedInputStream var4;
         FileInputStream var5;
         FileInputStream var6;
         FileOutputStream var7;
         BufferedOutputStream var8;
         BufferedInputStream var9;
         try {
            var6 = new FileInputStream(var0);
            var5 = new FileInputStream(var1);
            var2.getParentFile().mkdirs();
            var7 = new FileOutputStream(var2);
            var9 = new BufferedInputStream(var6);
            var4 = new BufferedInputStream(var5);
            var8 = new BufferedOutputStream(var7);
         } catch (IOException var15) {
            var10000 = var15;
            boolean var10001 = false;
            break label51;
         }

         label49:
         while (true) {
            int var3;
            try {
               var3 = var9.read();
            } catch (IOException var13) {
               var10000 = var13;
               boolean var18 = false;
               break;
            }

            if (var3 <= -1) {
               while (true) {
                  try {
                     var3 = var4.read();
                  } catch (IOException var11) {
                     var10000 = var11;
                     boolean var20 = false;
                     break label49;
                  }

                  if (var3 <= -1) {
                     try {
                        var8.close();
                        var9.close();
                        var4.close();
                        var7.close();
                        var6.close();
                        var5.close();
                        if (var0.length() + var1.length() != var2.length()) {
                           var2.delete();
                           return false;
                        }

                        return true;
                     } catch (IOException var10) {
                        var10000 = var10;
                        boolean var22 = false;
                        break label49;
                     }
                  }

                  try {
                     var8.write(var3);
                  } catch (IOException var12) {
                     var10000 = var12;
                     boolean var21 = false;
                     break label49;
                  }
               }
            }

            try {
               var8.write(var3);
            } catch (IOException var14) {
               var10000 = var14;
               boolean var19 = false;
               break;
            }
         }
      }

      IOException var16 = var10000;
      var16.printStackTrace();
      return false;
   }

   public static File copyAudioToTmp(File var0, File var1, File var2) {
      var0 = new File(var0.getPath(), var1.getName());
      append(var1, var2, var0);
      return var0;
   }

   public static void main(String[] var0) {
      MergeID3AndMP3Files var2 = new MergeID3AndMP3Files();
      if (var0.length == 0) {
         System.err.println("usage MergeID3AndMP3Files FromDir ToDir mp3File");
         System.err.println("      You must enter the from dir,outputdir and the mp3file to append");
         System.exit(1);
      } else if (var0.length != 3) {
         System.err.println("usage MergeID3AndMP3Files FromDir ToDir mp3File");
         System.err.println("      Only three parameters accepted");
         System.exit(1);
      }

      File var1 = new File(var0[0]);
      if (!var1.isDirectory()) {
         System.err.println("usage MergeID3AndMP3Files FromDir ToDir mp3File");
         PrintStream var3 = System.err;
         StringBuilder var4 = new StringBuilder();
         var4.append("      Directory ");
         var4.append(var0[0]);
         var4.append(" could not be found");
         var3.println(var4.toString());
         System.exit(1);
      }

      File var16 = new File(var0[1]);
      if (!var1.isDirectory()) {
         System.err.println("usage MergeID3AndMP3Files FromDir ToDir mp3File");
         PrintStream var18 = System.err;
         StringBuilder var5 = new StringBuilder();
         var5.append("      Directory ");
         var5.append(var0[1]);
         var5.append(" could not be found");
         var18.println(var5.toString());
         System.exit(1);
      }

      File var19 = new File(var0[2]);
      if (!var19.isFile()) {
         System.err.println("usage MergeID3AndMP3Files FromDir ToDir mp3File");
         PrintStream var6 = System.err;
         StringBuilder var20 = new StringBuilder();
         var20.append("      Mp3File ");
         var20.append(var0[2]);
         var20.append(" could not be found");
         var6.println(var20.toString());
         System.exit(1);
      }

      Date var21 = new Date();
      PrintStream var7 = System.out;
      StringBuilder var22 = new StringBuilder();
      var22.append("Started to merge from:");
      var22.append(var1.getPath());
      var22.append(" at ");
      var22.append(DateFormat.getTimeInstance().format(var21));
      var7.println(var22.toString());
      var2.scanSingleDir(var1, var16, var19);
      Date var15 = new Date();
      PrintStream var17 = System.out;
      StringBuilder var8 = new StringBuilder();
      var8.append("Finished to merge from:");
      var8.append(var1.getPath());
      var8.append(DateFormat.getTimeInstance().format(var15));
      var17.println(var8.toString());
      PrintStream var9 = System.out;
      StringBuilder var12 = new StringBuilder();
      var12.append("Attempted  to merge:");
      var12.append(count);
      var9.println(var12.toString());
      PrintStream var13 = System.out;
      StringBuilder var10 = new StringBuilder();
      var10.append("Successful to merge:");
      var10.append(count - failed);
      var13.println(var10.toString());
      PrintStream var11 = System.out;
      StringBuilder var14 = new StringBuilder();
      var14.append("Failed     to merge:");
      var14.append(failed);
      var11.println(var14.toString());
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void scanSingleDir(File var1, File var2, File var3) {
      File[] var7 = var1.listFiles(new MergeID3AndMP3Files.MP3FileFilter(this));
      int var4 = var7.length;
      byte var5 = 0;
      if (var4 > 0) {
         for (File var8 : var7) {
            count++;

            try {
               copyAudioToTmp(var2, var8, var3);
            } catch (Throwable var12) {
               PrintStream var18 = System.err;
               StringBuilder var9 = new StringBuilder();
               var9.append("Unable to merge record:");
               var9.append(count);
               var9.append(":");
               var9.append(var3.getPath());
               var18.println(var9.toString());
               failed++;
               var12.printStackTrace();
               continue;
            }
         }
      }

      File[] var13 = var1.listFiles(new MergeID3AndMP3Files.DirFilter(this));
      if (var13.length > 0) {
         int var16 = var13.length;

         for (int var15 = var5; var15 < var16; var15++) {
            File var17 = var13[var15];
            this.scanSingleDir(var17, new File(var2, var17.getName()), var3);
         }
      }
   }

   public final class DirFilter implements FileFilter {
      public static final String IDENT = "$Id$";
      final MergeID3AndMP3Files this$0;

      public DirFilter(MergeID3AndMP3Files var1) {
         this.this$0 = var1;
      }

      @Override
      public final boolean accept(File var1) {
         return var1.isDirectory();
      }
   }

   final class MP3FileFilter extends javax.swing.filechooser.FileFilter implements FileFilter {
      private final boolean allowDirectories;
      final MergeID3AndMP3Files this$0;

      public MP3FileFilter(MergeID3AndMP3Files var1) {
         this(var1, false);
      }

      private MP3FileFilter(MergeID3AndMP3Files var1, boolean var2) {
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
