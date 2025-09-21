package com.one.yfoo.host.utils;

import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build.VERSION;

public class ClipboardUtils {
   private ClipboardUtils() {
   }

   public static void copyText(Context var0, String var1) {
      ClipboardManager var2 = (ClipboardManager)var0.getSystemService("clipboard");
      if (VERSION.SDK_INT >= 11) {
         var2.setPrimaryClip(ClipData.newPlainText("", var1));
      } else {
         var2.setText(var1);
      }
   }

   public static CharSequence getText(Context var0) {
      ClipboardManager var1 = (ClipboardManager)var0.getSystemService("clipboard");
      if (VERSION.SDK_INT < 11) {
         return var1.getText();
      } else {
         ClipDescription var2 = var1.getPrimaryClipDescription();
         ClipData var3 = var1.getPrimaryClip();
         return (CharSequence)(var3 != null && var2 != null && var2.hasMimeType("text/plain") ? var3.getItemAt(0).getText() : "");
      }
   }

   public static boolean hasText(Context var0) {
      ClipboardManager var3 = (ClipboardManager)var0.getSystemService("clipboard");
      if (VERSION.SDK_INT < 11) {
         return var3.hasText();
      } else {
         ClipDescription var2 = var3.getPrimaryClipDescription();
         boolean var1;
         if (var3.getPrimaryClip() != null && var2 != null && var2.hasMimeType("text/plain")) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }
}
