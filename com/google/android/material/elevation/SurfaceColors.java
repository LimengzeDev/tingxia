package com.google.android.material.elevation;

import android.content.Context;
import com.google.android.material.R;
import com.google.android.material.color.MaterialColors;

public enum SurfaceColors {
   SURFACE_0,
   SURFACE_1,
   SURFACE_2,
   SURFACE_3,
   SURFACE_4,
   SURFACE_5;

   private static final SurfaceColors[] $VALUES;
   private final int elevationResId;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      SurfaceColors var3 = new SurfaceColors(R.dimen.m3_sys_elevation_level0);
      SURFACE_0 = var3;
      SurfaceColors var1 = new SurfaceColors(R.dimen.m3_sys_elevation_level1);
      SURFACE_1 = var1;
      SurfaceColors var0 = new SurfaceColors(R.dimen.m3_sys_elevation_level2);
      SURFACE_2 = var0;
      SurfaceColors var4 = new SurfaceColors(R.dimen.m3_sys_elevation_level3);
      SURFACE_3 = var4;
      SurfaceColors var2 = new SurfaceColors(R.dimen.m3_sys_elevation_level4);
      SURFACE_4 = var2;
      SurfaceColors var5 = new SurfaceColors(R.dimen.m3_sys_elevation_level5);
      SURFACE_5 = var5;
      $VALUES = new SurfaceColors[]{var3, var1, var0, var4, var2, var5};
   }

   private SurfaceColors(int var3) {
      this.elevationResId = var3;
   }

   public static int getColorForElevation(Context var0, float var1) {
      return new ElevationOverlayProvider(var0).compositeOverlay(MaterialColors.getColor(var0, R.attr.colorSurface, 0), var1);
   }

   public int getColor(Context var1) {
      return getColorForElevation(var1, var1.getResources().getDimension(this.elevationResId));
   }
}
