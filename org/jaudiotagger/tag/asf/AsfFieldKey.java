package org.jaudiotagger.tag.asf;

import java.util.HashMap;
import java.util.Map;
import org.jaudiotagger.audio.asf.data.ContainerType;

public enum AsfFieldKey {
   ACOUSTID_FINGERPRINT,
   ACOUSTID_FINGERPRINT_OLD,
   ACOUSTID_ID,
   ALBUM,
   ALBUM_ARTIST,
   ALBUM_ARTIST_SORT,
   ALBUM_SORT,
   AMAZON_ID,
   ARRANGER,
   ARTISTS,
   ARTIST_SORT,
   AUTHOR,
   BANNER_IMAGE,
   BANNER_IMAGE_TYPE,
   BANNER_IMAGE_URL,
   BARCODE,
   BPM,
   CATALOG_NO,
   CATEGORY,
   COMPOSER,
   COMPOSER_SORT,
   CONDUCTOR,
   COPYRIGHT,
   COPYRIGHT_URL,
   COUNTRY,
   COVER_ART,
   COVER_ART_URL,
   CUSTOM,
   CUSTOM1,
   CUSTOM2,
   CUSTOM3,
   CUSTOM4,
   CUSTOM5,
   DESCRIPTION,
   DIRECTOR,
   DISC_NO,
   DISC_SUBTITLE,
   DISC_TOTAL,
   DJMIXER,
   ENCODED_BY,
   ENCODER,
   ENGINEER,
   FBPM,
   GENRE,
   GENRE_ID,
   GROUPING,
   INITIAL_KEY,
   ISRC,
   ISVBR,
   IS_COMPILATION,
   LANGUAGE,
   LYRICIST,
   LYRICS,
   LYRICS_SYNCHRONISED,
   MEDIA,
   MIXER,
   MM_RATING,
   MOOD,
   MUSICBRAINZ_ARTISTID,
   MUSICBRAINZ_DISC_ID,
   MUSICBRAINZ_ORIGINAL_RELEASEID,
   MUSICBRAINZ_RELEASEARTISTID,
   MUSICBRAINZ_RELEASEGROUPID,
   MUSICBRAINZ_RELEASEID,
   MUSICBRAINZ_RELEASETRACKID,
   MUSICBRAINZ_RELEASE_COUNTRY,
   MUSICBRAINZ_RELEASE_STATUS,
   MUSICBRAINZ_RELEASE_TYPE,
   MUSICBRAINZ_TRACK_ID,
   MUSICBRAINZ_WORKID,
   MUSICIP_ID,
   OCCASION,
   ORIGINAL_ALBUM,
   ORIGINAL_ARTIST,
   ORIGINAL_LYRICIST,
   ORIGINAL_YEAR,
   PRODUCER,
   QUALITY,
   RATING,
   RECORD_LABEL,
   REMIXER,
   SCRIPT,
   SUBTITLE,
   TAGS,
   TEMPO,
   TITLE,
   TITLE_SORT,
   TRACK,
   TRACK_TOTAL,
   URL_DISCOGS_ARTIST_SITE,
   URL_DISCOGS_RELEASE_SITE,
   URL_LYRICS_SITE,
   URL_OFFICIAL_ARTIST_SITE,
   URL_OFFICIAL_RELEASE_SITE,
   URL_PROMOTIONAL_SITE,
   URL_WIKIPEDIA_ARTIST_SITE,
   URL_WIKIPEDIA_RELEASE_SITE,
   USER_RATING,
   YEAR;

