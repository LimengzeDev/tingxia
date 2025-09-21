package com.umeng.commonsdk.internal.crash;

import java.io.PrintWriter;
import java.io.StringWriter;

public class a {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String a(Throwable var0) {
      Object var2 = null;
      if (var0 == null) {
         return null;
      } else {
         StringWriter var3;
         try {
            var3 = new StringWriter;
         } catch (Exception var15) {
            boolean var10001 = false;
            return (String)var2;
         }

         try {
            var3./* $VF: Unable to resugar constructor */<init>();
         } catch (Exception var14) {
            boolean var18 = false;
            return (String)var2;
         }

         PrintWriter var4;
         try {
            var4 = new PrintWriter;
         } catch (Exception var13) {
            boolean var19 = false;
            return (String)var2;
         }

         try {
            var4./* $VF: Unable to resugar constructor */<init>(var3);
         } catch (Exception var12) {
            boolean var20 = false;
            return (String)var2;
         }

         try {
            var0.printStackTrace(var4);
         } catch (Exception var11) {
            boolean var21 = false;
            return (String)var2;
         }

         try {
            var0 = var0.getCause();
         } catch (Exception var10) {
            boolean var22 = false;
            return (String)var2;
         }

         while (var0 != null) {
            try {
               var0.printStackTrace(var4);
            } catch (Exception var9) {
               boolean var23 = false;
               return (String)var2;
            }

            try {
               var0 = var0.getCause();
            } catch (Exception var8) {
               boolean var24 = false;
               return (String)var2;
            }
         }

         try {
            var17 = var3.toString();
         } catch (Exception var7) {
            boolean var25 = false;
            return (String)var2;
         }

         try {
            var4.close();
         } catch (Exception var6) {
            boolean var26 = false;
            return var17;
         }

         try {
            var3.close();
            return var17;
         } catch (Exception var5) {
            boolean var27 = false;
            return var17;
         }
      }
   }
}
