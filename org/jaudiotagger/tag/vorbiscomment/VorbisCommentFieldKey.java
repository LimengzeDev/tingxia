package org.jaudiotagger.tag.vorbiscomment;

import java.util.EnumSet;
import org.jaudiotagger.tag.reference.Tagger;

public enum VorbisCommentFieldKey {
   ACOUSTID_FINGERPRINT,
   ACOUSTID_ID,
   ALBUM,
   ALBUMARTIST,
   ALBUMARTISTSORT,
   ALBUMSORT,
   ALBUM_ARTIST,
   ARRANGER,
   ARTIST,
   ARTISTS,
   ARTISTSORT,
   ASIN,
   BARCODE,
   BPM,
   CATALOGNUMBER,
   COMMENT,
   COMPILATION,
   COMPOSER,
   COMPOSERSORT,
   CONDUCTOR,
   CONTACT,
   COPYRIGHT,
   COUNTRY,
   COVERART,
   COVERARTMIME,
   CUSTOM1,
   CUSTOM2,
   CUSTOM3,
   CUSTOM4,
   CUSTOM5,
   DATE,
   DESCRIPTION,
   DISCNUMBER,
   DISCSUBTITLE,
   DISCTOTAL,
   DJMIXER,
   ENCODEDBY,
   ENCODER,
   ENGINEER,
   ENSEMBLE,
   FBPM,
   GENRE,
   GROUPING,
   ISRC,
   KEY,
   LABEL,
   LANGUAGE,
   LICENSE,
   LOCATION,
   LYRICIST,
   LYRICS,
   MEDIA,
   METADATA_BLOCK_PICTURE,
   MIXER,
   MOOD,
   MUSICBRAINZ_ALBUMARTISTID,
   MUSICBRAINZ_ALBUMID,
   MUSICBRAINZ_ALBUMSTATUS,
   MUSICBRAINZ_ALBUMTYPE,
   MUSICBRAINZ_ARTISTID,
   MUSICBRAINZ_DISCID,
   MUSICBRAINZ_ORIGINAL_ALBUMID,
   MUSICBRAINZ_RELEASEGROUPID,
   MUSICBRAINZ_RELEASETRACKID,
   MUSICBRAINZ_TRACKID,
   MUSICBRAINZ_WORKID,
   MUSICIP_PUID,
   OCCASION,
   ORGANIZATION,
   ORIGINAL_ALBUM,
   ORIGINAL_ARTIST,
   ORIGINAL_LYRICIST,
   ORIGINAL_YEAR,
   PERFORMER,
   PRODUCER,
   PRODUCTNUMBER,
   QUALITY,
   RATING,
   RELEASECOUNTRY,
   REMIXER,
   SCRIPT,
   SOURCEMEDIA,
   SUBTITLE,
   TAGS,
   TEMPO,
   TITLE,
   TITLESORT,
   TRACKNUMBER,
   TRACKTOTAL,
   URL_DISCOGS_ARTIST_SITE,
   URL_DISCOGS_RELEASE_SITE,
   URL_LYRICS_SITE,
   URL_OFFICIAL_ARTIST_SITE,
   URL_OFFICIAL_RELEASE_SITE,
   URL_WIKIPEDIA_ARTIST_SITE,
   URL_WIKIPEDIA_RELEASE_SITE,
   VENDOR,
   VERSION;

