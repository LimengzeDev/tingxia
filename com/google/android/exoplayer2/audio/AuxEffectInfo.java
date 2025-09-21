package com.google.android.exoplayer2.audio;

public final class AuxEffectInfo {
   public static final int NO_AUX_EFFECT_ID = 0;
   public final int effectId;
   public final float sendLevel;

   public AuxEffectInfo(int var1, float var2) {
      this.effectId = var1;
      this.sendLevel = var2;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.effectId != var1.effectId || Float.compare(var1.sendLevel, this.sendLevel) != 0) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return (527 + this.effectId) * 31 + Float.floatToIntBits(this.sendLevel);
   }
}
