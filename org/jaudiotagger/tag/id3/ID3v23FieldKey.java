package org.jaudiotagger.tag.id3;

public enum ID3v23FieldKey {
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

   private static final ID3v23FieldKey[] $VALUES;
   private String fieldName;
   private Id3FieldType fieldType;
   private String frameId;
   private String subId;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      ID3v23FieldKey var18 = new ID3v23FieldKey("TALB", Id3FieldType.TEXT);
      ALBUM = var18;
      ID3v23FieldKey var71 = new ID3v23FieldKey("TPE2", Id3FieldType.TEXT);
      ALBUM_ARTIST = var71;
      ID3v23FieldKey var22 = new ID3v23FieldKey("TSO2", Id3FieldType.TEXT);
      ALBUM_ARTIST_SORT = var22;
      ID3v23FieldKey var81 = new ID3v23FieldKey("TSOA", Id3FieldType.TEXT);
      ALBUM_SORT = var81;
      ID3v23FieldKey var11 = new ID3v23FieldKey("TXXX", "ASIN", Id3FieldType.TEXT);
      AMAZON_ID = var11;
      ID3v23FieldKey var44 = new ID3v23FieldKey("TPE1", Id3FieldType.TEXT);
      ARTIST = var44;
      ID3v23FieldKey var15 = new ID3v23FieldKey("TSOP", Id3FieldType.TEXT);
      ARTIST_SORT = var15;
      ID3v23FieldKey var33 = new ID3v23FieldKey("TXXX", "BARCODE", Id3FieldType.TEXT);
      BARCODE = var33;
      ID3v23FieldKey var27 = new ID3v23FieldKey("TBPM", Id3FieldType.TEXT);
      BPM = var27;
      ID3v23FieldKey var20 = new ID3v23FieldKey("TXXX", "CATALOGNUMBER", Id3FieldType.TEXT);
      CATALOG_NO = var20;
      ID3v23FieldKey var17 = new ID3v23FieldKey("COMM", Id3FieldType.TEXT);
      COMMENT = var17;
      ID3v23FieldKey var76 = new ID3v23FieldKey("TCOM", Id3FieldType.TEXT);
      COMPOSER = var76;
      ID3v23FieldKey var1 = new ID3v23FieldKey("TSOC", Id3FieldType.TEXT);
      COMPOSER_SORT = var1;
      ID3v23FieldKey var50 = new ID3v23FieldKey("TPE3", Id3FieldType.TEXT);
      CONDUCTOR = var50;
      ID3v23FieldKey var51 = new ID3v23FieldKey("APIC", Id3FieldType.BINARY);
      COVER_ART = var51;
      ID3v23FieldKey var64 = new ID3v23FieldKey("COMM", "Songs-DB_Custom1", Id3FieldType.TEXT);
      CUSTOM1 = var64;
      ID3v23FieldKey var46 = new ID3v23FieldKey("COMM", "Songs-DB_Custom2", Id3FieldType.TEXT);
      CUSTOM2 = var46;
      ID3v23FieldKey var26 = new ID3v23FieldKey("COMM", "Songs-DB_Custom3", Id3FieldType.TEXT);
      CUSTOM3 = var26;
      ID3v23FieldKey var31 = new ID3v23FieldKey("COMM", "Songs-DB_Custom4", Id3FieldType.TEXT);
      CUSTOM4 = var31;
      ID3v23FieldKey var69 = new ID3v23FieldKey("COMM", "Songs-DB_Custom5", Id3FieldType.TEXT);
      CUSTOM5 = var69;
      ID3v23FieldKey var5 = new ID3v23FieldKey("TPOS", Id3FieldType.TEXT);
      DISC_NO = var5;
      ID3v23FieldKey var34 = new ID3v23FieldKey("TSST", Id3FieldType.TEXT);
      DISC_SUBTITLE = var34;
      ID3v23FieldKey var19 = new ID3v23FieldKey("TPOS", Id3FieldType.TEXT);
      DISC_TOTAL = var19;
      ID3v23FieldKey var12 = new ID3v23FieldKey("TENC", Id3FieldType.TEXT);
      ENCODER = var12;
      ID3v23FieldKey var40 = new ID3v23FieldKey("TXXX", "FBPM", Id3FieldType.TEXT);
      FBPM = var40;
      ID3v23FieldKey var21 = new ID3v23FieldKey("TCON", Id3FieldType.TEXT);
      GENRE = var21;
      ID3v23FieldKey var35 = new ID3v23FieldKey("TIT1", Id3FieldType.TEXT);
      GROUPING = var35;
      ID3v23FieldKey var2 = new ID3v23FieldKey("TSRC", Id3FieldType.TEXT);
      ISRC = var2;
      ID3v23FieldKey var7 = new ID3v23FieldKey("TCMP", Id3FieldType.TEXT);
      IS_COMPILATION = var7;
      ID3v23FieldKey var66 = new ID3v23FieldKey("TKEY", Id3FieldType.TEXT);
      KEY = var66;
      ID3v23FieldKey var0 = new ID3v23FieldKey("TLAN", Id3FieldType.TEXT);
      LANGUAGE = var0;
      ID3v23FieldKey var16 = new ID3v23FieldKey("TEXT", Id3FieldType.TEXT);
      LYRICIST = var16;
      ID3v23FieldKey var52 = new ID3v23FieldKey("USLT", Id3FieldType.TEXT);
      LYRICS = var52;
      ID3v23FieldKey var57 = new ID3v23FieldKey("TMED", Id3FieldType.TEXT);
      MEDIA = var57;
      ID3v23FieldKey var25 = new ID3v23FieldKey("TXXX", "MOOD", Id3FieldType.TEXT);
      MOOD = var25;
      ID3v23FieldKey var48 = new ID3v23FieldKey("TXXX", "MusicBrainz Artist Id", Id3FieldType.TEXT);
      MUSICBRAINZ_ARTISTID = var48;
      ID3v23FieldKey var59 = new ID3v23FieldKey("TXXX", "MusicBrainz Disc Id", Id3FieldType.TEXT);
      MUSICBRAINZ_DISC_ID = var59;
      ID3v23FieldKey var23 = new ID3v23FieldKey("TXXX", "MusicBrainz Original Album Id", Id3FieldType.TEXT);
      MUSICBRAINZ_ORIGINAL_RELEASEID = var23;
      ID3v23FieldKey var55 = new ID3v23FieldKey("TXXX", "MusicBrainz Album Artist Id", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASEARTISTID = var55;
      ID3v23FieldKey var4 = new ID3v23FieldKey("TXXX", "MusicBrainz Album Id", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASEID = var4;
      ID3v23FieldKey var42 = new ID3v23FieldKey("TXXX", "MusicBrainz Album Release Country", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_COUNTRY = var42;
      ID3v23FieldKey var70 = new ID3v23FieldKey("TXXX", "MusicBrainz Release Group Id", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_GROUP_ID = var70;
      ID3v23FieldKey var9 = new ID3v23FieldKey("TXXX", "MusicBrainz Release Track Id", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_TRACK_ID = var9;
      ID3v23FieldKey var77 = new ID3v23FieldKey("TXXX", "MusicBrainz Album Status", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_STATUS = var77;
      ID3v23FieldKey var58 = new ID3v23FieldKey("TXXX", "MusicBrainz Album Type", Id3FieldType.TEXT);
      MUSICBRAINZ_RELEASE_TYPE = var58;
      ID3v23FieldKey var56 = new ID3v23FieldKey("UFID", "http://musicbrainz.org", Id3FieldType.TEXT);
      MUSICBRAINZ_TRACK_ID = var56;
      ID3v23FieldKey var45 = new ID3v23FieldKey("TXXX", "MusicBrainz Work Id", Id3FieldType.TEXT);
      MUSICBRAINZ_WORK_ID = var45;
      ID3v23FieldKey var28 = new ID3v23FieldKey("TXXX", "MusicIP PUID", Id3FieldType.TEXT);
      MUSICIP_ID = var28;
      ID3v23FieldKey var10 = new ID3v23FieldKey("COMM", "Songs-DB_Occasion", Id3FieldType.TEXT);
      OCCASION = var10;
      ID3v23FieldKey var79 = new ID3v23FieldKey("TOAL", Id3FieldType.TEXT);
      ORIGINAL_ALBUM = var79;
      ID3v23FieldKey var38 = new ID3v23FieldKey("TOPE", Id3FieldType.TEXT);
      ORIGINAL_ARTIST = var38;
      ID3v23FieldKey var47 = new ID3v23FieldKey("TOLY", Id3FieldType.TEXT);
      ORIGINAL_LYRICIST = var47;
      ID3v23FieldKey var74 = new ID3v23FieldKey("TORY", Id3FieldType.TEXT);
      ORIGINAL_YEAR = var74;
      ID3v23FieldKey var8 = new ID3v23FieldKey("COMM", "Songs-DB_Preference", Id3FieldType.TEXT);
      QUALITY = var8;
      ID3v23FieldKey var43 = new ID3v23FieldKey("POPM", Id3FieldType.TEXT);
      RATING = var43;
      ID3v23FieldKey var60 = new ID3v23FieldKey("TPUB", Id3FieldType.TEXT);
      RECORD_LABEL = var60;
      ID3v23FieldKey var78 = new ID3v23FieldKey("TPE4", Id3FieldType.TEXT);
      REMIXER = var78;
      ID3v23FieldKey var13 = new ID3v23FieldKey("TXXX", "Script", Id3FieldType.TEXT);
      SCRIPT = var13;
      ID3v23FieldKey var24 = new ID3v23FieldKey("TIT3", Id3FieldType.TEXT);
      SUBTITLE = var24;
      ID3v23FieldKey var67 = new ID3v23FieldKey("TXXX", "TAGS", Id3FieldType.TEXT);
      TAGS = var67;
      ID3v23FieldKey var49 = new ID3v23FieldKey("COMM", "Songs-DB_Tempo", Id3FieldType.TEXT);
      TEMPO = var49;
      ID3v23FieldKey var80 = new ID3v23FieldKey("TIT2", Id3FieldType.TEXT);
      TITLE = var80;
      ID3v23FieldKey var63 = new ID3v23FieldKey("TSOT", Id3FieldType.TEXT);
      TITLE_SORT = var63;
      ID3v23FieldKey var36 = new ID3v23FieldKey("TRCK", Id3FieldType.TEXT);
      TRACK = var36;
      ID3v23FieldKey var39 = new ID3v23FieldKey("TRCK", Id3FieldType.TEXT);
      TRACK_TOTAL = var39;
      ID3v23FieldKey var29 = new ID3v23FieldKey("WXXX", "DISCOGS_ARTIST", Id3FieldType.TEXT);
      URL_DISCOGS_ARTIST_SITE = var29;
      ID3v23FieldKey var65 = new ID3v23FieldKey("WXXX", "DISCOGS_RELEASE", Id3FieldType.TEXT);
      URL_DISCOGS_RELEASE_SITE = var65;
      ID3v23FieldKey var61 = new ID3v23FieldKey("WXXX", "LYRICS_SITE", Id3FieldType.TEXT);
      URL_LYRICS_SITE = var61;
      ID3v23FieldKey var75 = new ID3v23FieldKey("WOAR", Id3FieldType.TEXT);
      URL_OFFICIAL_ARTIST_SITE = var75;
      ID3v23FieldKey var54 = new ID3v23FieldKey("WXXX", "OFFICIAL_RELEASE", Id3FieldType.TEXT);
      URL_OFFICIAL_RELEASE_SITE = var54;
      ID3v23FieldKey var6 = new ID3v23FieldKey("WXXX", "WIKIPEDIA_ARTIST", Id3FieldType.TEXT);
      URL_WIKIPEDIA_ARTIST_SITE = var6;
      ID3v23FieldKey var62 = new ID3v23FieldKey("WXXX", "WIKIPEDIA_RELEASE", Id3FieldType.TEXT);
      URL_WIKIPEDIA_RELEASE_SITE = var62;
      ID3v23FieldKey var41 = new ID3v23FieldKey("TYER", Id3FieldType.TEXT);
      YEAR = var41;
      ID3v23FieldKey var32 = new ID3v23FieldKey("IPLS", "engineer", Id3FieldType.TEXT);
      ENGINEER = var32;
      ID3v23FieldKey var3 = new ID3v23FieldKey("IPLS", "producer", Id3FieldType.TEXT);
      PRODUCER = var3;
      ID3v23FieldKey var72 = new ID3v23FieldKey("IPLS", "mix", Id3FieldType.TEXT);
      MIXER = var72;
      ID3v23FieldKey var14 = new ID3v23FieldKey("IPLS", "DJ-mix", Id3FieldType.TEXT);
      DJMIXER = var14;
      ID3v23FieldKey var68 = new ID3v23FieldKey("IPLS", "arranger", Id3FieldType.TEXT);
      ARRANGER = var68;
      ID3v23FieldKey var53 = new ID3v23FieldKey("TXXX", "ARTISTS", Id3FieldType.TEXT);
      ARTISTS = var53;
      ID3v23FieldKey var30 = new ID3v23FieldKey("TXXX", "Acoustid Fingerprint", Id3FieldType.TEXT);
      ACOUSTID_FINGERPRINT = var30;
      ID3v23FieldKey var73 = new ID3v23FieldKey("TXXX", "Acoustid Id", Id3FieldType.TEXT);
      ACOUSTID_ID = var73;
      ID3v23FieldKey var37 = new ID3v23FieldKey("TXXX", "Country", Id3FieldType.TEXT);
      COUNTRY = var37;
      $VALUES = new ID3v23FieldKey[]{
         var18,
         var71,
         var22,
         var81,
         var11,
         var44,
         var15,
         var33,
         var27,
         var20,
         var17,
         var76,
         var1,
         var50,
         var51,
         var64,
         var46,
         var26,
         var31,
         var69,
         var5,
         var34,
         var19,
         var12,
         var40,
         var21,
         var35,
         var2,
         var7,
         var66,
         var0,
         var16,
         var52,
         var57,
         var25,
         var48,
         var59,
         var23,
         var55,
         var4,
         var42,
         var70,
         var9,
         var77,
         var58,
         var56,
         var45,
         var28,
         var10,
         var79,
         var38,
         var47,
         var74,
         var8,
         var43,
         var60,
         var78,
         var13,
         var24,
         var67,
         var49,
         var80,
         var63,
         var36,
         var39,
         var29,
         var65,
         var61,
         var75,
         var54,
         var6,
         var62,
         var41,
         var32,
         var3,
         var72,
         var14,
         var68,
         var53,
         var30,
         var73,
         var37
      };
   }

   private ID3v23FieldKey(String var3, String var4, Id3FieldType var5) {
      this.frameId = var3;
      this.subId = var4;
      this.fieldType = var5;
      StringBuilder var6 = new StringBuilder();
      var6.append(var3);
      var6.append(":");
      var6.append(var4);
      this.fieldName = var6.toString();
   }

   private ID3v23FieldKey(String var3, Id3FieldType var4) {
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
