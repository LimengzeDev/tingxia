package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.PartOfSet;

public class FrameBodyTPOS extends AbstractID3v2FrameBody implements ID3v23FrameBody, ID3v24FrameBody {
   public FrameBodyTPOS() {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Text", new PartOfSet.PartOfSetValue());
   }

   public FrameBodyTPOS(byte var1, Integer var2, Integer var3) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setObjectValue("Text", new PartOfSet.PartOfSetValue(var2, var3));
   }

   public FrameBodyTPOS(byte var1, String var2) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setObjectValue("Text", new PartOfSet.PartOfSetValue(var2));
   }

   public FrameBodyTPOS(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTPOS(FrameBodyTPOS var1) {
      super(var1);
   }

   public Integer getDiscNo() {
      return ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).getCount();
   }

   public String getDiscNoAsText() {
      return ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).getCountAsText();
   }

   public Integer getDiscTotal() {
      return ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).getTotal();
   }

   public String getDiscTotalAsText() {
      return ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).getTotalAsText();
   }

   @Override
   public String getIdentifier() {
      return "TPOS";
   }

   public String getText() {
      return this.getObjectValue("Text").toString();
   }

   @Override
   public String getUserFriendlyValue() {
      return String.valueOf(this.getDiscNo());
   }

   public void setDiscNo(Integer var1) {
      ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).setCount(var1);
   }

   public void setDiscNo(String var1) {
      ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).setCount(var1);
   }

   public void setDiscTotal(Integer var1) {
      ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).setTotal(var1);
   }

   public void setDiscTotal(String var1) {
      ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).setTotal(var1);
   }

   public void setText(String var1) {
      this.setObjectValue("Text", new PartOfSet.PartOfSetValue(var1));
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new PartOfSet("Text", this));
   }
}
