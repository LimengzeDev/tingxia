package org.jaudiotagger.tag.lyrics3;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;

public class FieldFrameBodyEAR extends AbstractLyrics3v2FieldFrameBody {
   public FieldFrameBodyEAR() {
   }

   public FieldFrameBodyEAR(String var1) {
      this.setObjectValue("Artist", var1);
   }

   public FieldFrameBodyEAR(ByteBuffer var1) throws InvalidTagException {
      this.read(var1);
   }

   public FieldFrameBodyEAR(FieldFrameBodyEAR var1) {
      super(var1);
   }

   public String getArtist() {
      return (String)this.getObjectValue("Artist");
   }

   @Override
   public String getIdentifier() {
      return "EAR";
   }

   public void setArtist(String var1) {
      this.setObjectValue("Artist", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new StringSizeTerminated("Artist", this));
   }
}
