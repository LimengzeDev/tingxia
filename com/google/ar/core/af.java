package com.google.ar.core;

enum af {
   a,
   b,
   c,
   d,
   e,
   f,
   g,
   h;

   private static final af[] j;
   final int i;
   private final Class k;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      af var2 = new af(1095893248, Trackable.class);
      a = var2;
      af var0 = new af(-1, null);
      b = var0;
      af var5 = new af(1095893249, Plane.class);
      c = var5;
      af var4 = new af(1095893250, Point.class);
      d = var4;
      af var1 = new af(1095893252, AugmentedImage.class);
      e = var1;
      af var6 = new af(1095893253, AugmentedFace.class);
      f = var6;
      af var7 = new af(1095893265, DepthPoint.class);
      g = var7;
      af var3 = new af(1095893266, InstantPlacementPoint.class);
      h = var3;
      j = new af[]{var2, var0, var5, var4, var1, var6, var7, var3};
   }

   private af(int var3, Class var4) {
      this.i = var3;
      this.k = var4;
   }

   public static af a(Class var0) {
      for (af var3 : values()) {
         Class var5 = var3.k;
         if (var5 != null && var5.equals(var0)) {
            return var3;
         }
      }

      return b;
   }
}
