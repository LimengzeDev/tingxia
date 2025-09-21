package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

public class BitEncoding {
   static final boolean $assertionsDisabled = false;
   private static final boolean FORCE_8TO7_ENCODING;

   static {
      String var0;
      try {
         var0 = System.getProperty("kotlin.jvm.serialization.use8to7");
      } catch (SecurityException var1) {
         var0 = null;
      }

      FORCE_8TO7_ENCODING = "true".equals(var0);
   }

   private BitEncoding() {
   }

   private static void addModuloByte(byte[] var0, int var1) {
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      int var2 = 0;

      for (int var3 = var0.length; var2 < var3; var2++) {
         var0[var2] = (byte)(var0[var2] + var1 & 127);
      }
   }

   private static byte[] combineStringArrayIntoBytes(String[] var0) {
      if (var0 == null) {
         $$$reportNull$$$0(11);
      }

      int var3 = var0.length;
      int var2 = 0;

      int var1;
      for (var1 = 0; var2 < var3; var2++) {
         var1 += var0[var2].length();
      }

      byte[] var7 = new byte[var1];
      int var4 = var0.length;
      var1 = 0;

      for (int var9 = 0; var1 < var4; var1++) {
         String var6 = var0[var1];
         int var5 = var6.length();

         for (int var10 = 0; var10 < var5; var9++) {
            var7[var9] = (byte)var6.charAt(var10);
            var10++;
         }
      }

      return var7;
   }

   private static byte[] decode7to8(byte[] var0) {
      if (var0 == null) {
         $$$reportNull$$$0(13);
      }

      int var5 = var0.length * 7 / 8;
      byte[] var8 = new byte[var5];
      int var3 = 0;
      int var2 = 0;

      for (int var1 = 0; var3 < var5; var3++) {
         byte var6 = var0[var2];
         byte var7 = var0[++var2];
         int var4 = var1 + 1;
         var8[var3] = (byte)(((var6 & 255) >>> var1) + ((var7 & (1 << var4) - 1) << 7 - var1));
         if (var1 == 6) {
            var2++;
            var1 = 0;
         } else {
            var1 = var4;
         }
      }

      return var8;
   }

   public static byte[] decodeBytes(String[] var0) {
      if (var0 == null) {
         $$$reportNull$$$0(7);
      }

      String[] var2 = var0;
      if (var0.length > 0) {
         var2 = var0;
         if (!var0[0].isEmpty()) {
            char var1 = var0[0].charAt(0);
            if (var1 == 0) {
               byte[] var4 = UtfEncodingKt.stringsToBytes(dropMarker(var0));
               if (var4 == null) {
                  $$$reportNull$$$0(8);
               }

               return var4;
            }

            var2 = var0;
            if (var1 == '\uffff') {
               var2 = dropMarker(var0);
            }
         }
      }

      byte[] var3 = combineStringArrayIntoBytes(var2);
      addModuloByte(var3, 127);
      return decode7to8(var3);
   }

   private static String[] dropMarker(String[] var0) {
      if (var0 == null) {
         $$$reportNull$$$0(9);
      }

      var0 = (String[])var0.clone();
      var0[0] = var0[0].substring(1);
      if (var0 == null) {
         $$$reportNull$$$0(10);
      }

      return var0;
   }
}
