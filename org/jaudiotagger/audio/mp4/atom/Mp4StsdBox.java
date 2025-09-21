package org.jaudiotagger.audio.mp4.atom;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.exceptions.CannotReadException;

public class Mp4StsdBox extends AbstractMp4Box {
   public static final int NO_OF_DESCRIPTIONS_POS = 4;
   public static final int NO_OF_DESCRIPTIONS_POS_LENGTH = 4;
   public static final int OTHER_FLAG_LENGTH = 3;
   public static final int OTHER_FLAG_POS = 1;
   public static final int VERSION_FLAG_LENGTH = 1;
   public static final int VERSION_FLAG_POS = 0;

   public Mp4StsdBox(Mp4BoxHeader var1, ByteBuffer var2) {
      this.header = var1;
      this.dataBuffer = var2;
   }

   public void processData() throws CannotReadException {
      ((Buffer)this.dataBuffer).position(this.dataBuffer.position() + 1 + 3 + 4);
   }
}
