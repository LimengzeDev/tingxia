package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.AbstractString;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;
import org.jaudiotagger.tag.datatype.TextEncodedStringNullTerminated;
import org.jaudiotagger.tag.datatype.TextEncodedStringSizeTerminated;

public class FrameBodyWXXX extends AbstractFrameBodyUrlLink implements ID3v24FrameBody, ID3v23FrameBody {
   public static final String URL_DISCOGS_ARTIST_SITE = "DISCOGS_ARTIST";
   public static final String URL_DISCOGS_RELEASE_SITE = "DISCOGS_RELEASE";
   public static final String URL_LYRICS_SITE = "LYRICS_SITE";
   public static final String URL_OFFICIAL_RELEASE_SITE = "OFFICIAL_RELEASE";
   public static final String URL_WIKIPEDIA_ARTIST_SITE = "WIKIPEDIA_ARTIST";
   public static final String URL_WIKIPEDIA_RELEASE_SITE = "WIKIPEDIA_RELEASE";

   public FrameBodyWXXX() {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Description", "");
      this.setObjectValue("URLLink", "");
   }

   public FrameBodyWXXX(byte var1, String var2, String var3) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setObjectValue("Description", var2);
      this.setObjectValue("URLLink", var3);
   }

   public FrameBodyWXXX(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyWXXX(FrameBodyWXXX var1) {
      super(var1);
   }

   public void addUrlLink(String var1) {
      ((TextEncodedStringSizeTerminated)this.getObject("URLLink")).addValue(var1);
   }

   public String getDescription() {
      return (String)this.getObjectValue("Description");
   }

   public String getFirstUrlLink() {
      return ((TextEncodedStringSizeTerminated)this.getObject("URLLink")).getValueAtIndex(0);
   }

   @Override
   public String getIdentifier() {
      return "WXXX";
   }

   public String getUrlLinkAtIndex(int var1) {
      return ((TextEncodedStringSizeTerminated)this.getObject("URLLink")).getValueAtIndex(var1);
   }

   public String getUrlLinkWithoutTrailingNulls() {
      return ((TextEncodedStringSizeTerminated)this.getObject("URLLink")).getValueWithoutTrailingNull();
   }

   public List<String> getUrlLinks() {
      return ((TextEncodedStringSizeTerminated)this.getObject("URLLink")).getValues();
   }

   public void setDescription(String var1) {
      this.setObjectValue("Description", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new TextEncodedStringNullTerminated("Description", this));
      this.objectList.add(new StringSizeTerminated("URLLink", this));
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      if (!((AbstractString)this.getObject("Description")).canBeEncoded()) {
         this.setTextEncoding((byte)1);
      }

      super.write(var1);
   }
}
