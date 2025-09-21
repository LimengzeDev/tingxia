package eightbitlab.com.blurview;

public class SizeScaler {
   private static final int ROUNDING_VALUE = 64;
   private final float scaleFactor;

   public SizeScaler(float var1) {
      this.scaleFactor = var1;
   }

   private int downscaleSize(float var1) {
      return (int)Math.ceil((double)(var1 / this.scaleFactor));
   }

   private int roundSize(int var1) {
      int var2 = var1 % 64;
      return var2 == 0 ? var1 : var1 - var2 + 64;
   }

   boolean isZeroSized(int var1, int var2) {
      boolean var3;
      if (this.downscaleSize((float)var2) != 0 && this.downscaleSize((float)var1) != 0) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   SizeScaler.Size scale(int var1, int var2) {
      float var3 = (float)var1;
      var1 = this.roundSize(this.downscaleSize(var3));
      var3 /= (float)var1;
      return new SizeScaler.Size(var1, (int)Math.ceil((double)((float)var2 / var3)), var3);
   }

   static class Size {
      final int height;
      final float scaleFactor;
      final int width;

      Size(int var1, int var2, float var3) {
         this.width = var1;
         this.height = var2;
         this.scaleFactor = var3;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            if (this.width != var1.width) {
               return false;
            } else if (this.height != var1.height) {
               return false;
            } else {
               if (Float.compare(var1.scaleFactor, this.scaleFactor) != 0) {
                  var2 = false;
               }

               return var2;
            }
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         int var4 = this.width;
         int var3 = this.height;
         float var1 = this.scaleFactor;
         int var2;
         if (var1 != 0.0F) {
            var2 = Float.floatToIntBits(var1);
         } else {
            var2 = 0;
         }

         return (var4 * 31 + var3) * 31 + var2;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Size{width=");
         var1.append(this.width);
         var1.append(", height=");
         var1.append(this.height);
         var1.append(", scaleFactor=");
         var1.append(this.scaleFactor);
         var1.append('}');
         return var1.toString();
      }
   }
}
