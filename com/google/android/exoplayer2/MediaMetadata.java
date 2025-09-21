package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Objects;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.List;

public final class MediaMetadata implements Bundleable {
   public static final Bundleable.Creator<MediaMetadata> CREATOR = MediaMetadata$$ExternalSyntheticLambda0.INSTANCE;
   public static final MediaMetadata EMPTY = new MediaMetadata.Builder().build();
   private static final int FIELD_ALBUM_ARTIST = 3;
   private static final int FIELD_ALBUM_TITLE = 2;
   private static final int FIELD_ARTIST = 1;
   private static final int FIELD_ARTWORK_DATA = 10;
   private static final int FIELD_ARTWORK_DATA_TYPE = 29;
   private static final int FIELD_ARTWORK_URI = 11;
   private static final int FIELD_COMPILATION = 28;
   private static final int FIELD_COMPOSER = 23;
   private static final int FIELD_CONDUCTOR = 24;
   private static final int FIELD_DESCRIPTION = 6;
   private static final int FIELD_DISC_NUMBER = 25;
   private static final int FIELD_DISPLAY_TITLE = 4;
   private static final int FIELD_EXTRAS = 1000;
   private static final int FIELD_FOLDER_TYPE = 14;
   private static final int FIELD_GENRE = 27;
   private static final int FIELD_IS_PLAYABLE = 15;
   private static final int FIELD_MEDIA_URI = 7;
   private static final int FIELD_OVERALL_RATING = 9;
   private static final int FIELD_RECORDING_DAY = 18;
   private static final int FIELD_RECORDING_MONTH = 17;
   private static final int FIELD_RECORDING_YEAR = 16;
   private static final int FIELD_RELEASE_DAY = 21;
   private static final int FIELD_RELEASE_MONTH = 20;
   private static final int FIELD_RELEASE_YEAR = 19;
   private static final int FIELD_STATION = 30;
   private static final int FIELD_SUBTITLE = 5;
   private static final int FIELD_TITLE = 0;
   private static final int FIELD_TOTAL_DISC_COUNT = 26;
   private static final int FIELD_TOTAL_TRACK_COUNT = 13;
   private static final int FIELD_TRACK_NUMBER = 12;
   private static final int FIELD_USER_RATING = 8;
   private static final int FIELD_WRITER = 22;
   public static final int FOLDER_TYPE_ALBUMS = 2;
   public static final int FOLDER_TYPE_ARTISTS = 3;
   public static final int FOLDER_TYPE_GENRES = 4;
   public static final int FOLDER_TYPE_MIXED = 0;
   public static final int FOLDER_TYPE_NONE = -1;
   public static final int FOLDER_TYPE_PLAYLISTS = 5;
   public static final int FOLDER_TYPE_TITLES = 1;
   public static final int FOLDER_TYPE_YEARS = 6;
   public static final int PICTURE_TYPE_ARTIST_PERFORMER = 8;
   public static final int PICTURE_TYPE_A_BRIGHT_COLORED_FISH = 17;
   public static final int PICTURE_TYPE_BACK_COVER = 4;
   public static final int PICTURE_TYPE_BAND_ARTIST_LOGO = 19;
   public static final int PICTURE_TYPE_BAND_ORCHESTRA = 10;
   public static final int PICTURE_TYPE_COMPOSER = 11;
   public static final int PICTURE_TYPE_CONDUCTOR = 9;
   public static final int PICTURE_TYPE_DURING_PERFORMANCE = 15;
   public static final int PICTURE_TYPE_DURING_RECORDING = 14;
   public static final int PICTURE_TYPE_FILE_ICON = 1;
   public static final int PICTURE_TYPE_FILE_ICON_OTHER = 2;
   public static final int PICTURE_TYPE_FRONT_COVER = 3;
   public static final int PICTURE_TYPE_ILLUSTRATION = 18;
   public static final int PICTURE_TYPE_LEAD_ARTIST_PERFORMER = 7;
   public static final int PICTURE_TYPE_LEAFLET_PAGE = 5;
   public static final int PICTURE_TYPE_LYRICIST = 12;
   public static final int PICTURE_TYPE_MEDIA = 6;
   public static final int PICTURE_TYPE_MOVIE_VIDEO_SCREEN_CAPTURE = 16;
   public static final int PICTURE_TYPE_OTHER = 0;
   public static final int PICTURE_TYPE_PUBLISHER_STUDIO_LOGO = 20;
   public static final int PICTURE_TYPE_RECORDING_LOCATION = 13;
   public final CharSequence albumArtist;
   public final CharSequence albumTitle;
   public final CharSequence artist;
   public final byte[] artworkData;
   public final Integer artworkDataType;
   public final Uri artworkUri;
   public final CharSequence compilation;
   public final CharSequence composer;
   public final CharSequence conductor;
   public final CharSequence description;
   public final Integer discNumber;
   public final CharSequence displayTitle;
   public final Bundle extras;
   public final Integer folderType;
   public final CharSequence genre;
   public final Boolean isPlayable;
   public final Uri mediaUri;
   public final Rating overallRating;
   public final Integer recordingDay;
   public final Integer recordingMonth;
   public final Integer recordingYear;
   public final Integer releaseDay;
   public final Integer releaseMonth;
   public final Integer releaseYear;
   public final CharSequence station;
   public final CharSequence subtitle;
   public final CharSequence title;
   public final Integer totalDiscCount;
   public final Integer totalTrackCount;
   public final Integer trackNumber;
   public final Rating userRating;
   public final CharSequence writer;
   @Deprecated
   public final Integer year;

