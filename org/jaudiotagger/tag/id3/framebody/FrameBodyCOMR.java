package org.jaudiotagger.tag.id3.framebody;

import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.AbstractString;
import org.jaudiotagger.tag.datatype.ByteArraySizeTerminated;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.StringDate;
import org.jaudiotagger.tag.datatype.StringNullTerminated;
import org.jaudiotagger.tag.datatype.TextEncodedStringNullTerminated;

public class FrameBodyCOMR extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyCOMR() {
   }

   public FrameBodyCOMR(byte var1, String var2, String var3, String var4, byte var5, String var6, String var7, String var8, byte[] var9) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setObjectValue("PriceString", var2);
      this.setObjectValue("ValidUntil", var3);
      this.setObjectValue("ContactURL", var4);
      this.setObjectValue("RecievedAs", Byte.valueOf(var5));
      this.setObjectValue("SellerName", var6);
      this.setObjectValue("Description", var7);
      this.setObjectValue("MIMEType", var8);
      this.setObjectValue("SellerLogo", var9);
   }

   public FrameBodyCOMR(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyCOMR(FrameBodyCOMR var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "COMR";
   }

   public String getOwner() {
      return (String)this.getObjectValue("Owner");
   }

   public void getOwner(String var1) {
      this.setObjectValue("Owner", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new StringNullTerminated("PriceString", this));
      this.objectList.add(new StringDate("ValidUntil", this));
      this.objectList.add(new StringNullTerminated("ContactURL", this));
      this.objectList.add(new NumberHashMap("RecievedAs", this, 1));
      this.objectList.add(new TextEncodedStringNullTerminated("SellerName", this));
      this.objectList.add(new TextEncodedStringNullTerminated("Description", this));
      this.objectList.add(new StringNullTerminated("MIMEType", this));
      this.objectList.add(new ByteArraySizeTerminated("SellerLogo", this));
   }

   @Override
   public void write(ByteArrayOutputStream var1) {
      if (!((AbstractString)this.getObject("SellerName")).canBeEncoded()) {
         this.setTextEncoding((byte)1);
      }

      if (!((AbstractString)this.getObject("Description")).canBeEncoded()) {
         this.setTextEncoding((byte)1);
      }

      super.write(var1);
   }
}
