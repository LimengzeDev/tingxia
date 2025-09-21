package com.google.android.exoplayer2.text.ssa;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Ascii;

final class SsaDialogueFormat {
   public final int endTimeIndex;
   public final int length;
   public final int startTimeIndex;
   public final int styleIndex;
   public final int textIndex;

   private SsaDialogueFormat(int var1, int var2, int var3, int var4, int var5) {
      this.startTimeIndex = var1;
      this.endTimeIndex = var2;
      this.styleIndex = var3;
      this.textIndex = var4;
      this.length = var5;
   }

   public static SsaDialogueFormat fromFormatLine(String var0) {
      Assertions.checkArgument(var0.startsWith("Format:"));
      String[] var7 = TextUtils.split(var0.substring(7), ",");
      int var1 = 0;
      int var6 = -1;
      int var5 = -1;
      int var4 = -1;

      int var3;
      for (var3 = -1; var1 < var7.length; var1++) {
         byte var2;
         label51: {
            var0 = Ascii.toLowerCase(var7[var1].trim());
            var0.hashCode();
            switch (var0.hashCode()) {
               case 100571:
                  if (var0.equals("end")) {
                     var2 = 0;
                     break label51;
                  }
                  break;
               case 3556653:
                  if (var0.equals("text")) {
                     var2 = 1;
                     break label51;
                  }
                  break;
               case 109757538:
                  if (var0.equals("start")) {
                     var2 = 2;
                     break label51;
                  }
                  break;
               case 109780401:
                  if (var0.equals("style")) {
                     var2 = 3;
                     break label51;
                  }
            }

            var2 = -1;
         }

         switch (var2) {
            case 0:
               var5 = var1;
               break;
            case 1:
               var3 = var1;
               break;
            case 2:
               var6 = var1;
               break;
            case 3:
               var4 = var1;
         }
      }

      SsaDialogueFormat var9;
      if (var6 != -1 && var5 != -1 && var3 != -1) {
         var9 = new SsaDialogueFormat(var6, var5, var4, var3, var7.length);
      } else {
         var9 = null;
      }

      return var9;
   }
}
