package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.TextEncodedStringNullTerminated;
import org.jaudiotagger.tag.datatype.TextEncodedStringSizeTerminated;
import org.jaudiotagger.tag.id3.ID3TextEncodingConversion;

public class FrameBodyTXXX extends AbstractFrameBodyTextInfo implements ID3v24FrameBody, ID3v23FrameBody {
   public static final String ACOUSTID_FINGERPRINT = "Acoustid Fingerprint";
   public static final String ACOUSTID_ID = "Acoustid Id";
   public static final String ALBUM_ARTIST = "ALBUM ARTIST";
   public static final String AMAZON_ASIN = "ASIN";
   public static final String ARTISTS = "ARTISTS";
   public static final String BARCODE = "BARCODE";
   public static final String CATALOG_NO = "CATALOGNUMBER";
   public static final String COUNTRY = "Country";
   public static final String FBPM = "FBPM";
   public static final String MOOD = "MOOD";
   public static final String MUSICBRAINZ_ALBUMID = "MusicBrainz Album Id";
   public static final String MUSICBRAINZ_ALBUM_ARTISTID = "MusicBrainz Album Artist Id";
   public static final String MUSICBRAINZ_ALBUM_COUNTRY = "MusicBrainz Album Release Country";
   public static final String MUSICBRAINZ_ALBUM_STATUS = "MusicBrainz Album Status";
   public static final String MUSICBRAINZ_ALBUM_TYPE = "MusicBrainz Album Type";
   public static final String MUSICBRAINZ_ARTISTID = "MusicBrainz Artist Id";
   public static final String MUSICBRAINZ_DISCID = "MusicBrainz Disc Id";
   public static final String MUSICBRAINZ_ORIGINAL_ALBUMID = "MusicBrainz Original Album Id";
   public static final String MUSICBRAINZ_RELEASE_GROUPID = "MusicBrainz Release Group Id";
   public static final String MUSICBRAINZ_RELEASE_TRACKID = "MusicBrainz Release Track Id";
   public static final String MUSICBRAINZ_WORKID = "MusicBrainz Work Id";
   public static final String MUSICIP_ID = "MusicIP PUID";
   public static final String PERFORMER = "PERFORMER";
   public static final String SCRIPT = "Script";
   public static final String TAGS = "TAGS";

   public FrameBodyTXXX() {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Description", "");
      this.setObjectValue("Text", "");
   }

   public FrameBodyTXXX(byte var1, String var2, String var3) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setObjectValue("Description", var2);
      this.setObjectValue("Text", var3);
   }

   public FrameBodyTXXX(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTXXX(FrameBodyTMOO var1) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1.getTextEncoding()));
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Description", "MOOD");
      this.setObjectValue("Text", var1.getText());
   }

   public FrameBodyTXXX(FrameBodyTXXX var1) {
      super(var1);
   }

   public String getDescription() {
      return (String)this.getObjectValue("Description");
   }

   @Override
   public String getIdentifier() {
      return "TXXX";
   }

   public void setDescription(String var1) {
      this.setObjectValue("Description", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new TextEncodedStringNullTerminated("Description", this));
      this.objectList.add(new TextEncodedStringSizeTerminated("Text", this));
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      this.setTextEncoding(ID3TextEncodingConversion.getTextEncoding(this.getHeader(), this.getTextEncoding()));
      if (!((TextEncodedStringNullTerminated)this.getObject("Description")).canBeEncoded()) {
         this.setTextEncoding(ID3TextEncodingConversion.getUnicodeTextEncoding(this.getHeader()));
      }

      super.write(var1);
   }
}
