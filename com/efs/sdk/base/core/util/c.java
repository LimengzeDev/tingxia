package com.efs.sdk.base.core.util;

import java.io.ByteArrayOutputStream;
import java.util.zip.GZIPOutputStream;

public final class c {
   public static byte[] a(byte[] var0) {
      try {
         ByteArrayOutputStream var1 = new ByteArrayOutputStream();
         GZIPOutputStream var2 = new GZIPOutputStream(var1);
         var2.write(var0);
         var2.close();
         var0 = var1.toByteArray();
         var1.flush();
         var1.close();
         return var0;
      } catch (Exception var3) {
         Log.e("efs.base", "gzip error", var3);
         return null;
      }
   }
}
