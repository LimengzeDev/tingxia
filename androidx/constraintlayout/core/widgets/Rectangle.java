package androidx.constraintlayout.core.widgets;

public class Rectangle {
   public int height;
   public int width;
   public int x;
   public int y;

   public boolean contains(int var1, int var2) {
      int var3 = this.x;
      if (var1 >= var3 && var1 < var3 + this.width) {
         var1 = this.y;
         if (var2 >= var1 && var2 < var1 + this.height) {
            return true;
         }
      }

      return false;
   }

   public int getCenterX() {
      return (this.x + this.width) / 2;
   }

   public int getCenterY() {
      return (this.y + this.height) / 2;
   }

   void grow(int var1, int var2) {
      this.x -= var1;
      this.y -= var2;
      this.width += var1 * 2;
      this.height += var2 * 2;
   }

   boolean intersects(Rectangle var1) {
      int var3 = this.x;
      int var2 = var1.x;
      if (var3 >= var2 && var3 < var2 + var1.width) {
         var3 = this.y;
         var2 = var1.y;
         if (var3 >= var2 && var3 < var2 + var1.height) {
            return true;
         }
      }

      return false;
   }

   public void setBounds(int var1, int var2, int var3, int var4) {
      this.x = var1;
      this.y = var2;
      this.width = var3;
      this.height = var4;
   }
}
