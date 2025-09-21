package org.jaudiotagger.audio.ogg;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.util.logging.Logger;
import org.jaudiotagger.audio.exceptions.CannotReadException;
import org.jaudiotagger.audio.generic.AudioFileReader;
import org.jaudiotagger.audio.generic.GenericAudioHeader;
import org.jaudiotagger.audio.ogg.util.OggInfoReader;
import org.jaudiotagger.audio.ogg.util.OggPageHeader;
import org.jaudiotagger.tag.Tag;

public class OggFileReader extends AudioFileReader {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio.ogg");
   private OggInfoReader ir = new OggInfoReader();
   private OggVorbisTagReader vtr = new OggVorbisTagReader();

   @Override
   protected GenericAudioHeader getEncodingInfo(RandomAccessFile var1) throws CannotReadException, IOException {
      return this.ir.read(var1);
   }

   @Override
   protected Tag getTag(RandomAccessFile var1) throws CannotReadException, IOException {
      return this.vtr.read(var1);
   }

   public OggPageHeader readOggPageHeader(RandomAccessFile var1, int var2) throws CannotReadException, IOException {
      OggPageHeader var3 = OggPageHeader.read(var1);

      while (var2 > 0) {
         var1.seek(var1.getFilePointer() + (long)var3.getPageLength());
         var3 = OggPageHeader.read(var1);
         var2--;
      }

      return var3;
   }

   public void shortSummarizeOggPageHeaders(File var1) throws CannotReadException, IOException {
      RandomAccessFile var7 = new RandomAccessFile(var1, "r");
      int var2 = 0;

      while (var7.getFilePointer() < var7.length()) {
         PrintStream var5 = System.out;
         StringBuilder var4 = new StringBuilder();
         var4.append("pageHeader starts at absolute file position:");
         var4.append(var7.getFilePointer());
         var5.println(var4.toString());
         OggPageHeader var8 = OggPageHeader.read(var7);
         PrintStream var6 = System.out;
         StringBuilder var10 = new StringBuilder();
         var10.append("pageHeader finishes at absolute file position:");
         var10.append(var7.getFilePointer());
         var6.println(var10.toString());
         var6 = System.out;
         StringBuilder var11 = new StringBuilder();
         var11.append(var8);
         var11.append("\n");
         var6.println(var11.toString());
         var7.seek(var7.getFilePointer() + (long)var8.getPageLength());
         int var3 = var2 + 1;
         var2 = var3;
         if (var3 >= 5) {
            break;
         }
      }

      PrintStream var9 = System.out;
      StringBuilder var12 = new StringBuilder();
      var12.append("Raf File Pointer at:");
      var12.append(var7.getFilePointer());
      var12.append("File Size is:");
      var12.append(var7.length());
      var9.println(var12.toString());
      var7.close();
   }

   public void summarizeOggPageHeaders(File var1) throws CannotReadException, IOException {
      RandomAccessFile var5 = new RandomAccessFile(var1, "r");

      while (var5.getFilePointer() < var5.length()) {
         PrintStream var3 = System.out;
         StringBuilder var2 = new StringBuilder();
         var2.append("pageHeader starts at absolute file position:");
         var2.append(var5.getFilePointer());
         var3.println(var2.toString());
         OggPageHeader var6 = OggPageHeader.read(var5);
         PrintStream var4 = System.out;
         StringBuilder var8 = new StringBuilder();
         var8.append("pageHeader finishes at absolute file position:");
         var8.append(var5.getFilePointer());
         var4.println(var8.toString());
         var4 = System.out;
         StringBuilder var9 = new StringBuilder();
         var9.append(var6);
         var9.append("\n");
         var4.println(var9.toString());
         var5.seek(var5.getFilePointer() + (long)var6.getPageLength());
      }

      PrintStream var7 = System.out;
      StringBuilder var10 = new StringBuilder();
      var10.append("Raf File Pointer at:");
      var10.append(var5.getFilePointer());
      var10.append("File Size is:");
      var10.append(var5.length());
      var7.println(var10.toString());
      var5.close();
   }
}
