package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

public class WriteableChunkModifer implements ChunkModifier {
   static final boolean $assertionsDisabled = false;
   private final WriteableChunk writableChunk;

   public WriteableChunkModifer(WriteableChunk var1) {
      this.writableChunk = var1;
   }

   @Override
   public boolean isApplicable(GUID var1) {
      return var1.equals(this.writableChunk.getGuid());
   }

   @Override
   public ModificationResult modify(GUID var1, InputStream var2, OutputStream var3) throws IOException {
      byte var4;
      long var6;
      long var10;
      label21: {
         boolean var12 = this.writableChunk.isEmpty();
         var10 = 0L;
         if (!var12) {
            long var8 = this.writableChunk.writeInto(var3);
            var6 = var8;
            if (var1 == null) {
               var4 = 1;
               var6 = var8;
               break label21;
            }
         } else {
            var6 = 0L;
         }

         var4 = 0;
      }

      long var13 = var10;
      int var5 = var4;
      if (var1 != null) {
         var5 = var4;
         if (this.writableChunk.isEmpty()) {
            var5 = var4 - 1;
         }

         var13 = Utils.readUINT64(var2);
         var2.skip(var13 - 24L);
      }

      return new ModificationResult(var5, var6 - var13, var1);
   }
}
