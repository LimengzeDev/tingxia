package org.jaudiotagger.tag.id3;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp3.MP3File;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagNotFoundException;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.images.Artwork;
import org.jaudiotagger.tag.reference.GenreTypes;

public class ID3v1Tag extends AbstractID3v1Tag implements Tag {
   protected static final int BYTE_TO_UNSIGNED = 255;
   protected static final int FIELD_COMMENT_LENGTH = 30;
   protected static final int FIELD_COMMENT_POS = 97;
   protected static final int GENRE_UNDEFINED = 255;
   private static final byte MAJOR_VERSION = 0;
   private static final byte RELEASE = 1;
   private static final byte REVISION = 0;
   protected static final String TYPE_COMMENT = "comment";
   static EnumMap<FieldKey, ID3v1FieldKey> tagFieldToID3v1Field;
   protected String album = "";
   protected String artist = "";
   protected String comment = "";
   protected byte genre;
   protected String title = "";
   protected String year = "";

   static {
      EnumMap var0 = new EnumMap<>(FieldKey.class);
      tagFieldToID3v1Field = var0;
      var0.put(FieldKey.ARTIST, ID3v1FieldKey.ARTIST);
      tagFieldToID3v1Field.put(FieldKey.ALBUM, ID3v1FieldKey.ALBUM);
      tagFieldToID3v1Field.put(FieldKey.TITLE, ID3v1FieldKey.TITLE);
      tagFieldToID3v1Field.put(FieldKey.TRACK, ID3v1FieldKey.TRACK);
      tagFieldToID3v1Field.put(FieldKey.YEAR, ID3v1FieldKey.YEAR);
      tagFieldToID3v1Field.put(FieldKey.GENRE, ID3v1FieldKey.GENRE);
      tagFieldToID3v1Field.put(FieldKey.COMMENT, ID3v1FieldKey.COMMENT);
   }

   public ID3v1Tag() {
      this.genre = -1;
   }

   public ID3v1Tag(RandomAccessFile var1) throws TagNotFoundException, IOException {
      this(var1, "");
   }

   public ID3v1Tag(RandomAccessFile var1, String var2) throws TagNotFoundException, IOException {
      this.genre = -1;
      this.setLoggingFilename(var2);
      FileChannel var4 = var1.getChannel();
      var4.position(var1.length() - 128L);
      ByteBuffer var3 = ByteBuffer.allocate(128);
      var4.read(var3);
      ((Buffer)var3).flip();
      this.read(var3);
   }

   public ID3v1Tag(AbstractTag var1) {
      this.genre = -1;
      if (var1 != null) {
         if (var1 instanceof ID3v1Tag) {
            throw new UnsupportedOperationException("Copy Constructor not called. Please type cast the argument");
         }

         ID3v11Tag var2;
         if (var1 instanceof ID3v11Tag) {
            var2 = (ID3v11Tag)var1;
         } else {
            var2 = new ID3v11Tag(var1);
         }

         this.album = var2.album;
         this.artist = var2.artist;
         this.comment = var2.comment;
         this.title = var2.title;
         this.year = var2.year;
         this.genre = var2.genre;
      }
   }

   public ID3v1Tag(ID3v1Tag var1) {
      super(var1);
      this.genre = -1;
      this.album = var1.album;
      this.artist = var1.artist;
      this.comment = var1.comment;
      this.title = var1.title;
      this.year = var1.year;
      this.genre = var1.genre;
   }

