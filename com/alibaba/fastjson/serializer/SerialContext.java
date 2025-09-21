package com.alibaba.fastjson.serializer;

public class SerialContext {
   public final int features;
   public final Object fieldName;
   public final Object object;
   public final SerialContext parent;

   public SerialContext(SerialContext var1, Object var2, Object var3, int var4, int var5) {
      this.parent = var1;
      this.object = var2;
      this.fieldName = var3;
      this.features = var4;
   }

   public Object getFieldName() {
      return this.fieldName;
   }

   public Object getObject() {
      return this.object;
   }

   public SerialContext getParent() {
      return this.parent;
   }

   public String getPath() {
      return this.toString();
   }

   @Override
   public String toString() {
      if (this.parent == null) {
         return "$";
      } else {
         StringBuilder var1 = new StringBuilder();
         this.toString(var1);
         return var1.toString();
      }
   }

   protected void toString(StringBuilder var1) {
      SerialContext var6 = this.parent;
      if (var6 == null) {
         var1.append('$');
      } else {
         var6.toString(var1);
         String var9 = (String)this.fieldName;
         if (var9 == null) {
            var1.append(".null");
         } else if (var9 instanceof Integer) {
            var1.append('[');
            var1.append(((Integer)this.fieldName).intValue());
            var1.append(']');
         } else {
            var1.append('.');
            var9 = this.fieldName.toString();
            byte var4 = 0;
            int var3 = 0;

            while (true) {
               if (var3 >= var9.length()) {
                  var7 = false;
                  break;
               }

               char var5 = var9.charAt(var3);
               if ((var5 < '0' || var5 > '9') && (var5 < 'A' || var5 > 'Z') && (var5 < 'a' || var5 > 'z') && var5 <= 128) {
                  var7 = true;
                  break;
               }

               var3++;
            }

            if (var7) {
               for (int var8 = var4; var8 < var9.length(); var8++) {
                  char var2 = var9.charAt(var8);
                  if (var2 == '\\') {
                     var1.append('\\');
                     var1.append('\\');
                     var1.append('\\');
                  } else {
                     if (var2 >= '0' && var2 <= '9' || var2 >= 'A' && var2 <= 'Z' || var2 >= 'a' && var2 <= 'z' || var2 > 128) {
                        var1.append(var2);
                        continue;
                     }

                     if (var2 == '"') {
                        var1.append('\\');
                        var1.append('\\');
                        var1.append('\\');
                     } else {
                        var1.append('\\');
                        var1.append('\\');
                     }
                  }

                  var1.append(var2);
               }
            } else {
               var1.append(var9);
            }
         }
      }
   }
}
