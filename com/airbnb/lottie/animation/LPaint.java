package com.airbnb.lottie.animation;

import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.PorterDuff.Mode;
import android.os.LocaleList;
import android.os.Build.VERSION;
import com.airbnb.lottie.utils.MiscUtils;

public class LPaint extends Paint {
   public LPaint() {
   }

   public LPaint(int var1) {
      super(var1);
   }

   public LPaint(int var1, Mode var2) {
      super(var1);
      this.setXfermode(new PorterDuffXfermode(var2));
   }

   public LPaint(Mode var1) {
      this.setXfermode(new PorterDuffXfermode(var1));
   }

   public void setAlpha(int var1) {
      if (VERSION.SDK_INT < 30) {
         int var2 = this.getColor();
         this.setColor(MiscUtils.clamp(var1, 0, 255) << 24 | var2 & 16777215);
      } else {
         super.setAlpha(MiscUtils.clamp(var1, 0, 255));
      }
   }

   public void setTextLocales(LocaleList var1) {
   }
}
