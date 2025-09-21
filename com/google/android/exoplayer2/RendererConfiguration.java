package com.google.android.exoplayer2;

public final class RendererConfiguration {
   public static final RendererConfiguration DEFAULT = new RendererConfiguration(false);
   public final boolean tunneling;

   public RendererConfiguration(boolean var1) {
      this.tunneling = var1;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.tunneling != var1.tunneling) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.tunneling ^ 1;
   }
}
