package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;

public final class CeaUtil {
   private static final int COUNTRY_CODE = 181;
   private static final int PAYLOAD_TYPE_CC = 4;
   private static final int PROVIDER_CODE_ATSC = 49;
   private static final int PROVIDER_CODE_DIRECTV = 47;
   private static final String TAG = "CeaUtil";
   public static final int USER_DATA_IDENTIFIER_GA94 = 1195456820;
   public static final int USER_DATA_TYPE_CODE_MPEG_CC = 3;

   private CeaUtil() {
   }

   public static void consume(long var0, ParsableByteArray var2, TrackOutput[] var3) {
      while (true) {
         int var4 = var2.bytesLeft();
         boolean var8 = true;
         if (var4 <= 1) {
            return;
         }

         int var5 = readNon255TerminatedValue(var2);
         int var6 = readNon255TerminatedValue(var2);
         int var7 = var2.getPosition() + var6;
         if (var6 != -1 && var6 <= var2.bytesLeft()) {
            var4 = var7;
            if (var5 == 4) {
               var4 = var7;
               if (var6 >= 8) {
                  var4 = var2.readUnsignedByte();
                  int var9 = var2.readUnsignedShort();
                  if (var9 == 49) {
                     var5 = var2.readInt();
                  } else {
                     var5 = 0;
                  }

                  var6 = var2.readUnsignedByte();
                  if (var9 == 47) {
                     var2.skipBytes(1);
                  }

                  boolean var12;
                  if (var4 == 181 && (var9 == 49 || var9 == 47) && var6 == 3) {
                     var12 = true;
                  } else {
                     var12 = false;
                  }

                  boolean var16 = var12;
                  if (var9 == 49) {
                     boolean var14;
                     if (var5 == 1195456820) {
                        var14 = var8;
                     } else {
                        var14 = false;
                     }

                     var16 = var12 & var14;
                  }

                  var4 = var7;
                  if (var16) {
                     consumeCcData(var0, var2, var3);
                     var4 = var7;
                  }
               }
            }
         } else {
            Log.w("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
            var4 = var2.limit();
         }

         var2.setPosition(var4);
      }
   }

   public static void consumeCcData(long var0, ParsableByteArray var2, TrackOutput[] var3) {
      int var6 = var2.readUnsignedByte();
      byte var5 = 0;
      boolean var4;
      if ((var6 & 64) != 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         var2.skipBytes(1);
         var6 = (var6 & 31) * 3;
         int var8 = var2.getPosition();
         int var7 = var3.length;

         for (int var10 = var5; var10 < var7; var10++) {
            TrackOutput var9 = var3[var10];
            var2.setPosition(var8);
            var9.sampleData(var2, var6);
            if (var0 != -9223372036854775807L) {
               var9.sampleMetadata(var0, 1, var6, 0, null);
            }
         }
      }
   }

   private static int readNon255TerminatedValue(ParsableByteArray var0) {
      int var1 = 0;

      while (var0.bytesLeft() != 0) {
         int var3 = var0.readUnsignedByte();
         int var2 = var1 + var3;
         var1 = var2;
         if (var3 != 255) {
            return var2;
         }
      }

      return -1;
   }
}
