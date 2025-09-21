package org.jaudiotagger.tag.id3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp3.MP3File;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.TagException;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagNotFoundException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.id3.framebody.FrameBodyCOMM;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTALB;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTCON;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTDRC;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTIT2;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTPE1;
import org.jaudiotagger.tag.id3.framebody.FrameBodyTRCK;

public class ID3v11Tag extends ID3v1Tag {
   protected static final int FIELD_COMMENT_LENGTH = 28;
   protected static final int FIELD_COMMENT_POS = 97;
   protected static final int FIELD_TRACK_INDICATOR_LENGTH = 1;
   protected static final int FIELD_TRACK_INDICATOR_POS = 125;
   protected static final int FIELD_TRACK_LENGTH = 1;
   protected static final int FIELD_TRACK_POS = 126;
   private static final byte MAJOR_VERSION = 1;
   private static final byte RELEASE = 1;
   private static final byte REVISION = 0;
   protected static final int TRACK_MAX_VALUE = 255;
   protected static final int TRACK_MIN_VALUE = 1;
   protected static final int TRACK_UNDEFINED = 0;
   protected static final String TYPE_TRACK = "track";
   protected byte track = 0;

   public ID3v11Tag() {
   }

   public ID3v11Tag(RandomAccessFile var1) throws TagNotFoundException, IOException {
      this(var1, "");
   }

   public ID3v11Tag(RandomAccessFile var1, String var2) throws TagNotFoundException, IOException {
      this.setLoggingFilename(var2);
      ByteBuffer var3 = ByteBuffer.allocate(128);
      FileChannel var4 = var1.getChannel();
      var4.position(var1.length() - 128L);
      var4.read(var3);
      ((Buffer)var3).flip();
      this.read(var3);
   }

   public ID3v11Tag(AbstractTag var1) {
      if (var1 != null) {
         if (var1 instanceof ID3v1Tag) {
            if (var1 instanceof ID3v11Tag) {
               throw new UnsupportedOperationException("Copy Constructor not called. Please type cast the argument");
            }

            ID3v1Tag var7 = (ID3v1Tag)var1;
            this.title = var7.title;
            this.artist = var7.artist;
            this.album = var7.album;
            this.comment = var7.comment;
            this.year = var7.year;
            this.genre = var7.genre;
         } else {
            ID3v24Tag var8;
            if (!(var1 instanceof ID3v24Tag)) {
               var8 = new ID3v24Tag(var1);
            } else {
               var8 = (ID3v24Tag)var1;
            }

            if (var8.hasFrame("TIT2")) {
               this.title = ID3Tags.truncate(((FrameBodyTIT2)((ID3v24Frame)var8.getFrame("TIT2")).getBody()).getText(), 30);
            }

            if (var8.hasFrame("TPE1")) {
               this.artist = ID3Tags.truncate(((FrameBodyTPE1)((ID3v24Frame)var8.getFrame("TPE1")).getBody()).getText(), 30);
            }

            if (var8.hasFrame("TALB")) {
               this.album = ID3Tags.truncate(((FrameBodyTALB)((ID3v24Frame)var8.getFrame("TALB")).getBody()).getText(), 30);
            }

            if (var8.hasFrame("TDRC")) {
               this.year = ID3Tags.truncate(((FrameBodyTDRC)((ID3v24Frame)var8.getFrame("TDRC")).getBody()).getText(), 4);
            }

            if (var8.hasFrame("COMM")) {
               Iterator var3 = var8.getFrameOfType("COMM");
               String var2 = "";

               while (var3.hasNext()) {
                  ID3v24Frame var4 = (ID3v24Frame)var3.next();
                  StringBuilder var5 = new StringBuilder();
                  var5.append(var2);
                  var5.append(((FrameBodyCOMM)var4.getBody()).getText());
                  var5.append(" ");
                  var2 = var5.toString();
               }

               this.comment = ID3Tags.truncate(var2, 28);
            }

            if (var8.hasFrame("TCON")) {
               String var9 = ((FrameBodyTCON)((ID3v24Frame)var8.getFrame("TCON")).getBody()).getText();

               try {
                  this.genre = (byte)((int)ID3Tags.findNumber(var9));
               } catch (TagException var6) {
                  Logger var11 = logger;
                  Level var12 = Level.WARNING;
                  StringBuilder var10 = new StringBuilder();
                  var10.append(this.getLoggingFilename());
                  var10.append(":");
                  var10.append("Unable to convert TCON frame to format suitable for v11 tag");
                  var11.log(var12, var10.toString(), (Throwable)var6);
                  this.genre = -1;
               }
            }

            if (var8.hasFrame("TRCK")) {
               this.track = (byte)((FrameBodyTRCK)((ID3v24Frame)var8.getFrame("TRCK")).getBody()).getTrackNo().intValue();
            }
         }
      }
   }

