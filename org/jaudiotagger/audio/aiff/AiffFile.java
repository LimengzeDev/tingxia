package org.jaudiotagger.audio.aiff;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.jaudiotagger.audio.AudioFile;
import org.jaudiotagger.audio.exceptions.InvalidAudioFrameException;
import org.jaudiotagger.audio.exceptions.ReadOnlyFileException;
import org.jaudiotagger.tag.TagException;

public class AiffFile extends AudioFile {
   public static final SimpleDateFormat ISO_DATE_FORMATTER = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZ");

   public AiffFile() {
   }

   public AiffFile(File var1) throws IOException, TagException, ReadOnlyFileException, InvalidAudioFrameException {
      this(var1, true);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public AiffFile(File var1, boolean var2) throws IOException, TagException, ReadOnlyFileException, InvalidAudioFrameException {
      AiffAudioHeader var4 = null;
      RandomAccessFile var3 = var4;

      label834: {
         Throwable var10000;
         label835: {
            try {
               logger.setLevel(Level.FINEST);
            } catch (Throwable var162) {
               var10000 = var162;
               boolean var10001 = false;
               break label835;
            }

            var3 = var4;

            Logger var6;
            try {
               var6 = logger;
            } catch (Throwable var161) {
               var10000 = var161;
               boolean var166 = false;
               break label835;
            }

            var3 = var4;

            StringBuilder var5;
            try {
               var5 = new StringBuilder;
            } catch (Throwable var160) {
               var10000 = var160;
               boolean var167 = false;
               break label835;
            }

            var3 = var4;

            try {
               var5./* $VF: Unable to resugar constructor */<init>();
            } catch (Throwable var159) {
               var10000 = var159;
               boolean var168 = false;
               break label835;
            }

            var3 = var4;

            try {
               var5.append("Called AiffFile constructor on ");
            } catch (Throwable var158) {
               var10000 = var158;
               boolean var169 = false;
               break label835;
            }

            var3 = var4;

            try {
               var5.append(var1.getAbsolutePath());
            } catch (Throwable var157) {
               var10000 = var157;
               boolean var170 = false;
               break label835;
            }

            var3 = var4;

            try {
               var6.fine(var5.toString());
            } catch (Throwable var156) {
               var10000 = var156;
               boolean var171 = false;
               break label835;
            }

            var3 = var4;

            try {
               this.file = var1;
            } catch (Throwable var155) {
               var10000 = var155;
               boolean var172 = false;
               break label835;
            }

            var3 = var4;

            try {
               var163 = this.checkFilePermissions(var1, var2);
            } catch (Throwable var154) {
               var10000 = var154;
               boolean var173 = false;
               break label835;
            }

            var3 = var163;

            try {
               var4 = new AiffAudioHeader;
            } catch (Throwable var153) {
               var10000 = var153;
               boolean var174 = false;
               break label835;
            }

            var3 = var163;

            try {
               var4./* $VF: Unable to resugar constructor */<init>();
            } catch (Throwable var152) {
               var10000 = var152;
               boolean var175 = false;
               break label835;
            }

            var3 = var163;

            label785:
            try {
               this.audioHeader = var4;
               break label834;
            } catch (Throwable var151) {
               var10000 = var151;
               boolean var176 = false;
               break label785;
            }
         }

         Throwable var164 = var10000;
         if (var3 != null) {
            var3.close();
         }

         throw var164;
      }

      if (var163 != null) {
         var163.close();
      }
   }

   public AiffFile(String var1) throws IOException, TagException, ReadOnlyFileException, InvalidAudioFrameException {
      this(new File(var1));
   }

   public AiffAudioHeader getAiffAudioHeader() {
      return (AiffAudioHeader)this.audioHeader;
   }
}
