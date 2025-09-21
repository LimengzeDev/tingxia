package com.tencent.bugly.proguard;

import java.io.PrintStream;
import java.util.HashMap;
import java.util.Map;

public final class g extends m {
   static byte[] k;
   static Map<String, String> l;
   static final boolean m = true;
   public short a = 0;
   public byte b = 0;
   public int c = 0;
   public int d = 0;
   public String e = null;
   public String f = null;
   public byte[] g;
   public int h = 0;
   public Map<String, String> i;
   public Map<String, String> j;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public final void a(k var1) {
      Exception var10000;
      label47: {
         try {
            this.a = var1.a(this.a, 1, true);
            this.b = var1.a(this.b, 2, true);
            this.c = var1.a(this.c, 3, true);
            this.d = var1.a(this.d, 4, true);
            this.e = var1.b(5, true);
            this.f = var1.b(6, true);
            if (k == null) {
               k = new byte[]{0};
            }
         } catch (Exception var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label47;
         }

         Map var2;
         try {
            this.g = var1.c(7, true);
            this.h = var1.a(this.h, 8, true);
            var2 = l;
         } catch (Exception var7) {
            var10000 = var7;
            boolean var13 = false;
            break label47;
         }

         if (var2 == null) {
            try {
               HashMap var10 = new HashMap();
               l = var10;
               var10.put("", "");
            } catch (Exception var6) {
               var10000 = var6;
               boolean var14 = false;
               break label47;
            }
         }

         try {
            this.i = (Map<String, String>)var1.a(l, 9, true);
            if (l == null) {
               HashMap var11 = new HashMap();
               l = var11;
               var11.put("", "");
            }
         } catch (Exception var5) {
            var10000 = var5;
            boolean var15 = false;
            break label47;
         }

         try {
            this.j = (Map<String, String>)var1.a(l, 10, true);
            return;
         } catch (Exception var4) {
            var10000 = var4;
            boolean var16 = false;
         }
      }

      Exception var9 = var10000;
      var9.printStackTrace();
      PrintStream var12 = System.out;
      StringBuilder var3 = new StringBuilder("RequestPacket decode error ");
      var3.append(com.tencent.bugly.proguard.f.a(this.g));
      var12.println(var3.toString());
      throw new RuntimeException(var9);
   }

   @Override
   public final void a(l var1) {
      var1.a(this.a, 1);
      var1.a(this.b, 2);
      var1.a(this.c, 3);
      var1.a(this.d, 4);
      var1.a(this.e, 5);
      var1.a(this.f, 6);
      var1.a(this.g, 7);
      var1.a(this.h, 8);
      var1.a(this.i, 9);
      var1.a(this.j, 10);
   }

   @Override
   public final void a(StringBuilder var1, int var2) {
      i var3 = new i(var1, var2);
      var3.a(this.a, "iVersion");
      var3.a(this.b, "cPacketType");
      var3.a(this.c, "iMessageType");
      var3.a(this.d, "iRequestId");
      var3.a(this.e, "sServantName");
      var3.a(this.f, "sFuncName");
      var3.a(this.g, "sBuffer");
      var3.a(this.h, "iTimeout");
      var3.a(this.i, "context");
      var3.a(this.j, "status");
   }

   @Override
   public final Object clone() {
      Object var1;
      try {
         var1 = super.clone();
      } catch (CloneNotSupportedException var2) {
         if (!m) {
            throw new AssertionError();
         }

         var1 = null;
      }

      return var1;
   }

   @Override
   public final boolean equals(Object var1) {
      g var3 = (g)var1;
      short var2 = var3.a;
      var1 = 1;
      return n.a(1, var2)
         && n.a(1, var3.b)
         && n.a(1, var3.c)
         && n.a(1, var3.d)
         && n.a(var1, var3.e)
         && n.a(var1, var3.f)
         && n.a(var1, var3.g)
         && n.a(1, var3.h)
         && n.a(var1, var3.i)
         && n.a(var1, var3.j);
   }
}
