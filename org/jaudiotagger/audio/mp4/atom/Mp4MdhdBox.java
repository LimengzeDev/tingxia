package org.jaudiotagger.audio.mp4.atom;

import java.nio.ByteBuffer;
import org.jaudiotagger.audio.generic.Utils;

public class Mp4MdhdBox extends AbstractMp4Box {
   public static final int CREATED_DATE_LONG_LENGTH = 8;
   public static final int CREATED_DATE_LONG_POS = 4;
   public static final int CREATED_DATE_SHORT_LENGTH = 4;
   public static final int CREATED_DATE_SHORT_POS = 4;
   public static final int DURATION_LONG_LENGTH = 8;
   public static final int DURATION_LONG_POS = 24;
   public static final int DURATION_SHORT_LENGTH = 4;
   public static final int DURATION_SHORT_POS = 16;
   private static final int LONG_FORMAT = 1;
   public static final int MODIFIED_DATE_LONG_LENGTH = 8;
   public static final int MODIFIED_DATE_LONG_POS = 12;
   public static final int MODIFIED_DATE_SHORT_LENGTH = 4;
   public static final int MODIFIED_DATE_SHORT_POS = 8;
   public static final int OTHER_FLAG_LENGTH = 3;
   public static final int OTHER_FLAG_POS = 1;
   public static final int TIMESCALE_LENGTH = 4;
   public static final int TIMESCALE_LONG_POS = 20;
   public static final int TIMESCALE_SHORT_POS = 12;
   public static final int VERSION_FLAG_LENGTH = 1;
   public static final int VERSION_FLAG_POS = 0;
   private int samplingRate;

   public Mp4MdhdBox(Mp4BoxHeader var1, ByteBuffer var2) {
      this.header = var1;
      if (var2.get(0) == 1) {
         this.samplingRate = Utils.getIntBE(var2, 20, 23);
         Utils.getLongBE(var2, 24, 31);
      } else {
         this.samplingRate = Utils.getIntBE(var2, 12, 15);
         Utils.getIntBE(var2, 16, 19);
      }
   }

   public int getSampleRate() {
      return this.samplingRate;
   }
}
