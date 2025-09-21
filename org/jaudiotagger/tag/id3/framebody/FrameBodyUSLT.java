package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.AbstractString;
import org.jaudiotagger.tag.datatype.Lyrics3Line;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.StringHashMap;
import org.jaudiotagger.tag.datatype.TextEncodedStringNullTerminated;
import org.jaudiotagger.tag.datatype.TextEncodedStringSizeTerminated;
import org.jaudiotagger.tag.id3.ID3TextEncodingConversion;

public class FrameBodyUSLT extends AbstractID3v2FrameBody implements ID3v23FrameBody, ID3v24FrameBody {
   public FrameBodyUSLT() {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Language", "");
      this.setObjectValue("Description", "");
      this.setObjectValue("Lyrics", "");
   }

   public FrameBodyUSLT(byte var1, String var2, String var3, String var4) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setObjectValue("Language", var2);
      this.setObjectValue("Description", var3);
      this.setObjectValue("Lyrics", var4);
   }

   public FrameBodyUSLT(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyUSLT(FrameBodyUSLT var1) {
      super(var1);
   }

   public void addLyric(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getLyric());
      var2.append(var1);
      this.setLyric(var2.toString());
   }

   public void addLyric(Lyrics3Line var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getLyric());
      var2.append(var1.writeString());
      this.setLyric(var2.toString());
   }

   public String getDescription() {
      return (String)this.getObjectValue("Description");
   }

   public String getFirstTextValue() {
      return ((TextEncodedStringSizeTerminated)this.getObject("Lyrics")).getValueAtIndex(0);
   }

   @Override
   public String getIdentifier() {
      return "USLT";
   }

   public String getLanguage() {
      return (String)this.getObjectValue("Language");
   }

   public String getLyric() {
      return (String)this.getObjectValue("Lyrics");
   }

   @Override
   public String getUserFriendlyValue() {
      return this.getFirstTextValue();
   }

   public void setDescription(String var1) {
      this.setObjectValue("Description", var1);
   }

   public void setLanguage(String var1) {
      this.setObjectValue("Language", var1);
   }

   public void setLyric(String var1) {
      this.setObjectValue("Lyrics", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new StringHashMap("Language", this, 3));
      this.objectList.add(new TextEncodedStringNullTerminated("Description", this));
      this.objectList.add(new TextEncodedStringSizeTerminated("Lyrics", this));
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      this.setTextEncoding(ID3TextEncodingConversion.getTextEncoding(this.getHeader(), this.getTextEncoding()));
      if (!((AbstractString)this.getObject("Description")).canBeEncoded()) {
         this.setTextEncoding(ID3TextEncodingConversion.getUnicodeTextEncoding(this.getHeader()));
      }

      if (!((AbstractString)this.getObject("Lyrics")).canBeEncoded()) {
         this.setTextEncoding(ID3TextEncodingConversion.getUnicodeTextEncoding(this.getHeader()));
      }

      super.write(var1);
   }
}
