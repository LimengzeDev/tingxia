package com.google.android.material.color;

final class Hct {
   private static final float CHROMA_SEARCH_ENDPOINT = 0.4F;
   private static final float DE_MAX = 1.0F;
   private static final float DE_MAX_ERROR = 1.0E-9F;
   private static final float DL_MAX = 0.2F;
   private static final float LIGHTNESS_SEARCH_ENDPOINT = 0.01F;
   private float chroma;
   private float hue;
   private float tone;

   private Hct(float var1, float var2, float var3) {
      this.setInternalState(gamutMap(var1, var2, var3));
   }

   private static Cam16 findCamByJ(float var0, float var1, float var2) {
      float var8 = 1000.0F;
      Cam16 var14 = null;
      float var5 = 1000.0F;
      float var4 = 100.0F;
      float var3 = 0.0F;

      Cam16 var15;
      while (true) {
         var15 = var14;
         if (!(Math.abs(var3 - var4) > 0.01F)) {
            break;
         }

         float var9 = (var4 - var3) / 2.0F + var3;
         int var13 = Cam16.fromJch(var9, var1, var0).getInt();
         float var12 = ColorUtils.lstarFromInt(var13);
         float var11 = Math.abs(var2 - var12);
         float var7 = var8;
         float var6 = var5;
         var15 = var14;
         if (var11 < 0.2F) {
            Cam16 var16 = Cam16.fromInt(var13);
            float var10 = var16.distance(Cam16.fromJch(var16.getJ(), var16.getChroma(), var0));
            var7 = var8;
            var6 = var5;
            var15 = var14;
            if (var10 <= 1.0F) {
               var7 = var8;
               var6 = var5;
               var15 = var14;
               if (var10 <= var8) {
                  var15 = var16;
                  var6 = var11;
                  var7 = var10;
               }
            }
         }

         if (var6 == 0.0F && var7 < 1.0E-9F) {
            break;
         }

         if (var12 < var2) {
            var3 = var9;
            var8 = var7;
            var5 = var6;
            var14 = var15;
         } else {
            var4 = var9;
            var8 = var7;
            var5 = var6;
            var14 = var15;
         }
      }

      return var15;
   }

   public static Hct from(float var0, float var1, float var2) {
      return new Hct(var0, var1, var2);
   }

   public static Hct fromInt(int var0) {
      Cam16 var1 = Cam16.fromInt(var0);
      return new Hct(var1.getHue(), var1.getChroma(), ColorUtils.lstarFromInt(var0));
   }

   private static int gamutMap(float var0, float var1, float var2) {
      return gamutMapInViewingConditions(var0, var1, var2, ViewingConditions.DEFAULT);
   }

   static int gamutMapInViewingConditions(float var0, float var1, float var2, ViewingConditions var3) {
      if (!((double)var1 < 1.0) && !((double)Math.round(var2) <= 0.0) && !((double)Math.round(var2) >= 100.0)) {
         float var5 = MathUtils.sanitizeDegrees(var0);
         var0 = var1;
         Cam16 var7 = null;
         float var4 = 0.0F;

         for (boolean var6 = true; Math.abs(var4 - var1) >= 0.4F; var0 = (var1 - var4) / 2.0F + var4) {
            Cam16 var8 = findCamByJ(var5, var0, var2);
            if (var6) {
               if (var8 != null) {
                  return var8.viewed(var3);
               }

               var6 = false;
            } else if (var8 == null) {
               var1 = var0;
            } else {
               var7 = var8;
               var4 = var0;
            }
         }

         return var7 == null ? ColorUtils.intFromLstar(var2) : var7.viewed(var3);
      } else {
         return ColorUtils.intFromLstar(var2);
      }
   }

   private void setInternalState(int var1) {
      Cam16 var3 = Cam16.fromInt(var1);
      float var2 = ColorUtils.lstarFromInt(var1);
      this.hue = var3.getHue();
      this.chroma = var3.getChroma();
      this.tone = var2;
   }

   public float getChroma() {
      return this.chroma;
   }

   public float getHue() {
      return this.hue;
   }

   public float getTone() {
      return this.tone;
   }

   public void setChroma(float var1) {
      this.setInternalState(gamutMap(this.hue, var1, this.tone));
   }

   public void setHue(float var1) {
      this.setInternalState(gamutMap(MathUtils.sanitizeDegrees(var1), this.chroma, this.tone));
   }

   public void setTone(float var1) {
      this.setInternalState(gamutMap(this.hue, this.chroma, var1));
   }

   public int toInt() {
      return gamutMap(this.hue, this.chroma, this.tone);
   }
}
