package org.jaudiotagger.tag.mp4;

import org.jaudiotagger.tag.mp4.field.Mp4FieldType;
import org.jaudiotagger.tag.reference.Tagger;

public enum Mp4FieldKey {
   ACOUSTID_FINGERPRINT,
   ACOUSTID_FINGERPRINT_OLD,
   ACOUSTID_ID,
   AK_ID,
   ALBUM,
   ALBUM_ARTIST,
   ALBUM_ARTIST_SORT,
   ALBUM_SORT,
   AP_ID,
   ARRANGER,
   ARTIST,
   ARTISTS,
   ARTIST_SORT,
   ARTWORK,
   ASIN,
   AT_ID,
   BARCODE,
   BPM,
   CATALOGNO,
   CATEGORY,
   CDDB_1,
   CDDB_IDS,
   CDDB_TRACKNUMBER,
   CN_ID,
   COMMENT,
   COMPILATION,
   COMPOSER,
   COMPOSER_SORT,
   CONDUCTOR,
   CONDUCTOR_MM3BETA,
   CONTENT_TYPE,
   COPYRIGHT,
   COUNTRY,
   CUSTOM_1,
   CUSTOM_2,
   CUSTOM_3,
   CUSTOM_4,
   CUSTOM_5,
   DAY,
   DESCRIPTION,
   DISCNUMBER,
   DISC_SUBTITLE,
   DJMIXER,
   ENCODER,
   ENGINEER,
   EPISODE_GLOBAL_ID,
   FBPM,
   GENRE,
   GENRE_CUSTOM,
   GE_ID,
   GROUPING,
   INVOLVED_PEOPLE,
   ISRC,
   ISRC_MMBETA,
   ITUNES_NORM,
   ITUNES_SMPB,
   KEY,
   KEYS,
   KEYWORD,
   KEY_OLD,
   LABEL,
   LANGUAGE,
   LYRICIST,
   LYRICIST_MM3BETA,
   LYRICS,
   MEDIA,
   MIXER,
   MM_CUSTOM_1,
   MM_CUSTOM_2,
   MM_CUSTOM_3,
   MM_CUSTOM_4,
   MM_CUSTOM_5,
   MM_INVOLVED_PEOPLE,
   MM_OCCASION,
   MM_ORIGINAL_ALBUM_TITLE,
   MM_ORIGINAL_ARTIST,
   MM_ORIGINAL_LYRICIST,
   MM_ORIGINAL_YEAR,
   MM_PUBLISHER,
   MM_QUALITY,
   MM_TEMPO,
   MOOD,
   MOOD_MM3BETA,
   MUSICBRAINZ_ALBUMARTISTID,
   MUSICBRAINZ_ALBUMID,
   MUSICBRAINZ_ALBUM_STATUS,
   MUSICBRAINZ_ALBUM_TYPE,
   MUSICBRAINZ_ARTISTID,
   MUSICBRAINZ_DISCID,
   MUSICBRAINZ_ORIGINALALBUMID,
   MUSICBRAINZ_RELEASE_GROUPID,
   MUSICBRAINZ_RELEASE_TRACKID,
   MUSICBRAINZ_TRACKID,
   MUSICBRAINZ_WORKID,
   MUSICIP_PUID,
   OCCASION,
   ORIGINAL_ALBUM_TITLE,
   ORIGINAL_ARTIST,
   ORIGINAL_LYRICIST,
   PART_OF_GAPLESS_ALBUM,
   PL_ID,
   PODCAST_KEYWORD,
   PODCAST_URL,
   PRODUCER,
   PURCHASE_DATE,
   QUALITY,
   RATING,
   RELEASECOUNTRY,
   REMIXER,
   SCORE,
   SCRIPT,
   SF_ID,
   SHOW,
   SHOW_SORT,
   SUBTITLE,
   TAGS,
   TEMPO,
   TITLE,
   TITLE_SORT,
   TOOL,
   TRACK,
   TV_EPISODE,
   TV_EPISODE_NUMBER,
   TV_NETWORK,
   TV_SEASON,
   URL_DISCOGS_ARTIST_SITE,
   URL_DISCOGS_RELEASE_SITE,
   URL_LYRICS_SITE,
   URL_OFFICIAL_ARTIST_SITE,
   URL_OFFICIAL_RELEASE_SITE,
   URL_WIKIPEDIA_ARTIST_SITE,
   URL_WIKIPEDIA_RELEASE_SITE,
   WINAMP_PUBLISHER;