   private static final AsfFieldKey[] $VALUES;
   static final boolean $assertionsDisabled = false;
   private static final Map<String, AsfFieldKey> FIELD_ID_MAP = new HashMap<>(values().length);
   private final String fieldName;
   private final ContainerType highestContainer;
   private final ContainerType lowestContainer;
   private final boolean multiValued;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      AsfFieldKey var31 = new AsfFieldKey("AUTHOR", false, ContainerType.CONTENT_DESCRIPTION);
      AUTHOR = var31;
      AsfFieldKey var5 = new AsfFieldKey("TITLE", false, ContainerType.CONTENT_DESCRIPTION);
      TITLE = var5;
      AsfFieldKey var47 = new AsfFieldKey("RATING", false, ContainerType.CONTENT_DESCRIPTION);
      RATING = var47;
      AsfFieldKey var49 = new AsfFieldKey("COPYRIGHT", false, ContainerType.CONTENT_DESCRIPTION);
      COPYRIGHT = var49;
      AsfFieldKey var26 = new AsfFieldKey("DESCRIPTION", false, ContainerType.CONTENT_DESCRIPTION);
      DESCRIPTION = var26;
      AsfFieldKey var9 = new AsfFieldKey("BANNER_IMAGE", false, ContainerType.CONTENT_BRANDING);
      BANNER_IMAGE = var9;
      AsfFieldKey var81 = new AsfFieldKey("BANNER_IMAGE_TYPE", false, ContainerType.CONTENT_BRANDING);
      BANNER_IMAGE_TYPE = var81;
      AsfFieldKey var54 = new AsfFieldKey("BANNER_IMAGE_URL", false, ContainerType.CONTENT_BRANDING);
      BANNER_IMAGE_URL = var54;
      AsfFieldKey var61 = new AsfFieldKey("COPYRIGHT_URL", false, ContainerType.CONTENT_BRANDING);
      COPYRIGHT_URL = var61;
      AsfFieldKey var62 = new AsfFieldKey("WM/AlbumTitle", false);
      ALBUM = var62;
      AsfFieldKey var89 = new AsfFieldKey("WM/AlbumArtist", true);
      ALBUM_ARTIST = var89;
      AsfFieldKey var58 = new AsfFieldKey("WM/AlbumArtistSortOrder", false);
      ALBUM_ARTIST_SORT = var58;
      AsfFieldKey var12 = new AsfFieldKey("WM/AlbumSortOrder", false);
      ALBUM_SORT = var12;
      AsfFieldKey var36 = new AsfFieldKey("ASIN", false);
      AMAZON_ID = var36;
      AsfFieldKey var80 = new AsfFieldKey("WM/ArtistSortOrder", false);
      ARTIST_SORT = var80;
      AsfFieldKey var94 = new AsfFieldKey("WM/ARTISTS", true);
      ARTISTS = var94;
      AsfFieldKey var28 = new AsfFieldKey("WM/Barcode", false);
      BARCODE = var28;
      AsfFieldKey var52 = new AsfFieldKey("WM/BeatsPerMinute", false);
      BPM = var52;
      AsfFieldKey var82 = new AsfFieldKey("WM/CatalogNo", false);
      CATALOG_NO = var82;
      AsfFieldKey var65 = new AsfFieldKey("WM/Category", true);
      CATEGORY = var65;
      AsfFieldKey var16 = new AsfFieldKey("WM/Composer", true);
      COMPOSER = var16;
      AsfFieldKey var4 = new AsfFieldKey("WM/ComposerSort", false);
      COMPOSER_SORT = var4;
      AsfFieldKey var10 = new AsfFieldKey("WM/Conductor", true);
      CONDUCTOR = var10;
      AsfFieldKey var14 = new AsfFieldKey("WM/Picture", true);
      COVER_ART = var14;
      AsfFieldKey var70 = new AsfFieldKey("WM/AlbumCoverURL", true);
      COVER_ART_URL = var70;
      AsfFieldKey var90 = new AsfFieldKey("CUSTOM1", true);
      CUSTOM1 = var90;
      AsfFieldKey var25 = new AsfFieldKey("CUSTOM2", true);
      CUSTOM2 = var25;
      AsfFieldKey var92 = new AsfFieldKey("CUSTOM3", true);
      CUSTOM3 = var92;
      AsfFieldKey var64 = new AsfFieldKey("CUSTOM4", true);
      CUSTOM4 = var64;
      AsfFieldKey var7 = new AsfFieldKey("CUSTOM5", true);
      CUSTOM5 = var7;
      AsfFieldKey var11 = new AsfFieldKey("WM/Director", true);
      DIRECTOR = var11;
      AsfFieldKey var72 = new AsfFieldKey("WM/PartOfSet", false);
      DISC_NO = var72;
      AsfFieldKey var21 = new AsfFieldKey("WM/SetSubTitle", false);
      DISC_SUBTITLE = var21;
      AsfFieldKey var59 = new AsfFieldKey("WM/DiscTotal", false);
      DISC_TOTAL = var59;
      AsfFieldKey var13 = new AsfFieldKey("WM/ToolName", false);
      ENCODER = var13;
      AsfFieldKey var48 = new AsfFieldKey("WM/EncodedBy", false);
      ENCODED_BY = var48;
      AsfFieldKey var3 = new AsfFieldKey("FBPM", true);
      FBPM = var3;
      AsfFieldKey var2 = new AsfFieldKey("WM/Genre", true);
      GENRE = var2;
      AsfFieldKey var53 = new AsfFieldKey("WM/GenreID", true);
      GENRE_ID = var53;
      AsfFieldKey var29 = new AsfFieldKey("WM/ContentGroupDescription", false);
      GROUPING = var29;
      AsfFieldKey var98 = new AsfFieldKey("WM/InitialKey", false);
      INITIAL_KEY = var98;
      AsfFieldKey var66 = new AsfFieldKey("WM/IsCompilation", false);
      IS_COMPILATION = var66;
      AsfFieldKey var32 = new AsfFieldKey("WM/ISRC", false);
      ISRC = var32;
      AsfFieldKey var56 = new AsfFieldKey("IsVBR", true);
      ISVBR = var56;
      AsfFieldKey var84 = new AsfFieldKey("WM/Language", true);
      LANGUAGE = var84;
      AsfFieldKey var42 = new AsfFieldKey("WM/Writer", true);
      LYRICIST = var42;
      AsfFieldKey var41 = new AsfFieldKey("WM/Lyrics", false);
      LYRICS = var41;
      AsfFieldKey var100 = new AsfFieldKey("WM/Lyrics_Synchronised", true);
      LYRICS_SYNCHRONISED = var100;
      AsfFieldKey var57 = new AsfFieldKey("WM/Media", false);
      MEDIA = var57;
      AsfFieldKey var78 = new AsfFieldKey("WM/Mood", true);
      MOOD = var78;
      AsfFieldKey var6 = new AsfFieldKey("MusicBrainz/Artist Id", false);
      MUSICBRAINZ_ARTISTID = var6;
      AsfFieldKey var75 = new AsfFieldKey("MusicBrainz/Disc Id", false);
      MUSICBRAINZ_DISC_ID = var75;
      AsfFieldKey var85 = new AsfFieldKey("MusicBrainz/Original Album Id", false);
      MUSICBRAINZ_ORIGINAL_RELEASEID = var85;
      AsfFieldKey var46 = new AsfFieldKey("MusicBrainz/Album Release Country", false);
      MUSICBRAINZ_RELEASE_COUNTRY = var46;
      AsfFieldKey var45 = new AsfFieldKey("MusicBrainz/Album Status", false);
      MUSICBRAINZ_RELEASE_STATUS = var45;
      AsfFieldKey var91 = new AsfFieldKey("MusicBrainz/Album Type", false);
      MUSICBRAINZ_RELEASE_TYPE = var91;
      AsfFieldKey var96 = new AsfFieldKey("MusicBrainz/Album Artist Id", false);
      MUSICBRAINZ_RELEASEARTISTID = var96;
      AsfFieldKey var67 = new AsfFieldKey("MusicBrainz/Album Id", false);
      MUSICBRAINZ_RELEASEID = var67;
      AsfFieldKey var71 = new AsfFieldKey("MusicBrainz/Release Group Id", false);
      MUSICBRAINZ_RELEASEGROUPID = var71;
      AsfFieldKey var86 = new AsfFieldKey("MusicBrainz/Release Track Id", false);
      MUSICBRAINZ_RELEASETRACKID = var86;
      AsfFieldKey var74 = new AsfFieldKey("MusicBrainz/Track Id", false);
      MUSICBRAINZ_TRACK_ID = var74;
      AsfFieldKey var97 = new AsfFieldKey("MusicBrainz/Work Id", false);
      MUSICBRAINZ_WORKID = var97;
      AsfFieldKey var68 = new AsfFieldKey("MusicIP/PUID", false);
      MUSICIP_ID = var68;
      AsfFieldKey var39 = new AsfFieldKey("Acoustid/Fingerprint", false);
      ACOUSTID_FINGERPRINT = var39;
      AsfFieldKey var43 = new AsfFieldKey("AcoustId/Fingerprint", false);
      ACOUSTID_FINGERPRINT_OLD = var43;
      AsfFieldKey var23 = new AsfFieldKey("Acoustid/Id", false);
      ACOUSTID_ID = var23;
      AsfFieldKey var27 = new AsfFieldKey("Occasion", true);
      OCCASION = var27;
      AsfFieldKey var93 = new AsfFieldKey("WM/OriginalAlbumTitle", true);
      ORIGINAL_ALBUM = var93;
      AsfFieldKey var83 = new AsfFieldKey("WM/OriginalArtist", true);
      ORIGINAL_ARTIST = var83;
      AsfFieldKey var73 = new AsfFieldKey("WM/OriginalLyricist", true);
      ORIGINAL_LYRICIST = var73;
      AsfFieldKey var87 = new AsfFieldKey("WM/OriginalReleaseYear", true);
      ORIGINAL_YEAR = var87;
      AsfFieldKey var20 = new AsfFieldKey("WM/Producer", false);
      PRODUCER = var20;
      AsfFieldKey var37 = new AsfFieldKey("Quality", true);
      QUALITY = var37;
      AsfFieldKey var79 = new AsfFieldKey("WM/SharedUserRating", true);
      USER_RATING = var79;
      AsfFieldKey var88 = new AsfFieldKey("SDB/Rating", true);
      MM_RATING = var88;
      AsfFieldKey var40 = new AsfFieldKey("WM/Publisher", false);
      RECORD_LABEL = var40;
      AsfFieldKey var51 = new AsfFieldKey("WM/ModifiedBy", false);
      REMIXER = var51;
      AsfFieldKey var77 = new AsfFieldKey("WM/Script", false);
      SCRIPT = var77;
      AsfFieldKey var44 = new AsfFieldKey("WM/SubTitle", false);
      SUBTITLE = var44;
      AsfFieldKey var76 = new AsfFieldKey("WM/Tags", false);
      TAGS = var76;
      AsfFieldKey var50 = new AsfFieldKey("Tempo", true);
      TEMPO = var50;
      AsfFieldKey var8 = new AsfFieldKey("WM/TitleSortOrder", false);
      TITLE_SORT = var8;
      AsfFieldKey var69 = new AsfFieldKey("WM/TrackNumber", false);
      TRACK = var69;
      AsfFieldKey var63 = new AsfFieldKey("WM/TrackTotal", false);
      TRACK_TOTAL = var63;
      AsfFieldKey var34 = new AsfFieldKey("WM/DiscogsArtistUrl", false);
      URL_DISCOGS_ARTIST_SITE = var34;
      AsfFieldKey var19 = new AsfFieldKey("WM/DiscogsReleaseUrl", false);
      URL_DISCOGS_RELEASE_SITE = var19;
      AsfFieldKey var24 = new AsfFieldKey("WM/AuthorURL", false);
      URL_OFFICIAL_ARTIST_SITE = var24;
      AsfFieldKey var17 = new AsfFieldKey("WM/OfficialReleaseUrl", false);
      URL_OFFICIAL_RELEASE_SITE = var17;
      AsfFieldKey var22 = new AsfFieldKey("WM/PromotionURL", true);
      URL_PROMOTIONAL_SITE = var22;
      AsfFieldKey var15 = new AsfFieldKey("WM/WikipediaArtistUrl", false);
      URL_WIKIPEDIA_ARTIST_SITE = var15;
      AsfFieldKey var35 = new AsfFieldKey("WM/WikipediaReleaseUrl", false);
      URL_WIKIPEDIA_RELEASE_SITE = var35;
      AsfFieldKey var18 = new AsfFieldKey("WM/LyricsUrl", false);
      URL_LYRICS_SITE = var18;
      AsfFieldKey var55 = new AsfFieldKey("WM/Year", false);
      YEAR = var55;
      AsfFieldKey var38 = new AsfFieldKey("WM/Engineer", false);
      ENGINEER = var38;
      AsfFieldKey var60 = new AsfFieldKey("WM/DJMixer", false);
      DJMIXER = var60;
      AsfFieldKey var33 = new AsfFieldKey("WM/Mixer", false);
      MIXER = var33;
      AsfFieldKey var30 = new AsfFieldKey("WM/Arranger", false);
      ARRANGER = var30;
      AsfFieldKey var95 = new AsfFieldKey("WM/Country", false);
      COUNTRY = var95;
      AsfFieldKey var99 = new AsfFieldKey("___CUSTOM___", true);
      CUSTOM = var99;
      $VALUES = new AsfFieldKey[]{
         var31,
         var5,
         var47,
         var49,
         var26,
         var9,
         var81,
         var54,
         var61,
         var62,
         var89,
         var58,
         var12,
         var36,
         var80,
         var94,
         var28,
         var52,
         var82,
         var65,
         var16,
         var4,
         var10,
         var14,
         var70,
         var90,
         var25,
         var92,
         var64,
         var7,
         var11,
         var72,
         var21,
         var59,
         var13,
         var48,
         var3,
         var2,
         var53,
         var29,
         var98,
         var66,
         var32,
         var56,
         var84,
         var42,
         var41,
         var100,
         var57,
         var78,
         var6,
         var75,
         var85,
         var46,
         var45,
         var91,
         var96,
         var67,
         var71,
         var86,
         var74,
         var97,
         var68,
         var39,
         var43,
         var23,
         var27,
         var93,
         var83,
         var73,
         var87,
         var20,
         var37,
         var79,
         var88,
         var40,
         var51,
         var77,
         var44,
         var76,
         var50,
         var8,
         var69,
         var63,
         var34,
         var19,
         var24,
         var17,
         var22,
         var15,
         var35,
         var18,
         var55,
         var38,
         var60,
         var33,
         var30,
         var95,
         var99
      };

