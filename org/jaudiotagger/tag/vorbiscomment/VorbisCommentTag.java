package org.jaudiotagger.tag.vorbiscomment;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import org.jaudiotagger.audio.flac.metadatablock.MetadataBlockDataPicture;
import org.jaudiotagger.audio.generic.AbstractTag;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.InvalidFrameException;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;
import org.jaudiotagger.tag.images.Artwork;
import org.jaudiotagger.tag.images.ArtworkFactory;
import org.jaudiotagger.tag.vorbiscomment.util.Base64Coder;

public class VorbisCommentTag extends AbstractTag {
   public static final String DEFAULT_VENDOR = "jaudiotagger";
   private static EnumMap<FieldKey, VorbisCommentFieldKey> tagFieldToOggField;

   static {
      EnumMap var0 = new EnumMap<>(FieldKey.class);
      tagFieldToOggField = var0;
      var0.put(FieldKey.ALBUM, VorbisCommentFieldKey.ALBUM);
      tagFieldToOggField.put(FieldKey.ALBUM_ARTIST, VorbisCommentFieldKey.ALBUMARTIST);
      tagFieldToOggField.put(FieldKey.ALBUM_ARTIST_SORT, VorbisCommentFieldKey.ALBUMARTISTSORT);
      tagFieldToOggField.put(FieldKey.ALBUM_SORT, VorbisCommentFieldKey.ALBUMSORT);
      tagFieldToOggField.put(FieldKey.ARTIST, VorbisCommentFieldKey.ARTIST);
      tagFieldToOggField.put(FieldKey.ARTISTS, VorbisCommentFieldKey.ARTISTS);
      tagFieldToOggField.put(FieldKey.AMAZON_ID, VorbisCommentFieldKey.ASIN);
      tagFieldToOggField.put(FieldKey.ARTIST_SORT, VorbisCommentFieldKey.ARTISTSORT);
      tagFieldToOggField.put(FieldKey.BARCODE, VorbisCommentFieldKey.BARCODE);
      tagFieldToOggField.put(FieldKey.BPM, VorbisCommentFieldKey.BPM);
      tagFieldToOggField.put(FieldKey.CATALOG_NO, VorbisCommentFieldKey.CATALOGNUMBER);
      tagFieldToOggField.put(FieldKey.COMMENT, VorbisCommentFieldKey.COMMENT);
      tagFieldToOggField.put(FieldKey.COMPOSER, VorbisCommentFieldKey.COMPOSER);
      tagFieldToOggField.put(FieldKey.COMPOSER_SORT, VorbisCommentFieldKey.COMPOSERSORT);
      tagFieldToOggField.put(FieldKey.CONDUCTOR, VorbisCommentFieldKey.CONDUCTOR);
      tagFieldToOggField.put(FieldKey.COVER_ART, VorbisCommentFieldKey.METADATA_BLOCK_PICTURE);
      tagFieldToOggField.put(FieldKey.CUSTOM1, VorbisCommentFieldKey.CUSTOM1);
      tagFieldToOggField.put(FieldKey.CUSTOM2, VorbisCommentFieldKey.CUSTOM2);
      tagFieldToOggField.put(FieldKey.CUSTOM3, VorbisCommentFieldKey.CUSTOM3);
      tagFieldToOggField.put(FieldKey.CUSTOM4, VorbisCommentFieldKey.CUSTOM4);
      tagFieldToOggField.put(FieldKey.CUSTOM5, VorbisCommentFieldKey.CUSTOM5);
      tagFieldToOggField.put(FieldKey.DISC_NO, VorbisCommentFieldKey.DISCNUMBER);
      tagFieldToOggField.put(FieldKey.DISC_SUBTITLE, VorbisCommentFieldKey.DISCSUBTITLE);
      tagFieldToOggField.put(FieldKey.DISC_TOTAL, VorbisCommentFieldKey.DISCTOTAL);
      tagFieldToOggField.put(FieldKey.ENCODER, VorbisCommentFieldKey.VENDOR);
      tagFieldToOggField.put(FieldKey.FBPM, VorbisCommentFieldKey.FBPM);
      tagFieldToOggField.put(FieldKey.GENRE, VorbisCommentFieldKey.GENRE);
      tagFieldToOggField.put(FieldKey.GROUPING, VorbisCommentFieldKey.GROUPING);
      tagFieldToOggField.put(FieldKey.ISRC, VorbisCommentFieldKey.ISRC);
      tagFieldToOggField.put(FieldKey.IS_COMPILATION, VorbisCommentFieldKey.COMPILATION);
      tagFieldToOggField.put(FieldKey.KEY, VorbisCommentFieldKey.KEY);
      tagFieldToOggField.put(FieldKey.LANGUAGE, VorbisCommentFieldKey.LANGUAGE);
      tagFieldToOggField.put(FieldKey.LYRICIST, VorbisCommentFieldKey.LYRICIST);
      tagFieldToOggField.put(FieldKey.LYRICS, VorbisCommentFieldKey.LYRICS);
      tagFieldToOggField.put(FieldKey.MEDIA, VorbisCommentFieldKey.MEDIA);
      tagFieldToOggField.put(FieldKey.MOOD, VorbisCommentFieldKey.MOOD);
      tagFieldToOggField.put(FieldKey.MUSICBRAINZ_ARTISTID, VorbisCommentFieldKey.MUSICBRAINZ_ARTISTID);
      tagFieldToOggField.put(FieldKey.MUSICBRAINZ_DISC_ID, VorbisCommentFieldKey.MUSICBRAINZ_DISCID);
      tagFieldToOggField.put(FieldKey.MUSICBRAINZ_RELEASEARTISTID, VorbisCommentFieldKey.MUSICBRAINZ_ALBUMARTISTID);
      tagFieldToOggField.put(FieldKey.MUSICBRAINZ_ORIGINAL_RELEASE_ID, VorbisCommentFieldKey.MUSICBRAINZ_ORIGINAL_ALBUMID);
      tagFieldToOggField.put(FieldKey.MUSICBRAINZ_RELEASEID, VorbisCommentFieldKey.MUSICBRAINZ_ALBUMID);
      tagFieldToOggField.put(FieldKey.MUSICBRAINZ_RELEASE_GROUP_ID, VorbisCommentFieldKey.MUSICBRAINZ_RELEASEGROUPID);
      tagFieldToOggField.put(FieldKey.MUSICBRAINZ_RELEASE_COUNTRY, VorbisCommentFieldKey.RELEASECOUNTRY);
      tagFieldToOggField.put(FieldKey.MUSICBRAINZ_RELEASE_STATUS, VorbisCommentFieldKey.MUSICBRAINZ_ALBUMSTATUS);
      tagFieldToOggField.put(FieldKey.MUSICBRAINZ_RELEASE_TRACK_ID, VorbisCommentFieldKey.MUSICBRAINZ_RELEASETRACKID);
      tagFieldToOggField.put(FieldKey.MUSICBRAINZ_RELEASE_TYPE, VorbisCommentFieldKey.MUSICBRAINZ_ALBUMTYPE);
      tagFieldToOggField.put(FieldKey.MUSICBRAINZ_TRACK_ID, VorbisCommentFieldKey.MUSICBRAINZ_TRACKID);
      tagFieldToOggField.put(FieldKey.MUSICBRAINZ_WORK_ID, VorbisCommentFieldKey.MUSICBRAINZ_WORKID);
      tagFieldToOggField.put(FieldKey.OCCASION, VorbisCommentFieldKey.OCCASION);
      tagFieldToOggField.put(FieldKey.ORIGINAL_ALBUM, VorbisCommentFieldKey.ORIGINAL_ALBUM);
      tagFieldToOggField.put(FieldKey.ORIGINAL_ARTIST, VorbisCommentFieldKey.ORIGINAL_ARTIST);
      tagFieldToOggField.put(FieldKey.ORIGINAL_LYRICIST, VorbisCommentFieldKey.ORIGINAL_LYRICIST);
      tagFieldToOggField.put(FieldKey.ORIGINAL_YEAR, VorbisCommentFieldKey.ORIGINAL_YEAR);
      tagFieldToOggField.put(FieldKey.MUSICIP_ID, VorbisCommentFieldKey.MUSICIP_PUID);
      tagFieldToOggField.put(FieldKey.QUALITY, VorbisCommentFieldKey.QUALITY);
      tagFieldToOggField.put(FieldKey.RATING, VorbisCommentFieldKey.RATING);
      tagFieldToOggField.put(FieldKey.RECORD_LABEL, VorbisCommentFieldKey.LABEL);
      tagFieldToOggField.put(FieldKey.REMIXER, VorbisCommentFieldKey.REMIXER);
      tagFieldToOggField.put(FieldKey.TAGS, VorbisCommentFieldKey.TAGS);
      tagFieldToOggField.put(FieldKey.SCRIPT, VorbisCommentFieldKey.SCRIPT);
      tagFieldToOggField.put(FieldKey.SUBTITLE, VorbisCommentFieldKey.SUBTITLE);
      tagFieldToOggField.put(FieldKey.TEMPO, VorbisCommentFieldKey.TEMPO);
      tagFieldToOggField.put(FieldKey.TITLE, VorbisCommentFieldKey.TITLE);
      tagFieldToOggField.put(FieldKey.TITLE_SORT, VorbisCommentFieldKey.TITLESORT);
      tagFieldToOggField.put(FieldKey.TRACK, VorbisCommentFieldKey.TRACKNUMBER);
      tagFieldToOggField.put(FieldKey.TRACK_TOTAL, VorbisCommentFieldKey.TRACKTOTAL);
      tagFieldToOggField.put(FieldKey.URL_DISCOGS_ARTIST_SITE, VorbisCommentFieldKey.URL_DISCOGS_ARTIST_SITE);
      tagFieldToOggField.put(FieldKey.URL_DISCOGS_RELEASE_SITE, VorbisCommentFieldKey.URL_DISCOGS_RELEASE_SITE);
      tagFieldToOggField.put(FieldKey.URL_LYRICS_SITE, VorbisCommentFieldKey.URL_LYRICS_SITE);
      tagFieldToOggField.put(FieldKey.URL_OFFICIAL_ARTIST_SITE, VorbisCommentFieldKey.URL_OFFICIAL_ARTIST_SITE);
      tagFieldToOggField.put(FieldKey.URL_OFFICIAL_RELEASE_SITE, VorbisCommentFieldKey.URL_OFFICIAL_RELEASE_SITE);
      tagFieldToOggField.put(FieldKey.URL_WIKIPEDIA_ARTIST_SITE, VorbisCommentFieldKey.URL_WIKIPEDIA_ARTIST_SITE);
      tagFieldToOggField.put(FieldKey.URL_WIKIPEDIA_RELEASE_SITE, VorbisCommentFieldKey.URL_WIKIPEDIA_RELEASE_SITE);
      tagFieldToOggField.put(FieldKey.YEAR, VorbisCommentFieldKey.DATE);
      tagFieldToOggField.put(FieldKey.ENGINEER, VorbisCommentFieldKey.ENGINEER);
      tagFieldToOggField.put(FieldKey.PRODUCER, VorbisCommentFieldKey.PRODUCER);
      tagFieldToOggField.put(FieldKey.DJMIXER, VorbisCommentFieldKey.DJMIXER);
      tagFieldToOggField.put(FieldKey.MIXER, VorbisCommentFieldKey.MIXER);
      tagFieldToOggField.put(FieldKey.ARRANGER, VorbisCommentFieldKey.ARRANGER);
      tagFieldToOggField.put(FieldKey.ACOUSTID_FINGERPRINT, VorbisCommentFieldKey.ACOUSTID_FINGERPRINT);
      tagFieldToOggField.put(FieldKey.ACOUSTID_ID, VorbisCommentFieldKey.ACOUSTID_ID);
      tagFieldToOggField.put(FieldKey.COUNTRY, VorbisCommentFieldKey.COUNTRY);
   }

