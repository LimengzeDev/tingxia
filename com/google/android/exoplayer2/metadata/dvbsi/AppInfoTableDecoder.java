package com.google.android.exoplayer2.metadata.dvbsi;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataInputBuffer;
import com.google.android.exoplayer2.metadata.SimpleMetadataDecoder;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.util.ArrayList;

public final class AppInfoTableDecoder extends SimpleMetadataDecoder {
   public static final int APPLICATION_INFORMATION_TABLE_ID = 116;
   private static final int DESCRIPTOR_SIMPLE_APPLICATION_LOCATION = 21;
   private static final int DESCRIPTOR_TRANSPORT_PROTOCOL = 2;
   private static final int TRANSPORT_PROTOCOL_HTTP = 3;

   private static Metadata parseAit(ParsableBitArray var0) {
      var0.skipBits(12);
      int var3 = var0.readBits(12);
      int var2 = var0.getBytePosition();
      var0.skipBits(44);
      var0.skipBytes(var0.readBits(12));
      var0.skipBits(16);
      ArrayList var12 = new ArrayList();

      while (true) {
         int var1 = var0.getBytePosition();
         Object var9 = null;
         String var8 = null;
         if (var1 >= var2 + var3 - 4) {
            Metadata var13;
            if (var12.isEmpty()) {
               var13 = (Metadata)var9;
            } else {
               var13 = new Metadata(var12);
            }

            return var13;
         }

         var0.skipBits(48);
         int var4 = var0.readBits(8);
         var0.skipBits(4);
         var1 = var0.readBits(12);
         int var6 = var0.getBytePosition() + var1;
         var9 = null;

         while (var0.getBytePosition() < var6) {
            var1 = var0.readBits(8);
            int var7 = var0.readBits(8);
            int var5 = var0.getBytePosition() + var7;
            String var10;
            String var11;
            if (var1 != 2) {
               var11 = var8;
               var10 = (String)var9;
               if (var1 == 21) {
                  var10 = var0.readBytesAsString(var7, Charsets.US_ASCII);
                  var11 = var8;
               }
            } else {
               var1 = var0.readBits(16);
               var0.skipBits(8);
               var11 = var8;
               var10 = (String)var9;
               if (var1 == 3) {
                  while (true) {
                     var11 = var8;
                     var10 = (String)var9;
                     if (var0.getBytePosition() >= var5) {
                        break;
                     }

                     var10 = var0.readBytesAsString(var0.readBits(8), Charsets.US_ASCII);
                     var7 = var0.readBits(8);
                     var1 = 0;

                     while (true) {
                        var8 = var10;
                        if (var1 >= var7) {
                           break;
                        }

                        var0.skipBytes(var0.readBits(8));
                        var1++;
                     }
                  }
               }
            }

            var0.setPosition(var5 * 8);
            var8 = var11;
            var9 = var10;
         }

         var0.setPosition(var6 * 8);
         if (var8 != null && var9 != null) {
            var8 = String.valueOf(var8);
            var9 = String.valueOf(var9);
            if (var9.length() != 0) {
               var8 = var8.concat((String)var9);
            } else {
               var8 = new String(var8);
            }

            var12.add(new AppInfoTable(var4, var8));
         }
      }
   }

   @Override
   protected Metadata decode(MetadataInputBuffer var1, ByteBuffer var2) {
      Metadata var3;
      if (var2.get() == 116) {
         var3 = parseAit(new ParsableBitArray(var2.array(), var2.limit()));
      } else {
         var3 = null;
      }

      return var3;
   }
}
