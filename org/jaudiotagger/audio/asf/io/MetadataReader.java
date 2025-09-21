package org.jaudiotagger.audio.asf.io;

import java.io.IOException;
import java.io.InputStream;
import org.jaudiotagger.audio.asf.data.Chunk;
import org.jaudiotagger.audio.asf.data.ContainerType;
import org.jaudiotagger.audio.asf.data.GUID;
import org.jaudiotagger.audio.asf.data.MetadataContainer;
import org.jaudiotagger.audio.asf.data.MetadataDescriptor;
import org.jaudiotagger.audio.asf.util.Utils;

public class MetadataReader implements ChunkReader {
   static final boolean $assertionsDisabled = false;
   private static final GUID[] APPLYING = new GUID[]{
      ContainerType.EXTENDED_CONTENT.getContainerGUID(),
      ContainerType.METADATA_OBJECT.getContainerGUID(),
      ContainerType.METADATA_LIBRARY_OBJECT.getContainerGUID()
   };

   private boolean readBoolean(InputStream var1, int var2) throws IOException {
      byte[] var5 = new byte[var2];
      var1.read(var5);
      int var3 = 0;

      boolean var4;
      for (var4 = false; var3 < var2; var3++) {
         if (var3 == var2 - 1) {
            if (var5[var3] == 1) {
               var4 = true;
            } else {
               var4 = false;
            }
         }
      }

      return var4;
   }

   @Override
   public boolean canFail() {
      return false;
   }

   @Override
   public GUID[] getApplyingIds() {
      return (GUID[])APPLYING.clone();
   }

   @Override
   public Chunk read(GUID var1, InputStream var2, long var3) throws IOException {
      MetadataContainer var12 = new MetadataContainer(var1, var3, Utils.readBig64(var2));
      boolean var5;
      if (var12.getContainerType() == ContainerType.EXTENDED_CONTENT) {
         var5 = true;
      } else {
         var5 = false;
      }

      int var9 = Utils.readUINT16(var2);

      for (int var6 = 0; var6 < var9; var6++) {
         int var7;
         int var8;
         if (!var5) {
            var8 = Utils.readUINT16(var2);
            var7 = Utils.readUINT16(var2);
         } else {
            var7 = 0;
            var8 = 0;
         }

         int var10 = Utils.readUINT16(var2);
         String var14 = null;
         if (var5) {
            var14 = Utils.readFixedSizeUTF16Str(var2, var10);
         }

         int var11 = Utils.readUINT16(var2);
         if (var5) {
            var3 = (long)Utils.readUINT16(var2);
         } else {
            var3 = Utils.readUINT32(var2);
         }

         if (!var5) {
            var14 = Utils.readFixedSizeUTF16Str(var2, var10);
         }

         MetadataDescriptor var15 = new MetadataDescriptor(var12.getContainerType(), var14, var11, var7, var8);
         switch (var11) {
            case 0:
               var15.setStringValue(Utils.readFixedSizeUTF16Str(var2, (int)var3));
               break;
            case 1:
               var15.setBinaryValue(Utils.readBinary(var2, var3));
               break;
            case 2:
               var15.setBooleanValue(this.readBoolean(var2, (int)var3));
               break;
            case 3:
               var15.setDWordValue(Utils.readUINT32(var2));
               break;
            case 4:
               var15.setQWordValue(Utils.readUINT64(var2));
               break;
            case 5:
               var15.setWordValue(Utils.readUINT16(var2));
               break;
            case 6:
               var15.setGUIDValue(Utils.readGUID(var2));
               break;
            default:
               StringBuilder var13 = new StringBuilder();
               var13.append("Invalid datatype: ");
               var13.append(new String(Utils.readBinary(var2, var3)));
               var15.setStringValue(var13.toString());
         }

         var12.addDescriptor(var15);
      }

      return var12;
   }
}
