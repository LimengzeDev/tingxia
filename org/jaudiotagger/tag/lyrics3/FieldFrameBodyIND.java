package org.jaudiotagger.tag.lyrics3;

import java.nio.ByteBuffer;
import org.jaudiotagger.tag.InvalidTagException;
import org.jaudiotagger.tag.datatype.BooleanString;

public class FieldFrameBodyIND extends AbstractLyrics3v2FieldFrameBody {
   public FieldFrameBodyIND() {
   }

   public FieldFrameBodyIND(ByteBuffer var1) throws InvalidTagException {
      this.read(var1);
   }

   public FieldFrameBodyIND(FieldFrameBodyIND var1) {
      super(var1);
   }

   public FieldFrameBodyIND(boolean var1, boolean var2) {
      this.setObjectValue("Lyrics Present", Boolean.valueOf(var1));
      this.setObjectValue("Timestamp Present", Boolean.valueOf(var2));
   }

   public String getAuthor() {
      return (String)this.getObjectValue("Author");
   }

   @Override
   public String getIdentifier() {
      return "IND";
   }

   public void setAuthor(String var1) {
      this.setObjectValue("Author", var1);
   }

   @Override
   protected void setupObjectList() {
      this.objectList.add(new BooleanString("Lyrics Present", this));
      this.objectList.add(new BooleanString("Timestamp Present", this));
   }
}