   private static final Mp4FieldKey[] $VALUES;
   private int fieldLength;
   private String fieldName;
   private Mp4FieldType fieldType;
   private String identifier;
   private String issuer;
   private Mp4TagFieldSubType subclassType;
   private Tagger tagger;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      Mp4FieldKey var102 = new Mp4FieldKey("com.apple.iTunes", "Acoustid Fingerprint", Mp4FieldType.TEXT, Tagger.PICARD);
      ACOUSTID_FINGERPRINT = var102;
      Mp4FieldKey var44 = new Mp4FieldKey("com.apple.iTunes", "AcoustId Fingerprint", Mp4FieldType.TEXT, Tagger.PICARD);
      ACOUSTID_FINGERPRINT_OLD = var44;
      Mp4FieldKey var51 = new Mp4FieldKey("com.apple.iTunes", "Acoustid Id", Mp4FieldType.TEXT, Tagger.PICARD);
      ACOUSTID_ID = var51;
      Mp4FieldKey var57 = new Mp4FieldKey("©alb", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      ALBUM = var57;
      Mp4FieldKey var69 = new Mp4FieldKey("aART", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      ALBUM_ARTIST = var69;
      Mp4FieldKey var65 = new Mp4FieldKey("soaa", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      ALBUM_ARTIST_SORT = var65;
      Mp4FieldKey var84 = new Mp4FieldKey("soal", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      ALBUM_SORT = var84;
      Mp4FieldKey var99 = new Mp4FieldKey("soar", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      ARTIST_SORT = var99;
      Mp4FieldKey var78 = new Mp4FieldKey("©ART", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      ARTIST = var78;
      Mp4FieldKey var61 = new Mp4FieldKey("covr", Mp4TagFieldSubType.ARTWORK, Mp4FieldType.COVERART_JPEG);
      ARTWORK = var61;
      Mp4FieldKey var101 = new Mp4FieldKey("com.apple.iTunes", "ASIN", Mp4FieldType.TEXT, Tagger.PICARD);
      ASIN = var101;
      Mp4FieldKey var76 = new Mp4FieldKey("tmpo", Mp4TagFieldSubType.BYTE, Mp4FieldType.INTEGER, 2);
      BPM = var76;
      Mp4FieldKey var14 = new Mp4FieldKey("catg", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      CATEGORY = var14;
      Mp4FieldKey var66 = new Mp4FieldKey("com.apple.iTunes", "iTunes_CDDB_1", Mp4FieldType.TEXT);
      CDDB_1 = var66;
      Mp4FieldKey var50 = new Mp4FieldKey("com.apple.iTunes", "iTunes_CDDB_IDs", Mp4FieldType.TEXT);
      CDDB_IDS = var50;
      Mp4FieldKey var37 = new Mp4FieldKey("com.apple.iTunes", "iTunes_CDDB_TrackNumber", Mp4FieldType.TEXT);
      CDDB_TRACKNUMBER = var37;
      Mp4FieldKey var49 = new Mp4FieldKey("©cmt", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      COMMENT = var49;
      Mp4FieldKey var85 = new Mp4FieldKey("cpil", Mp4TagFieldSubType.BYTE, Mp4FieldType.INTEGER, 1);
      COMPILATION = var85;
      Mp4FieldKey var132 = new Mp4FieldKey("©wrt", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      COMPOSER = var132;
      Mp4FieldKey var15 = new Mp4FieldKey("soco", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      COMPOSER_SORT = var15;
      Mp4FieldKey var119 = new Mp4FieldKey("cprt", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      COPYRIGHT = var119;
      Mp4FieldKey var26 = new Mp4FieldKey("com.apple.iTunes", "Country", Mp4FieldType.TEXT, Tagger.PICARD);
      COUNTRY = var26;
      Mp4FieldKey var8 = new Mp4FieldKey("©day", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      DAY = var8;
      Mp4FieldKey var121 = new Mp4FieldKey("desc", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      DESCRIPTION = var121;
      Mp4FieldKey var22 = new Mp4FieldKey("disk", Mp4TagFieldSubType.DISC_NO, Mp4FieldType.IMPLICIT);
      DISCNUMBER = var22;
      Mp4FieldKey var35 = new Mp4FieldKey("com.apple.iTunes", "DISCSUBTITLE", Mp4FieldType.TEXT, Tagger.PICARD);
      DISC_SUBTITLE = var35;
      Mp4FieldKey var86 = new Mp4FieldKey("©too", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      ENCODER = var86;
      Mp4FieldKey var75 = new Mp4FieldKey("com.apple.iTunes", "fBPM", Mp4FieldType.TEXT, Tagger.JAIKOZ);
      FBPM = var75;
      Mp4FieldKey var83 = new Mp4FieldKey("gnre", Mp4TagFieldSubType.GENRE, Mp4FieldType.IMPLICIT);
      GENRE = var83;
      Mp4FieldKey var97 = new Mp4FieldKey("©gen", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      GENRE_CUSTOM = var97;
      Mp4FieldKey var72 = new Mp4FieldKey("©grp", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      GROUPING = var72;
      Mp4FieldKey var111 = new Mp4FieldKey("com.apple.iTunes", "iTunNORM", Mp4FieldType.TEXT);
      ITUNES_NORM = var111;
      Mp4FieldKey var42 = new Mp4FieldKey("com.apple.iTunes", "iTunSMPB", Mp4FieldType.TEXT);
      ITUNES_SMPB = var42;
      Mp4FieldKey var95 = new Mp4FieldKey("com.apple.iTunes", "KEY", Mp4FieldType.TEXT, Tagger.JAIKOZ);
      KEY_OLD = var95;
      Mp4FieldKey var59 = new Mp4FieldKey("com.apple.iTunes", "initialkey", Mp4FieldType.TEXT);
      KEY = var59;
      Mp4FieldKey var92 = new Mp4FieldKey("keyw", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      KEYWORD = var92;
      Mp4FieldKey var10 = new Mp4FieldKey("com.apple.iTunes", "LANGUAGE", Mp4FieldType.TEXT, Tagger.JAIKOZ);
      LANGUAGE = var10;
      Mp4FieldKey var20 = new Mp4FieldKey("©lyr", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      LYRICS = var20;
      Mp4FieldKey var82 = new Mp4FieldKey("com.apple.iTunes", "MusicBrainz Album Artist Id", Mp4FieldType.TEXT, Tagger.PICARD);
      MUSICBRAINZ_ALBUMARTISTID = var82;
      Mp4FieldKey var32 = new Mp4FieldKey("com.apple.iTunes", "MusicBrainz Album Id", Mp4FieldType.TEXT, Tagger.PICARD);
      MUSICBRAINZ_ALBUMID = var32;
      Mp4FieldKey var63 = new Mp4FieldKey("com.apple.iTunes", "MusicBrainz Album Status", Mp4FieldType.TEXT, Tagger.PICARD);
      MUSICBRAINZ_ALBUM_STATUS = var63;
      Mp4FieldKey var9 = new Mp4FieldKey("com.apple.iTunes", "MusicBrainz Album Type", Mp4FieldType.TEXT, Tagger.PICARD);
      MUSICBRAINZ_ALBUM_TYPE = var9;
      Mp4FieldKey var40 = new Mp4FieldKey("com.apple.iTunes", "MusicBrainz Artist Id", Mp4FieldType.TEXT, Tagger.PICARD);
      MUSICBRAINZ_ARTISTID = var40;
      Mp4FieldKey var114 = new Mp4FieldKey("com.apple.iTunes", "MusicBrainz Disc Id", Mp4FieldType.TEXT, Tagger.PICARD);
      MUSICBRAINZ_DISCID = var114;
      Mp4FieldKey var88 = new Mp4FieldKey("com.apple.iTunes", "MusicBrainz Original Album Id", Mp4FieldType.TEXT, Tagger.JAIKOZ);
      MUSICBRAINZ_ORIGINALALBUMID = var88;
      Mp4FieldKey var89 = new Mp4FieldKey("com.apple.iTunes", "MusicBrainz Release Group Id", Mp4FieldType.TEXT, Tagger.PICARD);
      MUSICBRAINZ_RELEASE_GROUPID = var89;
      Mp4FieldKey var33 = new Mp4FieldKey("com.apple.iTunes", "MusicBrainz Release Track Id", Mp4FieldType.TEXT, Tagger.PICARD);
      MUSICBRAINZ_RELEASE_TRACKID = var33;
      Mp4FieldKey var107 = new Mp4FieldKey("com.apple.iTunes", "MusicBrainz Track Id", Mp4FieldType.TEXT, Tagger.PICARD);
      MUSICBRAINZ_TRACKID = var107;
      Mp4FieldKey var29 = new Mp4FieldKey("com.apple.iTunes", "MusicBrainz Work Id", Mp4FieldType.TEXT, Tagger.PICARD);
      MUSICBRAINZ_WORKID = var29;
      Mp4FieldKey var56 = new Mp4FieldKey("com.apple.iTunes", "MusicIP PUID", Mp4FieldType.TEXT, Tagger.PICARD);
      MUSICIP_PUID = var56;
      Mp4FieldKey var4 = new Mp4FieldKey("pgap", Mp4TagFieldSubType.BYTE, Mp4FieldType.INTEGER);
      PART_OF_GAPLESS_ALBUM = var4;
      Mp4FieldKey var123 = new Mp4FieldKey("purd", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      PURCHASE_DATE = var123;
      Mp4FieldKey var30 = new Mp4FieldKey("rtng", Mp4TagFieldSubType.BYTE, Mp4FieldType.INTEGER, 1);
      RATING = var30;
      Mp4FieldKey var13 = new Mp4FieldKey("com.apple.iTunes", "MusicBrainz Album Release Country", Mp4FieldType.TEXT, Tagger.PICARD);
      RELEASECOUNTRY = var13;
      Mp4FieldKey var23 = new Mp4FieldKey("tvsh", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      SHOW = var23;
      Mp4FieldKey var62 = new Mp4FieldKey("sosn", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      SHOW_SORT = var62;
      Mp4FieldKey var124 = new Mp4FieldKey("com.apple.iTunes", "SUBTITLE", Mp4FieldType.TEXT, Tagger.PICARD);
      SUBTITLE = var124;
      Mp4FieldKey var116 = new Mp4FieldKey("©nam", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      TITLE = var116;
      Mp4FieldKey var100 = new Mp4FieldKey("sonm", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      TITLE_SORT = var100;
      Mp4FieldKey var115 = new Mp4FieldKey("trkn", Mp4TagFieldSubType.TRACK_NO, Mp4FieldType.IMPLICIT);
      TRACK = var115;
      Mp4FieldKey var118 = new Mp4FieldKey("stik", Mp4TagFieldSubType.BYTE, Mp4FieldType.INTEGER, 1);
      CONTENT_TYPE = var118;
      Mp4FieldKey var105 = new Mp4FieldKey("tool", Mp4TagFieldSubType.BYTE, Mp4FieldType.INTEGER, 4);
      TOOL = var105;
      Mp4FieldKey var110 = new Mp4FieldKey("keyw", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      PODCAST_KEYWORD = var110;
      Mp4FieldKey var79 = new Mp4FieldKey("purl", Mp4TagFieldSubType.NUMBER, Mp4FieldType.IMPLICIT);
      PODCAST_URL = var79;
      Mp4FieldKey var125 = new Mp4FieldKey("egid", Mp4TagFieldSubType.NUMBER, Mp4FieldType.IMPLICIT);
      EPISODE_GLOBAL_ID = var125;
      Mp4FieldKey var127 = new Mp4FieldKey("tvnn", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      TV_NETWORK = var127;
      Mp4FieldKey var43 = new Mp4FieldKey("tven", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      TV_EPISODE_NUMBER = var43;
      Mp4FieldKey var77 = new Mp4FieldKey("tvsn", Mp4TagFieldSubType.BYTE, Mp4FieldType.INTEGER, 1);
      TV_SEASON = var77;
      Mp4FieldKey var19 = new Mp4FieldKey("tves", Mp4TagFieldSubType.BYTE, Mp4FieldType.INTEGER, 1);
      TV_EPISODE = var19;
      Mp4FieldKey var5 = new Mp4FieldKey("apID", Mp4TagFieldSubType.UNKNOWN, Mp4FieldType.TEXT);
      AP_ID = var5;
      Mp4FieldKey var53 = new Mp4FieldKey("atID", Mp4TagFieldSubType.UNKNOWN, Mp4FieldType.INTEGER, 4);
      AT_ID = var53;
      Mp4FieldKey var80 = new Mp4FieldKey("cnID", Mp4TagFieldSubType.UNKNOWN, Mp4FieldType.INTEGER, 4);
      CN_ID = var80;
      Mp4FieldKey var58 = new Mp4FieldKey("plID", Mp4TagFieldSubType.UNKNOWN, Mp4FieldType.INTEGER, 8);
      PL_ID = var58;
      Mp4FieldKey var131 = new Mp4FieldKey("geID", Mp4TagFieldSubType.UNKNOWN, Mp4FieldType.INTEGER, 4);
      GE_ID = var131;
      Mp4FieldKey var126 = new Mp4FieldKey("sfID", Mp4TagFieldSubType.UNKNOWN, Mp4FieldType.INTEGER, 4);
      SF_ID = var126;
      Mp4FieldKey var31 = new Mp4FieldKey("akID", Mp4TagFieldSubType.UNKNOWN, Mp4FieldType.INTEGER, 1);
      AK_ID = var31;
      Mp4FieldKey var54 = new Mp4FieldKey("lyrc", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      LYRICIST_MM3BETA = var54;
      Mp4FieldKey var16 = new Mp4FieldKey("cond", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      CONDUCTOR_MM3BETA = var16;
      Mp4FieldKey var38 = new Mp4FieldKey("isrc", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      ISRC_MMBETA = var38;
      Mp4FieldKey var71 = new Mp4FieldKey("mood", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MOOD_MM3BETA = var71;
      Mp4FieldKey var90 = new Mp4FieldKey("rate", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      SCORE = var90;
      Mp4FieldKey var36 = new Mp4FieldKey("oart", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      ORIGINAL_ARTIST = var36;
      Mp4FieldKey var6 = new Mp4FieldKey("otit", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      ORIGINAL_ALBUM_TITLE = var6;
      Mp4FieldKey var93 = new Mp4FieldKey("olyr", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      ORIGINAL_LYRICIST = var93;
      Mp4FieldKey var60 = new Mp4FieldKey("peop", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      INVOLVED_PEOPLE = var60;
      Mp4FieldKey var68 = new Mp4FieldKey("empo", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      TEMPO = var68;
      Mp4FieldKey var25 = new Mp4FieldKey("occa", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      OCCASION = var25;
      Mp4FieldKey var7 = new Mp4FieldKey("qual", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      QUALITY = var7;
      Mp4FieldKey var128 = new Mp4FieldKey("cus1", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      CUSTOM_1 = var128;
      Mp4FieldKey var0 = new Mp4FieldKey("cus2", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      CUSTOM_2 = var0;
      Mp4FieldKey var117 = new Mp4FieldKey("cus3", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      CUSTOM_3 = var117;
      Mp4FieldKey var129 = new Mp4FieldKey("cus4", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      CUSTOM_4 = var129;
      Mp4FieldKey var91 = new Mp4FieldKey("cus5", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      CUSTOM_5 = var91;
      Mp4FieldKey var106 = new Mp4FieldKey("com.apple.iTunes", "ORGANIZATION", Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MM_PUBLISHER = var106;
      Mp4FieldKey var1 = new Mp4FieldKey("com.apple.iTunes", "ORIGINAL ARTIST", Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MM_ORIGINAL_ARTIST = var1;
      Mp4FieldKey var70 = new Mp4FieldKey("com.apple.iTunes", "ORIGINAL ALBUM", Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MM_ORIGINAL_ALBUM_TITLE = var70;
      Mp4FieldKey var87 = new Mp4FieldKey("com.apple.iTunes", "ORIGINAL LYRICIST", Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MM_ORIGINAL_LYRICIST = var87;
      Mp4FieldKey var55 = new Mp4FieldKey("com.apple.iTunes", "INVOLVED PEOPLE", Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MM_INVOLVED_PEOPLE = var55;
      Mp4FieldKey var17 = new Mp4FieldKey("com.apple.iTunes", "ORIGINAL YEAR", Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MM_ORIGINAL_YEAR = var17;
      Mp4FieldKey var109 = new Mp4FieldKey("com.apple.iTunes", "TEMPO", Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MM_TEMPO = var109;
      Mp4FieldKey var18 = new Mp4FieldKey("com.apple.iTunes", "OCCASION", Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MM_OCCASION = var18;
      Mp4FieldKey var74 = new Mp4FieldKey("com.apple.iTunes", "QUALITY", Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MM_QUALITY = var74;
      Mp4FieldKey var103 = new Mp4FieldKey("com.apple.iTunes", "CUSTOM1", Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MM_CUSTOM_1 = var103;
      Mp4FieldKey var3 = new Mp4FieldKey("com.apple.iTunes", "CUSTOM2", Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MM_CUSTOM_2 = var3;
      Mp4FieldKey var108 = new Mp4FieldKey("com.apple.iTunes", "CUSTOM3", Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MM_CUSTOM_3 = var108;
      Mp4FieldKey var48 = new Mp4FieldKey("com.apple.iTunes", "CUSTOM4", Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MM_CUSTOM_4 = var48;
      Mp4FieldKey var45 = new Mp4FieldKey("com.apple.iTunes", "CUSTOM5", Mp4FieldType.TEXT, Tagger.MEDIA_MONKEY);
      MM_CUSTOM_5 = var45;
      Mp4FieldKey var47 = new Mp4FieldKey("com.apple.iTunes", "LYRICIST", Mp4FieldType.TEXT, Tagger.PICARD);
      LYRICIST = var47;
      Mp4FieldKey var12 = new Mp4FieldKey("com.apple.iTunes", "CONDUCTOR", Mp4FieldType.TEXT, Tagger.PICARD);
      CONDUCTOR = var12;
      Mp4FieldKey var113 = new Mp4FieldKey("com.apple.iTunes", "REMIXER", Mp4FieldType.TEXT, Tagger.PICARD);
      REMIXER = var113;
      Mp4FieldKey var11 = new Mp4FieldKey("com.apple.iTunes", "ENGINEER", Mp4FieldType.TEXT, Tagger.PICARD);
      ENGINEER = var11;
      Mp4FieldKey var73 = new Mp4FieldKey("com.apple.iTunes", "PRODUCER", Mp4FieldType.TEXT, Tagger.PICARD);
      PRODUCER = var73;
      Mp4FieldKey var27 = new Mp4FieldKey("com.apple.iTunes", "DJMIXER", Mp4FieldType.TEXT, Tagger.PICARD);
      DJMIXER = var27;
      Mp4FieldKey var46 = new Mp4FieldKey("com.apple.iTunes", "MIXER", Mp4FieldType.TEXT, Tagger.PICARD);
      MIXER = var46;
      Mp4FieldKey var52 = new Mp4FieldKey("com.apple.iTunes", "ARRANGER", Mp4FieldType.TEXT, Tagger.PICARD);
      ARRANGER = var52;
      Mp4FieldKey var21 = new Mp4FieldKey("com.apple.iTunes", "MOOD", Mp4FieldType.TEXT, Tagger.PICARD);
      MOOD = var21;
      Mp4FieldKey var120 = new Mp4FieldKey("com.apple.iTunes", "ISRC", Mp4FieldType.TEXT, Tagger.PICARD);
      ISRC = var120;
      Mp4FieldKey var112 = new Mp4FieldKey("com.apple.iTunes", "MEDIA", Mp4FieldType.TEXT, Tagger.PICARD);
      MEDIA = var112;
      Mp4FieldKey var67 = new Mp4FieldKey("com.apple.iTunes", "LABEL", Mp4FieldType.TEXT, Tagger.PICARD);
      LABEL = var67;
      Mp4FieldKey var94 = new Mp4FieldKey("com.apple.iTunes", "CATALOGNUMBER", Mp4FieldType.TEXT, Tagger.PICARD);
      CATALOGNO = var94;
      Mp4FieldKey var81 = new Mp4FieldKey("com.apple.iTunes", "BARCODE", Mp4FieldType.TEXT, Tagger.PICARD);
      BARCODE = var81;
      Mp4FieldKey var39 = new Mp4FieldKey("com.apple.iTunes", "URL_LYRICS_SITE", Mp4FieldType.TEXT, Tagger.JAIKOZ);
      URL_LYRICS_SITE = var39;
      Mp4FieldKey var104 = new Mp4FieldKey("com.apple.iTunes", "URL_OFFICIAL_RELEASE_SITE", Mp4FieldType.TEXT, Tagger.JAIKOZ);
      URL_OFFICIAL_RELEASE_SITE = var104;
      Mp4FieldKey var28 = new Mp4FieldKey("com.apple.iTunes", "URL_DISCOGS_RELEASE_SITE", Mp4FieldType.TEXT, Tagger.JAIKOZ);
      URL_DISCOGS_RELEASE_SITE = var28;
      Mp4FieldKey var2 = new Mp4FieldKey("com.apple.iTunes", "URL_WIKIPEDIA_RELEASE_SITE", Mp4FieldType.TEXT, Tagger.JAIKOZ);
      URL_WIKIPEDIA_RELEASE_SITE = var2;
      Mp4FieldKey var96 = new Mp4FieldKey("com.apple.iTunes", "URL_OFFICIAL_ARTIST_SITE", Mp4FieldType.TEXT, Tagger.JAIKOZ);
      URL_OFFICIAL_ARTIST_SITE = var96;
      Mp4FieldKey var122 = new Mp4FieldKey("com.apple.iTunes", "URL_DISCOGS_ARTIST_SITE", Mp4FieldType.TEXT, Tagger.JAIKOZ);
      URL_DISCOGS_ARTIST_SITE = var122;
      Mp4FieldKey var64 = new Mp4FieldKey("com.apple.iTunes", "URL_WIKIPEDIA_ARTIST_SITE", Mp4FieldType.TEXT, Tagger.JAIKOZ);
      URL_WIKIPEDIA_ARTIST_SITE = var64;
      Mp4FieldKey var24 = new Mp4FieldKey("com.apple.iTunes", "SCRIPT", Mp4FieldType.TEXT, Tagger.JAIKOZ);
      SCRIPT = var24;
      Mp4FieldKey var130 = new Mp4FieldKey("com.apple.iTunes", "TAGS", Mp4FieldType.TEXT, Tagger.JAIKOZ);
      TAGS = var130;
      Mp4FieldKey var41 = new Mp4FieldKey("com.apple.iTunes", "ARTISTS", Mp4FieldType.TEXT, Tagger.JAIKOZ);
      ARTISTS = var41;
      Mp4FieldKey var98 = new Mp4FieldKey("com.nullsoft.winamp", "publisher", Mp4FieldType.TEXT, Tagger.WINAMP);
      WINAMP_PUBLISHER = var98;
      Mp4FieldKey var34 = new Mp4FieldKey("keys", Mp4TagFieldSubType.TEXT, Mp4FieldType.TEXT);
      KEYS = var34;
      $VALUES = new Mp4FieldKey[]{
         var102,
         var44,
         var51,
         var57,
         var69,
         var65,
         var84,
         var99,
         var78,
         var61,
         var101,
         var76,
         var14,
         var66,
         var50,
         var37,
         var49,
         var85,
         var132,
         var15,
         var119,
         var26,
         var8,
         var121,
         var22,
         var35,
         var86,
         var75,
         var83,
         var97,
         var72,
         var111,
         var42,
         var95,
         var59,
         var92,
         var10,
         var20,
         var82,
         var32,
         var63,
         var9,
         var40,
         var114,
         var88,
         var89,
         var33,
         var107,
         var29,
         var56,
         var4,
         var123,
         var30,
         var13,
         var23,
         var62,
         var124,
         var116,
         var100,
         var115,
         var118,
         var105,
         var110,
         var79,
         var125,
         var127,
         var43,
         var77,
         var19,
         var5,
         var53,
         var80,
         var58,
         var131,
         var126,
         var31,
         var54,
         var16,
         var38,
         var71,
         var90,
         var36,
         var6,
         var93,
         var60,
         var68,
         var25,
         var7,
         var128,
         var0,
         var117,
         var129,
         var91,
         var106,
         var1,
         var70,
         var87,
         var55,
         var17,
         var109,
         var18,
         var74,
         var103,
         var3,
         var108,
         var48,
         var45,
         var47,
         var12,
         var113,
         var11,
         var73,
         var27,
         var46,
         var52,
         var21,
         var120,
         var112,
         var67,
         var94,
         var81,
         var39,
         var104,
         var28,
         var2,
         var96,
         var122,
         var64,
         var24,
         var130,
         var41,
         var98,
         var34
      };
   }

   private Mp4FieldKey(String var3, String var4, Mp4FieldType var5) {
      this.issuer = var3;
      this.identifier = var4;
      StringBuilder var6 = new StringBuilder();
      var6.append("----:");
      var6.append(var3);
      var6.append(":");
      var6.append(var4);
      this.fieldName = var6.toString();
      this.subclassType = Mp4TagFieldSubType.REVERSE_DNS;
      this.fieldType = var5;
   }

   private Mp4FieldKey(String var3, String var4, Mp4FieldType var5, Tagger var6) {
      this.issuer = var3;
      this.identifier = var4;
      StringBuilder var7 = new StringBuilder();
      var7.append("----:");
      var7.append(var3);
      var7.append(":");
      var7.append(var4);
      this.fieldName = var7.toString();
      this.subclassType = Mp4TagFieldSubType.REVERSE_DNS;
      this.fieldType = var5;
      this.tagger = var6;
   }

   private Mp4FieldKey(String var3, Mp4TagFieldSubType var4, Mp4FieldType var5) {
      this.fieldName = var3;
      this.subclassType = var4;
      this.fieldType = var5;
   }

   private Mp4FieldKey(String var3, Mp4TagFieldSubType var4, Mp4FieldType var5, int var6) {
      this.fieldName = var3;
      this.subclassType = var4;
      this.fieldType = var5;
      this.fieldLength = var6;
   }

   private Mp4FieldKey(String var3, Mp4TagFieldSubType var4, Mp4FieldType var5, Tagger var6) {
      this.fieldName = var3;
      this.subclassType = var4;
      this.fieldType = var5;
      this.tagger = var6;
   }

   public int getFieldLength() {
      return this.fieldLength;
   }

   public String getFieldName() {
      return this.fieldName;
   }

   public Mp4FieldType getFieldType() {
      return this.fieldType;
   }

   public String getIdentifier() {
      return this.identifier;
   }

   public String getIssuer() {
      return this.issuer;
   }

   public Mp4TagFieldSubType getSubClassFieldType() {
      return this.subclassType;
   }

   public Tagger getTagger() {
      Tagger var1 = this.tagger;
      return var1 != null ? var1 : Tagger.ITUNES;
   }

   public boolean isReverseDnsType() {
      return this.identifier.startsWith("----");
   }
}
