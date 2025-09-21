package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.NumberHashMap;
import org.jaudiotagger.tag.datatype.PartOfSet;

public class FrameBodyTRCK extends AbstractID3v2FrameBody implements ID3v23FrameBody, ID3v24FrameBody {
   public FrameBodyTRCK() {
      this.setObjectValue("TextEncoding", Byte.valueOf((byte)0));
      this.setObjectValue("Text", new PartOfSet.PartOfSetValue());
   }

   public FrameBodyTRCK(byte var1, Integer var2, Integer var3) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setObjectValue("Text", new PartOfSet.PartOfSetValue(var2, var3));
   }

   public FrameBodyTRCK(byte var1, String var2) {
      this.setObjectValue("TextEncoding", Byte.valueOf(var1));
      this.setObjectValue("Text", new PartOfSet.PartOfSetValue(var2));
   }

   public FrameBodyTRCK(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyTRCK(FrameBodyTRCK var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "TRCK";
   }

   public String getText() {
      return this.getObjectValue("Text").toString();
   }

   public Integer getTrackNo() {
      return ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).getCount();
   }

   public String getTrackNoAsText() {
      return ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).getCountAsText();
   }

   public Integer getTrackTotal() {
      return ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).getTotal();
   }

   public String getTrackTotalAsText() {
      return ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).getTotalAsText();
   }

   @Override
   public String getUserFriendlyValue() {
      return String.valueOf(this.getTrackNo());
   }

   public void setText(String var1) {
      this.setObjectValue("Text", new PartOfSet.PartOfSetValue(var1));
   }

   public void setTrackNo(Integer var1) {
      ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).setCount(var1);
   }

   public void setTrackNo(String var1) {
      ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).setCount(var1);
   }

   public void setTrackTotal(Integer var1) {
      ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).setTotal(var1);
   }

   public void setTrackTotal(String var1) {
      ((PartOfSet.PartOfSetValue)this.getObjectValue("Text")).setTotal(var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberHashMap("TextEncoding", this, 1));
      this.objectList.add(new PartOfSet("Text", this));
   }
}
