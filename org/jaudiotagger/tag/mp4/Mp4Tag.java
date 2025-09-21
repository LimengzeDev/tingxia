package org.jaudiotagger.tag.mp4;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import org.jaudiotagger.audio.generic.AbstractTag;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.FieldDataInvalidException;
import org.jaudiotagger.tag.FieldKey;
import org.jaudiotagger.tag.KeyNotFoundException;
import org.jaudiotagger.tag.TagField;
import org.jaudiotagger.tag.TagOptionSingleton;
import org.jaudiotagger.tag.images.Artwork;
import org.jaudiotagger.tag.images.ArtworkFactory;
import org.jaudiotagger.tag.mp4.field.Mp4DiscNoField;
import org.jaudiotagger.tag.mp4.field.Mp4GenreField;
import org.jaudiotagger.tag.mp4.field.Mp4TagByteField;
import org.jaudiotagger.tag.mp4.field.Mp4TagCoverField;
import org.jaudiotagger.tag.mp4.field.Mp4TagReverseDnsField;
import org.jaudiotagger.tag.mp4.field.Mp4TagTextField;
import org.jaudiotagger.tag.mp4.field.Mp4TagTextNumberField;
import org.jaudiotagger.tag.mp4.field.Mp4TrackField;

public class Mp4Tag extends AbstractTag {
   private static final EnumMap<FieldKey, Mp4FieldKey> tagFieldToMp4Field;

