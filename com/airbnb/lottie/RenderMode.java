package com.airbnb.lottie;

public enum RenderMode {
   AUTOMATIC,
   HARDWARE,
   SOFTWARE;
   private static final RenderMode[] $VALUES;

   // $VF: Failed to inline enum fields
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      RenderMode var0 = new RenderMode();
      AUTOMATIC = var0;
      RenderMode var1 = new RenderMode();
      HARDWARE = var1;
      RenderMode var2 = new RenderMode();
      SOFTWARE = var2;
      $VALUES = new RenderMode[]{var0, var1, var2};
   }

   public boolean useSoftwareRendering(int var1, boolean var2, int var3) {
      int var4 = <unrepresentable>.$SwitchMap$com$airbnb$lottie$RenderMode[this.ordinal()];
      boolean var5 = false;
      if (var4 != 1) {
         if (var4 != 2) {
            if (var2 && var1 < 28) {
               return true;
            } else if (var3 > 4) {
               return true;
            } else {
               var2 = var5;
               if (var1 <= 25) {
                  var2 = true;
               }

               return var2;
            }
         } else {
            return true;
         }
      } else {
         return false;
      }
   }
}
