package com.efs.sdk.base.core.d;

import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.protocol.ILogProtocol;
import java.io.File;

public final class b {
   public a a;
   public c b;
   public byte[] c;
   public File d;

   public b(String var1, byte var2) {
      this.a = new a(var1, var2);
      this.b = new c();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static b a(ILogProtocol var0) {
      Object var4 = null;

      Exception var3;
      label50: {
         b var2;
         try {
            var2 = new b(var0.getLogType(), var0.getLogProtocol());
         } catch (Exception var9) {
            var3 = var9;
            var10 = (b)var4;
            break label50;
         }

         Exception var10000;
         label41: {
            int var1;
            try {
               var1 = var0.getBodyType();
            } catch (Exception var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label41;
            }

            if (var1 != 0) {
               if (var1 != 1) {
                  try {
                     StringBuilder var11 = new StringBuilder("Can not support body type: ");
                     var11.append(var0.getBodyType());
                     Log.w("efs.base", var11.toString());
                     return var2;
                  } catch (Exception var5) {
                     var10000 = var5;
                     boolean var13 = false;
                  }
               } else {
                  try {
                     var2.b(1);
                     File var12 = new File(var0.getFilePath());
                     var2.d = var12;
                     return var2;
                  } catch (Exception var6) {
                     var10000 = var6;
                     boolean var14 = false;
                  }
               }
            } else {
               try {
                  var2.b(0);
                  var2.a(var0.generate());
                  return var2;
               } catch (Exception var7) {
                  var10000 = var7;
                  boolean var15 = false;
               }
            }
         }

         var3 = var10000;
         var10 = var2;
      }

      Log.e("efs.base", "log send error", var3);
      return var10;
   }

   private void d() {
      if (this.a.c == 0) {
         byte[] var1 = this.c;
         if (var1 != null) {
            this.a.f = (long)var1.length;
            return;
         }
      }

      if (this.a.c == 1 && this.d.exists()) {
         this.a.f = this.d.length();
      }
   }

   public final long a() {
      this.d();
      return this.a.f;
   }

   public final void a(int var1) {
      this.a.e = var1;
      this.d();
   }

   public final void a(String var1) {
      this.a.d = var1;
   }

   public final void a(byte[] var1) {
      this.c = var1;
      this.d();
   }

   public final void b(int var1) {
      this.a.c = var1;
   }

   public final boolean b() {
      return !"none".equals(this.a.d);
   }

   public final void c() {
      this.b.a = true;
   }
}
