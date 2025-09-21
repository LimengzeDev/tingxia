package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.AbstractString;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.StringHashMap;
import org.jaudiotagger.tag.datatype.TextEncodedStringNullTerminated;
import org.jaudiotagger.tag.datatype.TextEncodedStringSizeTerminated;
import org.jaudiotagger.tag.id3.ID3TextEncodingConversion;

public class FrameBodyCOMM extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public static final String DEFAULT = "";
   public static final String ITUNES_NORMALIZATION = "iTunNORM";
   public static final String MM_CUSTOM1 = "Songs-DB_Custom1";
   public static final String MM_CUSTOM2 = "Songs-DB_Custom2";
   public static final String MM_CUSTOM3 = "Songs-DB_Custom3";
   public static final String MM_CUSTOM4 = "Songs-DB_Custom4";
   public static final String MM_CUSTOM5 = "Songs-DB_Custom5";
   public static final String MM_OCCASION = "Songs-DB_Occasion";
   private static final String MM_PREFIX = "Songs-DB";
   public static final String MM_QUALITY = "Songs-DB_Preference";
   public static final String MM_TEMPO = "Songs-DB_Tempo";

   public FrameBodyCOMM() {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Language", "eng");
      this.setObjectValue("Description", "");
      this.setObjectValue("Text", "");
   }

   public FrameBodyCOMM(byte var1, String var2, String var3, String var4) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setObjectValue("Language", var2);
      this.setObjectValue("Description", var3);
      this.setObjectValue("Text", var4);
   }

   public FrameBodyCOMM(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyCOMM(FrameBodyCOMM var1) {
      super(var1);
   }

   public void addTextValue(String var1) {
      ((TextEncodedStringSizeTerminated)this.getObject("Text")).addValue(var1);
   }

   public String getDescription() {
      return (String)this.getObjectValue("Description");
   }

   public String getFirstTextValue() {
      return ((TextEncodedStringSizeTerminated)this.getObject("Text")).getValueAtIndex(0);
   }

   @Override
   public String getIdentifier() {
      return "COMM";
   }

   public String getLanguage() {
      return (String)this.getObjectValue("Language");
   }

   public int getNumberOfValues() {
      return ((TextEncodedStringSizeTerminated)this.getObject("Text")).getNumberOfValues();
   }

   public String getText() {
      return ((TextEncodedStringSizeTerminated)this.getObject("Text")).getValueAtIndex(0);
   }

   public String getTextWithoutTrailingNulls() {
      return ((TextEncodedStringSizeTerminated)this.getObject("Text")).getValueWithoutTrailingNull();
   }

   @Override
   public String getUserFriendlyValue() {
      return this.getText();
   }

   public String getValueAtIndex(int var1) {
      return ((TextEncodedStringSizeTerminated)this.getObject("Text")).getValueAtIndex(var1);
   }

   public List<String> getValues() {
      return ((TextEncodedStringSizeTerminated)this.getObject("Text")).getValues();
   }

   public boolean isItunesFrame() {
      String var1 = this.getDescription();
      return var1 != null && var1.length() != 0 && var1.equals("iTunNORM");
   }

   public boolean isMediaMonkeyFrame() {
      String var1 = this.getDescription();
      return var1 != null && var1.length() != 0 && var1.startsWith("Songs-DB");
   }

   public void setDescription(String var1) {
      if (var1 != null) {
         this.setObjectValue("Description", var1);
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   public void setLanguage(String var1) {
      this.setObjectValue("Language", var1);
   }

   public void setText(String var1) {
      if (var1 != null) {
         this.setObjectValue("Text", var1);
      } else {
         throw new IllegalArgumentException(ErrorMessage.GENERAL_INVALID_NULL_ARGUMENT.getMsg());
      }
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new StringHashMap("Language", this, 3));
      this.objectList.add(new TextEncodedStringNullTerminated("Description", this));
      this.objectList.add(new TextEncodedStringSizeTerminated("Text", this));
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      this.setTextEncoding(ID3TextEncodingConversion.getTextEncoding(this.getHeader(), this.getTextEncoding()));
      if (!((AbstractString)this.getObject("Text")).canBeEncoded()) {
         this.setTextEncoding(ID3TextEncodingConversion.getUnicodeTextEncoding(this.getHeader()));
      }

      if (!((AbstractString)this.getObject("Description")).canBeEncoded()) {
         this.setTextEncoding(ID3TextEncodingConversion.getUnicodeTextEncoding(this.getHeader()));
      }

      super.write(var1);
   }
}
