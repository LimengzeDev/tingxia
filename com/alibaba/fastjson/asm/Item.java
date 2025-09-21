package com.alibaba.fastjson.asm;

final class Item {
   int hashCode;
   int index;
   int intVal;
   long longVal;
   Item next;
   String strVal1;
   String strVal2;
   String strVal3;
   int type;

   Item() {
   }

   Item(int var1, Item var2) {
      this.index = var1;
      this.type = var2.type;
      this.intVal = var2.intVal;
      this.longVal = var2.longVal;
      this.strVal1 = var2.strVal1;
      this.strVal2 = var2.strVal2;
      this.strVal3 = var2.strVal3;
      this.hashCode = var2.hashCode;
   }

   boolean isEqualTo(Item var1) {
      int var2 = this.type;
      boolean var4 = true;
      boolean var5 = true;
      boolean var6 = true;
      boolean var3 = true;
      if (var2 == 1) {
         return var1.strVal1.equals(this.strVal1);
      } else {
         if (var2 != 15) {
            if (var2 == 12) {
               if (var1.strVal1.equals(this.strVal1) && var1.strVal2.equals(this.strVal2)) {
                  var3 = var5;
               } else {
                  var3 = false;
               }

               return var3;
            }

            if (var2 == 13) {
               return var1.strVal1.equals(this.strVal1);
            }

            switch (var2) {
               case 3:
               case 4:
                  if (var1.intVal == this.intVal) {
                     var3 = var4;
                  } else {
                     var3 = false;
                  }

                  return var3;
               case 5:
               case 6:
                  break;
               case 7:
               case 8:
                  return var1.strVal1.equals(this.strVal1);
               default:
                  if (!var1.strVal1.equals(this.strVal1) || !var1.strVal2.equals(this.strVal2) || !var1.strVal3.equals(this.strVal3)) {
                     var3 = false;
                  }

                  return var3;
            }
         }

         if (var1.longVal == this.longVal) {
            var3 = var6;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   void set(int var1) {
      this.type = 3;
      this.intVal = var1;
      this.hashCode = 2147483647 & 3 + var1;
   }

   void set(int var1, String var2, String var3, String var4) {
      this.type = var1;
      this.strVal1 = var2;
      this.strVal2 = var3;
      this.strVal3 = var4;
      if (var1 != 1 && var1 != 7 && var1 != 8) {
         if (var1 == 12) {
            this.hashCode = var1 + var2.hashCode() * var3.hashCode() & 2147483647;
            return;
         }

         if (var1 != 13) {
            this.hashCode = var1 + var2.hashCode() * var3.hashCode() * var4.hashCode() & 2147483647;
            return;
         }
      }

      this.hashCode = var1 + var2.hashCode() & 2147483647;
   }
}
