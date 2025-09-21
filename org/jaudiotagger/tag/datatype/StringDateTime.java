package org.jaudiotagger.tag.datatype;

import org.jaudiotagger.tag.id3.AbstractTagFrameBody;

public class StringDateTime extends StringSizeTerminated {
   public StringDateTime(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
   }

   public StringDateTime(StringDateTime var1) {
      super(var1);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof StringDateTime && super.equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public Object getValue() {
      return this.value != null ? this.value.toString().replace(' ', 'T') : null;
   }

   @Override
   public void setValue(Object var1) {
      if (var1 != null) {
         this.value = var1.toString().replace(' ', 'T');
      }
   }
}
