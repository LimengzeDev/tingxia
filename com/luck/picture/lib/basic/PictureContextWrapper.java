package com.luck.picture.lib.basic;

import android.content.Context;
import android.content.ContextWrapper;
import com.luck.picture.lib.language.PictureLanguageUtils;

public class PictureContextWrapper extends ContextWrapper {
   public PictureContextWrapper(Context var1) {
      super(var1);
   }

   public static ContextWrapper wrap(Context var0, int var1) {
      if (var1 != -2) {
         PictureLanguageUtils.setAppLanguage(var0, var1);
      }

      return new PictureContextWrapper(var0);
   }

   public Object getSystemService(String var1) {
      return "audio".equals(var1) ? this.getApplicationContext().getSystemService(var1) : super.getSystemService(var1);
   }
}
