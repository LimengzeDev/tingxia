package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.utils.Logger;
import com.airbnb.lottie.utils.MiscUtils;
import java.util.ArrayList;
import java.util.List;

public class ShapeData {
   private boolean closed;
   private final List<CubicCurveData> curves;
   private PointF initialPoint;

   public ShapeData() {
      this.curves = new ArrayList<>();
   }

   public ShapeData(PointF var1, boolean var2, List<CubicCurveData> var3) {
      this.initialPoint = var1;
      this.closed = var2;
      this.curves = new ArrayList<>(var3);
   }

   public List<CubicCurveData> getCurves() {
      return this.curves;
   }

   public PointF getInitialPoint() {
      return this.initialPoint;
   }

   public void interpolateBetween(ShapeData var1, ShapeData var2, float var3) {
      if (this.initialPoint == null) {
         this.initialPoint = new PointF();
      }

      boolean var6;
      if (!var1.isClosed() && !var2.isClosed()) {
         var6 = false;
      } else {
         var6 = true;
      }

      this.closed = var6;
      if (var1.getCurves().size() != var2.getCurves().size()) {
         StringBuilder var7 = new StringBuilder();
         var7.append("Curves must have the same number of control points. Shape 1: ");
         var7.append(var1.getCurves().size());
         var7.append("\tShape 2: ");
         var7.append(var2.getCurves().size());
         Logger.warning(var7.toString());
      }

      int var5 = Math.min(var1.getCurves().size(), var2.getCurves().size());
      if (this.curves.size() < var5) {
         for (int var4 = this.curves.size(); var4 < var5; var4++) {
            this.curves.add(new CubicCurveData());
         }
      } else if (this.curves.size() > var5) {
         for (int var13 = this.curves.size() - 1; var13 >= var5; var13--) {
            List var15 = this.curves;
            var15.remove(var15.size() - 1);
         }
      }

      PointF var16 = var1.getInitialPoint();
      PointF var8 = var2.getInitialPoint();
      this.setInitialPoint(MiscUtils.lerp(var16.x, var8.x, var3), MiscUtils.lerp(var16.y, var8.y, var3));

      for (int var14 = this.curves.size() - 1; var14 >= 0; var14--) {
         CubicCurveData var9 = var1.getCurves().get(var14);
         CubicCurveData var10 = var2.getCurves().get(var14);
         var8 = var9.getControlPoint1();
         var16 = var9.getControlPoint2();
         PointF var12 = var9.getVertex();
         PointF var11 = var10.getControlPoint1();
         PointF var19 = var10.getControlPoint2();
         PointF var20 = var10.getVertex();
         this.curves.get(var14).setControlPoint1(MiscUtils.lerp(var8.x, var11.x, var3), MiscUtils.lerp(var8.y, var11.y, var3));
         this.curves.get(var14).setControlPoint2(MiscUtils.lerp(var16.x, var19.x, var3), MiscUtils.lerp(var16.y, var19.y, var3));
         this.curves.get(var14).setVertex(MiscUtils.lerp(var12.x, var20.x, var3), MiscUtils.lerp(var12.y, var20.y, var3));
      }
   }

   public boolean isClosed() {
      return this.closed;
   }

   public void setClosed(boolean var1) {
      this.closed = var1;
   }

   public void setInitialPoint(float var1, float var2) {
      if (this.initialPoint == null) {
         this.initialPoint = new PointF();
      }

      this.initialPoint.set(var1, var2);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ShapeData{numCurves=");
      var1.append(this.curves.size());
      var1.append("closed=");
      var1.append(this.closed);
      var1.append('}');
      return var1.toString();
   }
}
