package org.jaudiotagger.tag.id3;

public enum ID3v22FieldKey {
   ACOUSTID_FINGERPRINT,
   ACOUSTID_ID,
   ALBUM,
   ALBUM_ARTIST,
   ALBUM_ARTIST_SORT,
   ALBUM_SORT,
   AMAZON_ID,
   ARRANGER,
   ARTIST,
   ARTISTS,
   ARTIST_SORT,
   BARCODE,
   BPM,
   CATALOG_NO,
   COMMENT,
   COMPOSER,
   COMPOSER_SORT,
   CONDUCTOR,
   COUNTRY,
   COVER_ART,
   CUSTOM1,
   CUSTOM2,
   CUSTOM3,
   CUSTOM4,
   CUSTOM5,
   DISC_NO,
   DISC_SUBTITLE,
   DISC_TOTAL,
   DJMIXER,
   ENCODER,
   ENGINEER,
   FBPM,
   GENRE,
   GROUPING,
   ISRC,
   IS_COMPILATION,
   KEY,
   LANGUAGE,
   LYRICIST,
   LYRICS,
   MEDIA,
   MIXER,
   MOOD,
   MUSICBRAINZ_ARTISTID,
   MUSICBRAINZ_DISC_ID,
   MUSICBRAINZ_ORIGINAL_RELEASEID,
   MUSICBRAINZ_RELEASEARTISTID,
   MUSICBRAINZ_RELEASEID,
   MUSICBRAINZ_RELEASE_COUNTRY,
   MUSICBRAINZ_RELEASE_GROUP_ID,
   MUSICBRAINZ_RELEASE_STATUS,
   MUSICBRAINZ_RELEASE_TRACK_ID,
   MUSICBRAINZ_RELEASE_TYPE,
   MUSICBRAINZ_TRACK_ID,
   MUSICBRAINZ_WORK_ID,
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
   URL_WIKIPEDIA_ARTIST_SITE,
   URL_WIKIPEDIA_RELEASE_SITE,
   YEAR;

