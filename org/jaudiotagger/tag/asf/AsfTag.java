package org.jaudiotagger.tag.asf;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.jaudiotagger.audio.asf.data.AsfHeader;
import org.jaudiotagger.audio.generic.AbstractTag;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.Tag;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagTextField;
import org.jaudiotagger.tag.images.Artwork;
import org.jaudiotagger.tag.images.ArtworkFactory;
import org.jaudiotagger.tag.reference.PictureTypes;

public final class AsfTag extends AbstractTag {
   public static final Set<AsfFieldKey> COMMON_FIELDS;
   private static final EnumMap<FieldKey, AsfFieldKey> tagFieldToAsfField;
   private final boolean copyFields;

   static {
      EnumMap var0 = new EnumMap<>(FieldKey.class);
      tagFieldToAsfField = var0;
      var0.put(FieldKey.ALBUM, AsfFieldKey.ALBUM);
      var0.put(FieldKey.ALBUM_ARTIST, AsfFieldKey.ALBUM_ARTIST);
      var0.put(FieldKey.ALBUM_ARTIST_SORT, AsfFieldKey.ALBUM_ARTIST_SORT);
      var0.put(FieldKey.ALBUM_SORT, AsfFieldKey.ALBUM_SORT);
      var0.put(FieldKey.AMAZON_ID, AsfFieldKey.AMAZON_ID);
      var0.put(FieldKey.ARTIST, AsfFieldKey.AUTHOR);
      var0.put(FieldKey.ARTIST_SORT, AsfFieldKey.ARTIST_SORT);
      var0.put(FieldKey.ARTISTS, AsfFieldKey.ARTISTS);
      var0.put(FieldKey.BARCODE, AsfFieldKey.BARCODE);
      var0.put(FieldKey.BPM, AsfFieldKey.BPM);
      var0.put(FieldKey.CATALOG_NO, AsfFieldKey.CATALOG_NO);
      var0.put(FieldKey.COMMENT, AsfFieldKey.DESCRIPTION);
      var0.put(FieldKey.COMPOSER, AsfFieldKey.COMPOSER);
      var0.put(FieldKey.COMPOSER_SORT, AsfFieldKey.COMPOSER_SORT);
      var0.put(FieldKey.CONDUCTOR, AsfFieldKey.CONDUCTOR);
      var0.put(FieldKey.COVER_ART, AsfFieldKey.COVER_ART);
      var0.put(FieldKey.CUSTOM1, AsfFieldKey.CUSTOM1);
      var0.put(FieldKey.CUSTOM2, AsfFieldKey.CUSTOM2);
      var0.put(FieldKey.CUSTOM3, AsfFieldKey.CUSTOM3);
      var0.put(FieldKey.CUSTOM4, AsfFieldKey.CUSTOM4);
      var0.put(FieldKey.CUSTOM5, AsfFieldKey.CUSTOM5);
      var0.put(FieldKey.DISC_NO, AsfFieldKey.DISC_NO);
      var0.put(FieldKey.DISC_SUBTITLE, AsfFieldKey.DISC_SUBTITLE);
      var0.put(FieldKey.DISC_TOTAL, AsfFieldKey.DISC_TOTAL);
      var0.put(FieldKey.ENCODER, AsfFieldKey.ENCODER);
      var0.put(FieldKey.FBPM, AsfFieldKey.FBPM);
      var0.put(FieldKey.GENRE, AsfFieldKey.GENRE);
      var0.put(FieldKey.GROUPING, AsfFieldKey.GROUPING);
      var0.put(FieldKey.ISRC, AsfFieldKey.ISRC);
      var0.put(FieldKey.IS_COMPILATION, AsfFieldKey.IS_COMPILATION);
      var0.put(FieldKey.KEY, AsfFieldKey.INITIAL_KEY);
      var0.put(FieldKey.LANGUAGE, AsfFieldKey.LANGUAGE);
      var0.put(FieldKey.LYRICIST, AsfFieldKey.LYRICIST);
      var0.put(FieldKey.LYRICS, AsfFieldKey.LYRICS);
      var0.put(FieldKey.MEDIA, AsfFieldKey.MEDIA);
      var0.put(FieldKey.MOOD, AsfFieldKey.MOOD);
      var0.put(FieldKey.MUSICBRAINZ_ARTISTID, AsfFieldKey.MUSICBRAINZ_ARTISTID);
      var0.put(FieldKey.MUSICBRAINZ_DISC_ID, AsfFieldKey.MUSICBRAINZ_DISC_ID);
      var0.put(FieldKey.MUSICBRAINZ_ORIGINAL_RELEASE_ID, AsfFieldKey.MUSICBRAINZ_ORIGINAL_RELEASEID);
      var0.put(FieldKey.MUSICBRAINZ_RELEASEARTISTID, AsfFieldKey.MUSICBRAINZ_RELEASEARTISTID);
      var0.put(FieldKey.MUSICBRAINZ_RELEASEID, AsfFieldKey.MUSICBRAINZ_RELEASEID);
      var0.put(FieldKey.MUSICBRAINZ_RELEASE_COUNTRY, AsfFieldKey.MUSICBRAINZ_RELEASE_COUNTRY);
      var0.put(FieldKey.MUSICBRAINZ_RELEASE_GROUP_ID, AsfFieldKey.MUSICBRAINZ_RELEASEGROUPID);
      var0.put(FieldKey.MUSICBRAINZ_RELEASE_TRACK_ID, AsfFieldKey.MUSICBRAINZ_RELEASETRACKID);
      var0.put(FieldKey.MUSICBRAINZ_RELEASE_STATUS, AsfFieldKey.MUSICBRAINZ_RELEASE_STATUS);
      var0.put(FieldKey.MUSICBRAINZ_RELEASE_TYPE, AsfFieldKey.MUSICBRAINZ_RELEASE_TYPE);
      var0.put(FieldKey.MUSICBRAINZ_TRACK_ID, AsfFieldKey.MUSICBRAINZ_TRACK_ID);
      var0.put(FieldKey.MUSICBRAINZ_WORK_ID, AsfFieldKey.MUSICBRAINZ_WORKID);
      var0.put(FieldKey.MUSICIP_ID, AsfFieldKey.MUSICIP_ID);
      var0.put(FieldKey.OCCASION, AsfFieldKey.OCCASION);
      var0.put(FieldKey.ORIGINAL_ARTIST, AsfFieldKey.ORIGINAL_ARTIST);
      var0.put(FieldKey.ORIGINAL_ALBUM, AsfFieldKey.ORIGINAL_ALBUM);
      var0.put(FieldKey.ORIGINAL_LYRICIST, AsfFieldKey.ORIGINAL_LYRICIST);
      var0.put(FieldKey.ORIGINAL_YEAR, AsfFieldKey.ORIGINAL_YEAR);
      var0.put(FieldKey.RATING, AsfFieldKey.USER_RATING);
      var0.put(FieldKey.RECORD_LABEL, AsfFieldKey.RECORD_LABEL);
      var0.put(FieldKey.QUALITY, AsfFieldKey.QUALITY);
      var0.put(FieldKey.REMIXER, AsfFieldKey.REMIXER);
      var0.put(FieldKey.SCRIPT, AsfFieldKey.SCRIPT);
      var0.put(FieldKey.SUBTITLE, AsfFieldKey.SUBTITLE);
      var0.put(FieldKey.TAGS, AsfFieldKey.TAGS);
      var0.put(FieldKey.TEMPO, AsfFieldKey.TEMPO);
      var0.put(FieldKey.TITLE, AsfFieldKey.TITLE);
      var0.put(FieldKey.TITLE_SORT, AsfFieldKey.TITLE_SORT);
      var0.put(FieldKey.TRACK, AsfFieldKey.TRACK);
      var0.put(FieldKey.TRACK_TOTAL, AsfFieldKey.TRACK_TOTAL);
      var0.put(FieldKey.URL_DISCOGS_ARTIST_SITE, AsfFieldKey.URL_DISCOGS_ARTIST_SITE);
      var0.put(FieldKey.URL_DISCOGS_RELEASE_SITE, AsfFieldKey.URL_DISCOGS_RELEASE_SITE);
      var0.put(FieldKey.URL_LYRICS_SITE, AsfFieldKey.URL_LYRICS_SITE);
      var0.put(FieldKey.URL_OFFICIAL_ARTIST_SITE, AsfFieldKey.URL_OFFICIAL_ARTIST_SITE);
      var0.put(FieldKey.URL_OFFICIAL_RELEASE_SITE, AsfFieldKey.URL_OFFICIAL_RELEASE_SITE);
      var0.put(FieldKey.URL_WIKIPEDIA_ARTIST_SITE, AsfFieldKey.URL_WIKIPEDIA_ARTIST_SITE);
      var0.put(FieldKey.URL_WIKIPEDIA_RELEASE_SITE, AsfFieldKey.URL_WIKIPEDIA_RELEASE_SITE);
      var0.put(FieldKey.YEAR, AsfFieldKey.YEAR);
      var0.put(FieldKey.ENGINEER, AsfFieldKey.ENGINEER);
      var0.put(FieldKey.PRODUCER, AsfFieldKey.PRODUCER);
      var0.put(FieldKey.DJMIXER, AsfFieldKey.DJMIXER);
      var0.put(FieldKey.MIXER, AsfFieldKey.MIXER);
      var0.put(FieldKey.ARRANGER, AsfFieldKey.ARRANGER);
      var0.put(FieldKey.ACOUSTID_FINGERPRINT, AsfFieldKey.ACOUSTID_FINGERPRINT);
      var0.put(FieldKey.ACOUSTID_ID, AsfFieldKey.ACOUSTID_ID);
      var0.put(FieldKey.COUNTRY, AsfFieldKey.COUNTRY);
      HashSet var1 = new HashSet();
      COMMON_FIELDS = var1;
      var1.add(AsfFieldKey.ALBUM);
      var1.add(AsfFieldKey.AUTHOR);
      var1.add(AsfFieldKey.DESCRIPTION);
      var1.add(AsfFieldKey.GENRE);
      var1.add(AsfFieldKey.TITLE);
      var1.add(AsfFieldKey.TRACK);
      var1.add(AsfFieldKey.YEAR);
   }

