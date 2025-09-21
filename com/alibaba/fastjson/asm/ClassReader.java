package com.alibaba.fastjson.asm;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

public class ClassReader {
   public final byte[] b;
   public final int header;
   private final int[] items;
   private final int maxStringLength;
   private boolean readAnnotations;
   private final String[] strings;

   public ClassReader(InputStream var1, boolean var2) throws IOException {
      this.readAnnotations = var2;
      ByteArrayOutputStream var12 = new ByteArrayOutputStream();
      byte[] var13 = new byte[1024];

      while (true) {
         int var3 = var1.read(var13);
         int var6 = 0;
         if (var3 == -1) {
            var1.close();
            this.b = var12.toByteArray();
            int[] var14 = new int[this.readUnsignedShort(8)];
            this.items = var14;
            int var10 = var14.length;
            this.strings = new String[var10];
            int var5 = 10;
            int var4 = 1;

            while (var4 < var10) {
               int[] var15 = this.items;
               var3 = var5 + 1;
               var15[var4] = var3;
               byte var11 = this.b[var5];
               int var9 = 5;
               int var7;
               int var8;
               if (var11 != 1) {
                  if (var11 != 15) {
                     var8 = var4;
                     var7 = var6;
                     var3 = var9;
                     if (var11 != 18) {
                        var8 = var4;
                        var7 = var6;
                        var3 = var9;
                        if (var11 != 3) {
                           var8 = var4;
                           var7 = var6;
                           var3 = var9;
                           if (var11 != 4) {
                              if (var11 != 5 && var11 != 6) {
                                 var8 = var4;
                                 var7 = var6;
                                 var3 = var9;
                                 switch (var11) {
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                       break;
                                    default:
                                       var3 = 3;
                                       var8 = var4;
                                       var7 = var6;
                                 }
                              } else {
                                 var3 = 9;
                                 var8 = var4 + 1;
                                 var7 = var6;
                              }
                           }
                        }
                     }
                  } else {
                     var3 = 4;
                     var8 = var4;
                     var7 = var6;
                  }
               } else {
                  var9 = this.readUnsignedShort(var3) + 3;
                  var8 = var4;
                  var7 = var6;
                  var3 = var9;
                  if (var9 > var6) {
                     var7 = var9;
                     var3 = var9;
                     var8 = var4;
                  }
               }

               var5 += var3;
               var4 = var8 + 1;
               var6 = var7;
            }

            this.maxStringLength = var6;
            this.header = var5;
            return;
         }

         if (var3 > 0) {
            var12.write(var13, 0, var3);
         }
      }
   }

   private int getAttributes() {
      int var1 = this.header;
      var1 = var1 + 8 + this.readUnsignedShort(var1 + 6) * 2;

      for (int var2 = this.readUnsignedShort(var1); var2 > 0; var2--) {
         for (int var3 = this.readUnsignedShort(var1 + 8); var3 > 0; var3--) {
            var1 += this.readInt(var1 + 12) + 6;
         }

         var1 += 8;
      }

      var1 += 2;

      for (int var6 = this.readUnsignedShort(var1); var6 > 0; var6--) {
         for (int var7 = this.readUnsignedShort(var1 + 8); var7 > 0; var7--) {
            var1 += this.readInt(var1 + 12) + 6;
         }

         var1 += 8;
      }

      return var1 + 2;
   }

   private int readInt(int var1) {
      byte[] var5 = this.b;
      byte var3 = var5[var1];
      byte var4 = var5[var1 + 1];
      byte var2 = var5[var1 + 2];
      return var5[var1 + 3] & 0xFF | (var3 & 0xFF) << 24 | (var4 & 0xFF) << 16 | (var2 & 0xFF) << 8;
   }

   private int readMethod(TypeCollector var1, char[] var2, int var3) {
      int var7 = this.readUnsignedShort(var3);
      String var11 = this.readUTF8(var3 + 2, var2);
      String var10 = this.readUTF8(var3 + 4, var2);
      int var4 = this.readUnsignedShort(var3 + 6);
      var3 += 8;
      int var6 = 0;

      int var5;
      for (var5 = 0; var4 > 0; var4--) {
         String var9 = this.readUTF8(var3, var2);
         int var8 = this.readInt(var3 + 2);
         var3 += 6;
         if (var9.equals("Code")) {
            var5 = var3;
         }

         var3 += var8;
      }

      MethodCollector var12 = var1.visitMethod(var7, var11, var10);
      if (var12 != null && var5 != 0) {
         var4 = var5 + 8 + this.readInt(var5 + 4);
         var5 = this.readUnsignedShort(var4);

         for (var4 += 2; var5 > 0; var5--) {
            var4 += 8;
         }

         int var32 = this.readUnsignedShort(var4);
         var5 = var4 + 2;
         int var29 = 0;
         var4 = var6;
         var6 = var29;

         while (var32 > 0) {
            String var33 = this.readUTF8(var5, var2);
            if (var33.equals("LocalVariableTable")) {
               var29 = var5 + 6;
            } else {
               var29 = var4;
               if (var33.equals("LocalVariableTypeTable")) {
                  var6 = var5 + 6;
                  var29 = var4;
               }
            }

            var5 += this.readInt(var5 + 2) + 6;
            var32--;
            var4 = var29;
         }

         if (var4 != 0) {
            if (var6 != 0) {
               var29 = this.readUnsignedShort(var6) * 3;
               var5 = var6 + 2;
               int[] var34 = new int[var29];

               for (int var24 = var29; var24 > 0; var5 += 10) {
                  var24--;
                  var34[var24] = var5 + 6;
                  var24--;
                  var34[var24] = this.readUnsignedShort(var5 + 8);
                  var24--;
                  var34[var24] = this.readUnsignedShort(var5);
               }
            }

            var6 = this.readUnsignedShort(var4);
            var5 = var4 + 2;

            for (int var18 = var6; var18 > 0; var18--) {
               var6 = this.readUnsignedShort(var5 + 8);
               var12.visitLocalVariable(this.readUTF8(var5 + 4, var2), var6);
               var5 += 10;
            }
         }
      }

      return var3;
   }