   VorbisCommentTag() {
   }

   private MetadataBlockDataPicture createMetadataBlockDataPicture(Artwork var1) throws FieldDataInvalidException {
      if (var1.isLinked()) {
         return new MetadataBlockDataPicture(Utils.getDefaultBytes(var1.getImageUrl(), "ISO-8859-1"), var1.getPictureType(), "-->", "", 0, 0, 0, 0);
      } else if (var1.setImageFromData()) {
         return new MetadataBlockDataPicture(
            var1.getBinaryData(), var1.getPictureType(), var1.getMimeType(), var1.getDescription(), var1.getWidth(), var1.getHeight(), 0, 0
         );
      } else {
         throw new FieldDataInvalidException("Unable to create MetadataBlockDataPicture from buffered");
      }
   }

   public static VorbisCommentTag createNewTag() {
      VorbisCommentTag var0 = new VorbisCommentTag();
      var0.setVendor("jaudiotagger");
      return var0;
   }

   public void addField(String var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.addField(this.createField(var1, var2));
   }

   @Override
   public void addField(TagField var1) {
      if (var1.getId().equals(VorbisCommentFieldKey.VENDOR.getFieldName())) {
         super.setField(var1);
      } else {
         super.addField(var1);
      }
   }

   @Override
   public void addField(Artwork var1) throws FieldDataInvalidException {
      this.addField(this.createField(var1));
   }

