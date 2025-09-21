package org.jaudiotagger.tag.lyrics3;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;

public class FieldFrameBodyETT extends AbstractLyrics3v2FieldFrameBody {
   public FieldFrameBodyETT() {
   }

   public FieldFrameBodyETT(String var1) {
      this.setObjectValue("Title", var1);
   }

   public FieldFrameBodyETT(ByteBuffer var1) throws InvalidTagException {
      this.read(var1);
   }

   public FieldFrameBodyETT(FieldFrameBodyETT var1) {
      super(var1);
   }

   @Override
   public String getIdentifier() {
      return "ETT";
   }

   public String getTitle() {
      return (String)this.getObjectValue("Title");
   }

   public void setTitle(String var1) {
      this.setObjectValue("Title", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new StringSizeTerminated("Title", this));
   }
}