   @Override
   public void addField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.setField(var1, var2);
   }

   @Override
   public void addField(TagField var1) {
   }

   @Override
   public void addField(Artwork var1) throws FieldDataInvalidException {
      throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
   }

   @Override
   public TagField createCompilationField(boolean var1) throws KeyNotFoundException, FieldDataInvalidException {
      throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
   }

   @Override
   public TagField createField(FieldKey var1, String var2) {
      if (var1 != null) {
         ID3v1FieldKey var3 = tagFieldToID3v1Field.get(var1);
         if (var3 != null) {
            return new ID3v1TagField(var3.name(), var2);
         } else {
            throw new KeyNotFoundException(ErrorMessage.INVALID_FIELD_FOR_ID3V1TAG.getMsg(var1.name()));
         }
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   @Override
   public TagField createField(Artwork var1) throws FieldDataInvalidException {
      throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
   }

   public void createStructure() {
      MP3File.getStructureFormatter().openHeadingElement("tag", this.getIdentifier());
      MP3File.getStructureFormatter().addElement("title", this.title);
      MP3File.getStructureFormatter().addElement("artist", this.artist);
      MP3File.getStructureFormatter().addElement("album", this.album);
      MP3File.getStructureFormatter().addElement("year", this.year);
      MP3File.getStructureFormatter().addElement("comment", this.comment);
      MP3File.getStructureFormatter().addElement("genre", this.genre);
      MP3File.getStructureFormatter().closeHeadingElement("tag");
   }

   @Override
   public void deleteArtworkField() throws KeyNotFoundException {
      throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
   }

   @Override
   public void deleteField(String var1) {
      FieldKey var2 = FieldKey.valueOf(var1);
      if (var2 != null) {
         this.deleteField(var2);
      }
   }

   @Override
   public void deleteField(FieldKey var1) {
      switch (<unrepresentable>.$SwitchMap$org$jaudiotagger$tag$FieldKey[var1.ordinal()]) {
         case 1:
            this.setArtist("");
            break;
         case 2:
            this.setAlbum("");
            break;
         case 3:
            this.setTitle("");
            break;
         case 4:
            this.setGenre("");
            break;
         case 5:
            this.setYear("");
            break;
         case 6:
            this.setComment("");
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof ID3v1Tag;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         ID3v1Tag var4 = (ID3v1Tag)var1;
         if (!this.album.equals(var4.album)) {
            return false;
         } else if (!this.artist.equals(var4.artist)) {
            return false;
         } else if (!this.comment.equals(var4.comment)) {
            return false;
         } else if (this.genre != var4.genre) {
            return false;
         } else if (!this.title.equals(var4.title)) {
            return false;
         } else {
            var2 = var3;
            if (this.year.equals(var4.year)) {
               var2 = var3;
               if (super.equals(var1)) {
                  var2 = true;
               }
            }

            return var2;
         }
      }
   }

   public List<TagField> getAlbum() {
      return (List<TagField>)(this.getFirstAlbum().length() > 0
         ? this.returnFieldToList(new ID3v1TagField(ID3v1FieldKey.ALBUM.name(), this.getFirstAlbum()))
         : new ArrayList<>());
   }

   @Override
   public List<String> getAll(FieldKey var1) throws KeyNotFoundException {
      ArrayList var2 = new ArrayList();
      var2.add(this.getFirst(var1.name()));
      return var2;
   }

   public List<TagField> getArtist() {
      return (List<TagField>)(this.getFirstArtist().length() > 0
         ? this.returnFieldToList(new ID3v1TagField(ID3v1FieldKey.ARTIST.name(), this.getFirstArtist()))
         : new ArrayList<>());
   }

   @Override
   public List<Artwork> getArtworkList() {
      return Collections.emptyList();
   }

   public List<TagField> getComment() {
      return (List<TagField>)(this.getFirstComment().length() > 0
         ? this.returnFieldToList(new ID3v1TagField(ID3v1FieldKey.COMMENT.name(), this.getFirstComment()))
         : new ArrayList<>());
   }

   public String getEncoding() {
      return "ISO-8859-1";
   }

   @Override
   public int getFieldCount() {
      return 6;
   }

   @Override
   public int getFieldCountIncludingSubValues() {
      return this.getFieldCount();
   }

   @Override
   public Iterator<TagField> getFields() {
      throw new UnsupportedOperationException("TODO:Not done yet");
   }

   @Override
   public List<TagField> getFields(String var1) {
      if (FieldKey.ARTIST.name().equals(var1)) {
         return this.getArtist();
      } else if (FieldKey.ALBUM.name().equals(var1)) {
         return this.getAlbum();
      } else if (FieldKey.TITLE.name().equals(var1)) {
         return this.getTitle();
      } else if (FieldKey.GENRE.name().equals(var1)) {
         return this.getGenre();
      } else if (FieldKey.YEAR.name().equals(var1)) {
         return this.getYear();
      } else {
         return (List<TagField>)(FieldKey.COMMENT.name().equals(var1) ? this.getComment() : new ArrayList<>());
      }
   }

   @Override
   public List<TagField> getFields(FieldKey var1) {
      switch (<unrepresentable>.$SwitchMap$org$jaudiotagger$tag$FieldKey[var1.ordinal()]) {
         case 1:
            return this.getArtist();
         case 2:
            return this.getAlbum();
         case 3:
            return this.getTitle();
         case 4:
            return this.getGenre();
         case 5:
            return this.getYear();
         case 6:
            return this.getComment();
         default:
            return new ArrayList<>();
      }
   }

   @Override
   public String getFirst(String var1) {
      FieldKey var2 = FieldKey.valueOf(var1);
      return var2 != null ? this.getFirst(var2) : "";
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
            return this.getFirstComment();
         default:
            return "";
      }
   }

   public String getFirstAlbum() {
      return this.album;
   }

   public String getFirstArtist() {
      return this.artist;
   }

   @Override
   public Artwork getFirstArtwork() {
      return null;
   }

   public String getFirstComment() {
      return this.comment;
   }

   @Override
   public TagField getFirstField(String var1) {
      List var2;
      if (FieldKey.ARTIST.name().equals(var1)) {
         var2 = this.getArtist();
      } else if (FieldKey.ALBUM.name().equals(var1)) {
         var2 = this.getAlbum();
      } else if (FieldKey.TITLE.name().equals(var1)) {
         var2 = this.getTitle();
      } else if (FieldKey.GENRE.name().equals(var1)) {
         var2 = this.getGenre();
      } else if (FieldKey.YEAR.name().equals(var1)) {
         var2 = this.getYear();
      } else if (FieldKey.COMMENT.name().equals(var1)) {
         var2 = this.getComment();
      } else {
         var2 = null;
      }

      return var2 != null && var2.size() > 0 ? (TagField)var2.get(0) : null;
   }

   @Override
   public TagField getFirstField(FieldKey var1) {
      List var2 = this.getFields(var1);
      TagField var3;
      if (var2.size() != 0) {
         var3 = (TagField)var2.get(0);
      } else {
         var3 = null;
      }

      return var3;
   }

   public String getFirstGenre() {
      byte var1 = this.genre;
      String var3 = GenreTypes.getInstanceOf().getValueForId(Integer.valueOf(var1 & 255));
      String var2 = var3;
      if (var3 == null) {
         var2 = "";
      }

      return var2;
   }

   public String getFirstTitle() {
      return this.title;
   }

   public String getFirstTrack() {
      throw new UnsupportedOperationException("ID3v10 cannot store track numbers");
   }

   public String getFirstYear() {
      return this.year;
   }

   public List<TagField> getGenre() {
      return (List<TagField>)(this.getFirst(FieldKey.GENRE).length() > 0
         ? this.returnFieldToList(new ID3v1TagField(ID3v1FieldKey.GENRE.name(), this.getFirst(FieldKey.GENRE)))
         : new ArrayList<>());
   }

   @Override
   public byte getMajorVersion() {
      return 0;
   }

   @Override
   public byte getRelease() {
      return 1;
   }

   @Override
   public byte getRevision() {
      return 0;
   }

   public String getSubValue(FieldKey var1, int var2, int var3) {
      return this.getValue(var1, var2);
   }

   public List<TagField> getTitle() {
      return (List<TagField>)(this.getFirst(FieldKey.TITLE).length() > 0
         ? this.returnFieldToList(new ID3v1TagField(ID3v1FieldKey.TITLE.name(), this.getFirst(FieldKey.TITLE)))
         : new ArrayList<>());
   }

   public List<TagField> getTrack() {
      throw new UnsupportedOperationException("ID3v10 cannot store track numbers");
   }

   @Override
   public String getValue(FieldKey var1, int var2) {
      return this.getFirst(var1);
   }

   public List<TagField> getYear() {
      return (List<TagField>)(this.getFirst(FieldKey.YEAR).length() > 0
         ? this.returnFieldToList(new ID3v1TagField(ID3v1FieldKey.YEAR.name(), this.getFirst(FieldKey.YEAR)))
         : new ArrayList<>());
   }

   @Override
   public boolean hasCommonFields() {
      return true;
   }

   @Override
   public boolean hasField(String var1) {
      try {
         return this.hasField(FieldKey.valueOf(var1.toUpperCase()));
      } catch (IllegalArgumentException var3) {
         return false;
      }
   }

   @Override
   public boolean hasField(FieldKey var1) {
      boolean var2;
      if (this.getFirst(var1).length() > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean isEmpty() {
      boolean var1;
      if (this.getFirst(FieldKey.TITLE).length() <= 0
         && this.getFirstArtist().length() <= 0
         && this.getFirstAlbum().length() <= 0
         && this.getFirst(FieldKey.GENRE).length() <= 0
         && this.getFirst(FieldKey.YEAR).length() <= 0
         && this.getFirstComment().length() <= 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public Iterator iterator() {
      return new ID3v1Iterator(this);
   }

   @Override
   public void read(ByteBuffer var1) throws TagNotFoundException {
      if (this.seek(var1)) {
         Logger var2 = logger;
         StringBuilder var3 = new StringBuilder();
         var3.append(this.getLoggingFilename());
         var3.append(":");
         var3.append("Reading v1 tag");
         var2.finer(var3.toString());
         byte[] var13 = new byte[128];
         ((Buffer)var1).position(0);
         var1.get(var13, 0, 128);
         this.title = Utils.getString(var13, 3, 30, "ISO-8859-1").trim();
         Matcher var6 = AbstractID3v1Tag.endofStringPattern.matcher(this.title);
         if (var6.find()) {
            this.title = this.title.substring(0, var6.start());
         }

         this.artist = Utils.getString(var13, 33, 30, "ISO-8859-1").trim();
         Matcher var7 = AbstractID3v1Tag.endofStringPattern.matcher(this.artist);
         if (var7.find()) {
            this.artist = this.artist.substring(0, var7.start());
         }

         this.album = Utils.getString(var13, 63, 30, "ISO-8859-1").trim();
         Matcher var4 = AbstractID3v1Tag.endofStringPattern.matcher(this.album);
         Logger var14 = logger;
         StringBuilder var8 = new StringBuilder();
         var8.append(this.getLoggingFilename());
         var8.append(":");
         var8.append("Orig Album is:");
         var8.append(this.comment);
         var8.append(":");
         var14.finest(var8.toString());
         if (var4.find()) {
            this.album = this.album.substring(0, var4.start());
            Logger var9 = logger;
            var3 = new StringBuilder();
            var3.append(this.getLoggingFilename());
            var3.append(":");
            var3.append("Album is:");
            var3.append(this.album);
            var3.append(":");
            var9.finest(var3.toString());
         }

         this.year = Utils.getString(var13, 93, 4, "ISO-8859-1").trim();
         Matcher var10 = AbstractID3v1Tag.endofStringPattern.matcher(this.year);
         if (var10.find()) {
            this.year = this.year.substring(0, var10.start());
         }

         this.comment = Utils.getString(var13, 97, 30, "ISO-8859-1").trim();
         Matcher var16 = AbstractID3v1Tag.endofStringPattern.matcher(this.comment);
         Logger var18 = logger;
         StringBuilder var11 = new StringBuilder();
         var11.append(this.getLoggingFilename());
         var11.append(":");
         var11.append("Orig Comment is:");
         var11.append(this.comment);
         var11.append(":");
         var18.finest(var11.toString());
         if (var16.find()) {
            this.comment = this.comment.substring(0, var16.start());
            Logger var17 = logger;
            StringBuilder var12 = new StringBuilder();
            var12.append(this.getLoggingFilename());
            var12.append(":");
            var12.append("Comment is:");
            var12.append(this.comment);
            var12.append(":");
            var17.finest(var12.toString());
         }

         this.genre = var13[127];
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append(this.getLoggingFilename());
         var5.append(":");
         var5.append("ID3v1 tag not found");
         throw new TagNotFoundException(var5.toString());
      }
   }

   protected List<TagField> returnFieldToList(ID3v1TagField var1) {
      ArrayList var2 = new ArrayList();
      var2.add(var1);
      return var2;
   }

   @Override
   public boolean seek(ByteBuffer var1) {
      byte[] var2 = new byte[3];
      var1.get(var2, 0, 3);
      return Arrays.equals(var2, TAG_ID);
   }

   public void setAlbum(String var1) {
      if (var1 != null) {
         this.album = ID3Tags.truncate(var1, 30);
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   public void setArtist(String var1) {
      if (var1 != null) {
         this.artist = ID3Tags.truncate(var1, 30);
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   public void setComment(String var1) {
      if (var1 != null) {
         this.comment = ID3Tags.truncate(var1, 30);
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   @Override
   public boolean setEncoding(String var1) {
      return true;
   }

   @Override
   public void setField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.setField(this.createField(var1, var2));
   }

   @Override
   public void setField(TagField var1) {
      FieldKey var2 = FieldKey.valueOf(var1.getId());
      switch (<unrepresentable>.$SwitchMap$org$jaudiotagger$tag$FieldKey[var2.ordinal()]) {
         case 1:
            this.setArtist(var1.toString());
            break;
         case 2:
            this.setAlbum(var1.toString());
            break;
         case 3:
            this.setTitle(var1.toString());
            break;
         case 4:
            this.setGenre(var1.toString());
            break;
         case 5:
            this.setYear(var1.toString());
            break;
         case 6:
            this.setComment(var1.toString());
      }
   }

   @Override
   public void setField(Artwork var1) throws FieldDataInvalidException {
      throw new UnsupportedOperationException(ErrorMessage.GENERIC_NOT_SUPPORTED.getMsg());
   }

   public void setGenre(String var1) {
      if (var1 != null) {
         Integer var2 = GenreTypes.getInstanceOf().getIdForValue(var1);
         if (var2 != null) {
            this.genre = var2.byteValue();
         } else {
            this.genre = -1;
         }
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   public void setTitle(String var1) {
      if (var1 != null) {
         this.title = ID3Tags.truncate(var1, 30);
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   public void setYear(String var1) {
      this.year = ID3Tags.truncate(var1, 4);
   }

   @Override
   public void write(RandomAccessFile var1) throws IOException {
      logger.config("Saving ID3v1 tag to file");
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
         String var15 = ID3Tags.truncate(this.comment, 30);

         for (int var10 = var3; var10 < var15.length(); var10++) {
            var4[var10 + 97] = (byte)var15.charAt(var10);
         }
      }

      if (TagOptionSingleton.getInstance().isId3v1SaveGenre()) {
         var4[127] = this.genre;
      }

      var1.write(var4);
      logger.config("Saved ID3v1 tag to file");
   }
}
