package org.jaudiotagger.tag.id3;

public enum ID3v24FieldKey {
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

   private static final ID3v24FieldKey[] $VALUES;
   private String fieldName;
   private Id3FieldType fieldType;
   private String frameId;
   private String subId;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      ID3v24FieldKey var6 = new ID3v24FieldKey("TALB", Id3FieldType.TEXT);
      ALBUM = var6;
      ID3v24FieldKey var0 = new ID3v24FieldKey("TPE2", Id3FieldType.TEXT);
      ALBUM_ARTIST = var0;
      ID3v24FieldKey var14 = new ID3v24FieldKey("TSO2", Id3FieldType.TEXT);
      ALBUM_ARTIST_SORT = var14;
      ID3v24FieldKey var24 = new ID3v24FieldKey("TSOA", Id3FieldType.TEXT);
      ALBUM_SORT = var24;
      ID3v24FieldKey var59 = new ID3v24FieldKey("TXXX", "ASIN", Id3FieldType.TEXT);
      AMAZON_ID = var59;
      ID3v24FieldKey var31 = new ID3v24FieldKey("TPE1", Id3FieldType.TEXT);
      ARTIST = var31;
      ID3v24FieldKey var75 = new ID3v24FieldKey("TSOP", Id3FieldType.TEXT);
      ARTIST_SORT = var75;
      ID3v24FieldKey var71 = new ID3v24FieldKey("TXXX", "BARCODE", Id3FieldType.TEXT);
      BARCODE = var71;
      ID3v24FieldKey var45 = new ID3v24FieldKey("TBPM", Id3FieldType.TEXT);
      BPM = var45;
      ID3v24FieldKey var50 = new ID3v24FieldKey("TXXX", "CATALOGNUMBER", Id3FieldType.TEXT);
      CATALOG_NO = var50;
      ID3v24FieldKey var48 = new ID3v24FieldKey("COMM", Id3FieldType.TEXT);
      COMMENT = var48;
      ID3v24FieldKey var23 = new ID3v24FieldKey("TCOM", Id3FieldType.TEXT);
      COMPOSER = var23;
      ID3v24FieldKey var17 = new ID3v24FieldKey("TSOC", Id3FieldType.TEXT);
      COMPOSER_SORT = var17;
      ID3v24FieldKey var55 = new ID3v24FieldKey("TPE3", Id3FieldType.TEXT);
      CONDUCTOR = var55;
      ID3v24FieldKey var42 = new ID3v24FieldKey("APIC", Id3FieldType.BINARY);
      COVER_ART = var42;
      ID3v24FieldKey var22 = new ID3v24FieldKey("COMM", "Songs-DB_Custom1", Id3FieldType.TEXT);
      CUSTOM1 = var22;
      ID3v24FieldKey var7 = new ID3v24FieldKey("COMM", "Songs-DB_Custom2", Id3FieldType.TEXT);
      CUSTOM2 = var7;
      ID3v24FieldKey var21 = new ID3v24FieldKey("COMM", "Songs-DB_Custom3", Id3FieldType.TEXT);
      CUSTOM3 = var21;
      ID3v24FieldKey var77 = new ID3v24FieldKey("COMM", "Songs-DB_Custom4", Id3FieldType.TEXT);
      CUSTOM4 = var77;
      ID3v24FieldKey var56 = new ID3v24FieldKey("COMM", "Songs-DB_Custom5", Id3FieldType.TEXT);
      CUSTOM5 = var56;
      ID3v24FieldKey var66 = new ID3v24FieldKey("TPOS", Id3FieldType.TEXT);
      DISC_NO = var66;
      ID3v24FieldKey var79 = new ID3v24FieldKey("TSST", Id3FieldType.TEXT);
      DISC_SUBTITLE = var79;
      ID3v24FieldKey var80 = new ID3v24FieldKey("TPOS", Id3FieldType.TEXT);
      DISC_TOTAL = var80;
      ID3v24FieldKey var9 = new ID3v24FieldKey("TENC", Id3FieldType.TEXT);
      ENCODER = var9;
      ID3v24FieldKey var3 = new ID3v24FieldKey("TXXX", "FBPM", Id3FieldType.TEXT);
      FBPM = var3;
      ID3v24FieldKey var44 = new ID3v24FieldKey("TCON", Id3FieldType.TEXT);
      GENRE = var44;
      ID3v24FieldKey var41 = new ID3v24FieldKey("TIT1", Id3FieldType.TEXT);
      GROUPING = var41;
      ID3v24FieldKey var19 = new ID3v24FieldKey("TSRC", Id3FieldType.TEXT);
      ISRC = var19;
      ID3v24FieldKey var39 = new ID3v24FieldKey("TCMP", Id3FieldType.TEXT);
      IS_COMPILATION = var39;
      ID3v24FieldKey var51 = new ID3v24FieldKey("TKEY", Id3FieldType.TEXT);
      KEY = var51;
      ID3v24FieldKey var68 = new ID3v24FieldKey("TLAN", Id3FieldType.TEXT);
      LANGUAGE = var68;
      ID3v24FieldKey var32 = new ID3v24FieldKey("TEXT", Id3FieldType.TEXT);
      LYRICIST = var32;
      ID3v24FieldKey var36 = new ID3v24FieldKey("USLT", Id3FieldType.TEXT);
      LYRICS = var36;
      ID3v24FieldKey var2 = new ID3v24FieldKey("TMED", Id3FieldType.TEXT);
      MEDIA = var2;
      ID3v24FieldKey var1 = new ID3v24FieldKey("TMOO", Id3FieldType.TEXT);
      MOOD = var1;
      ID3v24FieldKey var74 = new ID3v24FieldKey("TXXX", "MusicBrainz Artist Id", Id3FieldType.TEXT);
      MUSICBRAINZ_ARTISTID = var74;
      ID3v24FieldKey var72 = new ID3v24FieldKey("TXXX", "MusicBrainz Disc Id", Id3FieldType.TEXT);
      MUSICBRAINZ_DISC_ID = var72;
      ID3v24FieldKey var57 = new ID3v24FieldKey("TXXX", "MusicBrainz Original Album Id", Id3FieldType.TEXT);
      MUSICBRAINZ_ORIGINAL_RELEASEID = var57;
      ID3v24FieldKey var20 = new ID3v24FieldKey("TXXX", "MusicBrainz Album Artist Id", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASEARTISTID = var20;
      ID3v24FieldKey var25 = new ID3v24FieldKey("TXXX", "MusicBrainz Album Id", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASEID = var25;
      ID3v24FieldKey var60 = new ID3v24FieldKey("TXXX", "MusicBrainz Album Release Country", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_COUNTRY = var60;
      ID3v24FieldKey var10 = new ID3v24FieldKey("TXXX", "MusicBrainz Release Group Id", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_GROUP_ID = var10;
      ID3v24FieldKey var13 = new ID3v24FieldKey("TXXX", "MusicBrainz Release Track Id", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_TRACK_ID = var13;
      ID3v24FieldKey var15 = new ID3v24FieldKey("TXXX", "MusicBrainz Album Status", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_STATUS = var15;
      ID3v24FieldKey var11 = new ID3v24FieldKey("TXXX", "MusicBrainz Album Type", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_TYPE = var11;
      ID3v24FieldKey var53 = new ID3v24FieldKey("UFID", "http://musicbrainz.org", Id3FieldType.TEXT);
      MUSICBRAINZ_TRACK_ID = var53;
      ID3v24FieldKey var73 = new ID3v24FieldKey("TXXX", "MusicBrainz Work Id", Id3FieldType.TEXT);
      MUSICBRAINZ_WORK_ID = var73;
      ID3v24FieldKey var64 = new ID3v24FieldKey("TXXX", "MusicIP PUID", Id3FieldType.TEXT);
      MUSICIP_ID = var64;
      ID3v24FieldKey var26 = new ID3v24FieldKey("COMM", "Songs-DB_Occasion", Id3FieldType.TEXT);
      OCCASION = var26;
      ID3v24FieldKey var29 = new ID3v24FieldKey("TOAL", Id3FieldType.TEXT);
      ORIGINAL_ALBUM = var29;
      ID3v24FieldKey var62 = new ID3v24FieldKey("TOPE", Id3FieldType.TEXT);
      ORIGINAL_ARTIST = var62;
      ID3v24FieldKey var5 = new ID3v24FieldKey("TOLY", Id3FieldType.TEXT);
      ORIGINAL_LYRICIST = var5;
      ID3v24FieldKey var28 = new ID3v24FieldKey("TDOR", Id3FieldType.TEXT);
      ORIGINAL_YEAR = var28;
      ID3v24FieldKey var37 = new ID3v24FieldKey("COMM", "Songs-DB_Preference", Id3FieldType.TEXT);
      QUALITY = var37;
      ID3v24FieldKey var35 = new ID3v24FieldKey("POPM", Id3FieldType.TEXT);
      RATING = var35;
      ID3v24FieldKey var38 = new ID3v24FieldKey("TPUB", Id3FieldType.TEXT);
      RECORD_LABEL = var38;
      ID3v24FieldKey var27 = new ID3v24FieldKey("TPE4", Id3FieldType.TEXT);
      REMIXER = var27;
      ID3v24FieldKey var4 = new ID3v24FieldKey("TXXX", "Script", Id3FieldType.TEXT);
      SCRIPT = var4;
      ID3v24FieldKey var40 = new ID3v24FieldKey("TIT3", Id3FieldType.TEXT);
      SUBTITLE = var40;
      ID3v24FieldKey var16 = new ID3v24FieldKey("TXXX", "TAGS", Id3FieldType.TEXT);
      TAGS = var16;
      ID3v24FieldKey var76 = new ID3v24FieldKey("COMM", "Songs-DB_Tempo", Id3FieldType.TEXT);
      TEMPO = var76;
      ID3v24FieldKey var52 = new ID3v24FieldKey("TIT2", Id3FieldType.TEXT);
      TITLE = var52;
      ID3v24FieldKey var46 = new ID3v24FieldKey("TSOT", Id3FieldType.TEXT);
      TITLE_SORT = var46;
      ID3v24FieldKey var63 = new ID3v24FieldKey("TRCK", Id3FieldType.TEXT);
      TRACK = var63;
      ID3v24FieldKey var12 = new ID3v24FieldKey("TRCK", Id3FieldType.TEXT);
      TRACK_TOTAL = var12;
      ID3v24FieldKey var18 = new ID3v24FieldKey("WXXX", "DISCOGS_ARTIST", Id3FieldType.TEXT);
      URL_DISCOGS_ARTIST_SITE = var18;
      ID3v24FieldKey var67 = new ID3v24FieldKey("WXXX", "DISCOGS_RELEASE", Id3FieldType.TEXT);
      URL_DISCOGS_RELEASE_SITE = var67;
      ID3v24FieldKey var78 = new ID3v24FieldKey("WXXX", "LYRICS_SITE", Id3FieldType.TEXT);
      URL_LYRICS_SITE = var78;
      ID3v24FieldKey var69 = new ID3v24FieldKey("WOAR", Id3FieldType.TEXT);
      URL_OFFICIAL_ARTIST_SITE = var69;
      ID3v24FieldKey var34 = new ID3v24FieldKey("WXXX", "OFFICIAL_RELEASE", Id3FieldType.TEXT);
      URL_OFFICIAL_RELEASE_SITE = var34;
      ID3v24FieldKey var65 = new ID3v24FieldKey("WXXX", "WIKIPEDIA_ARTIST", Id3FieldType.TEXT);
      URL_WIKIPEDIA_ARTIST_SITE = var65;
      ID3v24FieldKey var54 = new ID3v24FieldKey("WXXX", "WIKIPEDIA_RELEASE", Id3FieldType.TEXT);
      URL_WIKIPEDIA_RELEASE_SITE = var54;
      ID3v24FieldKey var61 = new ID3v24FieldKey("TDRC", Id3FieldType.TEXT);
      YEAR = var61;
      ID3v24FieldKey var33 = new ID3v24FieldKey("TIPL", "engineer", Id3FieldType.TEXT);
      ENGINEER = var33;
      ID3v24FieldKey var70 = new ID3v24FieldKey("TIPL", "producer", Id3FieldType.TEXT);
      PRODUCER = var70;
      ID3v24FieldKey var8 = new ID3v24FieldKey("TIPL", "mix", Id3FieldType.TEXT);
      MIXER = var8;
      ID3v24FieldKey var58 = new ID3v24FieldKey("TIPL", "DJ-mix", Id3FieldType.TEXT);
      DJMIXER = var58;
      ID3v24FieldKey var49 = new ID3v24FieldKey("TIPL", "arranger", Id3FieldType.TEXT);
      ARRANGER = var49;
      ID3v24FieldKey var81 = new ID3v24FieldKey("TXXX", "ARTISTS", Id3FieldType.TEXT);
      ARTISTS = var81;
      ID3v24FieldKey var30 = new ID3v24FieldKey("TXXX", "Acoustid Fingerprint", Id3FieldType.TEXT);
      ACOUSTID_FINGERPRINT = var30;
      ID3v24FieldKey var43 = new ID3v24FieldKey("TXXX", "Acoustid Id", Id3FieldType.TEXT);
      ACOUSTID_ID = var43;
      ID3v24FieldKey var47 = new ID3v24FieldKey("TXXX", "Country", Id3FieldType.TEXT);
      COUNTRY = var47;
      $VALUES = new ID3v24FieldKey[]{
         var6,
         var0,
         var14,
         var24,
         var59,
         var31,
         var75,
         var71,
         var45,
         var50,
         var48,
         var23,
         var17,
         var55,
         var42,
         var22,
         var7,
         var21,
         var77,
         var56,
         var66,
         var79,
         var80,
         var9,
         var3,
         var44,
         var41,
         var19,
         var39,
         var51,
         var68,
         var32,
         var36,
         var2,
         var1,
         var74,
         var72,
         var57,
         var20,
         var25,
         var60,
         var10,
         var13,
         var15,
         var11,
         var53,
         var73,
         var64,
         var26,
         var29,
         var62,
         var5,
         var28,
         var37,
         var35,
         var38,
         var27,
         var4,
         var40,
         var16,
         var76,
         var52,
         var46,
         var63,
         var12,
         var18,
         var67,
         var78,
         var69,
         var34,
         var65,
         var54,
         var61,
         var33,
         var70,
         var8,
         var58,
         var49,
         var81,
         var30,
         var43,
         var47
      };
   }

   private ID3v24FieldKey(String var3, String var4, Id3FieldType var5) {
      this.frameId = var3;
      this.subId = var4;
      this.fieldType = var5;
      StringBuilder var6 = new StringBuilder();
      var6.append(var3);
      var6.append(":");
      var6.append(var4);
      this.fieldName = var6.toString();
   }

   private ID3v24FieldKey(String var3, Id3FieldType var4) {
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
