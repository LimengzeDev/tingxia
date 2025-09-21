package org.jaudiotagger.tag.mp4.atom;

import java.nio.ByteBuffer;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.atom.AbstractMp4Box;
import org.jaudiotagger.audio.mp4.atom.Mp4BoxHeader;

public class Mp4NameBox extends AbstractMp4Box {
   public static final int FLAGS_LENGTH = 3;
   public static final String IDENTIFIER = "name";
   public static final int PRE_DATA_LENGTH = 4;
   public static final int VERSION_LENGTH = 1;
   private String name;

   public Mp4NameBox(Mp4BoxHeader var1, ByteBuffer var2) {
      this.header = var1;
      if (var1.getId().equals("name")) {
         this.dataBuffer = var2.slice();
         this.name = Utils.getString(this.dataBuffer, 4, var1.getDataLength() - 4, var1.getEncoding());
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Unable to process name box because identifier is:");
         var3.append(var1.getId());
         throw new RuntimeException(var3.toString());
      }
   }

   public String getName() {
      return this.name;
   }
}
