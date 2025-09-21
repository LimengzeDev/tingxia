package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.AbstractString;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.StringDate;
import org.jaudiotagger.tag.datatype.StringNullTerminated;
import org.jaudiotagger.tag.datatype.TextEncodedStringSizeTerminated;
import org.jaudiotagger.tag.id3.ID3TextEncodingConversion;

public class FrameBodyOWNE extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyOWNE() {
   }

   public FrameBodyOWNE(byte var1, String var2, String var3, String var4) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setObjectValue("PricePaid", var2);
      this.setObjectValue("PurchaseDate", var3);
      this.setObjectValue("SellerName", var4);
   }

   public FrameBodyOWNE(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyOWNE(FrameBodyOWNE var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "OWNE";
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new StringNullTerminated("PricePaid", this));
      this.objectList.add(new StringDate("PurchaseDate", this));
      this.objectList.add(new TextEncodedStringSizeTerminated("SellerName", this));
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      this.setTextEncoding(ID3TextEncodingConversion.getTextEncoding(this.getHeader(), this.getTextEncoding()));
      if (!((AbstractString)this.getObject("SellerName")).canBeEncoded()) {
         this.setTextEncoding(ID3TextEncodingConversion.getUnicodeTextEncoding(this.getHeader()));
      }

      super.write(var1);
   }
}
