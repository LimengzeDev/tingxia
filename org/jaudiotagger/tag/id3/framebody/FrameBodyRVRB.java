package org.jaudiotagger.tag.id3.framebody;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.NumberFixedLength;

public class FrameBodyRVRB extends AbstractID3v2FrameBody implements ID3v24FrameBody, ID3v23FrameBody {
   public FrameBodyRVRB() {
   }

   public FrameBodyRVRB(ByteBuffer var1, int var2) throws InvalidTagException {
      super(var1, var2);
   }

   public FrameBodyRVRB(FrameBodyRVRB var1) {
      super(var1);
   }

   public FrameBodyRVRB(short var1, short var2, byte var3, byte var4, byte var5, byte var6, byte var7, byte var8, byte var9, byte var10) {
      this.setObjectValue("ReverbLeft", Short.valueOf(var1));
      this.setObjectValue("ReverbRight", Short.valueOf(var2));
      this.setObjectValue("ReverbBounceLeft", Byte.valueOf(var3));
      this.setObjectValue("ReverbBounceRight", Byte.valueOf(var4));
      this.setObjectValue("ReverbFeedbackLeftToLeft", Byte.valueOf(var5));
      this.setObjectValue("ReverbFeedbackLeftToRight", Byte.valueOf(var6));
      this.setObjectValue("ReverbFeedbackRightToRight", Byte.valueOf(var7));
      this.setObjectValue("ReverbFeedbackRightToLeft", Byte.valueOf(var8));
      this.setObjectValue("PremixLeftToRight", Byte.valueOf(var9));
      this.setObjectValue("PremixRightToLeft", Byte.valueOf(var10));
   }

   @Override
   public String getIdentifier() {
      return "RVRB";
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new NumberFixedLength("ReverbLeft", this, 2));
      this.objectList.add(new NumberFixedLength("ReverbRight", this, 2));
      this.objectList.add(new NumberFixedLength("ReverbBounceLeft", this, 1));
      this.objectList.add(new NumberFixedLength("ReverbBounceRight", this, 1));
      this.objectList.add(new NumberFixedLength("ReverbFeedbackLeftToLeft", this, 1));
      this.objectList.add(new NumberFixedLength("ReverbFeedbackLeftToRight", this, 1));
      this.objectList.add(new NumberFixedLength("ReverbFeedbackRightToRight", this, 1));
      this.objectList.add(new NumberFixedLength("ReverbFeedbackRightToLeft", this, 1));
      this.objectList.add(new NumberFixedLength("PremixLeftToRight", this, 1));
      this.objectList.add(new NumberFixedLength("PremixRightToLeft", this, 1));
   }
}
