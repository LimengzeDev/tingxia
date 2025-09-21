package org.jaudiotagger.tag.id3;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import org.jaudiotagger.logging.ErrorMessage;
import org.jaudiotagger.tag.InvalidFrameException;

public class ID3Compression {
   public static Logger logger = Logger.getLogger("org.jaudiotagger.tag.id3");

   protected static ByteBuffer uncompress(String var0, String var1, ByteBuffer var2, int var3, int var4) throws InvalidFrameException {
      Logger var6 = logger;
      StringBuilder var5 = new StringBuilder();
      var5.append(var1);
      var5.append(":About to decompress ");
      var5.append(var4);
      var5.append(" bytes, expect result to be:");
      var5.append(var3);
      var5.append(" bytes");
      var6.config(var5.toString());
      byte[] var13 = new byte[var3];
      byte[] var7 = new byte[var4];
      var3 = var2.position();
      var2.get(var7, 0, var4);
      ((Buffer)var2).position(var3);
      Inflater var12 = new Inflater();
      var12.setInput(var7);

      try {
         var3 = var12.inflate(var13);
         Logger var16 = logger;
         StringBuilder var17 = new StringBuilder();
         var17.append(var1);
         var17.append(":Decompressed to ");
         var17.append(var3);
         var17.append(" bytes");
         var16.config(var17.toString());
      } catch (DataFormatException var9) {
         Logger var8 = logger;
         Level var15 = Level.CONFIG;
         StringBuilder var14 = new StringBuilder();
         var14.append("Unable to decompress this frame:");
         var14.append(var0);
         var8.log(var15, var14.toString(), (Throwable)var9);
         ((Buffer)var2).position(var2.position() + var4);
         throw new InvalidFrameException(ErrorMessage.ID3_UNABLE_TO_DECOMPRESS_FRAME.getMsg(var0, var1, var9.getMessage()));
      }

      var12.end();
      return ByteBuffer.wrap(var13);
   }
}
