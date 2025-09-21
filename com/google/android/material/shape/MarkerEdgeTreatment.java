package com.google.android.material.shape;

public final class MarkerEdgeTreatment extends EdgeTreatment {
   private final float radius;

   public MarkerEdgeTreatment(float var1) {
      this.radius = var1 - 0.001F;
   }

   @Override
   boolean forceIntersection() {
      return true;
   }

   @Override
   public void getEdgePath(float var1, float var2, float var3, ShapePath var4) {
      var1 = (float)((double)this.radius * Math.sqrt(2.0) / 2.0);
      var3 = (float)Math.sqrt(Math.pow((double)this.radius, 2.0) - Math.pow((double)var1, 2.0));
      var4.reset(var2 - var1, (float)(-((double)this.radius * Math.sqrt(2.0) - (double)this.radius)) + var3);
      var4.lineTo(var2, (float)(-((double)this.radius * Math.sqrt(2.0) - (double)this.radius)));
      var4.lineTo(var2 + var1, (float)(-((double)this.radius * Math.sqrt(2.0) - (double)this.radius)) + var3);
   }
}