      for (AsfFieldKey var102 : values()) {
         if (var102 != CUSTOM) {
            FIELD_ID_MAP.put(var102.getFieldName(), var102);
         }
      }
   }

   private AsfFieldKey(String var3, boolean var4) {
      this(var3, var4, ContainerType.EXTENDED_CONTENT, ContainerType.METADATA_LIBRARY_OBJECT);
   }

   private AsfFieldKey(String var3, boolean var4, ContainerType var5) {
      this(var3, var4, var5, var5);
   }

   private AsfFieldKey(String var3, boolean var4, ContainerType var5, ContainerType var6) {
      this.fieldName = var3;
      if (var4 && var6.isMultiValued()) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.multiValued = var4;
      this.lowestContainer = var5;
      this.highestContainer = var6;
   }

   public static AsfFieldKey getAsfFieldKey(String var0) {
      AsfFieldKey var1 = FIELD_ID_MAP.get(var0);
      AsfFieldKey var2 = var1;
      if (var1 == null) {
         var2 = CUSTOM;
      }

      return var2;
   }

   public static boolean isMultiValued(String var0) {
      AsfFieldKey var2 = getAsfFieldKey(var0);
      boolean var1;
      if (var2 != null && var2.isMultiValued()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public String getFieldName() {
      return this.fieldName;
   }

   public ContainerType getHighestContainer() {
      return this.highestContainer;
   }

   public ContainerType getLowestContainer() {
      return this.lowestContainer;
   }

   public boolean isMultiValued() {
      return this.multiValued;
   }

   @Override
   public String toString() {
      return this.getFieldName();
   }
}