   public AsfTag() {
      this(false);
   }

   public AsfTag(Tag var1, boolean var2) throws UnsupportedEncodingException {
      this(var2);
      this.copyFrom(var1);
   }

   public AsfTag(boolean var1) {
      this.copyFields = var1;
   }

   private TagField copyFrom(TagField var1) {
      TagField var2 = var1;
      if (this.isCopyingFields()) {
         if (var1 instanceof AsfTagField) {
            label20: {
               try {
                  var2 = (TagField)((AsfTagField)var1).clone();
               } catch (CloneNotSupportedException var3) {
                  var4 = new AsfTagField(((AsfTagField)var1).getDescriptor());
                  break label20;
               }

               var4 = var2;
            }

            var2 = (TagField)var4;
         } else {
            if (!(var1 instanceof TagTextField)) {
               StringBuilder var7 = new StringBuilder();
               var7.append("Unknown Asf Tag Field class:");
               var7.append(var1.getClass());
               throw new RuntimeException(var7.toString());
            }

            String var6 = ((TagTextField)var1).getContent();
            var2 = new AsfTagTextField(var1.getId(), var6);
         }
      }

      return var2;
   }

   private void copyFrom(Tag var1) {
      Iterator var2 = var1.getFields();

      while (var2.hasNext()) {
         TagField var3 = this.copyFrom((TagField)var2.next());
         if (var3 != null) {
            super.addField(var3);
         }
      }
   }

