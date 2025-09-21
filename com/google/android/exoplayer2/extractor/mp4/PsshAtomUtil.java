package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.nio.ByteBuffer;
import java.util.UUID;

public final class PsshAtomUtil {
   private static final String TAG = "PsshAtomUtil";

   private PsshAtomUtil() {
   }

   public static byte[] buildPsshAtom(UUID var0, byte[] var1) {
      return buildPsshAtom(var0, null, var1);
   }

   public static byte[] buildPsshAtom(UUID var0, UUID[] var1, byte[] var2) {
      byte var4 = 0;
      int var3;
      if (var2 != null) {
         var3 = var2.length;
      } else {
         var3 = 0;
      }

      int var5 = var3 + 32;
      var3 = var5;
      if (var1 != null) {
         var3 = var5 + var1.length * 16 + 4;
      }

      ByteBuffer var6 = ByteBuffer.allocate(var3);
      var6.putInt(var3);
      var6.putInt(1886614376);
      if (var1 != null) {
         var3 = 16777216;
      } else {
         var3 = 0;
      }

      var6.putInt(var3);
      var6.putLong(var0.getMostSignificantBits());
      var6.putLong(var0.getLeastSignificantBits());
      if (var1 != null) {
         var6.putInt(var1.length);
         var5 = var1.length;

         for (int var10 = var4; var10 < var5; var10++) {
            var0 = var1[var10];
            var6.putLong(var0.getMostSignificantBits());
            var6.putLong(var0.getLeastSignificantBits());
         }
      }

      if (var2 != null && var2.length != 0) {
         var6.putInt(var2.length);
         var6.put(var2);
      }

      return var6.array();
   }

   public static boolean isPsshAtom(byte[] var0) {
      boolean var1;
      if (parsePsshAtom(var0) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static PsshAtomUtil.PsshAtom parsePsshAtom(byte[] var0) {
      ParsableByteArray var4 = new ParsableByteArray(var0);
      if (var4.limit() < 32) {
         return null;
      } else {
         var4.setPosition(0);
         if (var4.readInt() != var4.bytesLeft() + 4) {
            return null;
         } else if (var4.readInt() != 1886614376) {
            return null;
         } else {
            int var2 = Atom.parseFullAtomVersion(var4.readInt());
            if (var2 > 1) {
               StringBuilder var6 = new StringBuilder(37);
               var6.append("Unsupported pssh version: ");
               var6.append(var2);
               Log.w("PsshAtomUtil", var6.toString());
               return null;
            } else {
               UUID var5 = new UUID(var4.readLong(), var4.readLong());
               if (var2 == 1) {
                  var4.skipBytes(var4.readUnsignedIntToInt() * 16);
               }

               int var1 = var4.readUnsignedIntToInt();
               if (var1 != var4.bytesLeft()) {
                  return null;
               } else {
                  byte[] var3 = new byte[var1];
                  var4.readBytes(var3, 0, var1);
                  return new PsshAtomUtil.PsshAtom(var5, var2, var3);
               }
            }
         }
      }
   }

   public static byte[] parseSchemeSpecificData(byte[] var0, UUID var1) {
      PsshAtomUtil.PsshAtom var2 = parsePsshAtom(var0);
      if (var2 == null) {
         return null;
      } else if (!var1.equals(var2.uuid)) {
         String var3 = String.valueOf(var1);
         String var4 = String.valueOf(var2.uuid);
         StringBuilder var5 = new StringBuilder(String.valueOf(var3).length() + 33 + String.valueOf(var4).length());
         var5.append("UUID mismatch. Expected: ");
         var5.append(var3);
         var5.append(", got: ");
         var5.append(var4);
         var5.append(".");
         Log.w("PsshAtomUtil", var5.toString());
         return null;
      } else {
         return var2.schemeData;
      }
   }

   public static UUID parseUuid(byte[] var0) {
      PsshAtomUtil.PsshAtom var1 = parsePsshAtom(var0);
      return var1 == null ? null : var1.uuid;
   }

   public static int parseVersion(byte[] var0) {
      PsshAtomUtil.PsshAtom var1 = parsePsshAtom(var0);
      return var1 == null ? -1 : var1.version;
   }

   private static class PsshAtom {
      private final byte[] schemeData;
      private final UUID uuid;
      private final int version;

      public PsshAtom(UUID var1, int var2, byte[] var3) {
         this.uuid = var1;
         this.version = var2;
         this.schemeData = var3;
      }
   }
}
