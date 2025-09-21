package org.jaudiotagger.audio.mp4.atom;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.exceptions.CannotReadException;

public class Mp4DrmsBox extends AbstractMp4Box {
   public Mp4DrmsBox(Mp4BoxHeader var1, ByteBuffer var2) {
      this.header = var1;
      this.dataBuffer = var2;
   }

   public void processData() throws CannotReadException {
      while (this.dataBuffer.hasRemaining()) {
         if (this.dataBuffer.get() == 101) {
            ByteBuffer var4 = this.dataBuffer.slice();
            byte var1 = var4.get();
            boolean var3 = false;
            boolean var5;
            if (var1 == 115) {
               var5 = true;
            } else {
               var5 = false;
            }

            boolean var2;
            if (var4.get() == 100) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var4.get() == 115) {
               var3 = true;
            }

            if (var5 & var2 & var3) {
               ((Buffer)this.dataBuffer).position(this.dataBuffer.position() - 1 - 4);
               break;
            }
         }
      }
   }
}
