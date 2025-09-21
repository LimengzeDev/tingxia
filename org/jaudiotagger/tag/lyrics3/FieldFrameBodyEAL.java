package org.jaudiotagger.tag.lyrics3;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;

public class FieldFrameBodyEAL extends AbstractLyrics3v2FieldFrameBody {
   public FieldFrameBodyEAL() {
   }

   public FieldFrameBodyEAL(String var1) {
      this.setObjectValue("Album", var1);
   }

   public FieldFrameBodyEAL(ByteBuffer var1) throws InvalidTagException {
      this.read(var1);
   }

   public FieldFrameBodyEAL(FieldFrameBodyEAL var1) {
      super(var1);
   }

   public String getAlbum() {
      return (String)this.getObjectValue("Album");
   }

   @Override
   public String getIdentifier() {
      return "EAL";
   }

   public void setAlbum(String var1) {
      this.setObjectValue("Album", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new StringSizeTerminated("Album", this));
   }
}
