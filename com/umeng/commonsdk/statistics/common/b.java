package com.umeng.commonsdk.statistics.common;

import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.Inflater;

public class b {
   public static int a;

   public static String a(byte[] var0, String var1) throws UnsupportedEncodingException, DataFormatException {
      var0 = b(var0);
      return var0 != null ? new String(var0, var1) : null;
   }

   public static byte[] a(String var0, String var1) throws IOException {
      return TextUtils.isEmpty(var0) ? null : a(var0.getBytes(var1));
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] a(byte[] var0) throws IOException {
      Object var2 = null;
      if (var0 != null && var0.length > 0) {
         Deflater var4 = new Deflater();
         var4.setInput(var0);
         var4.finish();
         var0 = new byte[8192];
         a = 0;
         boolean var9 = false /* VF: Semaphore variable */;

         ByteArrayOutputStream var3;
         try {
            var9 = true;
            var3 = new ByteArrayOutputStream();
            var9 = false;
         } finally {
            if (var9) {
               if (var2 != null) {
                  var2.close();
               }
            }
         }

         while (true) {
            try {
               if (var4.finished()) {
                  var4.end();
                  break;
               }

               int var1 = var4.deflate(var0);
               a += var1;
               var3.write(var0, 0, var1);
            } finally {
               ;
            }
         }

         var3.close();
         return var3.toByteArray();
      } else {
         return null;
      }
   }

   public static byte[] b(byte[] var0) throws UnsupportedEncodingException, DataFormatException {
      if (var0 != null && var0.length != 0) {
         Inflater var3 = new Inflater();
         int var2 = var0.length;
         int var1 = 0;
         var3.setInput(var0, 0, var2);
         ByteArrayOutputStream var5 = new ByteArrayOutputStream();
         byte[] var4 = new byte[1024];

         while (!var3.needsInput()) {
            var2 = var3.inflate(var4);
            var5.write(var4, var1, var2);
            var1 += var2;
         }

         var3.end();
         return var5.toByteArray();
      } else {
         return null;
      }
   }
}
