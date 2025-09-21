package org.jaudiotagger.audio.asf.data;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.jaudiotagger.audio.asf.util.Utils;

public class EncodingChunk extends Chunk {
   private final List<String> strings = new ArrayList<>();

   public EncodingChunk(BigInteger var1) {
      super(GUID.GUID_ENCODING, var1);
   }

   public void addString(String var1) {
      this.strings.add(var1);
   }

   public Collection<String> getStrings() {
      return new ArrayList<>(this.strings);
   }

   @Override
   public String prettyPrint(String var1) {
      StringBuilder var2 = new StringBuilder(super.prettyPrint(var1));
      this.strings.iterator();

      for (String var3 : this.strings) {
         var2.append(var1);
         var2.append("  | : ");
         var2.append(var3);
         var2.append(Utils.LINE_SEPARATOR);
      }

      return var2.toString();
   }
}