   private String readUTF(int var1, int var2, char[] var3) {
      byte[] var9 = this.b;
      int var5 = 0;
      byte var7 = 0;
      char var6 = 0;
      int var4 = var1;

      while (var4 < var2 + var1) {
         label45: {
            int var10 = var9[var4];
            if (var7 != 0) {
               if (var7 == 1) {
                  var3[var5] = (char)(var10 & 63 | var6 << 6);
                  var5++;
                  var13 = 0;
                  break label45;
               }

               if (var7 != 2) {
                  var13 = var7;
                  break label45;
               }

               var10 = var10 & 63 | var6 << 6;
            } else {
               var10 &= 255;
               if (var10 < 128) {
                  var3[var5] = (char)var10;
                  var5++;
                  var13 = var7;
                  break label45;
               }

               if (var10 >= 224 || var10 <= 191) {
                  var6 = (char)(var10 & 15);
                  var13 = 2;
                  break label45;
               }

               var10 &= 31;
            }

            var6 = (char)var10;
            var13 = 1;
         }

         var4++;
         var7 = var13;
         byte var8;
         var4 = var8;
      }

      return new String(var3, 0, var5);
   }

   private String readUTF8(int var1, char[] var2) {
      var1 = this.readUnsignedShort(var1);
      String[] var4 = this.strings;
      String var5 = var4[var1];
      if (var5 != null) {
         return var5;
      } else {
         int var3 = this.items[var1];
         String var7 = this.readUTF(var3 + 2, this.readUnsignedShort(var3), var2);
         var4[var1] = var7;
         return var7;
      }
   }

   private int readUnsignedShort(int var1) {
      byte[] var3 = this.b;
      byte var2 = var3[var1];
      return var3[var1 + 1] & 0xFF | (var2 & 0xFF) << 8;
   }

   public void accept(TypeCollector var1) {
      byte var5;
      char[] var9;
      int var18;
      label107: {
         var9 = new char[this.maxStringLength];
         boolean var8 = this.readAnnotations;
         var5 = 0;
         if (var8) {
            var18 = this.getAttributes();

            for (int var2 = this.readUnsignedShort(var18); var2 > 0; var2--) {
               if ("RuntimeVisibleAnnotations".equals(this.readUTF8(var18 + 2, var9))) {
                  var18 += 8;
                  break label107;
               }

               var18 += this.readInt(var18 + 4) + 6;
            }
         }

         var18 = 0;
      }

      int var10 = this.header;
      int var6 = this.readUnsignedShort(var10 + 6);
      int var4 = var10 + 8;

      for (int var11 = var5; var11 < var6; var11++) {
         var4 += 2;
      }

      var6 = this.readUnsignedShort(var4);
      var5 = var4 + 2;

      for (var10 = var5; var6 > 0; var6--) {
         int var7 = this.readUnsignedShort(var10 + 6);

         for (var10 += 8; var7 > 0; var7--) {
            var10 += this.readInt(var10 + 2) + 6;
         }
      }

      var6 = this.readUnsignedShort(var10);

      for (var10 += 2; var6 > 0; var6--) {
         int var27 = this.readUnsignedShort(var10 + 6);

         for (var10 += 8; var27 > 0; var27--) {
            var10 += this.readInt(var10 + 2) + 6;
         }
      }

      int var28 = this.readUnsignedShort(var10);
      var6 = var10 + 2;

      for (int var14 = var28; var14 > 0; var14--) {
         var6 += this.readInt(var6 + 2) + 6;
      }

      if (var18 != 0) {
         for (int var15 = this.readUnsignedShort(var18); var15 > 0; var15--) {
            var1.visitAnnotation(this.readUTF8(var18 + 2, var9));
         }
      }

      var18 = this.readUnsignedShort(var4);

      for (var10 = var5; var18 > 0; var18--) {
         var4 = this.readUnsignedShort(var10 + 6);

         for (var10 += 8; var4 > 0; var4--) {
            var10 += this.readInt(var10 + 2) + 6;
         }
      }

      var4 = this.readUnsignedShort(var10);
      var18 = var10 + 2;

      for (int var17 = var4; var17 > 0; var17--) {
         var18 = this.readMethod(var1, var9, var18);
      }
   }
}