   private static final VorbisCommentFieldKey[] $VALUES;
   private String fieldName;
   private EnumSet<Tagger> taggers;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      VorbisCommentFieldKey var6 = new VorbisCommentFieldKey("ALBUM", EnumSet.of(Tagger.XIPH, Tagger.PICARD, Tagger.JAIKOZ));
      ALBUM = var6;
      VorbisCommentFieldKey var89 = new VorbisCommentFieldKey("ALBUMARTIST", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      ALBUMARTIST = var89;
      VorbisCommentFieldKey var21 = new VorbisCommentFieldKey("ALBUM_ARTIST", EnumSet.of(Tagger.MEDIA_MONKEY));
      ALBUM_ARTIST = var21;
      VorbisCommentFieldKey var52 = new VorbisCommentFieldKey("ALBUMARTISTSORT", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      ALBUMARTISTSORT = var52;
      VorbisCommentFieldKey var65 = new VorbisCommentFieldKey("ALBUMSORT", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      ALBUMSORT = var65;
      VorbisCommentFieldKey var59 = new VorbisCommentFieldKey("ARTIST", EnumSet.of(Tagger.XIPH, Tagger.PICARD, Tagger.JAIKOZ));
      ARTIST = var59;
      VorbisCommentFieldKey var36 = new VorbisCommentFieldKey("ARTISTS", EnumSet.of(Tagger.JAIKOZ));
      ARTISTS = var36;
      VorbisCommentFieldKey var75 = new VorbisCommentFieldKey("ARTISTSORT", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      ARTISTSORT = var75;
      VorbisCommentFieldKey var13 = new VorbisCommentFieldKey("ASIN", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      ASIN = var13;
      VorbisCommentFieldKey var2 = new VorbisCommentFieldKey("BARCODE", EnumSet.of(Tagger.JAIKOZ));
      BARCODE = var2;
      VorbisCommentFieldKey var56 = new VorbisCommentFieldKey("BPM", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      BPM = var56;
      VorbisCommentFieldKey var38 = new VorbisCommentFieldKey("CATALOGNUMBER", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      CATALOGNUMBER = var38;
      VorbisCommentFieldKey var51 = new VorbisCommentFieldKey("COMMENT", EnumSet.of(Tagger.PICARD));
      COMMENT = var51;
      VorbisCommentFieldKey var74 = new VorbisCommentFieldKey("COMPILATION", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      COMPILATION = var74;
      VorbisCommentFieldKey var97 = new VorbisCommentFieldKey("COMPOSER", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      COMPOSER = var97;
      VorbisCommentFieldKey var29 = new VorbisCommentFieldKey("COMPOSERSORT", EnumSet.of(Tagger.JAIKOZ));
      COMPOSERSORT = var29;
      VorbisCommentFieldKey var60 = new VorbisCommentFieldKey("CONDUCTOR", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      CONDUCTOR = var60;
      VorbisCommentFieldKey var40 = new VorbisCommentFieldKey("CONTACT", EnumSet.of(Tagger.XIPH));
      CONTACT = var40;
      VorbisCommentFieldKey var85 = new VorbisCommentFieldKey("COPYRIGHT", EnumSet.of(Tagger.XIPH, Tagger.PICARD, Tagger.JAIKOZ));
      COPYRIGHT = var85;
      VorbisCommentFieldKey var92 = new VorbisCommentFieldKey("COVERART", EnumSet.of(Tagger.JAIKOZ));
      COVERART = var92;
      VorbisCommentFieldKey var0 = new VorbisCommentFieldKey("COVERARTMIME", EnumSet.of(Tagger.JAIKOZ));
      COVERARTMIME = var0;
      VorbisCommentFieldKey var48 = new VorbisCommentFieldKey("CUSTOM1", EnumSet.of(Tagger.MEDIA_MONKEY));
      CUSTOM1 = var48;
      VorbisCommentFieldKey var49 = new VorbisCommentFieldKey("CUSTOM2", EnumSet.of(Tagger.MEDIA_MONKEY));
      CUSTOM2 = var49;
      VorbisCommentFieldKey var18 = new VorbisCommentFieldKey("CUSTOM3", EnumSet.of(Tagger.MEDIA_MONKEY));
      CUSTOM3 = var18;
      VorbisCommentFieldKey var87 = new VorbisCommentFieldKey("CUSTOM4", EnumSet.of(Tagger.MEDIA_MONKEY));
      CUSTOM4 = var87;
      VorbisCommentFieldKey var35 = new VorbisCommentFieldKey("CUSTOM5", EnumSet.of(Tagger.MEDIA_MONKEY));
      CUSTOM5 = var35;
      VorbisCommentFieldKey var1 = new VorbisCommentFieldKey("DATE", EnumSet.of(Tagger.XIPH, Tagger.PICARD, Tagger.JAIKOZ));
      DATE = var1;
      VorbisCommentFieldKey var80 = new VorbisCommentFieldKey("DESCRIPTION", EnumSet.of(Tagger.XIPH));
      DESCRIPTION = var80;
      VorbisCommentFieldKey var14 = new VorbisCommentFieldKey("DISCNUMBER", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      DISCNUMBER = var14;
      VorbisCommentFieldKey var84 = new VorbisCommentFieldKey("DISCSUBTITLE", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      DISCSUBTITLE = var84;
      VorbisCommentFieldKey var78 = new VorbisCommentFieldKey("DISCTOTAL", EnumSet.of(Tagger.XIPH, Tagger.PICARD));
      DISCTOTAL = var78;
      VorbisCommentFieldKey var3 = new VorbisCommentFieldKey("ENCODEDBY", EnumSet.of(Tagger.PICARD));
      ENCODEDBY = var3;
      VorbisCommentFieldKey var45 = new VorbisCommentFieldKey("ENCODER");
      ENCODER = var45;
      VorbisCommentFieldKey var53 = new VorbisCommentFieldKey("ENSEMBLE", EnumSet.of(Tagger.MEDIA_MONKEY));
      ENSEMBLE = var53;
      VorbisCommentFieldKey var25 = new VorbisCommentFieldKey("FBPM", EnumSet.of(Tagger.BEATUNES));
      FBPM = var25;
      VorbisCommentFieldKey var23 = new VorbisCommentFieldKey("GENRE", EnumSet.of(Tagger.XIPH, Tagger.PICARD, Tagger.JAIKOZ));
      GENRE = var23;
      VorbisCommentFieldKey var58 = new VorbisCommentFieldKey("GROUPING", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      GROUPING = var58;
      VorbisCommentFieldKey var30 = new VorbisCommentFieldKey("ISRC", EnumSet.of(Tagger.XIPH, Tagger.PICARD, Tagger.JAIKOZ));
      ISRC = var30;
      VorbisCommentFieldKey var31 = new VorbisCommentFieldKey("KEY");
      KEY = var31;
      VorbisCommentFieldKey var88 = new VorbisCommentFieldKey("LABEL", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      LABEL = var88;
      VorbisCommentFieldKey var8 = new VorbisCommentFieldKey("LANGUAGE");
      LANGUAGE = var8;
      VorbisCommentFieldKey var47 = new VorbisCommentFieldKey("LICENSE", EnumSet.of(Tagger.XIPH));
      LICENSE = var47;
      VorbisCommentFieldKey var19 = new VorbisCommentFieldKey("LOCATION", EnumSet.of(Tagger.XIPH));
      LOCATION = var19;
      VorbisCommentFieldKey var82 = new VorbisCommentFieldKey("LYRICIST", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      LYRICIST = var82;
      VorbisCommentFieldKey var43 = new VorbisCommentFieldKey("LYRICS", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      LYRICS = var43;
      VorbisCommentFieldKey var32 = new VorbisCommentFieldKey("MEDIA", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      MEDIA = var32;
      VorbisCommentFieldKey var11 = new VorbisCommentFieldKey("METADATA_BLOCK_PICTURE", EnumSet.of(Tagger.XIPH));
      METADATA_BLOCK_PICTURE = var11;
      VorbisCommentFieldKey var37 = new VorbisCommentFieldKey("MOOD", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      MOOD = var37;
      VorbisCommentFieldKey var41 = new VorbisCommentFieldKey("MUSICBRAINZ_ALBUMARTISTID", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      MUSICBRAINZ_ALBUMARTISTID = var41;
      VorbisCommentFieldKey var9 = new VorbisCommentFieldKey("MUSICBRAINZ_ALBUMID", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      MUSICBRAINZ_ALBUMID = var9;
      VorbisCommentFieldKey var94 = new VorbisCommentFieldKey("MUSICBRAINZ_ALBUMSTATUS", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      MUSICBRAINZ_ALBUMSTATUS = var94;
      VorbisCommentFieldKey var44 = new VorbisCommentFieldKey("MUSICBRAINZ_ALBUMTYPE", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      MUSICBRAINZ_ALBUMTYPE = var44;
      VorbisCommentFieldKey var90 = new VorbisCommentFieldKey("MUSICBRAINZ_ARTISTID", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      MUSICBRAINZ_ARTISTID = var90;
      VorbisCommentFieldKey var28 = new VorbisCommentFieldKey("MUSICBRAINZ_DISCID", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      MUSICBRAINZ_DISCID = var28;
      VorbisCommentFieldKey var76 = new VorbisCommentFieldKey("MUSICBRAINZ_ORIGINALALBUMID", EnumSet.of(Tagger.JAIKOZ));
      MUSICBRAINZ_ORIGINAL_ALBUMID = var76;
      VorbisCommentFieldKey var17 = new VorbisCommentFieldKey("MUSICBRAINZ_RELEASEGROUPID", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      MUSICBRAINZ_RELEASEGROUPID = var17;
      VorbisCommentFieldKey var61 = new VorbisCommentFieldKey("MUSICBRAINZ_TRACKID", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      MUSICBRAINZ_TRACKID = var61;
      VorbisCommentFieldKey var77 = new VorbisCommentFieldKey("MUSICBRAINZ_RELEASETRACKID", EnumSet.of(Tagger.JAIKOZ));
      MUSICBRAINZ_RELEASETRACKID = var77;
      VorbisCommentFieldKey var79 = new VorbisCommentFieldKey("MUSICBRAINZ_WORKID", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      MUSICBRAINZ_WORKID = var79;
      VorbisCommentFieldKey var64 = new VorbisCommentFieldKey("MUSICIP_PUID", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      MUSICIP_PUID = var64;
      VorbisCommentFieldKey var26 = new VorbisCommentFieldKey("OCCASION", EnumSet.of(Tagger.MEDIA_MONKEY));
      OCCASION = var26;
      VorbisCommentFieldKey var39 = new VorbisCommentFieldKey("ORGANIZATION", EnumSet.of(Tagger.XIPH));
      ORGANIZATION = var39;
      VorbisCommentFieldKey var69 = new VorbisCommentFieldKey("ORIGINAL ALBUM", EnumSet.of(Tagger.JAIKOZ, Tagger.MEDIA_MONKEY));
      ORIGINAL_ALBUM = var69;
      VorbisCommentFieldKey var86 = new VorbisCommentFieldKey("ORIGINAL ARTIST", EnumSet.of(Tagger.JAIKOZ, Tagger.MEDIA_MONKEY));
      ORIGINAL_ARTIST = var86;
      VorbisCommentFieldKey var54 = new VorbisCommentFieldKey("ORIGINAL LYRICIST", EnumSet.of(Tagger.MEDIA_MONKEY));
      ORIGINAL_LYRICIST = var54;
      VorbisCommentFieldKey var20 = new VorbisCommentFieldKey("ORIGINAL YEAR", EnumSet.of(Tagger.JAIKOZ, Tagger.MEDIA_MONKEY));
      ORIGINAL_YEAR = var20;
      VorbisCommentFieldKey var42 = new VorbisCommentFieldKey("PERFORMER", EnumSet.of(Tagger.XIPH, Tagger.PICARD));
      PERFORMER = var42;
      VorbisCommentFieldKey var12 = new VorbisCommentFieldKey("PRODUCTNUMBER", EnumSet.of(Tagger.XIPH));
      PRODUCTNUMBER = var12;
      VorbisCommentFieldKey var15 = new VorbisCommentFieldKey("QUALITY", EnumSet.of(Tagger.MEDIA_MONKEY));
      QUALITY = var15;
      VorbisCommentFieldKey var62 = new VorbisCommentFieldKey("RATING", EnumSet.of(Tagger.MEDIA_MONKEY));
      RATING = var62;
      VorbisCommentFieldKey var27 = new VorbisCommentFieldKey("RELEASECOUNTRY", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      RELEASECOUNTRY = var27;
      VorbisCommentFieldKey var72 = new VorbisCommentFieldKey("REMIXER", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      REMIXER = var72;
      VorbisCommentFieldKey var34 = new VorbisCommentFieldKey("SCRIPT", EnumSet.of(Tagger.JAIKOZ));
      SCRIPT = var34;
      VorbisCommentFieldKey var67 = new VorbisCommentFieldKey("SOURCEMEDIA", EnumSet.of(Tagger.XIPH));
      SOURCEMEDIA = var67;
      VorbisCommentFieldKey var83 = new VorbisCommentFieldKey("SUBTITLE", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      SUBTITLE = var83;
      VorbisCommentFieldKey var50 = new VorbisCommentFieldKey("TAGS", EnumSet.of(Tagger.JAIKOZ));
      TAGS = var50;
      VorbisCommentFieldKey var22 = new VorbisCommentFieldKey("TEMPO", EnumSet.of(Tagger.MEDIA_MONKEY));
      TEMPO = var22;
      VorbisCommentFieldKey var4 = new VorbisCommentFieldKey("TITLE", EnumSet.of(Tagger.XIPH, Tagger.PICARD, Tagger.JAIKOZ));
      TITLE = var4;
      VorbisCommentFieldKey var91 = new VorbisCommentFieldKey("TITLESORT", EnumSet.of(Tagger.PICARD, Tagger.JAIKOZ));
      TITLESORT = var91;
      VorbisCommentFieldKey var96 = new VorbisCommentFieldKey("TRACKNUMBER", EnumSet.of(Tagger.XIPH, Tagger.PICARD, Tagger.JAIKOZ));
      TRACKNUMBER = var96;
      VorbisCommentFieldKey var7 = new VorbisCommentFieldKey("TRACKTOTAL", EnumSet.of(Tagger.XIPH, Tagger.PICARD));
      TRACKTOTAL = var7;
      VorbisCommentFieldKey var66 = new VorbisCommentFieldKey("URL_DISCOGS_ARTIST_SITE", EnumSet.of(Tagger.JAIKOZ));
      URL_DISCOGS_ARTIST_SITE = var66;
      VorbisCommentFieldKey var16 = new VorbisCommentFieldKey("URL_DISCOGS_RELEASE_SITE", EnumSet.of(Tagger.JAIKOZ));
      URL_DISCOGS_RELEASE_SITE = var16;
      VorbisCommentFieldKey var10 = new VorbisCommentFieldKey("URL_LYRICS_SITE", EnumSet.of(Tagger.JAIKOZ));
      URL_LYRICS_SITE = var10;
      VorbisCommentFieldKey var46 = new VorbisCommentFieldKey("URL_OFFICIAL_ARTIST_SITE", EnumSet.of(Tagger.JAIKOZ));
      URL_OFFICIAL_ARTIST_SITE = var46;
      VorbisCommentFieldKey var57 = new VorbisCommentFieldKey("URL_OFFICIAL_RELEASE_SITE", EnumSet.of(Tagger.JAIKOZ));
      URL_OFFICIAL_RELEASE_SITE = var57;
      VorbisCommentFieldKey var71 = new VorbisCommentFieldKey("URL_WIKIPEDIA_ARTIST_SITE", EnumSet.of(Tagger.JAIKOZ));
      URL_WIKIPEDIA_ARTIST_SITE = var71;
      VorbisCommentFieldKey var63 = new VorbisCommentFieldKey("URL_WIKIPEDIA_RELEASE_SITE", EnumSet.of(Tagger.JAIKOZ));
      URL_WIKIPEDIA_RELEASE_SITE = var63;
      VorbisCommentFieldKey var73 = new VorbisCommentFieldKey("VENDOR");
      VENDOR = var73;
      VorbisCommentFieldKey var5 = new VorbisCommentFieldKey("VERSION", EnumSet.of(Tagger.XIPH));
      VERSION = var5;
      VorbisCommentFieldKey var70 = new VorbisCommentFieldKey("ENGINEER", EnumSet.of(Tagger.PICARD));
      ENGINEER = var70;
      VorbisCommentFieldKey var68 = new VorbisCommentFieldKey("PRODUCER", EnumSet.of(Tagger.PICARD));
      PRODUCER = var68;
      VorbisCommentFieldKey var93 = new VorbisCommentFieldKey("DJMIXER", EnumSet.of(Tagger.PICARD));
      DJMIXER = var93;
      VorbisCommentFieldKey var24 = new VorbisCommentFieldKey("MIXER", EnumSet.of(Tagger.PICARD));
      MIXER = var24;
      VorbisCommentFieldKey var55 = new VorbisCommentFieldKey("ARRANGER", EnumSet.of(Tagger.PICARD));
      ARRANGER = var55;
      VorbisCommentFieldKey var95 = new VorbisCommentFieldKey("ACOUSTID_FINGERPRINT", EnumSet.of(Tagger.PICARD));
      ACOUSTID_FINGERPRINT = var95;
      VorbisCommentFieldKey var33 = new VorbisCommentFieldKey("ACOUSTID_ID", EnumSet.of(Tagger.PICARD));
      ACOUSTID_ID = var33;
      VorbisCommentFieldKey var81 = new VorbisCommentFieldKey("COUNTRY", EnumSet.of(Tagger.PICARD));
      COUNTRY = var81;
      $VALUES = new VorbisCommentFieldKey[]{
         var6,
         var89,
         var21,
         var52,
         var65,
         var59,
         var36,
         var75,
         var13,
         var2,
         var56,
         var38,
         var51,
         var74,
         var97,
         var29,
         var60,
         var40,
         var85,
         var92,
         var0,
         var48,
         var49,
         var18,
         var87,
         var35,
         var1,
         var80,
         var14,
         var84,
         var78,
         var3,
         var45,
         var53,
         var25,
         var23,
         var58,
         var30,
         var31,
         var88,
         var8,
         var47,
         var19,
         var82,
         var43,
         var32,
         var11,
         var37,
         var41,
         var9,
         var94,
         var44,
         var90,
         var28,
         var76,
         var17,
         var61,
         var77,
         var79,
         var64,
         var26,
         var39,
         var69,
         var86,
         var54,
         var20,
         var42,
         var12,
         var15,
         var62,
         var27,
         var72,
         var34,
         var67,
         var83,
         var50,
         var22,
         var4,
         var91,
         var96,
         var7,
         var66,
         var16,
         var10,
         var46,
         var57,
         var71,
         var63,
         var73,
         var5,
         var70,
         var68,
         var93,
         var24,
         var55,
         var95,
         var33,
         var81
      };
   }

   private VorbisCommentFieldKey(String var3) {
      this.fieldName = var3;
   }

   private VorbisCommentFieldKey(String var3, EnumSet<Tagger> var4) {
      this.fieldName = var3;
      this.taggers = var4;
   }

   public String getFieldName() {
      return this.fieldName;
   }

   public EnumSet<Tagger> getTaggers() {
      return this.taggers;
   }
}
