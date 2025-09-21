package com.umeng.analytics.filter;

import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class d {
   private static final String b = "Ă";
   private final String a = "MD5";
   private MessageDigest c;
   private Set<Object> d = new HashSet<>();
   private boolean e;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public d(boolean var1, String var2) {
      int var3 = 0;
      byte var4 = 0;
      this.e = false;
      this.e = var1;

      try {
         this.c = MessageDigest.getInstance("MD5");
      } catch (NoSuchAlgorithmException var9) {
         var9.printStackTrace();
      }

      if (var2 != null) {
         if (var1) {
            IllegalArgumentException var10000;
            label55: {
               try {
                  var13 = Base64.decode(var2.getBytes(), 0);
               } catch (IllegalArgumentException var12) {
                  var10000 = var12;
                  boolean var10001 = false;
                  break label55;
               }

               var3 = var4;

               while (true) {
                  try {
                     if (var3 >= var13.length / 4) {
                        return;
                     }
                  } catch (IllegalArgumentException var11) {
                     var10000 = var11;
                     boolean var20 = false;
                     break;
                  }

                  int var7 = var3 * 4;
                  byte var5 = var13[var7 + 0];
                  var4 = var13[var7 + 1];
                  byte var6 = var13[var7 + 2];
                  byte var19 = var13[var7 + 3];

                  try {
                     this.d.add(((var5 & 255) << 24) + ((var4 & 255) << 16) + ((var6 & 255) << 8) + (var19 & 255));
                  } catch (IllegalArgumentException var10) {
                     var10000 = var10;
                     boolean var21 = false;
                     break;
                  }

                  var3++;
               }
            }

            IllegalArgumentException var14 = var10000;
            var14.printStackTrace();
         } else {
            String[] var8 = var2.split("Ă");

            for (int var18 = var8.length; var3 < var18; var3++) {
               var2 = var8[var3];
               this.d.add(var2);
            }
         }
      }
   }

   private Integer c(String var1) {
      try {
         this.c.update(var1.getBytes());
         var7 = this.c.digest();
      } catch (Exception var6) {
         var6.printStackTrace();
         return null;
      }

      byte var4 = var7[0];
      byte var2 = var7[1];
      byte var5 = var7[2];
      byte var3 = var7[3];
      return ((var4 & 0xFF) << 24) + ((var2 & 0xFF) << 16) + ((var5 & 0xFF) << 8) + (var3 & 0xFF);
   }

   public void a() {
      StringBuilder var1 = new StringBuilder();
      Iterator var2 = this.d.iterator();

      while (var2.hasNext()) {
         var1.append(var2.next());
         if (var1.length() > 0) {
            var1.append(",");
         }
      }

      System.out.println(var1.toString());
   }

   public boolean a(String var1) {
      return this.e ? this.d.contains(this.c(var1)) : this.d.contains(var1);
   }

   public void b(String var1) {
      if (this.e) {
         this.d.add(this.c(var1));
      } else {
         this.d.add(var1);
      }
   }

   @Override
   public String toString() {
      if (!this.e) {
         StringBuilder var6 = new StringBuilder();

         for (Object var9 : this.d) {
            if (var6.length() > 0) {
               var6.append("Ă");
            }

            var6.append(var9.toString());
         }

         return var6.toString();
      } else {
         byte[] var4 = new byte[this.d.size() * 4];
         Iterator var5 = this.d.iterator();
         int var1 = 0;

         while (var5.hasNext()) {
            int var2 = (Integer)var5.next();
            int var3 = var1 + 1;
            var4[var1] = (byte)((0xFF000000 & var2) >> 24);
            var1 = var3 + 1;
            var4[var3] = (byte)((0xFF0000 & var2) >> 16);
            var3 = var1 + 1;
            var4[var1] = (byte)((0xFF00 & var2) >> 8);
            var1 = var3 + 1;
            var4[var3] = (byte)(var2 & 0xFF);
         }

         return new String(Base64.encode(var4, 0));
      }
   }
}