   public ID3v11Tag(ID3v11Tag var1) {
      super((ID3v1Tag)var1);
      this.track = var1.track;
   }

   public void addTrack(String var1) {
      this.setTrack(var1);
   }

   @Override
   public void createStructure() {
      MP3File.getStructureFormatter().openHeadingElement("tag", this.getIdentifier());
      MP3File.getStructureFormatter().addElement("title", this.title);
      MP3File.getStructureFormatter().addElement("artist", this.artist);
      MP3File.getStructureFormatter().addElement("album", this.album);
      MP3File.getStructureFormatter().addElement("year", this.year);
      MP3File.getStructureFormatter().addElement("comment", this.comment);
      MP3File.getStructureFormatter().addElement("track", this.track);
      MP3File.getStructureFormatter().addElement("genre", this.genre);
      MP3File.getStructureFormatter().closeHeadingElement("tag");
   }

   @Override
   public void deleteField(FieldKey var1) {
      if (var1 == FieldKey.TRACK) {
         this.track = 0;
      } else {
         super.deleteField(var1);
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof ID3v11Tag;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         ID3v11Tag var4 = (ID3v11Tag)var1;
         var2 = var3;
         if (this.track == var4.track) {
            var2 = var3;
            if (super.equals(var1)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   @Override
   public int getFieldCount() {
      return 7;
   }

   @Override
   public List<TagField> getFields(FieldKey var1) {
      return var1 == FieldKey.TRACK ? this.getTrack() : super.getFields(var1);
   }

   @Override
   public String getFirst(FieldKey var1) {
      switch (<unrepresentable>.$SwitchMap$org$jaudiotagger$tag$FieldKey[var1.ordinal()]) {
         case 1:
            return this.getFirstArtist();
         case 2:
            return this.getFirstAlbum();
         case 3:
            return this.getFirstTitle();
         case 4:
            return this.getFirstGenre();
         case 5:
            return this.getFirstYear();
         case 6:
            return this.getFirstTrack();
         case 7:
            return this.getFirstComment();
         default:
            return "";
      }
   }

   @Override
   public String getFirstComment() {
      return this.comment;
   }

   @Override
   public TagField getFirstField(String var1) {
      if (FieldKey.TRACK.name().equals(var1)) {
         List var2 = this.getTrack();
         return var2 != null && var2.size() > 0 ? (TagField)var2.get(0) : null;
      } else {
         return super.getFirstField(var1);
      }
   }

   @Override
   public String getFirstTrack() {
      return String.valueOf(this.track & 255);
   }

   @Override
   public byte getMajorVersion() {
      return 1;
   }

   @Override
   public byte getRelease() {
      return 1;
   }

   @Override
   public byte getRevision() {
      return 0;
   }

   @Override
   public List<TagField> getTrack() {
      return (List<TagField>)(this.getFirst(FieldKey.TRACK).length() > 0
         ? this.returnFieldToList(new ID3v1TagField(ID3v1FieldKey.TRACK.name(), this.getFirst(FieldKey.TRACK)))
         : new ArrayList<>());
   }

   @Override
   public boolean isEmpty() {
      boolean var1;
      if (this.track <= 0 && super.isEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public void read(ByteBuffer var1) throws TagNotFoundException {
      if (this.seek(var1)) {
         logger.finer("Reading v1.1 tag");
         byte[] var2 = new byte[128];
         ((Buffer)var1).position(0);
         var1.get(var2, 0, 128);
         this.title = Utils.getString(var2, 3, 30, "ISO-8859-1").trim();
         Matcher var3 = AbstractID3v1Tag.endofStringPattern.matcher(this.title);
         if (var3.find()) {
            this.title = this.title.substring(0, var3.start());
         }

         this.artist = Utils.getString(var2, 33, 30, "ISO-8859-1").trim();
         Matcher var4 = AbstractID3v1Tag.endofStringPattern.matcher(this.artist);
         if (var4.find()) {
            this.artist = this.artist.substring(0, var4.start());
         }

         this.album = Utils.getString(var2, 63, 30, "ISO-8859-1").trim();
         Matcher var5 = AbstractID3v1Tag.endofStringPattern.matcher(this.album);
         if (var5.find()) {
            this.album = this.album.substring(0, var5.start());
         }

         this.year = Utils.getString(var2, 93, 4, "ISO-8859-1").trim();
         Matcher var6 = AbstractID3v1Tag.endofStringPattern.matcher(this.year);
         if (var6.find()) {
            this.year = this.year.substring(0, var6.start());
         }

         this.comment = Utils.getString(var2, 97, 28, "ISO-8859-1").trim();
         Matcher var7 = AbstractID3v1Tag.endofStringPattern.matcher(this.comment);
         if (var7.find()) {
            this.comment = this.comment.substring(0, var7.start());
         }

         this.track = var2[126];
         this.genre = var2[127];
      } else {
         throw new TagNotFoundException("ID3v1 tag not found");
      }
   }

   @Override
   public boolean seek(ByteBuffer var1) {
      byte[] var3 = new byte[3];
      boolean var2 = false;
      var1.get(var3, 0, 3);
      if (!Arrays.equals(var3, TAG_ID)) {
         return false;
      } else {
         ((Buffer)var1).position(125);
         if (var1.get() != 0) {
            return false;
         } else {
            if (var1.get() != 0) {
               var2 = true;
            }

            return var2;
         }
      }
   }

   @Override
   public void setComment(String var1) {
      if (var1 != null) {
         this.comment = ID3Tags.truncate(var1, 28);
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   @Override
   public void setField(TagField var1) {
      if (FieldKey.valueOf(var1.getId()) == FieldKey.TRACK) {
         this.setTrack(var1.toString());
      } else {
         super.setField(var1);
      }
   }

   public void setTrack(String var1) {
      int var2;
      try {
         var2 = Integer.parseInt(var1);
      } catch (NumberFormatException var4) {
         var2 = 0;
      }

      if (var2 <= 255 && var2 >= 1) {
         this.track = (byte)Integer.parseInt(var1);
      } else {
         this.track = 0;
      }
   }

   @Override
   public void write(RandomAccessFile var1) throws IOException {
      logger.config("Saving ID3v11 tag to file");
      byte[] var4 = new byte[128];
      this.delete(var1);
      var1.seek(var1.length());
      byte[] var5 = TAG_ID;
      int var2 = TAG_ID.length;
      byte var3 = 0;
      System.arraycopy(var5, 0, var4, 0, var2);
      if (TagOptionSingleton.getInstance().isId3v1SaveTitle()) {
         String var11 = ID3Tags.truncate(this.title, 30);

         for (int var6 = 0; var6 < var11.length(); var6++) {
            var4[var6 + 3] = (byte)var11.charAt(var6);
         }
      }

      if (TagOptionSingleton.getInstance().isId3v1SaveArtist()) {
         String var12 = ID3Tags.truncate(this.artist, 30);

         for (int var7 = 0; var7 < var12.length(); var7++) {
            var4[var7 + 33] = (byte)var12.charAt(var7);
         }
      }

      if (TagOptionSingleton.getInstance().isId3v1SaveAlbum()) {
         String var13 = ID3Tags.truncate(this.album, 30);

         for (int var8 = 0; var8 < var13.length(); var8++) {
            var4[var8 + 63] = (byte)var13.charAt(var8);
         }
      }

      if (TagOptionSingleton.getInstance().isId3v1SaveYear()) {
         String var14 = ID3Tags.truncate(this.year, 4);

         for (int var9 = 0; var9 < var14.length(); var9++) {
            var4[var9 + 93] = (byte)var14.charAt(var9);
         }
      }

      if (TagOptionSingleton.getInstance().isId3v1SaveComment()) {
         String var15 = ID3Tags.truncate(this.comment, 28);

         for (int var10 = var3; var10 < var15.length(); var10++) {
            var4[var10 + 97] = (byte)var15.charAt(var10);
         }
      }

      var4[126] = this.track;
      if (TagOptionSingleton.getInstance().isId3v1SaveGenre()) {
         var4[127] = this.genre;
      }

      var1.write(var4);
      logger.config("Saved ID3v11 tag to file");
   }
}
