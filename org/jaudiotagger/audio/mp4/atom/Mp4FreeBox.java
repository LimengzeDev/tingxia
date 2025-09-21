package org.jaudiotagger.audio.mp4.atom;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import org.jaudiotagger.audio.generic.Utils;
import org.jaudiotagger.audio.mp4.Mp4AtomIdentifier;

public class Mp4FreeBox extends AbstractMp4Box {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public Mp4FreeBox(int var1) {
      IOException var10000;
      label38: {
         ByteArrayOutputStream var8;
         try {
            Mp4BoxHeader var3 = new Mp4BoxHeader();
            this.header = var3;
            var8 = new ByteArrayOutputStream();
            var8.write(Utils.getSizeBEInt32(var1 + 8));
            var8.write(Utils.getDefaultBytes(Mp4AtomIdentifier.FREE.getFieldName(), "ISO-8859-1"));
            this.header.update(ByteBuffer.wrap(var8.toByteArray()));
            var8 = new ByteArrayOutputStream();
         } catch (IOException var6) {
            var10000 = var6;
            boolean var10001 = false;
            break label38;
         }

         for (int var2 = 0; var2 < var1; var2++) {
            try {
               var8.write(0);
            } catch (IOException var5) {
               var10000 = var5;
               boolean var10 = false;
               break label38;
            }
         }

         try {
            this.dataBuffer = ByteBuffer.wrap(var8.toByteArray());
            return;
         } catch (IOException var4) {
            var10000 = var4;
            boolean var11 = false;
         }
      }

      IOException var9 = var10000;
      throw new RuntimeException(var9);
   }
}
