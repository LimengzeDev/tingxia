package org.jaudiotagger.tag.datatype;

import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.ID3Tags;

public class StringDate extends StringFixedLength {
   public StringDate(String var1, AbstractTagFrameBody var2) {
      super(var1, var2, 8);
   }

   public StringDate(StringDate var1) {
      super(var1);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof StringDate && super.equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public Object getValue() {
      return this.value != null ? ID3Tags.stripChar(this.value.toString(), '-') : null;
   }

   @Override
   public void setValue(Object var1) {
      if (var1 != null) {
         this.value = ID3Tags.stripChar(var1.toString(), '-');
      }
   }
}
