package com.bumptech.glide.util;

public class MultiClassKey {
   private Class<?> first;
   private Class<?> second;
   private Class<?> third;

   public MultiClassKey() {
   }

   public MultiClassKey(Class<?> var1, Class<?> var2) {
      this.set(var1, var2);
   }

   public MultiClassKey(Class<?> var1, Class<?> var2, Class<?> var3) {
      this.set(var1, var2, var3);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!this.first.equals(var1.first)) {
            return false;
         } else {
            return !this.second.equals(var1.second) ? false : Util.bothNullOrEqual(this.third, var1.third);
         }
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var2 = this.first.hashCode();
      int var3 = this.second.hashCode();
      Class var4 = this.third;
      int var1;
      if (var4 != null) {
         var1 = var4.hashCode();
      } else {
         var1 = 0;
      }

      return (var2 * 31 + var3) * 31 + var1;
   }

   public void set(Class<?> var1, Class<?> var2) {
      this.set(var1, var2, null);
   }

   public void set(Class<?> var1, Class<?> var2, Class<?> var3) {
      this.first = var1;
      this.second = var2;
      this.third = var3;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("MultiClassKey{first=");
      var1.append(this.first);
      var1.append(", second=");
      var1.append(this.second);
      var1.append('}');
      return var1.toString();
   }
}
