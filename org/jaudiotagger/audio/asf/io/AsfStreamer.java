package org.jaudiotagger.audio.asf.io;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

public class AsfStreamer {
   private void copyChunk(GUID var1, InputStream var2, OutputStream var3) throws IOException {
      long var4 = Utils.readUINT64(var2);
      var3.write(var1.getBytes());
      Utils.writeUINT64(var4, var3);
      Utils.copy(var2, var3, var4 - 24L);
   }

   private void modifyFileHeader(InputStream var1, OutputStream var2, long var3) throws IOException {
      var2.write(GUID.GUID_FILE.getBytes());
      long var5 = Utils.readUINT64(var1);
      Utils.writeUINT64(var5, var2);
      var2.write(Utils.readGUID(var1).getBytes());
      Utils.writeUINT64(Utils.readUINT64(var1) + var3, var2);
      Utils.copy(var1, var2, var5 - 48L);
   }

   public void createModifiedCopy(InputStream var1, OutputStream var2, List<ChunkModifier> var3) throws IOException {
      ArrayList var21 = new ArrayList();
      if (var3 != null) {
         var21.addAll(var3);
      }

      GUID var19 = Utils.readGUID(var1);
      if (!GUID.GUID_HEADER.equals(var19)) {
         throw new IllegalArgumentException("No ASF header object.");
      } else {
         long var14 = Utils.readUINT64(var1);
         long var6 = Utils.readUINT32(var1);
         byte[] var24 = new byte[]{(byte)(var1.read() & 0xFF), (byte)(var1.read() & 0xFF)};
         ByteArrayOutputStream var20 = new ByteArrayOutputStream();
         long var12 = 0L;
         long var10 = 0L;
         long var8 = 0L;

         byte[] var18;
         for (var18 = null; var12 < var6; var12++) {
            GUID var22 = Utils.readGUID(var1);
            if (GUID.GUID_FILE.equals(var22)) {
               ByteArrayOutputStream var27 = new ByteArrayOutputStream();
               long var16 = Utils.readUINT64(var1);
               Utils.writeUINT64(var16, var27);
               Utils.copy(var1, var27, var16 - 24L);
               var18 = var27.toByteArray();
            } else {
               int var4 = 0;

               boolean var5;
               for (var5 = false; var4 < var21.size() && !var5; var4++) {
                  if (((ChunkModifier)var21.get(var4)).isApplicable(var22)) {
                     ModificationResult var23 = ((ChunkModifier)var21.get(var4)).modify(var22, var1, var20);
                     var8 += (long)var23.getChunkCountDifference();
                     var10 += var23.getByteDifference();
                     var21.remove(var4);
                     var5 = true;
                  }
               }

               if (!var5) {
                  this.copyChunk(var22, var1, var20);
               }
            }
         }

         Iterator var29 = var21.iterator();
         var12 = var8;
         var8 = var10;

         while (var29.hasNext()) {
            ModificationResult var28 = ((ChunkModifier)var29.next()).modify(null, null, var20);
            var12 += (long)var28.getChunkCountDifference();
            var8 += var28.getByteDifference();
         }

         var2.write(var19.getBytes());
         Utils.writeUINT64(var14 + var8, var2);
         Utils.writeUINT32(var6 + var12, var2);
         var2.write(var24);
         this.modifyFileHeader(new ByteArrayInputStream(var18), var2, var8);
         var2.write(var20.toByteArray());
         Utils.flush(var1, var2);
      }
   }
}