   private static final ID3v22FieldKey[] $VALUES;
   private String fieldName;
   private Id3FieldType fieldType;
   private String frameId;
   private String subId;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      ID3v22FieldKey var7 = new ID3v22FieldKey("TAL", Id3FieldType.TEXT);
      ALBUM = var7;
      ID3v22FieldKey var25 = new ID3v22FieldKey("TP2", Id3FieldType.TEXT);
      ALBUM_ARTIST = var25;
      ID3v22FieldKey var59 = new ID3v22FieldKey("TS2", Id3FieldType.TEXT);
      ALBUM_ARTIST_SORT = var59;
      ID3v22FieldKey var28 = new ID3v22FieldKey("TSA", Id3FieldType.TEXT);
      ALBUM_SORT = var28;
      ID3v22FieldKey var40 = new ID3v22FieldKey("TXX", "ASIN", Id3FieldType.TEXT);
      AMAZON_ID = var40;
      ID3v22FieldKey var11 = new ID3v22FieldKey("TP1", Id3FieldType.TEXT);
      ARTIST = var11;
      ID3v22FieldKey var78 = new ID3v22FieldKey("TSP", Id3FieldType.TEXT);
      ARTIST_SORT = var78;
      ID3v22FieldKey var79 = new ID3v22FieldKey("TXX", "BARCODE", Id3FieldType.TEXT);
      BARCODE = var79;
      ID3v22FieldKey var3 = new ID3v22FieldKey("TBP", Id3FieldType.TEXT);
      BPM = var3;
      ID3v22FieldKey var6 = new ID3v22FieldKey("TXX", "CATALOGNUMBER", Id3FieldType.TEXT);
      CATALOG_NO = var6;
      ID3v22FieldKey var4 = new ID3v22FieldKey("COM", Id3FieldType.TEXT);
      COMMENT = var4;
      ID3v22FieldKey var8 = new ID3v22FieldKey("TCM", Id3FieldType.TEXT);
      COMPOSER = var8;
      ID3v22FieldKey var71 = new ID3v22FieldKey("TSC", Id3FieldType.TEXT);
      COMPOSER_SORT = var71;
      ID3v22FieldKey var24 = new ID3v22FieldKey("TPE", Id3FieldType.TEXT);
      CONDUCTOR = var24;
      ID3v22FieldKey var37 = new ID3v22FieldKey("PIC", Id3FieldType.BINARY);
      COVER_ART = var37;
      ID3v22FieldKey var9 = new ID3v22FieldKey("COM", "Songs-DB_Custom1", Id3FieldType.TEXT);
      CUSTOM1 = var9;
      ID3v22FieldKey var51 = new ID3v22FieldKey("COM", "Songs-DB_Custom2", Id3FieldType.TEXT);
      CUSTOM2 = var51;
      ID3v22FieldKey var0 = new ID3v22FieldKey("COM", "Songs-DB_Custom3", Id3FieldType.TEXT);
      CUSTOM3 = var0;
      ID3v22FieldKey var42 = new ID3v22FieldKey("COM", "Songs-DB_Custom4", Id3FieldType.TEXT);
      CUSTOM4 = var42;
      ID3v22FieldKey var20 = new ID3v22FieldKey("COM", "Songs-DB_Custom5", Id3FieldType.TEXT);
      CUSTOM5 = var20;
      ID3v22FieldKey var81 = new ID3v22FieldKey("TPA", Id3FieldType.TEXT);
      DISC_NO = var81;
      ID3v22FieldKey var48 = new ID3v22FieldKey("TPS", Id3FieldType.TEXT);
      DISC_SUBTITLE = var48;
      ID3v22FieldKey var15 = new ID3v22FieldKey("TPA", Id3FieldType.TEXT);
      DISC_TOTAL = var15;
      ID3v22FieldKey var38 = new ID3v22FieldKey("TEN", Id3FieldType.TEXT);
      ENCODER = var38;
      ID3v22FieldKey var46 = new ID3v22FieldKey("TXX", "FBPM", Id3FieldType.TEXT);
      FBPM = var46;
      ID3v22FieldKey var17 = new ID3v22FieldKey("TCO", Id3FieldType.TEXT);
      GENRE = var17;
      ID3v22FieldKey var77 = new ID3v22FieldKey("TT1", Id3FieldType.TEXT);
      GROUPING = var77;
      ID3v22FieldKey var75 = new ID3v22FieldKey("TRC", Id3FieldType.TEXT);
      ISRC = var75;
      ID3v22FieldKey var74 = new ID3v22FieldKey("TCP", Id3FieldType.TEXT);
      IS_COMPILATION = var74;
      ID3v22FieldKey var49 = new ID3v22FieldKey("TKE", Id3FieldType.TEXT);
      KEY = var49;
      ID3v22FieldKey var12 = new ID3v22FieldKey("TLA", Id3FieldType.TEXT);
      LANGUAGE = var12;
      ID3v22FieldKey var18 = new ID3v22FieldKey("TXT", Id3FieldType.TEXT);
      LYRICIST = var18;
      ID3v22FieldKey var56 = new ID3v22FieldKey("ULT", Id3FieldType.TEXT);
      LYRICS = var56;
      ID3v22FieldKey var72 = new ID3v22FieldKey("TMT", Id3FieldType.TEXT);
      MEDIA = var72;
      ID3v22FieldKey var47 = new ID3v22FieldKey("TXX", "MOOD", Id3FieldType.TEXT);
      MOOD = var47;
      ID3v22FieldKey var41 = new ID3v22FieldKey("TXX", "MusicBrainz Artist Id", Id3FieldType.TEXT);
      MUSICBRAINZ_ARTISTID = var41;
      ID3v22FieldKey var30 = new ID3v22FieldKey("TXX", "MusicBrainz Disc Id", Id3FieldType.TEXT);
      MUSICBRAINZ_DISC_ID = var30;
      ID3v22FieldKey var68 = new ID3v22FieldKey("TXX", "MusicBrainz Original Album Id", Id3FieldType.TEXT);
      MUSICBRAINZ_ORIGINAL_RELEASEID = var68;
      ID3v22FieldKey var14 = new ID3v22FieldKey("TXX", "MusicBrainz Album Artist Id", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASEARTISTID = var14;
      ID3v22FieldKey var53 = new ID3v22FieldKey("TXX", "MusicBrainz Album Id", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASEID = var53;
      ID3v22FieldKey var33 = new ID3v22FieldKey("TXX", "MusicBrainz Album Release Country", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_COUNTRY = var33;
      ID3v22FieldKey var76 = new ID3v22FieldKey("TXX", "MusicBrainz Release Group Id", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_GROUP_ID = var76;
      ID3v22FieldKey var19 = new ID3v22FieldKey("TXX", "MusicBrainz Release Track Id", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_TRACK_ID = var19;
      ID3v22FieldKey var39 = new ID3v22FieldKey("TXX", "MusicBrainz Album Status", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_STATUS = var39;
      ID3v22FieldKey var70 = new ID3v22FieldKey("TXX", "MusicBrainz Album Type", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_TYPE = var70;
      ID3v22FieldKey var29 = new ID3v22FieldKey("UFI", "http://musicbrainz.org", Id3FieldType.TEXT);
      MUSICBRAINZ_TRACK_ID = var29;
      ID3v22FieldKey var32 = new ID3v22FieldKey("TXX", "MusicBrainz Work Id", Id3FieldType.TEXT);
      MUSICBRAINZ_WORK_ID = var32;
      ID3v22FieldKey var44 = new ID3v22FieldKey("TXX", "MusicIP PUID", Id3FieldType.TEXT);
      MUSICIP_ID = var44;
      ID3v22FieldKey var45 = new ID3v22FieldKey("COM", "Songs-DB_Occasion", Id3FieldType.TEXT);
      OCCASION = var45;
      ID3v22FieldKey var13 = new ID3v22FieldKey("TOT", Id3FieldType.TEXT);
      ORIGINAL_ALBUM = var13;
      ID3v22FieldKey var16 = new ID3v22FieldKey("TOA", Id3FieldType.TEXT);
      ORIGINAL_ARTIST = var16;
      ID3v22FieldKey var61 = new ID3v22FieldKey("TOL", Id3FieldType.TEXT);
      ORIGINAL_LYRICIST = var61;
      ID3v22FieldKey var1 = new ID3v22FieldKey("TOR", Id3FieldType.TEXT);
      ORIGINAL_YEAR = var1;
      ID3v22FieldKey var23 = new ID3v22FieldKey("COM", "Songs-DB_Preference", Id3FieldType.TEXT);
      QUALITY = var23;
      ID3v22FieldKey var66 = new ID3v22FieldKey("POP", Id3FieldType.TEXT);
      RATING = var66;
      ID3v22FieldKey var63 = new ID3v22FieldKey("TPB", Id3FieldType.TEXT);
      RECORD_LABEL = var63;
      ID3v22FieldKey var2 = new ID3v22FieldKey("TP4", Id3FieldType.TEXT);
      REMIXER = var2;
      ID3v22FieldKey var57 = new ID3v22FieldKey("TXX", "Script", Id3FieldType.TEXT);
      SCRIPT = var57;
      ID3v22FieldKey var80 = new ID3v22FieldKey("TT3", Id3FieldType.TEXT);
      SUBTITLE = var80;
      ID3v22FieldKey var35 = new ID3v22FieldKey("TXX", "TAGS", Id3FieldType.TEXT);
      TAGS = var35;
      ID3v22FieldKey var34 = new ID3v22FieldKey("COM", "Songs-DB_Tempo", Id3FieldType.TEXT);
      TEMPO = var34;
      ID3v22FieldKey var10 = new ID3v22FieldKey("TT2", Id3FieldType.TEXT);
      TITLE = var10;
      ID3v22FieldKey var52 = new ID3v22FieldKey("TST", Id3FieldType.TEXT);
      TITLE_SORT = var52;
      ID3v22FieldKey var58 = new ID3v22FieldKey("TRK", Id3FieldType.TEXT);
      TRACK = var58;
      ID3v22FieldKey var60 = new ID3v22FieldKey("TRK", Id3FieldType.TEXT);
      TRACK_TOTAL = var60;
      ID3v22FieldKey var55 = new ID3v22FieldKey("WXX", "DISCOGS_ARTIST", Id3FieldType.TEXT);
      URL_DISCOGS_ARTIST_SITE = var55;
      ID3v22FieldKey var54 = new ID3v22FieldKey("WXX", "DISCOGS_RELEASE", Id3FieldType.TEXT);
      URL_DISCOGS_RELEASE_SITE = var54;
      ID3v22FieldKey var64 = new ID3v22FieldKey("WXX", "LYRICS_SITE", Id3FieldType.TEXT);
      URL_LYRICS_SITE = var64;
      ID3v22FieldKey var69 = new ID3v22FieldKey("WAR", Id3FieldType.TEXT);
      URL_OFFICIAL_ARTIST_SITE = var69;
      ID3v22FieldKey var50 = new ID3v22FieldKey("WXX", "OFFICIAL_RELEASE", Id3FieldType.TEXT);
      URL_OFFICIAL_RELEASE_SITE = var50;
      ID3v22FieldKey var26 = new ID3v22FieldKey("WXX", "WIKIPEDIA_ARTIST", Id3FieldType.TEXT);
      URL_WIKIPEDIA_ARTIST_SITE = var26;
      ID3v22FieldKey var65 = new ID3v22FieldKey("WXX", "WIKIPEDIA_RELEASE", Id3FieldType.TEXT);
      URL_WIKIPEDIA_RELEASE_SITE = var65;
      ID3v22FieldKey var62 = new ID3v22FieldKey("TYE", Id3FieldType.TEXT);
      YEAR = var62;
      ID3v22FieldKey var67 = new ID3v22FieldKey("IPL", "engineer", Id3FieldType.TEXT);
      ENGINEER = var67;
      ID3v22FieldKey var43 = new ID3v22FieldKey("IPL", "producer", Id3FieldType.TEXT);
      PRODUCER = var43;
      ID3v22FieldKey var21 = new ID3v22FieldKey("IPL", "mix", Id3FieldType.TEXT);
      MIXER = var21;
      ID3v22FieldKey var5 = new ID3v22FieldKey("IPL", "DJ-mix", Id3FieldType.TEXT);
      DJMIXER = var5;
      ID3v22FieldKey var31 = new ID3v22FieldKey("IPL", "arranger", Id3FieldType.TEXT);
      ARRANGER = var31;
      ID3v22FieldKey var22 = new ID3v22FieldKey("TXX", "ARTISTS", Id3FieldType.TEXT);
      ARTISTS = var22;
      ID3v22FieldKey var27 = new ID3v22FieldKey("TXX", "Acoustid Fingerprint", Id3FieldType.TEXT);
      ACOUSTID_FINGERPRINT = var27;
      ID3v22FieldKey var36 = new ID3v22FieldKey("TXX", "Acoustid Id", Id3FieldType.TEXT);
      ACOUSTID_ID = var36;
      ID3v22FieldKey var73 = new ID3v22FieldKey("TXX", "Country", Id3FieldType.TEXT);
      COUNTRY = var73;
      $VALUES = new ID3v22FieldKey[]{
         var7,
         var25,
         var59,
         var28,
         var40,
         var11,
         var78,
         var79,
         var3,
         var6,
         var4,
         var8,
         var71,
         var24,
         var37,
         var9,
         var51,
         var0,
         var42,
         var20,
         var81,
         var48,
         var15,
         var38,
         var46,
         var17,
         var77,
         var75,
         var74,
         var49,
         var12,
         var18,
         var56,
         var72,
         var47,
         var41,
         var30,
         var68,
         var14,
         var53,
         var33,
         var76,
         var19,
         var39,
         var70,
         var29,
         var32,
         var44,
         var45,
         var13,
         var16,
         var61,
         var1,
         var23,
         var66,
         var63,
         var2,
         var57,
         var80,
         var35,
         var34,
         var10,
         var52,
         var58,
         var60,
         var55,
         var54,
         var64,
         var69,
         var50,
         var26,
         var65,
         var62,
         var67,
         var43,
         var21,
         var5,
         var31,
         var22,
         var27,
         var36,
         var73
      };
   }

   private ID3v22FieldKey(String var3, String var4, Id3FieldType var5) {
      this.frameId = var3;
      this.subId = var4;
      this.fieldType = var5;
      StringBuilder var6 = new StringBuilder();
      var6.append(var3);
      var6.append(":");
      var6.append(var4);
      this.fieldName = var6.toString();
   }

   private ID3v22FieldKey(String var3, Id3FieldType var4) {
      this.frameId = var3;
      this.fieldType = var4;
      this.fieldName = var3;
   }

   public String getFieldName() {
      return this.fieldName;
   }

   public Id3FieldType getFieldType() {
      return this.fieldType;
   }

   public String getFrameId() {
      return this.frameId;
   }

   public String getSubId() {
      return this.subId;
   }
}