   static {
      EnumMap var0 = new EnumMap<>(FieldKey.class);
      tagFieldToMp4Field = var0;
      var0.put(FieldKey.ALBUM, Mp4FieldKey.ALBUM);
      var0.put(FieldKey.ALBUM_ARTIST, Mp4FieldKey.ALBUM_ARTIST);
      var0.put(FieldKey.ALBUM_ARTIST_SORT, Mp4FieldKey.ALBUM_ARTIST_SORT);
      var0.put(FieldKey.ALBUM_SORT, Mp4FieldKey.ALBUM_SORT);
      var0.put(FieldKey.AMAZON_ID, Mp4FieldKey.ASIN);
      var0.put(FieldKey.ARTIST, Mp4FieldKey.ARTIST);
      var0.put(FieldKey.ARTIST_SORT, Mp4FieldKey.ARTIST_SORT);
      var0.put(FieldKey.ARTISTS, Mp4FieldKey.ARTISTS);
      var0.put(FieldKey.BARCODE, Mp4FieldKey.BARCODE);
      var0.put(FieldKey.BPM, Mp4FieldKey.BPM);
      var0.put(FieldKey.CATALOG_NO, Mp4FieldKey.CATALOGNO);
      var0.put(FieldKey.COMMENT, Mp4FieldKey.COMMENT);
      var0.put(FieldKey.COMPOSER, Mp4FieldKey.COMPOSER);
      var0.put(FieldKey.COMPOSER_SORT, Mp4FieldKey.COMPOSER_SORT);
      var0.put(FieldKey.CONDUCTOR, Mp4FieldKey.CONDUCTOR);
      var0.put(FieldKey.COVER_ART, Mp4FieldKey.ARTWORK);
      var0.put(FieldKey.CUSTOM1, Mp4FieldKey.MM_CUSTOM_1);
      var0.put(FieldKey.CUSTOM2, Mp4FieldKey.MM_CUSTOM_2);
      var0.put(FieldKey.CUSTOM3, Mp4FieldKey.MM_CUSTOM_3);
      var0.put(FieldKey.CUSTOM4, Mp4FieldKey.MM_CUSTOM_4);
      var0.put(FieldKey.CUSTOM5, Mp4FieldKey.MM_CUSTOM_5);
      var0.put(FieldKey.DISC_NO, Mp4FieldKey.DISCNUMBER);
      var0.put(FieldKey.DISC_SUBTITLE, Mp4FieldKey.DISC_SUBTITLE);
      var0.put(FieldKey.DISC_TOTAL, Mp4FieldKey.DISCNUMBER);
      var0.put(FieldKey.ENCODER, Mp4FieldKey.ENCODER);
      var0.put(FieldKey.FBPM, Mp4FieldKey.FBPM);
      var0.put(FieldKey.GENRE, Mp4FieldKey.GENRE);
      var0.put(FieldKey.GROUPING, Mp4FieldKey.GROUPING);
      var0.put(FieldKey.ISRC, Mp4FieldKey.ISRC);
      var0.put(FieldKey.IS_COMPILATION, Mp4FieldKey.COMPILATION);
      var0.put(FieldKey.KEY, Mp4FieldKey.KEY);
      var0.put(FieldKey.LANGUAGE, Mp4FieldKey.LANGUAGE);
      var0.put(FieldKey.LYRICIST, Mp4FieldKey.LYRICIST);
      var0.put(FieldKey.LYRICS, Mp4FieldKey.LYRICS);
      var0.put(FieldKey.MEDIA, Mp4FieldKey.MEDIA);
      var0.put(FieldKey.MOOD, Mp4FieldKey.MOOD);
      var0.put(FieldKey.MUSICBRAINZ_ARTISTID, Mp4FieldKey.MUSICBRAINZ_ARTISTID);
      var0.put(FieldKey.MUSICBRAINZ_DISC_ID, Mp4FieldKey.MUSICBRAINZ_DISCID);
      var0.put(FieldKey.MUSICBRAINZ_ORIGINAL_RELEASE_ID, Mp4FieldKey.MUSICBRAINZ_ORIGINALALBUMID);
      var0.put(FieldKey.MUSICBRAINZ_RELEASEARTISTID, Mp4FieldKey.MUSICBRAINZ_ALBUMARTISTID);
      var0.put(FieldKey.MUSICBRAINZ_RELEASEID, Mp4FieldKey.MUSICBRAINZ_ALBUMID);
      var0.put(FieldKey.MUSICBRAINZ_RELEASE_COUNTRY, Mp4FieldKey.RELEASECOUNTRY);
      var0.put(FieldKey.MUSICBRAINZ_RELEASE_GROUP_ID, Mp4FieldKey.MUSICBRAINZ_RELEASE_GROUPID);
      var0.put(FieldKey.MUSICBRAINZ_RELEASE_TRACK_ID, Mp4FieldKey.MUSICBRAINZ_RELEASE_TRACKID);
      var0.put(FieldKey.MUSICBRAINZ_RELEASE_STATUS, Mp4FieldKey.MUSICBRAINZ_ALBUM_STATUS);
      var0.put(FieldKey.MUSICBRAINZ_RELEASE_TYPE, Mp4FieldKey.MUSICBRAINZ_ALBUM_TYPE);
      var0.put(FieldKey.MUSICBRAINZ_TRACK_ID, Mp4FieldKey.MUSICBRAINZ_TRACKID);
      var0.put(FieldKey.MUSICBRAINZ_WORK_ID, Mp4FieldKey.MUSICBRAINZ_WORKID);
      var0.put(FieldKey.MUSICIP_ID, Mp4FieldKey.MUSICIP_PUID);
      var0.put(FieldKey.OCCASION, Mp4FieldKey.MM_OCCASION);
      var0.put(FieldKey.ORIGINAL_ALBUM, Mp4FieldKey.MM_ORIGINAL_ALBUM_TITLE);
      var0.put(FieldKey.ORIGINAL_ARTIST, Mp4FieldKey.MM_ORIGINAL_ARTIST);
      var0.put(FieldKey.ORIGINAL_LYRICIST, Mp4FieldKey.MM_ORIGINAL_LYRICIST);
      var0.put(FieldKey.ORIGINAL_YEAR, Mp4FieldKey.MM_ORIGINAL_YEAR);
      var0.put(FieldKey.QUALITY, Mp4FieldKey.MM_QUALITY);
      var0.put(FieldKey.RATING, Mp4FieldKey.SCORE);
      var0.put(FieldKey.RECORD_LABEL, Mp4FieldKey.LABEL);
      var0.put(FieldKey.REMIXER, Mp4FieldKey.REMIXER);
      var0.put(FieldKey.SCRIPT, Mp4FieldKey.SCRIPT);
      var0.put(FieldKey.SUBTITLE, Mp4FieldKey.SUBTITLE);
      var0.put(FieldKey.TAGS, Mp4FieldKey.TAGS);
      var0.put(FieldKey.TEMPO, Mp4FieldKey.TEMPO);
      var0.put(FieldKey.TITLE, Mp4FieldKey.TITLE);
      var0.put(FieldKey.TITLE_SORT, Mp4FieldKey.TITLE_SORT);
      var0.put(FieldKey.TRACK, Mp4FieldKey.TRACK);
      var0.put(FieldKey.TRACK_TOTAL, Mp4FieldKey.TRACK);
      var0.put(FieldKey.URL_DISCOGS_ARTIST_SITE, Mp4FieldKey.URL_DISCOGS_ARTIST_SITE);
      var0.put(FieldKey.URL_DISCOGS_RELEASE_SITE, Mp4FieldKey.URL_DISCOGS_RELEASE_SITE);
      var0.put(FieldKey.URL_LYRICS_SITE, Mp4FieldKey.URL_LYRICS_SITE);
      var0.put(FieldKey.URL_OFFICIAL_ARTIST_SITE, Mp4FieldKey.URL_OFFICIAL_ARTIST_SITE);
      var0.put(FieldKey.URL_OFFICIAL_RELEASE_SITE, Mp4FieldKey.URL_OFFICIAL_RELEASE_SITE);
      var0.put(FieldKey.URL_WIKIPEDIA_ARTIST_SITE, Mp4FieldKey.URL_WIKIPEDIA_ARTIST_SITE);
      var0.put(FieldKey.URL_WIKIPEDIA_RELEASE_SITE, Mp4FieldKey.URL_WIKIPEDIA_RELEASE_SITE);
      var0.put(FieldKey.YEAR, Mp4FieldKey.DAY);
      var0.put(FieldKey.ENGINEER, Mp4FieldKey.ENGINEER);
      var0.put(FieldKey.PRODUCER, Mp4FieldKey.PRODUCER);
      var0.put(FieldKey.DJMIXER, Mp4FieldKey.DJMIXER);
      var0.put(FieldKey.MIXER, Mp4FieldKey.MIXER);
      var0.put(FieldKey.ARRANGER, Mp4FieldKey.ARRANGER);
      var0.put(FieldKey.ACOUSTID_FINGERPRINT, Mp4FieldKey.ACOUSTID_FINGERPRINT);
      var0.put(FieldKey.ACOUSTID_ID, Mp4FieldKey.ACOUSTID_ID);
      var0.put(FieldKey.COUNTRY, Mp4FieldKey.COUNTRY);
   }

