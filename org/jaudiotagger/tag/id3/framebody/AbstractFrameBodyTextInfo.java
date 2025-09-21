package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.List;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.TextEncodedStringSizeTerminated;
import org.jaudiotagger.tag.id3.ID3TextEncodingConversion;

public abstract class AbstractFrameBodyTextInfo extends AbstractID3v2FrameBody {
   protected AbstractFrameBodyTextInfo() {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Text", "");
   }

   protected AbstractFrameBodyTextInfo(byte var1, String var2) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setObjectValue("Text", var2);
   }

   protected AbstractFrameBodyTextInfo(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   protected AbstractFrameBodyTextInfo(AbstractFrameBodyTextInfo var1) {
      super(var1);
   }

   public void addTextValue(String var1) {
      ((TextEncodedStringSizeTerminated)this.getObject("Text")).addValue(var1);
   }

   public String getFirstTextValue() {
      return ((TextEncodedStringSizeTerminated)this.getObject("Text")).getValueAtIndex(0);
   }

   public int getNumberOfValues() {
      return ((TextEncodedStringSizeTerminated)this.getObject("Text")).getNumberOfValues();
   }

   public String getText() {
      return (String)this.getObjectValue("Text");
   }

   public String getTextWithoutTrailingNulls() {
      return ((TextEncodedStringSizeTerminated)this.getObject("Text")).getValueWithoutTrailingNull();
   }

   @Override
   public String getUserFriendlyValue() {
      return this.getTextWithoutTrailingNulls();
   }

   public String getValueAtIndex(int var1) {
      return ((TextEncodedStringSizeTerminated)this.getObject("Text")).getValueAtIndex(var1);
   }

   public List<String> getValues() {
      return ((TextEncodedStringSizeTerminated)this.getObject("Text")).getValues();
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
      this.objectList.add(new TextEncodedStringSizeTerminated("Text", this));
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      this.setTextEncoding(ID3TextEncodingConversion.getTextEncoding(this.getHeader(), this.getTextEncoding()));
      if (!((TextEncodedStringSizeTerminated)this.getObject("Text")).canBeEncoded()) {
         this.setTextEncoding(ID3TextEncodingConversion.getUnicodeTextEncoding(this.getHeader()));
      }

      super.write(var1);
   }
}
