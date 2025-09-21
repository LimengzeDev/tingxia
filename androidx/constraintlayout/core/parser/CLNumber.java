package androidx.constraintlayout.core.parser;

public class CLNumber extends CLElement {
   float value = Float.NaN;

   public CLNumber(float var1) {
      super(null);
      this.value = var1;
   }

   public CLNumber(char[] var1) {
      super(var1);
   }

   public static CLElement allocate(char[] var0) {
      return new CLNumber(var0);
   }

   @Override
   public float getFloat() {
      if (Float.isNaN(this.value)) {
         this.value = Float.parseFloat(this.content());
      }

      return this.value;
   }

   @Override
   public int getInt() {
      if (Float.isNaN(this.value)) {
         this.value = (float)Integer.parseInt(this.content());
      }

      return (int)this.value;
   }

   public boolean isInt() {
      float var1 = this.getFloat();
      boolean var2;
      if ((float)((int)var1) == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void putValue(float var1) {
      this.value = var1;
   }

   @Override
   protected String toFormattedJSON(int var1, int var2) {
      StringBuilder var4 = new StringBuilder();
      this.addIndent(var4, var1);
      float var3 = this.getFloat();
      var1 = (int)var3;
      if ((float)var1 == var3) {
         var4.append(var1);
      } else {
         var4.append(var3);
      }

      return var4.toString();
   }

   @Override
   protected String toJSON() {
      float var1 = this.getFloat();
      int var2 = (int)var1;
      if ((float)var2 == var1) {
         StringBuilder var4 = new StringBuilder();
         var4.append("");
         var4.append(var2);
         return var4.toString();
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("");
         var3.append(var1);
         return var3.toString();
      }
   }
}