   private TagField createGenreField(String var1) {
      if (var1 != null) {
         if (TagOptionSingleton.getInstance().isWriteMp4GenresAsText()) {
            return new Mp4TagTextField(Mp4FieldKey.GENRE_CUSTOM.getFieldName(), var1);
         } else {
            return (TagField)(Mp4GenreField.isValidGenre(var1) ? new Mp4GenreField(var1) : new Mp4TagTextField(Mp4FieldKey.GENRE_CUSTOM.getFieldName(), var1));
         }
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   @Override
   public void addField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (var1 != FieldKey.TRACK && var1 != FieldKey.TRACK_TOTAL && var1 != FieldKey.DISC_NO && var1 != FieldKey.DISC_TOTAL) {
         this.addField(this.createField(var1, var2));
      } else {
         this.setField(var1, var2);
      }
   }

   public TagField createArtworkField(byte[] var1) {
      return new Mp4TagCoverField(var1);
   }

   @Override
   public TagField createCompilationField(boolean var1) throws KeyNotFoundException, FieldDataInvalidException {
      if (var1) {
         String var3 = Mp4TagByteField.TRUE_VALUE;
         return new Mp4TagByteField(Mp4FieldKey.COMPILATION, var3, Mp4FieldKey.COMPILATION.getFieldLength());
      } else {
         String var2 = Mp4TagByteField.FALSE_VALUE;
         return new Mp4TagByteField(Mp4FieldKey.COMPILATION, var2, Mp4FieldKey.COMPILATION.getFieldLength());
      }
   }

   @Override
   public TagField createField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (var2 != null) {
         if (var1 == null) {
            throw new KeyNotFoundException();
         } else {
            if (var1 != FieldKey.TRACK && var1 != FieldKey.TRACK_TOTAL && var1 != FieldKey.DISC_NO && var1 != FieldKey.DISC_TOTAL) {
               if (var1 == FieldKey.GENRE) {
                  if (TagOptionSingleton.getInstance().isWriteMp4GenresAsText()) {
                     return new Mp4TagTextField(Mp4FieldKey.GENRE_CUSTOM.getFieldName(), var2);
                  }

                  if (Mp4GenreField.isValidGenre(var2)) {
                     return new Mp4GenreField(var2);
                  }

                  return new Mp4TagTextField(Mp4FieldKey.GENRE_CUSTOM.getFieldName(), var2);
               }
            } else {
               try {
                  int var3 = Integer.parseInt(var2);
                  if (var1 == FieldKey.TRACK) {
                     return new Mp4TrackField(var3);
                  }

                  if (var1 == FieldKey.TRACK_TOTAL) {
                     return new Mp4TrackField(0, var3);
                  }

                  if (var1 == FieldKey.DISC_NO) {
                     return new Mp4DiscNoField(var3);
                  }

                  if (var1 == FieldKey.DISC_TOTAL) {
                     return new Mp4DiscNoField(0, var3);
                  }
               } catch (NumberFormatException var5) {
                  StringBuilder var6 = new StringBuilder();
                  var6.append("Value ");
                  var6.append(var2);
                  var6.append(" is not a number as required");
                  throw new FieldDataInvalidException(var6.toString(), var5);
               }
            }

            return this.createField(tagFieldToMp4Field.get(var1), var2);
         }
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   @Override
   public TagField createField(Artwork var1) throws FieldDataInvalidException {
      return new Mp4TagCoverField(var1.getBinaryData());
   }

   public TagField createField(Mp4FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      if (var2 != null) {
         if (var1 != null) {
            if (var1 == Mp4FieldKey.COMPILATION) {
               return !var2.equalsIgnoreCase("true") && !var2.equals("1") ? this.createCompilationField(false) : this.createCompilationField(true);
            } else if (var1 == Mp4FieldKey.GENRE) {
               if (Mp4GenreField.isValidGenre(var2)) {
                  return new Mp4GenreField(var2);
               } else {
                  throw new IllegalArgumentException(ErrorMessage.NOT_STANDARD_MP$_GENRE.getMsg());
               }
            } else if (var1 == Mp4FieldKey.GENRE_CUSTOM) {
               return new Mp4TagTextField(Mp4FieldKey.GENRE_CUSTOM.getFieldName(), var2);
            } else if (var1.getSubClassFieldType() == Mp4TagFieldSubType.DISC_NO) {
               return new Mp4DiscNoField(var2);
            } else if (var1.getSubClassFieldType() == Mp4TagFieldSubType.TRACK_NO) {
               return new Mp4TrackField(var2);
            } else if (var1.getSubClassFieldType() == Mp4TagFieldSubType.BYTE) {
               return new Mp4TagByteField(var1, var2, var1.getFieldLength());
            } else if (var1.getSubClassFieldType() == Mp4TagFieldSubType.NUMBER) {
               return new Mp4TagTextNumberField(var1.getFieldName(), var2);
            } else if (var1.getSubClassFieldType() == Mp4TagFieldSubType.REVERSE_DNS) {
               return new Mp4TagReverseDnsField(var1, var2);
            } else if (var1.getSubClassFieldType() != Mp4TagFieldSubType.ARTWORK) {
               if (var1.getSubClassFieldType() == Mp4TagFieldSubType.TEXT) {
                  return new Mp4TagTextField(var1.getFieldName(), var2);
               } else if (var1.getSubClassFieldType() == Mp4TagFieldSubType.UNKNOWN) {
                  throw new UnsupportedOperationException(ErrorMessage.DO_NOT_KNOW_HOW_TO_CREATE_THIS_ATOM_TYPE.getMsg(var1.getFieldName()));
               } else {
                  throw new UnsupportedOperationException(ErrorMessage.DO_NOT_KNOW_HOW_TO_CREATE_THIS_ATOM_TYPE.getMsg(var1.getFieldName()));
               }
            } else {
               throw new UnsupportedOperationException(ErrorMessage.ARTWORK_CANNOT_BE_CREATED_WITH_THIS_METHOD.getMsg());
            }
         } else {
            throw new KeyNotFoundException();
         }
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   @Override
   public void deleteField(FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         String var2 = tagFieldToMp4Field.get(var1).getFieldName();
         if (var1 == FieldKey.KEY) {
            this.deleteField(Mp4FieldKey.KEY_OLD);
            this.deleteField(var2);
         } else {
            if (var1 == FieldKey.TRACK) {
               if (this.getFirst(FieldKey.TRACK_TOTAL).length() == 0) {
                  super.deleteField(var2);
                  return;
               }

               ((Mp4TrackField)this.getFirstField(FieldKey.TRACK_TOTAL)).setTrackNo(0);
               return;
            }

            if (var1 == FieldKey.TRACK_TOTAL) {
               if (this.getFirst(FieldKey.TRACK).length() == 0) {
                  super.deleteField(var2);
                  return;
               }

               ((Mp4TrackField)this.getFirstField(FieldKey.TRACK)).setTrackTotal(0);
               return;
            }

            if (var1 == FieldKey.DISC_NO) {
               if (this.getFirst(FieldKey.DISC_TOTAL).length() == 0) {
                  super.deleteField(var2);
                  return;
               }

               ((Mp4DiscNoField)this.getFirstField(FieldKey.DISC_TOTAL)).setDiscNo(0);
               return;
            }

            if (var1 == FieldKey.DISC_TOTAL) {
               if (this.getFirst(FieldKey.DISC_NO).length() == 0) {
                  super.deleteField(var2);
                  return;
               }

               ((Mp4DiscNoField)this.getFirstField(FieldKey.DISC_NO)).setDiscTotal(0);
               return;
            }

            if (var1 == FieldKey.GENRE) {
               super.deleteField(Mp4FieldKey.GENRE.getFieldName());
               super.deleteField(Mp4FieldKey.GENRE_CUSTOM.getFieldName());
            } else {
               super.deleteField(var2);
            }
         }
      } else {
         throw new KeyNotFoundException();
      }
   }

   public void deleteField(Mp4FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         super.deleteField(var1.getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   public List<TagField> get(Mp4FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         return super.getFields(var1.getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public List<String> getAll(FieldKey var1) throws KeyNotFoundException {
      ArrayList var4 = new ArrayList();

      for (TagField var2 : this.getFields(var1)) {
         if (var1 == FieldKey.TRACK) {
            var4.add(((Mp4TrackField)var2).getTrackNo().toString());
         } else if (var1 == FieldKey.TRACK_TOTAL) {
            var4.add(((Mp4TrackField)var2).getTrackTotal().toString());
         } else if (var1 == FieldKey.DISC_NO) {
            var4.add(((Mp4DiscNoField)var2).getDiscNo().toString());
         } else if (var1 == FieldKey.DISC_TOTAL) {
            var4.add(((Mp4DiscNoField)var2).getDiscTotal().toString());
         } else {
            var4.add(var2.toString());
         }
      }

      return var4;
   }

   @Override
   public List<Artwork> getArtworkList() {
      List var2 = this.get(Mp4FieldKey.ARTWORK);
      ArrayList var1 = new ArrayList(var2.size());

      for (Mp4TagCoverField var4 : var2) {
         Artwork var5 = ArtworkFactory.getNew();
         var5.setBinaryData(var4.getData());
         var5.setMimeType(Mp4TagCoverField.getMimeTypeForImageType(var4.getFieldType()));
         var1.add(var5);
      }

      return var1;
   }

   @Override
   public List<TagField> getFields(FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         List var2 = this.getFields(tagFieldToMp4Field.get(var1).getFieldName());
         ArrayList var3 = new ArrayList();
         if (var1 == FieldKey.KEY) {
            List var9 = var2;
            if (var2.size() == 0) {
               var9 = this.getFields(Mp4FieldKey.KEY_OLD.getFieldName());
            }

            return var9;
         } else if (var1 == FieldKey.GENRE) {
            List var8 = var2;
            if (var2.size() == 0) {
               var8 = this.getFields(Mp4FieldKey.GENRE_CUSTOM.getFieldName());
            }

            return var8;
         } else if (var1 == FieldKey.TRACK) {
            for (TagField var7 : var2) {
               if (((Mp4TrackField)var7).getTrackNo() > 0) {
                  var3.add(var7);
               }
            }

            return var3;
         } else if (var1 == FieldKey.TRACK_TOTAL) {
            for (TagField var12 : var2) {
               if (((Mp4TrackField)var12).getTrackTotal() > 0) {
                  var3.add(var12);
               }
            }

            return var3;
         } else if (var1 == FieldKey.DISC_NO) {
            for (TagField var11 : var2) {
               if (((Mp4DiscNoField)var11).getDiscNo() > 0) {
                  var3.add(var11);
               }
            }

            return var3;
         } else if (var1 == FieldKey.DISC_TOTAL) {
            for (TagField var10 : var2) {
               if (((Mp4DiscNoField)var10).getDiscTotal() > 0) {
                  var3.add(var10);
               }
            }

            return var3;
         } else {
            return var2;
         }
      } else {
         throw new KeyNotFoundException();
      }
   }

   public String getFirst(Mp4FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         return super.getFirst(var1.getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   public Mp4TagField getFirstField(FieldKey var1) throws KeyNotFoundException {
      List var2 = this.getFields(var1);
      return var2.size() == 0 ? null : (Mp4TagField)var2.get(0);
   }

   public Mp4TagField getFirstField(Mp4FieldKey var1) throws KeyNotFoundException {
      if (var1 != null) {
         return (Mp4TagField)super.getFirstField(var1.getFieldName());
      } else {
         throw new KeyNotFoundException();
      }
   }

   @Override
   public String getValue(FieldKey var1, int var2) throws KeyNotFoundException {
      List var3 = this.getFields(var1);
      if (var3.size() > var2) {
         TagField var4 = (TagField)var3.get(var2);
         if (var1 == FieldKey.TRACK) {
            return ((Mp4TrackField)var4).getTrackNo().toString();
         } else if (var1 == FieldKey.DISC_NO) {
            return ((Mp4DiscNoField)var4).getDiscNo().toString();
         } else if (var1 == FieldKey.TRACK_TOTAL) {
            return ((Mp4TrackField)var4).getTrackTotal().toString();
         } else {
            return var1 == FieldKey.DISC_TOTAL ? ((Mp4DiscNoField)var4).getDiscTotal().toString() : var4.toString();
         }
      } else {
         return "";
      }
   }

   @Override
   public boolean hasField(FieldKey var1) {
      boolean var2;
      if (this.getFields(var1).size() != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean hasField(Mp4FieldKey var1) {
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
   public void setField(FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      TagField var3 = this.createField(var1, var2);
      if (var1 == FieldKey.GENRE) {
         if (var3.getId().equals(Mp4FieldKey.GENRE.getFieldName())) {
            this.deleteField(Mp4FieldKey.GENRE_CUSTOM);
         } else if (var3.getId().equals(Mp4FieldKey.GENRE_CUSTOM.getFieldName())) {
            this.deleteField(Mp4FieldKey.GENRE);
         }
      }

      this.setField(var3);
   }

   @Override
   public void setField(TagField var1) {
      if (var1 != null) {
         if (var1.getId().equals(Mp4FieldKey.TRACK.getFieldName())) {
            List var2 = this.fields.get(var1.getId());
            if (var2 != null && var2.size() != 0) {
               Mp4TrackField var6 = (Mp4TrackField)var2.get(0);
               Mp4TrackField var3 = (Mp4TrackField)var1;
               Short var4 = var6.getTrackNo();
               Short var7 = var6.getTrackTotal();
               if (var3.getTrackNo() > 0) {
                  var4 = var3.getTrackNo();
               }

               if (var3.getTrackTotal() > 0) {
                  var7 = var3.getTrackTotal();
               }

               super.setField(new Mp4TrackField(var4, var7));
            } else {
               super.setField(var1);
            }
         } else if (var1.getId().equals(Mp4FieldKey.DISCNUMBER.getFieldName())) {
            List var8 = this.fields.get(var1.getId());
            if (var8 != null && var8.size() != 0) {
               Mp4DiscNoField var9 = (Mp4DiscNoField)var8.get(0);
               Mp4DiscNoField var11 = (Mp4DiscNoField)var1;
               Short var5 = var9.getDiscNo();
               Short var10 = var9.getDiscTotal();
               if (var11.getDiscNo() > 0) {
                  var5 = var11.getDiscNo();
               }

               if (var11.getDiscTotal() > 0) {
                  var10 = var11.getDiscTotal();
               }

               super.setField(new Mp4DiscNoField(var5, var10));
            } else {
               super.setField(var1);
            }
         } else {
            super.setField(var1);
         }
      }
   }

   public void setField(Mp4FieldKey var1, String var2) throws KeyNotFoundException, FieldDataInvalidException {
      this.setField(this.createField(var1, var2));
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Mpeg4 ");
      var1.append(super.toString());
      return var1.toString();
   }
}