   private boolean isValidField(TagField var1) {
      if (var1 == null) {
         return false;
      } else {
         return !(var1 instanceof AsfTagField) ? false : var1.isEmpty() ^ true;
      }
   }

   public void addCopyright(String var1) {
      this.addField(this.createCopyrightField(var1));
   }

   @Override
   public void addField(TagField var1) {
      if (this.isValidField(var1)) {
         if (AsfFieldKey.isMultiValued(var1.getId())) {
            super.addField(this.copyFrom(var1));
         } else {
            super.setField(this.copyFrom(var1));
         }
      }
   }

   public void addRating(String var1) {
      this.addField(this.createRatingField(var1));
   }

   public AsfTagCoverField createArtworkField(byte[] var1) {
      return new AsfTagCoverField(var1, PictureTypes.DEFAULT_ID, null, null);
   }

   @Override
   public TagField createCompilationField(boolean var1) throws KeyNotFoundException, FieldDataInvalidException {
      return this.createField(FieldKey.IS_COMPILATION, String.valueOf(var1));
   }

   public AsfTagTextField createCopyrightField(String var1) {
      return new AsfTagTextField(AsfFieldKey.COPYRIGHT, var1);
   }

   public AsfTagCoverField createField(Artwork var1) {
      return new AsfTagCoverField(var1.getBinaryData(), var1.getPictureType(), var1.getDescription(), var1.getMimeType());
   }

