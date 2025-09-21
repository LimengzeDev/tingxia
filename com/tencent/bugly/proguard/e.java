package com.tencent.bugly.proguard;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.HashMap;

public final class e extends d {
   static HashMap<String, byte[]> h;
   static HashMap<String, HashMap<String, byte[]>> i;
   protected g g;
   private int j;

   public e() {
      g var1 = new g();
      this.g = var1;
      this.j = 0;
      var1.a = 2;
   }

   @Override
   public final <T> void a(String var1, T var2) {
      if (!var1.startsWith(".")) {
         super.a(var1, var2);
      } else {
         throw new IllegalArgumentException("put name can not startwith . , now is ".concat(String.valueOf(var1)));
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public final void a(byte[] var1) {
      if (var1.length >= 4) {
         Exception var10000;
         label48: {
            short var2;
            try {
               k var3 = new k(var1, (byte)0);
               var3.a(this.c);
               this.g.a(var3);
               var2 = this.g.a;
            } catch (Exception var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label48;
            }

            label45:
            if (var2 == 3) {
               try {
                  var9 = new k(this.g.g);
                  var9.a(this.c);
                  if (h == null) {
                     HashMap var13 = new HashMap();
                     h = var13;
                     var13.put("", new byte[0]);
                  }
               } catch (Exception var5) {
                  var10000 = var5;
                  boolean var16 = false;
                  break label45;
               }

               try {
                  this.e = var9.a(h, 0, false);
                  return;
               } catch (Exception var4) {
                  var10000 = var4;
                  boolean var17 = false;
               }
            } else {
               label44: {
                  try {
                     var10 = new k(this.g.g);
                     var10.a(this.c);
                     if (i == null) {
                        HashMap var14 = new HashMap();
                        i = var14;
                        var14 = new HashMap();
                        var14.put("", new byte[0]);
                        i.put("", var14);
                     }
                  } catch (Exception var7) {
                     var10000 = var7;
                     boolean var18 = false;
                     break label44;
                  }

                  try {
                     this.a = var10.a(i, 0, false);
                     HashMap var12 = new HashMap();
                     this.b = var12;
                     return;
                  } catch (Exception var6) {
                     var10000 = var6;
                     boolean var19 = false;
                  }
               }
            }
         }

         Exception var11 = var10000;
         throw new RuntimeException(var11);
      } else {
         throw new IllegalArgumentException("decode package must include size head");
      }
   }

   @Override
   public final byte[] a() {
      if (this.g.a == 2) {
         if (this.g.e.equals("")) {
            throw new IllegalArgumentException("servantName can not is null");
         }

         if (this.g.f.equals("")) {
            throw new IllegalArgumentException("funcName can not is null");
         }
      } else {
         if (this.g.e == null) {
            this.g.e = "";
         }

         if (this.g.f == null) {
            this.g.f = "";
         }
      }

      l var2 = new l(0);
      var2.a(this.c);
      if (this.g.a == 2) {
         var2.a(this.a, 0);
      } else {
         var2.a(this.e, 0);
      }

      this.g.g = n.a(var2.a);
      var2 = new l(0);
      var2.a(this.c);
      this.g.a(var2);
      byte[] var5 = n.a(var2.a);
      int var1 = var5.length + 4;
      ByteBuffer var3 = ByteBuffer.allocate(var1);
      ((Buffer)var3.putInt(var1).put(var5)).flip();
      return var3.array();
   }

   @Override
   public final void b() {
      super.b();
      this.g.a = 3;
   }

   public final void b(String var1) {
      this.g.e = var1;
   }

   public final void c() {
      this.g.d = 1;
   }

   public final void c(String var1) {
      this.g.f = var1;
   }
}
