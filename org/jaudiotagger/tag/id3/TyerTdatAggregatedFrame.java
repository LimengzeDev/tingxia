package org.jaudiotagger.tag.id3;

import java.util.Iterator;

public class TyerTdatAggregatedFrame extends AggregatedFrame {
   public static final String ID_TYER_TDAT = "TYERTDAT";

   @Override
   public String getContent() {
      StringBuilder var1 = new StringBuilder();
      Iterator var2 = this.frames.iterator();
      var1.append(((AbstractID3v2Frame)var2.next()).getContent());
      AbstractID3v2Frame var3 = (AbstractID3v2Frame)var2.next();
      var1.append("-");
      var1.append(var3.getContent().substring(2, 4));
      var1.append("-");
      var1.append(var3.getContent().substring(0, 2));
      return var1.toString();
   }
}
