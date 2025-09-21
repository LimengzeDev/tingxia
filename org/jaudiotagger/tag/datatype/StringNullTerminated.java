package org.jaudiotagger.tag.datatype;

import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public class StringNullTerminated extends TextEncodedStringNullTerminated {
   public StringNullTerminated(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
   }

   public StringNullTerminated(StringNullTerminated var1) {
      super(var1);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof StringNullTerminated && super.equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   protected String getTextEncodingCharSet() {
      return "ISO-8859-1";
   }
}
