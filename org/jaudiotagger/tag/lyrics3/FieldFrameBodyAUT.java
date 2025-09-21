package org.jaudiotagger.tag.lyrics3;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.StringSizeTerminated;

public class FieldFrameBodyAUT extends AbstractLyrics3v2FieldFrameBody {
   public FieldFrameBodyAUT() {
   }

   public FieldFrameBodyAUT(String var1) {
      this.setObjectValue("Author", var1);
   }

   public FieldFrameBodyAUT(ByteBuffer var1) throws InvalidTagException {
      this.read(var1);
   }

   public FieldFrameBodyAUT(FieldFrameBodyAUT var1) {
      super(var1);
   }

   public String getAuthor() {
      return (String)this.getObjectValue("Author");
   }

   @Override
   public String getIdentifier() {
      return "AUT";
   }

   public void setAuthor(String var1) {
      this.setObjectValue("Author", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new StringSizeTerminated("Author", this));
   }
}
