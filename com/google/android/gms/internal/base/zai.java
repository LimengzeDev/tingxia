package com.google.android.gms.internal.base;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable.ConstantState;
import android.os.SystemClock;

public final class zai extends Drawable implements Callback {
   private int zaa = 0;
   private long zab;
   private int zac;
   private int zad = 255;
   private int zae;
   private int zaf = 0;
   private boolean zag = true;
   private boolean zah;
   private zah zai;
   private Drawable zaj;
   private Drawable zak;
   private boolean zal;
   private boolean zam;
   private boolean zan;
   private int zao;

   public zai(Drawable var1, Drawable var2) {
      this(null);
      Object var4 = var1;
      if (var1 == null) {
         var4 = com.google.android.gms.internal.base.zag.zaa();
      }

      this.zaj = (Drawable)var4;
      var4.setCallback(this);
      zah var5 = this.zai;
      int var3 = var5.zab;
      var5.zab = var4.getChangingConfigurations() | var3;
      var1 = var2;
      if (var2 == null) {
         var1 = com.google.android.gms.internal.base.zag.zaa();
      }

      this.zak = var1;
      var1.setCallback(this);
      zah var7 = this.zai;
      var3 = var7.zab;
      var7.zab = var1.getChangingConfigurations() | var3;
   }

   zai(zah var1) {
      this.zai = new zah(var1);
   }

   public final void draw(Canvas var1) {
      int var6 = this.zaa;
      byte var5 = 0;
      int var3 = 1;
      int var4 = 1;
      if (var6 != 1) {
         if (var6 == 2 && this.zab >= 0L) {
            float var2 = (float)(SystemClock.uptimeMillis() - this.zab) / (float)this.zae;
            if (var2 >= 1.0F) {
               var3 = var4;
            } else {
               var3 = 0;
            }

            if (var3) {
               this.zaa = 0;
            }

            var2 = Math.min(var2, 1.0F);
            this.zaf = (int)((float)this.zac * var2 + 0.0F);
         }
      } else {
         this.zab = SystemClock.uptimeMillis();
         this.zaa = 2;
         var3 = 0;
      }

      var4 = this.zaf;
      boolean var7 = this.zag;
      Drawable var9 = this.zaj;
      Drawable var8 = this.zak;
      if (!var3) {
         if (var7) {
            var9.setAlpha(this.zad - var4);
         }

         var9.draw(var1);
         if (var7) {
            var9.setAlpha(this.zad);
         }

         if (var4 > 0) {
            var8.setAlpha(var4);
            var8.draw(var1);
            var8.setAlpha(this.zad);
         }

         this.invalidateSelf();
      } else {
         label52: {
            if (var7) {
               var3 = var4;
               if (var4 != 0) {
                  break label52;
               }

               var3 = var5;
            } else {
               var3 = var4;
            }

            var9.draw(var1);
         }

         var4 = this.zad;
         if (var3 == var4) {
            var8.setAlpha(var4);
            var8.draw(var1);
         }
      }
   }

   public final int getChangingConfigurations() {
      int var1 = super.getChangingConfigurations();
      zah var2 = this.zai;
      return var1 | var2.zaa | var2.zab;
   }

   public final ConstantState getConstantState() {
      if (this.zac()) {
         this.zai.zaa = this.getChangingConfigurations();
         return this.zai;
      } else {
         return null;
      }
   }

   public final int getIntrinsicHeight() {
      return Math.max(this.zaj.getIntrinsicHeight(), this.zak.getIntrinsicHeight());
   }

   public final int getIntrinsicWidth() {
      return Math.max(this.zaj.getIntrinsicWidth(), this.zak.getIntrinsicWidth());
   }

   public final int getOpacity() {
      if (!this.zan) {
         this.zao = Drawable.resolveOpacity(this.zaj.getOpacity(), this.zak.getOpacity());
         this.zan = true;
      }

      return this.zao;
   }

   public final void invalidateDrawable(Drawable var1) {
      Callback var2 = this.getCallback();
      if (var2 != null) {
         var2.invalidateDrawable(this);
      }
   }

   public final Drawable mutate() {
      if (!this.zah && super.mutate() == this) {
         if (!this.zac()) {
            throw new IllegalStateException("One or more children of this LayerDrawable does not have constant state; this drawable cannot be mutated.");
         }

         this.zaj.mutate();
         this.zak.mutate();
         this.zah = true;
      }

      return this;
   }

   protected final void onBoundsChange(Rect var1) {
      this.zaj.setBounds(var1);
      this.zak.setBounds(var1);
   }

   public final void scheduleDrawable(Drawable var1, Runnable var2, long var3) {
      Callback var5 = this.getCallback();
      if (var5 != null) {
         var5.scheduleDrawable(this, var2, var3);
      }
   }

   public final void setAlpha(int var1) {
      if (this.zaf == this.zad) {
         this.zaf = var1;
      }

      this.zad = var1;
      this.invalidateSelf();
   }

   public final void setColorFilter(ColorFilter var1) {
      this.zaj.setColorFilter(var1);
      this.zak.setColorFilter(var1);
   }

   public final void unscheduleDrawable(Drawable var1, Runnable var2) {
      Callback var3 = this.getCallback();
      if (var3 != null) {
         var3.unscheduleDrawable(this, var2);
      }
   }

   public final Drawable zaa() {
      return this.zak;
   }

   public final void zab(int var1) {
      this.zac = this.zad;
      this.zaf = 0;
      this.zae = 250;
      this.zaa = 1;
      this.invalidateSelf();
   }

   public final boolean zac() {
      if (!this.zal) {
         ConstantState var3 = this.zaj.getConstantState();
         boolean var2 = false;
         boolean var1 = var2;
         if (var3 != null) {
            var1 = var2;
            if (this.zak.getConstantState() != null) {
               var1 = true;
            }
         }

         this.zam = var1;
         this.zal = true;
      }

      return this.zam;
   }
}
