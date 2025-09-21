package com.umeng.analytics.pro;

public class bv {
   private static int a;

   public static bu a(byte[] var0, bu var1) {
      if (var0[0] > 16) {
         return new bm.a();
      } else {
         return (bu)(var0.length > 1 && (var0[1] & 128) != 0 ? new bm.a() : var1);
      }
   }

   public static void a(int var0) {
      a = var0;
   }

   public static void a(bs var0, byte var1) throws az {
      a(var0, var1, a);
   }

   public static void a(bs var0, byte var1, int var2) throws az {
      if (var2 <= 0) {
         throw new az("Maximum skip depth exceeded");
      } else {
         int var4 = 0;
         byte var6 = 0;
         byte var5 = 0;
         switch (var1) {
            case 2:
               var0.t();
               break;
            case 3:
               var0.u();
               break;
            case 4:
               var0.y();
            case 5:
            case 7:
            case 9:
            default:
               break;
            case 6:
               var0.v();
               break;
            case 8:
               var0.w();
               break;
            case 10:
               var0.x();
               break;
            case 11:
               var0.A();
               break;
            case 12:
               var0.j();

               while (true) {
                  bn var17 = var0.l();
                  if (var17.b == 0) {
                     var0.k();
                     return;
                  }

                  byte var13 = var17.b;

                  try {
                     a(var0, var13, var2 - 1);
                  } finally {
                     ;
                  }

                  var0.m();
               }
            case 13:
               bp var16 = var0.n();

               for (int var12 = var6; var12 < var16.c; var12++) {
                  byte var3 = var16.a;
                  var4 = var2 - 1;
                  a(var0, var3, var4);
                  a(var0, var16.b, var4);
               }

               var0.o();
               break;
            case 14:
               bw var15 = var0.r();

               for (int var11 = var4; var11 < var15.b; var11++) {
                  a(var0, var15.a, var2 - 1);
               }

               var0.s();
               break;
            case 15:
               bo var7 = var0.p();

               for (int var10 = var5; var10 < var7.b; var10++) {
                  a(var0, var7.a, var2 - 1);
               }

               var0.q();
         }
      }
   }
}