   public AsfTagTextField createField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (var2 != null) {
         if (var1 != null) {
            AsfFieldKey var3 = tagFieldToAsfField.get(var1);
            if (var3 != null) {
               return this.createField(var3, var2);
            } else {
               throw new KeyNotFoundException(var1.toString());
            }
         } else {
            throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
         }
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   public AsfTagTextField createField(AsfFieldKey var1, String var2) {
      if (var2 != null) {
         if (var1 != null) {
            int var3 = <unrepresentable>.$SwitchMap$org$jaudiotagger$tag$asf$AsfFieldKey[var1.ordinal()];
            if (var3 != 1) {
               if (var3 != 2) {
                  return new AsfTagTextField(var1.getFieldName(), var2);
               } else {
                  throw new UnsupportedOperationException("Banner Image cannot be created using this method");
               }
            } else {
               throw new UnsupportedOperationException("Cover Art cannot be created using this method");
            }
         } else {
            throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
         }
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   public AsfTagTextField createRatingField(String var1) {
      return new AsfTagTextField(AsfFieldKey.RATING, var1);
   }

   @Override
   public void deleteField(FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         super.deleteField(tagFieldToAsfField.get(var1).getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   public void deleteField(AsfFieldKey var1) {
      super.deleteField(var1.getFieldName());
   }

   @Override
   public List<String> getAll(FieldKey var1) throws KeyNotFoundException {
      AsfFieldKey var2 = tagFieldToAsfField.get(var1);
      if (var2 != null) {
         return super.getAll(var2.getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public List<Artwork> getArtworkList() {
      List var2 = this.getFields(FieldKey.COVER_ART);
      ArrayList var1 = new ArrayList(var2.size());

      for (AsfTagCoverField var4 : var2) {
         Artwork var5 = ArtworkFactory.getNew();
         var5.setBinaryData(var4.getRawImageData());
         var5.setMimeType(var4.getMimeType());
         var5.setDescription(var4.getDescription());
         var5.setPictureType(var4.getPictureType());
         var1.add(var5);
      }

      return var1;
   }

   public Iterator<AsfTagField> getAsfFields() {
      if (this.isCopyingFields()) {
         return new AsfTag.AsfFieldIterator(this.getFields());
      } else {
         throw new IllegalStateException("Since the field conversion is not enabled, this method cannot be executed");
      }
   }

   public List<TagField> getCopyright() {
      return this.getFields(AsfFieldKey.COPYRIGHT.getFieldName());
   }

   @Override
   public List<TagField> getFields(FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         return super.getFields(tagFieldToAsfField.get(var1).getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public String getFirst(FieldKey var1) throws KeyNotFoundException {
      return this.getValue(var1, 0);
   }

   public String getFirst(AsfFieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         return super.getFirst(var1.getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   public String getFirstCopyright() {
      return this.getFirst(AsfFieldKey.COPYRIGHT.getFieldName());
   }

   public AsfTagField getFirstField(FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         return (AsfTagField)super.getFirstField(tagFieldToAsfField.get(var1).getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   public String getFirstRating() {
      return this.getFirst(AsfFieldKey.RATING.getFieldName());
   }

   public List<TagField> getRating() {
      return this.getFields(AsfFieldKey.RATING.getFieldName());
   }

   @Override
   public String getValue(FieldKey var1, int var2) throws KeyNotFoundException {
      if (var1 != null) {
         return super.getItem(tagFieldToAsfField.get(var1).getFieldName(), var2);
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public boolean hasField(FieldKey var1) {
      boolean var2;
      if (this.getFields(tagFieldToAsfField.get(var1).getFieldName()).size() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean hasField(AsfFieldKey var1) {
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
      return AsfHeader.ASF_CHARSET.name().equals(var1);
   }

   public boolean isCopyingFields() {
      return this.copyFields;
   }

   public void setCopyright(String var1) {
      this.setField(this.createCopyrightField(var1));
   }

   @Override
   public void setField(TagField var1) {
      if (this.isValidField(var1)) {
         super.setField(this.copyFrom(var1));
      }
   }

   public void setRating(String var1) {
      this.setField(this.createRatingField(var1));
   }

   private static class AsfFieldIterator implements Iterator<AsfTagField> {
      static final boolean $assertionsDisabled = false;
      private final Iterator<TagField> fieldIterator;

      public AsfFieldIterator(Iterator<TagField> var1) {
         this.fieldIterator = var1;
      }

      @Override
      public boolean hasNext() {
         return this.fieldIterator.hasNext();
      }

      public AsfTagField next() {
         return (AsfTagField)this.fieldIterator.next();
      }

      @Override
      public void remove() {
         this.fieldIterator.remove();
      }
   }
}
