package com.efs.sdk.net.a.a;

import java.io.InputStream;
import java.io.OutputStream;

public final class i {
   public static void a(InputStream var0, OutputStream var1, byte[] var2) {
      while (true) {
         int var3 = var0.read(var2);
         if (var3 == -1) {
            return;
         }

         var1.write(var2, 0, var3);
      }
   }
}
