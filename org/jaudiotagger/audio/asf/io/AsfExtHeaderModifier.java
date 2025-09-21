package org.jaudiotagger.audio.asf.io;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.util.Utils;

public class AsfExtHeaderModifier implements ChunkModifier {
   static final boolean $assertionsDisabled = false;
   private final List<ChunkModifier> modifierList;

   public AsfExtHeaderModifier(List<ChunkModifier> var1) {
      this.modifierList = new ArrayList<>(var1);
   }

   private void copyChunk(GUID var1, InputStream var2, OutputStream var3) throws IOException {
      long var4 = Utils.readUINT64(var2);
      var3.write(var1.getBytes());
      Utils.writeUINT64(var4, var3);
      Utils.copy(var2, var3, var4 - 24L);
   }

   @Override
   public boolean isApplicable(GUID var1) {
      return GUID.GUID_HEADER_EXTENSION.equals(var1);
   }

   @Override
   public ModificationResult modify(GUID var1, InputStream var2, OutputStream var3) throws IOException {
      long var7 = 0L;
      ArrayList var16 = new ArrayList<>(this.modifierList);
      HashSet var13 = new HashSet();
      var13.add(var1);
      BigInteger var14 = Utils.readBig64(var2);
      var1 = Utils.readGUID(var2);
      int var6 = Utils.readUINT16(var2);
      long var9 = Utils.readUINT32(var2);
      ByteArrayOutputStream var15 = new ByteArrayOutputStream();
      CountingInputStream var18 = new CountingInputStream(var2);

      while (true) {
         long var11 = var18.getReadCount();
         int var4 = 0;
         if (var11 >= var9) {
            Iterator var21 = var16.iterator();

            while (var21.hasNext()) {
               ModificationResult var23 = ((ChunkModifier)var21.next()).modify(null, null, var15);
               var7 += var23.getByteDifference();
               var13.addAll(var23.getOccuredGUIDs());
            }

            var3.write(GUID.GUID_HEADER_EXTENSION.getBytes());
            Utils.writeUINT64(var14.add(BigInteger.valueOf(var7)).longValue(), var3);
            var3.write(var1.getBytes());
            Utils.writeUINT16(var6, var3);
            Utils.writeUINT32(var9 + var7, var3);
            var3.write(var15.toByteArray());
            return new ModificationResult(0, var7, var13);
         }

         GUID var17 = Utils.readGUID(var18);
         boolean var5 = false;

         while (var4 < var16.size() && !var5) {
            var11 = var7;
            if (((ChunkModifier)var16.get(var4)).isApplicable(var17)) {
               ModificationResult var20 = ((ChunkModifier)var16.get(var4)).modify(var17, var18, var15);
               var11 = var7 + var20.getByteDifference();
               var13.addAll(var20.getOccuredGUIDs());
               var16.remove(var4);
               var5 = true;
            }

            var4++;
            var7 = var11;
         }

         if (!var5) {
            var13.add(var17);
            this.copyChunk(var17, var18, var15);
         }
      }
   }
}
