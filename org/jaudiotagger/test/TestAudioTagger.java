package org.jaudiotagger.test;

import java.io.File;
import java.io.FileFilter;
import java.io.PrintStream;
import java.text.DateFormat;
import java.util.Date;
import org.jaudiotagger.audio.AudioFileFilter;
import org.jaudiotagger.audio.AudioFileIO;

public class TestAudioTagger {
   private static int count;
   private static int failed;

   public static void main(String[] var0) {
      TestAudioTagger var2 = new TestAudioTagger();
      if (var0.length == 0) {
         System.err.println("usage TestAudioTagger Dirname");
         System.err.println("      You must enter the root directory");
         System.exit(1);
      } else if (var0.length > 1) {
         System.err.println("usage TestAudioTagger Dirname");
         System.err.println("      Only one parameter accepted");
         System.exit(1);
      }

      File var1 = new File(var0[0]);
      if (!var1.isDirectory()) {
         System.err.println("usage TestAudioTagger Dirname");
         PrintStream var4 = System.err;
         StringBuilder var3 = new StringBuilder();
         var3.append("      Directory ");
         var3.append(var0[0]);
         var3.append(" could not be found");
         var4.println(var3.toString());
         System.exit(1);
      }

      Date var5 = new Date();
      PrintStream var17 = System.out;
      StringBuilder var14 = new StringBuilder();
      var14.append("Started to read from:");
      var14.append(var1.getPath());
      var14.append(" at ");
      var14.append(DateFormat.getTimeInstance().format(var5));
      var17.println(var14.toString());
      var2.scanSingleDir(var1);
      Date var13 = new Date();
      PrintStream var15 = System.out;
      StringBuilder var18 = new StringBuilder();
      var18.append("Started to read from:");
      var18.append(var1.getPath());
      var18.append(" at ");
      var18.append(DateFormat.getTimeInstance().format(var5));
      var15.println(var18.toString());
      PrintStream var6 = System.out;
      var14 = new StringBuilder();
      var14.append("Finished to read from:");
      var14.append(var1.getPath());
      var14.append(DateFormat.getTimeInstance().format(var13));
      var6.println(var14.toString());
      PrintStream var7 = System.out;
      StringBuilder var10 = new StringBuilder();
      var10.append("Attempted  to read:");
      var10.append(count);
      var7.println(var10.toString());
      PrintStream var11 = System.out;
      StringBuilder var8 = new StringBuilder();
      var8.append("Successful to read:");
      var8.append(count - failed);
      var11.println(var8.toString());
      PrintStream var12 = System.out;
      StringBuilder var9 = new StringBuilder();
      var9.append("Failed     to read:");
      var9.append(failed);
      var12.println(var9.toString());
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void scanSingleDir(File var1) {
      byte var3 = 0;
      File[] var5 = var1.listFiles(new AudioFileFilter(false));
      if (var5.length > 0) {
         for (File var6 : var5) {
            count++;

            try {
               AudioFileIO.read(var6);
            } catch (Throwable var11) {
               PrintStream var7 = System.err;
               StringBuilder var9 = new StringBuilder();
               var9.append("Unable to read record:");
               var9.append(count);
               var9.append(":");
               var9.append(var6.getPath());
               var7.println(var9.toString());
               failed++;
               var11.printStackTrace();
               continue;
            }
         }
      }

      File[] var12 = var1.listFiles(new TestAudioTagger.DirFilter(this));
      if (var12.length > 0) {
         int var14 = var12.length;

         for (int var13 = var3; var13 < var14; var13++) {
            this.scanSingleDir(var12[var13]);
         }
      }
   }

   public final class DirFilter implements FileFilter {
      public static final String IDENT = "$Id$";
      final TestAudioTagger this$0;

      public DirFilter(TestAudioTagger var1) {
         this.this$0 = var1;
      }

      @Override
      public final boolean accept(File var1) {
         return var1.isDirectory();
      }
   }
}