   @Override
   public TagField createCompilationField(boolean var1) throws KeyNotFoundException, FieldDataInvalidException {
      return this.createField(FieldKey.IS_COMPILATION, String.valueOf(var1));
   }

   public TagField createField(String var1, String var2) {
      if (var2 != null) {
         return new VorbisCommentTagField(var1, var2);
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   @Override
   public TagField createField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (var1 != null) {
         return this.createField(tagFieldToOggField.get(var1), var2);
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public TagField createField(Artwork var1) throws FieldDataInvalidException {
      try {
         char[] var4 = Base64Coder.encode(this.createMetadataBlockDataPicture(var1).getRawContent());
         String var2 = new String(var4);
         return this.createField(VorbisCommentFieldKey.METADATA_BLOCK_PICTURE, var2);
      } catch (UnsupportedEncodingException var3) {
         throw new RuntimeException(var3);
      }
   }

   public TagField createField(VorbisCommentFieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (var2 != null) {
         if (var1 != null) {
            return new VorbisCommentTagField(var1.getFieldName(), var2);
         } else {
            throw new KeyNotFoundException();
         }
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   @Override
   public void deleteArtworkField() throws KeyNotFoundException {
      this.deleteField(VorbisCommentFieldKey.METADATA_BLOCK_PICTURE);
      this.deleteField(VorbisCommentFieldKey.COVERART);
      this.deleteField(VorbisCommentFieldKey.COVERARTMIME);
   }

   @Override
   public void deleteField(FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         this.deleteField(tagFieldToOggField.get(var1));
      } else {
         throw new KeyNotFoundException();
      }
   }

   public void deleteField(VorbisCommentFieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         super.deleteField(var1.getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   public List<TagField> get(VorbisCommentFieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         return super.getFields(var1.getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public List<String> getAll(FieldKey var1) throws KeyNotFoundException {
      VorbisCommentFieldKey var2 = tagFieldToOggField.get(var1);
      if (var2 != null) {
         return super.getAll(var2.getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   public byte[] getArtworkBinaryData() {
      return Base64Coder.decode(this.getFirst(VorbisCommentFieldKey.COVERART).toCharArray());
   }

   @Override
   public List<Artwork> getArtworkList() {
      boolean var2 = true;
      ArrayList var3 = new ArrayList(1);
      boolean var1;
      if (this.getArtworkBinaryData() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (this.getArtworkBinaryData().length <= 0) {
         var2 = false;
      }

      if (var2 & var1) {
         Artwork var4 = ArtworkFactory.getNew();
         var4.setMimeType(this.getArtworkMimeType());
         var4.setBinaryData(this.getArtworkBinaryData());
         var3.add(var4);
      }

      for (TagField var5 : this.get(VorbisCommentFieldKey.METADATA_BLOCK_PICTURE)) {
         try {
            byte[] var6 = Base64Coder.decode(((TagTextField)var5).getContent());
            MetadataBlockDataPicture var10 = new MetadataBlockDataPicture(ByteBuffer.wrap(var6));
            var3.add(ArtworkFactory.createArtworkFromMetadataBlockDataPicture(var10));
         } catch (IOException var7) {
            throw new RuntimeException(var7);
         } catch (InvalidFrameException var8) {
            throw new RuntimeException(var8);
         }
      }

      return var3;
   }

   public String getArtworkMimeType() {
      return this.getFirst(VorbisCommentFieldKey.COVERARTMIME);
   }

   @Override
   public List<TagField> getFields(FieldKey var1) throws KeyNotFoundException {
      VorbisCommentFieldKey var2 = tagFieldToOggField.get(var1);
      if (var2 != null) {
         return super.getFields(var2.getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   public String getFirst(VorbisCommentFieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         return super.getFirst(var1.getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public TagField getFirstField(FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         return this.getFirstField(tagFieldToOggField.get(var1).getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public String getValue(FieldKey var1, int var2) throws KeyNotFoundException {
      VorbisCommentFieldKey var3 = tagFieldToOggField.get(var1);
      if (var3 != null) {
         return super.getItem(var3.getFieldName(), var2);
      } else {
         throw new KeyNotFoundException();
      }
   }

   public String getVendor() {
      return this.getFirst(VorbisCommentFieldKey.VENDOR.getFieldName());
   }

   @Override
   public boolean hasField(FieldKey var1) {
      boolean var2;
      if (this.getFields(tagFieldToOggField.get(var1).getFieldName()).size() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean hasField(VorbisCommentFieldKey var1) {
      boolean var2;
      if (this.getFields(var1.getFieldName()).size() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   protected boolean isAllowedEncoding(String var1) {
      return var1.equals("UTF-8");
   }

   @Override
   public boolean isEmpty() {
      int var1 = this.fields.size();
      boolean var2 = true;
      if (var1 > 1) {
         var2 = false;
      }

      return var2;
   }

   @Deprecated
   public void setArtworkField(byte[] var1, String var2) {
      String var3 = new String(Base64Coder.encode(var1));
      VorbisCommentTagField var4 = new VorbisCommentTagField(VorbisCommentFieldKey.COVERART.getFieldName(), var3);
      VorbisCommentTagField var5 = new VorbisCommentTagField(VorbisCommentFieldKey.COVERARTMIME.getFieldName(), var2);
      this.setField(var4);
      this.setField(var5);
   }

   public void setField(String var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.setField(this.createField(var1, var2));
   }

   @Override
   public void setField(Artwork var1) throws FieldDataInvalidException {
      this.setField(this.createField(var1));
      if (this.getFirst(VorbisCommentFieldKey.COVERART).length() > 0) {
         this.deleteField(VorbisCommentFieldKey.COVERART);
         this.deleteField(VorbisCommentFieldKey.COVERARTMIME);
      }
   }

   public void setVendor(String var1) {
      String var2 = var1;
      if (var1 == null) {
         var2 = "jaudiotagger";
      }

      super.setField(new VorbisCommentTagField(VorbisCommentFieldKey.VENDOR.getFieldName(), var2));
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("OGG ");
      var1.append(super.toString());
      return var1.toString();
   }
}
