package org.jaudiotagger.audio;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.logging.Logger;
import org.jaudiotagger.audio.aiff.AiffTag;
import org.jaudiotagger.audio.exceptions.CannotWriteException;
import org.jaudiotagger.audio.exceptions.ReadOnlyFileException;
import org.jaudiotagger.audio.real.RealTag;
import org.jaudiotagger.audio.wav.WavTag;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.asf.AsfTag;
import org.jaudiotagger.tag.flac.FlacTag;
import org.jaudiotagger.tag.mp4.Mp4Tag;
import org.jaudiotagger.tag.vorbiscomment.VorbisCommentTag;

public class AudioFile {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.audio");
   protected AudioHeader audioHeader;
   protected File file;
   protected Tag tag;

   public AudioFile() {
   }

   public AudioFile(File var1, AudioHeader var2, Tag var3) {
      this.file = var1;
      this.audioHeader = var2;
      this.tag = var3;
   }

   public AudioFile(String var1, AudioHeader var2, Tag var3) {
      this.file = new File(var1);
      this.audioHeader = var2;
      this.tag = var3;
   }

   public static String getBaseFilename(File var0) {
      int var1 = var0.getName().toLowerCase().lastIndexOf(".");
      return var1 > 0 ? var0.getName().substring(0, var1) : var0.getName();
   }

   public void checkFileExists(File var1) throws FileNotFoundException {
      Logger var2 = logger;
      StringBuilder var3 = new StringBuilder();
      var3.append("Reading file:path");
      var3.append(var1.getPath());
      var3.append(":abs:");
      var3.append(var1.getAbsolutePath());
      var2.config(var3.toString());
      if (!var1.exists()) {
         Logger var5 = logger;
         StringBuilder var4 = new StringBuilder();
         var4.append("Unable to find:");
         var4.append(var1.getPath());
         var5.severe(var4.toString());
         throw new FileNotFoundException(ErrorMessage.UNABLE_TO_FIND_FILE.getMsg(var1.getPath()));
      }
   }

   protected RandomAccessFile checkFilePermissions(File var1, boolean var2) throws ReadOnlyFileException, FileNotFoundException {
      this.checkFileExists(var1);
      RandomAccessFile var5;
      if (var2) {
         var5 = new RandomAccessFile(var1, "r");
      } else {
         if (!var1.canWrite()) {
            Logger var4 = logger;
            StringBuilder var3 = new StringBuilder();
            var3.append("Unable to write:");
            var3.append(var1.getPath());
            var4.severe(var3.toString());
            throw new ReadOnlyFileException(ErrorMessage.NO_PERMISSIONS_TO_WRITE_TO_FILE.getMsg(var1.getPath()));
         }

         var5 = new RandomAccessFile(var1, "rw");
      }

      return var5;
   }

   public void commit() throws CannotWriteException {
      AudioFileIO.write(this);
   }

   public Tag createDefaultTag() {
      if (SupportedFileFormat.FLAC.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46)))) {
         return new FlacTag(VorbisCommentTag.createNewTag(), new ArrayList<>());
      } else if (SupportedFileFormat.OGG.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46)))) {
         return VorbisCommentTag.createNewTag();
      } else if (SupportedFileFormat.MP4.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46)))) {
         return new Mp4Tag();
      } else if (SupportedFileFormat.M4A.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46)))) {
         return new Mp4Tag();
      } else if (SupportedFileFormat.M4P.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46)))) {
         return new Mp4Tag();
      } else if (SupportedFileFormat.WMA.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46)))) {
         return new AsfTag();
      } else if (SupportedFileFormat.WAV.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46)))) {
         return new WavTag();
      } else if (SupportedFileFormat.RA.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46)))) {
         return new RealTag();
      } else if (SupportedFileFormat.RM.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46)))) {
         return new RealTag();
      } else if (SupportedFileFormat.AIF.getFilesuffix().equals(this.file.getName().substring(this.file.getName().lastIndexOf(46)))) {
         return new AiffTag();
      } else {
         throw new RuntimeException("Unable to create default tag for this file format");
      }
   }

   public String displayStructureAsPlainText() {
      return "";
   }

   public String displayStructureAsXML() {
      return "";
   }

   public AudioHeader getAudioHeader() {
      return this.audioHeader;
   }

   public File getFile() {
      return this.file;
   }

   public Tag getTag() {
      return this.tag;
   }

   public Tag getTagAndConvertOrCreateAndSetDefault() {
      return this.getTagOrCreateAndSetDefault();
   }

   public Tag getTagOrCreateAndSetDefault() {
      Tag var1 = this.getTagOrCreateDefault();
      this.setTag(var1);
      return var1;
   }

   public Tag getTagOrCreateDefault() {
      Tag var2 = this.getTag();
      Tag var1 = var2;
      if (var2 == null) {
         var1 = this.createDefaultTag();
      }

      return var1;
   }

   public void setFile(File var1) {
      this.file = var1;
   }

   public void setTag(Tag var1) {
      this.tag = var1;
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("AudioFile ");
      var2.append(this.getFile().getAbsolutePath());
      var2.append("  --------\n");
      var2.append(this.audioHeader.toString());
      var2.append("\n");
      Tag var1 = this.tag;
      String var3;
      if (var1 == null) {
         var3 = "";
      } else {
         var3 = var1.toString();
      }

      var2.append(var3);
      var2.append("\n-------------------");
      return var2.toString();
   }
}
