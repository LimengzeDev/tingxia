package org.jaudiotagger.tag.lyrics3;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;

public class FieldFrameBodyINF extends AbstractLyrics3v2FieldFrameBody {
   public FieldFrameBodyINF() {
   }

   public FieldFrameBodyINF(String var1) {
      this.setObjectValue("Additional Information", var1);
   }

   public FieldFrameBodyINF(ByteBuffer var1) throws InvalidTagException {
      this.read(var1);
   }

   public FieldFrameBodyINF(FieldFrameBodyINF var1) {
      super(var1);
   }

   public String getAdditionalInformation() {
      return (String)this.getObjectValue("Additional Information");
   }

   @Override
   public String getIdentifier() {
      return "INF";
   }

   public void setAdditionalInformation(String var1) {
      this.setObjectValue("Additional Information", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new StringSizeTerminated("Additional Information", this));
   }
}