   private MediaMetadata(MediaMetadata.Builder var1) {
      this.title = var1.title;
      this.artist = var1.artist;
      this.albumTitle = var1.albumTitle;
      this.albumArtist = var1.albumArtist;
      this.displayTitle = var1.displayTitle;
      this.subtitle = var1.subtitle;
      this.description = var1.description;
      this.mediaUri = var1.mediaUri;
      this.userRating = var1.userRating;
      this.overallRating = var1.overallRating;
      this.artworkData = var1.artworkData;
      this.artworkDataType = var1.artworkDataType;
      this.artworkUri = var1.artworkUri;
      this.trackNumber = var1.trackNumber;
      this.totalTrackCount = var1.totalTrackCount;
      this.folderType = var1.folderType;
      this.isPlayable = var1.isPlayable;
      this.year = var1.recordingYear;
      this.recordingYear = var1.recordingYear;
      this.recordingMonth = var1.recordingMonth;
      this.recordingDay = var1.recordingDay;
      this.releaseYear = var1.releaseYear;
      this.releaseMonth = var1.releaseMonth;
      this.releaseDay = var1.releaseDay;
      this.writer = var1.writer;
      this.composer = var1.composer;
      this.conductor = var1.conductor;
      this.discNumber = var1.discNumber;
      this.totalDiscCount = var1.totalDiscCount;
      this.genre = var1.genre;
      this.compilation = var1.compilation;
      this.station = var1.station;
      this.extras = var1.extras;
   }

