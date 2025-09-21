package org.jaudiotagger.audio.mp3;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.generic.Utils;

public class LameFrame {
   public static final int ENCODER_SIZE = 9;
   public static final int LAME_HEADER_BUFFER_SIZE = 36;
   public static final String LAME_ID = "LAME";
   public static final int LAME_ID_SIZE = 4;
   private String encoder;

   private LameFrame(ByteBuffer var1) {
      this.encoder = Utils.getString(var1, 0, 9, "ISO-8859-1");
   }

   public static LameFrame parseLameFrame(ByteBuffer var0) {
      ByteBuffer var1 = var0.slice();
      String var2 = Utils.getString(var1, 0, 4, "ISO-8859-1");
      ((Buffer)var1).rewind();
      return var2.equals("LAME") ? new LameFrame(var1) : null;
   }

   public String getEncoder() {
      return this.encoder;
   }
}
