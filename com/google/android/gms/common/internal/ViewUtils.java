package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.Resources.NotFoundException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;

public class ViewUtils {
   private ViewUtils() {
   }

   public static String getXmlAttributeString(String var0, String var1, Context var2, AttributeSet var3, boolean var4, boolean var5, String var6) {
      if (var3 == null) {
         var0 = null;
      } else {
         var0 = var3.getAttributeValue(var0, var1);
      }

      String var18 = var0;
      if (var0 != null) {
         var18 = var0;
         if (var0.startsWith("@string/")) {
            var18 = var0;
            if (var4) {
               String var9 = var0.substring(8);
               String var10 = var2.getPackageName();
               TypedValue var19 = new TypedValue();

               try {
                  Resources var11 = var2.getResources();
                  int var8 = String.valueOf(var10).length();
                  int var7 = String.valueOf(var9).length();
                  StringBuilder var16 = new StringBuilder(var8 + 8 + var7);
                  var16.append(var10);
                  var16.append(":string/");
                  var16.append(var9);
                  var11.getValue(var16.toString(), var19, true);
               } catch (NotFoundException var12) {
                  StringBuilder var15 = new StringBuilder(String.valueOf(var1).length() + 30 + var0.length());
                  var15.append("Could not find resource for ");
                  var15.append(var1);
                  var15.append(": ");
                  var15.append(var0);
                  Log.w(var6, var15.toString());
               }

               if (var19.string != null) {
                  var18 = var19.string.toString();
               } else {
                  String var17 = var19.toString();
                  StringBuilder var20 = new StringBuilder(String.valueOf(var1).length() + 28 + var17.length());
                  var20.append("Resource ");
                  var20.append(var1);
                  var20.append(" was not a string: ");
                  var20.append(var17);
                  Log.w(var6, var20.toString());
                  var18 = var0;
               }
            }
         }
      }

      if (var5 && var18 == null) {
         StringBuilder var14 = new StringBuilder(String.valueOf(var1).length() + 33);
         var14.append("Required XML attribute \"");
         var14.append(var1);
         var14.append("\" missing");
         Log.w(var6, var14.toString());
      }

      return var18;
   }
}
