package org.jaudiotagger.audio.aiff;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import org.jaudiotagger.audio.generic.GenericAudioHeader;

public class AiffAudioHeader extends GenericAudioHeader {
   private List<String> applicationIdentifiers = new ArrayList<>();
   private String audioEncoding;
   private String author;
   private List<String> comments = new ArrayList<>();
   private String copyright;
   private AiffAudioHeader.Endian endian = AiffAudioHeader.Endian.BIG_ENDIAN;
   private AiffAudioHeader.FileType fileType;
   private String name;
   private Date timestamp;

   public void addAnnotation(String var1) {
      this.applicationIdentifiers.add(var1);
   }

   public void addApplicationIdentifier(String var1) {
      this.applicationIdentifiers.add(var1);
   }

   public void addComment(String var1) {
      this.comments.add(var1);
   }

   public List<String> getAnnotations() {
      return this.applicationIdentifiers;
   }

   public List<String> getApplicationIdentifiers() {
      return this.applicationIdentifiers;
   }

   public String getAudioEncoding() {
      return this.audioEncoding;
   }

   public String getAuthor() {
      return this.author;
   }

   public List<String> getComments() {
      return this.comments;
   }

   public String getCopyright() {
      return this.copyright;
   }

   public AiffAudioHeader.Endian getEndian() {
      return this.endian;
   }

   public AiffAudioHeader.FileType getFileType() {
      return this.fileType;
   }

   public String getName() {
      return this.name;
   }

   public Date getTimestamp() {
      return this.timestamp;
   }

   public void setAudioEncoding(String var1) {
      this.audioEncoding = var1;
   }

   public void setAuthor(String var1) {
      this.author = var1;
   }

   public void setCopyright(String var1) {
      this.copyright = var1;
   }

   public void setEndian(AiffAudioHeader.Endian var1) {
      this.endian = var1;
   }

   public void setFileType(AiffAudioHeader.FileType var1) {
      this.fileType = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void setTimestamp(Date var1) {
      this.timestamp = var1;
   }

   public static enum Endian {
      BIG_ENDIAN,
      LITTLE_ENDIAN;
      private static final AiffAudioHeader.Endian[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         AiffAudioHeader.Endian var1 = new AiffAudioHeader.Endian();
         BIG_ENDIAN = var1;
         AiffAudioHeader.Endian var0 = new AiffAudioHeader.Endian();
         LITTLE_ENDIAN = var0;
         $VALUES = new AiffAudioHeader.Endian[]{var1, var0};
      }
   }

   public static enum FileType {
      AIFCTYPE,
      AIFFTYPE;
      private static final AiffAudioHeader.FileType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         AiffAudioHeader.FileType var0 = new AiffAudioHeader.FileType();
         AIFFTYPE = var0;
         AiffAudioHeader.FileType var1 = new AiffAudioHeader.FileType();
         AIFCTYPE = var1;
         $VALUES = new AiffAudioHeader.FileType[]{var0, var1};
      }
   }
}
