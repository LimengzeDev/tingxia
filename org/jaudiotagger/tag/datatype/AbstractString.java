package org.jaudiotagger.tag.datatype;

import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.logging.Logger;
import org.jaudiotagger.tag.id3.AbstractTagFrameBody;
import org.jaudiotagger.tag.id3.valuepair.TextEncoding;

public abstract class AbstractString extends AbstractDataType {
   protected AbstractString(String var1, AbstractTagFrameBody var2) {
      super(var1, var2);
   }

   public AbstractString(String var1, AbstractTagFrameBody var2, String var3) {
      super(var1, var2, var3);
   }

   protected AbstractString(AbstractString var1) {
      super(var1);
   }

   public boolean canBeEncoded() {
      byte var1 = this.getBody().getTextEncoding();
      CharsetEncoder var4 = Charset.forName(TextEncoding.getInstanceOf().getValueForId(var1)).newEncoder();
      if (var4.canEncode((String)this.value)) {
         return true;
      } else {
         Logger var3 = logger;
         StringBuilder var2 = new StringBuilder();
         var2.append("Failed Trying to decode");
         var2.append(this.value);
         var2.append("with");
         var2.append(var4.toString());
         var3.finest(var2.toString());
         return false;
      }
   }

   @Override
   public int getSize() {
      return this.size;
   }

   protected void setSize(int var1) {
      this.size = var1;
   }

   @Override
   public String toString() {
      return (String)this.value;
   }
}