   private static MediaMetadata fromBundle(Bundle var0) {
      MediaMetadata.Builder var2 = new MediaMetadata.Builder();
      MediaMetadata.Builder var3 = var2.setTitle(var0.getCharSequence(keyForField(0)))
         .setArtist(var0.getCharSequence(keyForField(1)))
         .setAlbumTitle(var0.getCharSequence(keyForField(2)))
         .setAlbumArtist(var0.getCharSequence(keyForField(3)))
         .setDisplayTitle(var0.getCharSequence(keyForField(4)))
         .setSubtitle(var0.getCharSequence(keyForField(5)))
         .setDescription(var0.getCharSequence(keyForField(6)))
         .setMediaUri((Uri)var0.getParcelable(keyForField(7)));
      byte[] var4 = var0.getByteArray(keyForField(10));
      Integer var1;
      if (var0.containsKey(keyForField(29))) {
         var1 = var0.getInt(keyForField(29));
      } else {
         var1 = null;
      }

      var3.setArtworkData(var4, var1)
         .setArtworkUri((Uri)var0.getParcelable(keyForField(11)))
         .setWriter(var0.getCharSequence(keyForField(22)))
         .setComposer(var0.getCharSequence(keyForField(23)))
         .setConductor(var0.getCharSequence(keyForField(24)))
         .setGenre(var0.getCharSequence(keyForField(27)))
         .setCompilation(var0.getCharSequence(keyForField(28)))
         .setStation(var0.getCharSequence(keyForField(30)))
         .setExtras(var0.getBundle(keyForField(1000)));
      if (var0.containsKey(keyForField(8))) {
         Bundle var5 = var0.getBundle(keyForField(8));
         if (var5 != null) {
            var2.setUserRating(Rating.CREATOR.fromBundle(var5));
         }
      }

      if (var0.containsKey(keyForField(9))) {
         Bundle var6 = var0.getBundle(keyForField(9));
         if (var6 != null) {
            var2.setOverallRating(Rating.CREATOR.fromBundle(var6));
         }
      }

      if (var0.containsKey(keyForField(12))) {
         var2.setTrackNumber(var0.getInt(keyForField(12)));
      }

      if (var0.containsKey(keyForField(13))) {
         var2.setTotalTrackCount(var0.getInt(keyForField(13)));
      }

      if (var0.containsKey(keyForField(14))) {
         var2.setFolderType(var0.getInt(keyForField(14)));
      }

      if (var0.containsKey(keyForField(15))) {
         var2.setIsPlayable(var0.getBoolean(keyForField(15)));
      }

      if (var0.containsKey(keyForField(16))) {
         var2.setRecordingYear(var0.getInt(keyForField(16)));
      }

      if (var0.containsKey(keyForField(17))) {
         var2.setRecordingMonth(var0.getInt(keyForField(17)));
      }

      if (var0.containsKey(keyForField(18))) {
         var2.setRecordingDay(var0.getInt(keyForField(18)));
      }

      if (var0.containsKey(keyForField(19))) {
         var2.setReleaseYear(var0.getInt(keyForField(19)));
      }

      if (var0.containsKey(keyForField(20))) {
         var2.setReleaseMonth(var0.getInt(keyForField(20)));
      }

      if (var0.containsKey(keyForField(21))) {
         var2.setReleaseDay(var0.getInt(keyForField(21)));
      }

      if (var0.containsKey(keyForField(25))) {
         var2.setDiscNumber(var0.getInt(keyForField(25)));
      }

      if (var0.containsKey(keyForField(26))) {
         var2.setTotalDiscCount(var0.getInt(keyForField(26)));
      }

      return var2.build();
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   public MediaMetadata.Builder buildUpon() {
      return new MediaMetadata.Builder(this);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!Util.areEqual(this.title, var1.title)
            || !Util.areEqual(this.artist, var1.artist)
            || !Util.areEqual(this.albumTitle, var1.albumTitle)
            || !Util.areEqual(this.albumArtist, var1.albumArtist)
            || !Util.areEqual(this.displayTitle, var1.displayTitle)
            || !Util.areEqual(this.subtitle, var1.subtitle)
            || !Util.areEqual(this.description, var1.description)
            || !Util.areEqual(this.mediaUri, var1.mediaUri)
            || !Util.areEqual(this.userRating, var1.userRating)
            || !Util.areEqual(this.overallRating, var1.overallRating)
            || !Arrays.equals(this.artworkData, var1.artworkData)
            || !Util.areEqual(this.artworkDataType, var1.artworkDataType)
            || !Util.areEqual(this.artworkUri, var1.artworkUri)
            || !Util.areEqual(this.trackNumber, var1.trackNumber)
            || !Util.areEqual(this.totalTrackCount, var1.totalTrackCount)
            || !Util.areEqual(this.folderType, var1.folderType)
            || !Util.areEqual(this.isPlayable, var1.isPlayable)
            || !Util.areEqual(this.recordingYear, var1.recordingYear)
            || !Util.areEqual(this.recordingMonth, var1.recordingMonth)
            || !Util.areEqual(this.recordingDay, var1.recordingDay)
            || !Util.areEqual(this.releaseYear, var1.releaseYear)
            || !Util.areEqual(this.releaseMonth, var1.releaseMonth)
            || !Util.areEqual(this.releaseDay, var1.releaseDay)
            || !Util.areEqual(this.writer, var1.writer)
            || !Util.areEqual(this.composer, var1.composer)
            || !Util.areEqual(this.conductor, var1.conductor)
            || !Util.areEqual(this.discNumber, var1.discNumber)
            || !Util.areEqual(this.totalDiscCount, var1.totalDiscCount)
            || !Util.areEqual(this.genre, var1.genre)
            || !Util.areEqual(this.compilation, var1.compilation)
            || !Util.areEqual(this.station, var1.station)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(
         new Object[]{
            this.title,
            this.artist,
            this.albumTitle,
            this.albumArtist,
            this.displayTitle,
            this.subtitle,
            this.description,
            this.mediaUri,
            this.userRating,
            this.overallRating,
            Arrays.hashCode(this.artworkData),
            this.artworkDataType,
            this.artworkUri,
            this.trackNumber,
            this.totalTrackCount,
            this.folderType,
            this.isPlayable,
            this.recordingYear,
            this.recordingMonth,
            this.recordingDay,
            this.releaseYear,
            this.releaseMonth,
            this.releaseDay,
            this.writer,
            this.composer,
            this.conductor,
            this.discNumber,
            this.totalDiscCount,
            this.genre,
            this.compilation,
            this.station
         }
      );
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putCharSequence(keyForField(0), this.title);
      var1.putCharSequence(keyForField(1), this.artist);
      var1.putCharSequence(keyForField(2), this.albumTitle);
      var1.putCharSequence(keyForField(3), this.albumArtist);
      var1.putCharSequence(keyForField(4), this.displayTitle);
      var1.putCharSequence(keyForField(5), this.subtitle);
      var1.putCharSequence(keyForField(6), this.description);
      var1.putParcelable(keyForField(7), this.mediaUri);
      var1.putByteArray(keyForField(10), this.artworkData);
      var1.putParcelable(keyForField(11), this.artworkUri);
      var1.putCharSequence(keyForField(22), this.writer);
      var1.putCharSequence(keyForField(23), this.composer);
      var1.putCharSequence(keyForField(24), this.conductor);
      var1.putCharSequence(keyForField(27), this.genre);
      var1.putCharSequence(keyForField(28), this.compilation);
      var1.putCharSequence(keyForField(30), this.station);
      if (this.userRating != null) {
         var1.putBundle(keyForField(8), this.userRating.toBundle());
      }

      if (this.overallRating != null) {
         var1.putBundle(keyForField(9), this.overallRating.toBundle());
      }

      if (this.trackNumber != null) {
         var1.putInt(keyForField(12), this.trackNumber);
      }

      if (this.totalTrackCount != null) {
         var1.putInt(keyForField(13), this.totalTrackCount);
      }

      if (this.folderType != null) {
         var1.putInt(keyForField(14), this.folderType);
      }

      if (this.isPlayable != null) {
         var1.putBoolean(keyForField(15), this.isPlayable);
      }

      if (this.recordingYear != null) {
         var1.putInt(keyForField(16), this.recordingYear);
      }

      if (this.recordingMonth != null) {
         var1.putInt(keyForField(17), this.recordingMonth);
      }

      if (this.recordingDay != null) {
         var1.putInt(keyForField(18), this.recordingDay);
      }

      if (this.releaseYear != null) {
         var1.putInt(keyForField(19), this.releaseYear);
      }

      if (this.releaseMonth != null) {
         var1.putInt(keyForField(20), this.releaseMonth);
      }

      if (this.releaseDay != null) {
         var1.putInt(keyForField(21), this.releaseDay);
      }

      if (this.discNumber != null) {
         var1.putInt(keyForField(25), this.discNumber);
      }

      if (this.totalDiscCount != null) {
         var1.putInt(keyForField(26), this.totalDiscCount);
      }

      if (this.artworkDataType != null) {
         var1.putInt(keyForField(29), this.artworkDataType);
      }

      if (this.extras != null) {
         var1.putBundle(keyForField(1000), this.extras);
      }

      return var1;
   }

   public static final class Builder {
      private CharSequence albumArtist;
      private CharSequence albumTitle;
      private CharSequence artist;
      private byte[] artworkData;
      private Integer artworkDataType;
      private Uri artworkUri;
      private CharSequence compilation;
      private CharSequence composer;
      private CharSequence conductor;
      private CharSequence description;
      private Integer discNumber;
      private CharSequence displayTitle;
      private Bundle extras;
      private Integer folderType;
      private CharSequence genre;
      private Boolean isPlayable;
      private Uri mediaUri;
      private Rating overallRating;
      private Integer recordingDay;
      private Integer recordingMonth;
      private Integer recordingYear;
      private Integer releaseDay;
      private Integer releaseMonth;
      private Integer releaseYear;
      private CharSequence station;
      private CharSequence subtitle;
      private CharSequence title;
      private Integer totalDiscCount;
      private Integer totalTrackCount;
      private Integer trackNumber;
      private Rating userRating;
      private CharSequence writer;

      public Builder() {
      }

      private Builder(MediaMetadata var1) {
         this.title = var1.title;
         this.artist = var1.artist;
         this.albumTitle = var1.albumTitle;
         this.albumArtist = var1.albumArtist;
         this.displayTitle = var1.displayTitle;
         this.subtitle = var1.subtitle;
         this.description = var1.description;
         this.mediaUri = var1.mediaUri;
         this.userRating = var1.userRating;
         this.overallRating = var1.overallRating;
         this.artworkData = var1.artworkData;
         this.artworkDataType = var1.artworkDataType;
         this.artworkUri = var1.artworkUri;
         this.trackNumber = var1.trackNumber;
         this.totalTrackCount = var1.totalTrackCount;
         this.folderType = var1.folderType;
         this.isPlayable = var1.isPlayable;
         this.recordingYear = var1.recordingYear;
         this.recordingMonth = var1.recordingMonth;
         this.recordingDay = var1.recordingDay;
         this.releaseYear = var1.releaseYear;
         this.releaseMonth = var1.releaseMonth;
         this.releaseDay = var1.releaseDay;
         this.writer = var1.writer;
         this.composer = var1.composer;
         this.conductor = var1.conductor;
         this.discNumber = var1.discNumber;
         this.totalDiscCount = var1.totalDiscCount;
         this.genre = var1.genre;
         this.compilation = var1.compilation;
         this.station = var1.station;
         this.extras = var1.extras;
      }

      public MediaMetadata build() {
         return new MediaMetadata(this);
      }

      public MediaMetadata.Builder maybeSetArtworkData(byte[] var1, int var2) {
         if (this.artworkData == null || Util.areEqual(var2, 3) || !Util.areEqual(this.artworkDataType, 3)) {
            this.artworkData = (byte[])var1.clone();
            this.artworkDataType = var2;
         }

         return this;
      }

      public MediaMetadata.Builder populate(MediaMetadata var1) {
         if (var1 == null) {
            return this;
         } else {
            if (var1.title != null) {
               this.setTitle(var1.title);
            }

            if (var1.artist != null) {
               this.setArtist(var1.artist);
            }

            if (var1.albumTitle != null) {
               this.setAlbumTitle(var1.albumTitle);
            }

            if (var1.albumArtist != null) {
               this.setAlbumArtist(var1.albumArtist);
            }

            if (var1.displayTitle != null) {
               this.setDisplayTitle(var1.displayTitle);
            }

            if (var1.subtitle != null) {
               this.setSubtitle(var1.subtitle);
            }

            if (var1.description != null) {
               this.setDescription(var1.description);
            }

            if (var1.mediaUri != null) {
               this.setMediaUri(var1.mediaUri);
            }

            if (var1.userRating != null) {
               this.setUserRating(var1.userRating);
            }

            if (var1.overallRating != null) {
               this.setOverallRating(var1.overallRating);
            }

            if (var1.artworkData != null) {
               this.setArtworkData(var1.artworkData, var1.artworkDataType);
            }

            if (var1.artworkUri != null) {
               this.setArtworkUri(var1.artworkUri);
            }

            if (var1.trackNumber != null) {
               this.setTrackNumber(var1.trackNumber);
            }

            if (var1.totalTrackCount != null) {
               this.setTotalTrackCount(var1.totalTrackCount);
            }

            if (var1.folderType != null) {
               this.setFolderType(var1.folderType);
            }

            if (var1.isPlayable != null) {
               this.setIsPlayable(var1.isPlayable);
            }

            if (var1.year != null) {
               this.setRecordingYear(var1.year);
            }

            if (var1.recordingYear != null) {
               this.setRecordingYear(var1.recordingYear);
            }

            if (var1.recordingMonth != null) {
               this.setRecordingMonth(var1.recordingMonth);
            }

            if (var1.recordingDay != null) {
               this.setRecordingDay(var1.recordingDay);
            }

            if (var1.releaseYear != null) {
               this.setReleaseYear(var1.releaseYear);
            }

            if (var1.releaseMonth != null) {
               this.setReleaseMonth(var1.releaseMonth);
            }

            if (var1.releaseDay != null) {
               this.setReleaseDay(var1.releaseDay);
            }

            if (var1.writer != null) {
               this.setWriter(var1.writer);
            }

            if (var1.composer != null) {
               this.setComposer(var1.composer);
            }

            if (var1.conductor != null) {
               this.setConductor(var1.conductor);
            }

            if (var1.discNumber != null) {
               this.setDiscNumber(var1.discNumber);
            }

            if (var1.totalDiscCount != null) {
               this.setTotalDiscCount(var1.totalDiscCount);
            }

            if (var1.genre != null) {
               this.setGenre(var1.genre);
            }

            if (var1.compilation != null) {
               this.setCompilation(var1.compilation);
            }

            if (var1.station != null) {
               this.setStation(var1.station);
            }

            if (var1.extras != null) {
               this.setExtras(var1.extras);
            }

            return this;
         }
      }

      public MediaMetadata.Builder populateFromMetadata(Metadata var1) {
         for (int var2 = 0; var2 < var1.length(); var2++) {
            var1.get(var2).populateMediaMetadata(this);
         }

         return this;
      }

      public MediaMetadata.Builder populateFromMetadata(List<Metadata> var1) {
         for (int var2 = 0; var2 < var1.size(); var2++) {
            Metadata var4 = (Metadata)var1.get(var2);

            for (int var3 = 0; var3 < var4.length(); var3++) {
               var4.get(var3).populateMediaMetadata(this);
            }
         }

         return this;
      }

      public MediaMetadata.Builder setAlbumArtist(CharSequence var1) {
         this.albumArtist = var1;
         return this;
      }

      public MediaMetadata.Builder setAlbumTitle(CharSequence var1) {
         this.albumTitle = var1;
         return this;
      }

      public MediaMetadata.Builder setArtist(CharSequence var1) {
         this.artist = var1;
         return this;
      }

      @Deprecated
      public MediaMetadata.Builder setArtworkData(byte[] var1) {
         return this.setArtworkData(var1, null);
      }

      public MediaMetadata.Builder setArtworkData(byte[] var1, Integer var2) {
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = (byte[])var1.clone();
         }

         this.artworkData = var1;
         this.artworkDataType = var2;
         return this;
      }

      public MediaMetadata.Builder setArtworkUri(Uri var1) {
         this.artworkUri = var1;
         return this;
      }

      public MediaMetadata.Builder setCompilation(CharSequence var1) {
         this.compilation = var1;
         return this;
      }

      public MediaMetadata.Builder setComposer(CharSequence var1) {
         this.composer = var1;
         return this;
      }

      public MediaMetadata.Builder setConductor(CharSequence var1) {
         this.conductor = var1;
         return this;
      }

      public MediaMetadata.Builder setDescription(CharSequence var1) {
         this.description = var1;
         return this;
      }

      public MediaMetadata.Builder setDiscNumber(Integer var1) {
         this.discNumber = var1;
         return this;
      }

      public MediaMetadata.Builder setDisplayTitle(CharSequence var1) {
         this.displayTitle = var1;
         return this;
      }

      public MediaMetadata.Builder setExtras(Bundle var1) {
         this.extras = var1;
         return this;
      }

      public MediaMetadata.Builder setFolderType(Integer var1) {
         this.folderType = var1;
         return this;
      }

      public MediaMetadata.Builder setGenre(CharSequence var1) {
         this.genre = var1;
         return this;
      }

      public MediaMetadata.Builder setIsPlayable(Boolean var1) {
         this.isPlayable = var1;
         return this;
      }

      public MediaMetadata.Builder setMediaUri(Uri var1) {
         this.mediaUri = var1;
         return this;
      }

      public MediaMetadata.Builder setOverallRating(Rating var1) {
         this.overallRating = var1;
         return this;
      }

      public MediaMetadata.Builder setRecordingDay(Integer var1) {
         this.recordingDay = var1;
         return this;
      }

      public MediaMetadata.Builder setRecordingMonth(Integer var1) {
         this.recordingMonth = var1;
         return this;
      }

      public MediaMetadata.Builder setRecordingYear(Integer var1) {
         this.recordingYear = var1;
         return this;
      }

      public MediaMetadata.Builder setReleaseDay(Integer var1) {
         this.releaseDay = var1;
         return this;
      }

      public MediaMetadata.Builder setReleaseMonth(Integer var1) {
         this.releaseMonth = var1;
         return this;
      }

      public MediaMetadata.Builder setReleaseYear(Integer var1) {
         this.releaseYear = var1;
         return this;
      }

      public MediaMetadata.Builder setStation(CharSequence var1) {
         this.station = var1;
         return this;
      }

      public MediaMetadata.Builder setSubtitle(CharSequence var1) {
         this.subtitle = var1;
         return this;
      }

      public MediaMetadata.Builder setTitle(CharSequence var1) {
         this.title = var1;
         return this;
      }

      public MediaMetadata.Builder setTotalDiscCount(Integer var1) {
         this.totalDiscCount = var1;
         return this;
      }

      public MediaMetadata.Builder setTotalTrackCount(Integer var1) {
         this.totalTrackCount = var1;
         return this;
      }

      public MediaMetadata.Builder setTrackNumber(Integer var1) {
         this.trackNumber = var1;
         return this;
      }

      public MediaMetadata.Builder setUserRating(Rating var1) {
         this.userRating = var1;
         return this;
      }

      public MediaMetadata.Builder setWriter(CharSequence var1) {
         this.writer = var1;
         return this;
      }

      @Deprecated
      public MediaMetadata.Builder setYear(Integer var1) {
         return this.setRecordingYear(var1);
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface FolderType {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface PictureType {
   }
}
