package com.alibaba.fastjson.asm;

public class Type {
   public static final Type BOOLEAN_TYPE = new Type(1, null, 1509950721, 1);
   public static final Type BYTE_TYPE = new Type(3, null, 1107297537, 1);
   public static final Type CHAR_TYPE = new Type(2, null, 1124075009, 1);
   public static final Type DOUBLE_TYPE = new Type(8, null, 1141048066, 1);
   public static final Type FLOAT_TYPE = new Type(6, null, 1174536705, 1);
   public static final Type INT_TYPE = new Type(5, null, 1224736769, 1);
   public static final Type LONG_TYPE = new Type(7, null, 1241579778, 1);
   public static final Type SHORT_TYPE = new Type(4, null, 1392510721, 1);
   public static final Type VOID_TYPE = new Type(0, null, 1443168256, 1);
   private final char[] buf;
   private final int len;
   private final int off;
   protected final int sort;

   private Type(int var1, char[] var2, int var3, int var4) {
      this.sort = var1;
      this.buf = var2;
      this.off = var3;
      this.len = var4;
   }

   static Type[] getArgumentTypes(String var0) {
      char[] var7 = var0.toCharArray();
      byte var5 = 1;
      int var2 = 1;
      int var1 = 0;

      while (true) {
         int var4 = var2 + 1;
         char var9 = var7[var2];
         if (var9 == ')') {
            Type[] var6 = new Type[var1];
            var1 = 0;

            for (int var10 = var5; var7[var10] != ')'; var1++) {
               var6[var1] = getType(var7, var10);
               var4 = var6[var1].len;
               byte var11;
               if (var6[var1].sort == 10) {
                  var11 = 2;
               } else {
                  var11 = 0;
               }

               var10 += var4 + var11;
            }

            return var6;
         }

         if (var9 == 'L') {
            while (true) {
               var2 = var4 + 1;
               if (var7[var4] == ';') {
                  var1++;
                  break;
               }

               var4 = var2;
            }
         } else {
            int var3 = var1;
            if (var9 != '[') {
               var3 = var1 + 1;
            }

            var2 = var4;
            var1 = var3;
         }
      }
   }

   public static int getArgumentsAndReturnSizes(String var0) {
      byte var4 = 1;
      int var2 = 1;
      int var1 = 1;

      while (true) {
         int var3 = var2 + 1;
         char var5 = var0.charAt(var2);
         if (var5 == ')') {
            char var7 = var0.charAt(var3);
            byte var6;
            if (var7 == 'V') {
               var6 = 0;
            } else {
               if (var7 != 'D' && var7 != 'J') {
                  return var1 << 2 | var4;
               }

               var6 = 2;
            }

            return var1 << 2 | var6;
         }

         if (var5 == 'L') {
            while (true) {
               var2 = var3 + 1;
               if (var0.charAt(var3) == ';') {
                  var1++;
                  break;
               }

               var3 = var2;
            }
         } else {
            if (var5 != 'D' && var5 != 'J') {
               var1++;
            } else {
               var1 += 2;
            }

            var2 = var3;
         }
      }
   }

   private int getDimensions() {
      int var1 = 1;

      while (this.buf[this.off + var1] == '[') {
         var1++;
      }

      return var1;
   }

   public static Type getType(String var0) {
      return getType(var0.toCharArray(), 0);
   }

   private static Type getType(char[] var0, int var1) {
      int var2 = var0[var1];
      if (var2 == 70) {
         return FLOAT_TYPE;
      } else if (var2 == 83) {
         return SHORT_TYPE;
      } else if (var2 == 86) {
         return VOID_TYPE;
      } else if (var2 == 73) {
         return INT_TYPE;
      } else if (var2 == 74) {
         return LONG_TYPE;
      } else if (var2 == 90) {
         return BOOLEAN_TYPE;
      } else if (var2 != 91) {
         switch (var2) {
            case 66:
               return BYTE_TYPE;
            case 67:
               return CHAR_TYPE;
            case 68:
               return DOUBLE_TYPE;
            default:
               var2 = 1;

               while (var0[var1 + var2] != ';') {
                  var2++;
               }

               return new Type(10, var0, var1 + 1, var2 - 1);
         }
      } else {
         var2 = 1;

         while (true) {
            int var4 = var1 + var2;
            if (var0[var4] != '[') {
               int var3 = var2;
               if (var0[var4] == 'L') {
                  while (true) {
                     var3 = ++var2;
                     if (var0[var1 + var2] != ';') {
                        continue;
                     }
                  }
               }

               return new Type(9, var0, var1, var3 + 1);
            }

            var2++;
         }
      }
   }

   protected String getClassName() {
      switch (this.sort) {
         case 0:
            return "void";
         case 1:
            return "boolean";
         case 2:
            return "char";
         case 3:
            return "byte";
         case 4:
            return "short";
         case 5:
            return "int";
         case 6:
            return "float";
         case 7:
            return "long";
         case 8:
            return "double";
         case 9:
            StringBuilder var2 = new StringBuilder(getType(this.buf, this.off + this.getDimensions()).getClassName());

            for (int var1 = this.getDimensions(); var1 > 0; var1--) {
               var2.append("[]");
            }

            return var2.toString();
         default:
            return new String(this.buf, this.off, this.len).replace('/', '.');
      }
   }

   String getDescriptor() {
      return new String(this.buf, this.off, this.len);
   }

   public String getInternalName() {
      return new String(this.buf, this.off, this.len);
   }
}
