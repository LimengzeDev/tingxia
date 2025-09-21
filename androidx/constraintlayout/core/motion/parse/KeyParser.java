package androidx.constraintlayout.core.motion.parse;

import androidx.constraintlayout.core.motion.utils.TypedBundle;
import androidx.constraintlayout.core.parser.CLElement;
import androidx.constraintlayout.core.parser.CLKey;
import androidx.constraintlayout.core.parser.CLObject;
import androidx.constraintlayout.core.parser.CLParser;
import androidx.constraintlayout.core.parser.CLParsingException;
import java.io.PrintStream;

public class KeyParser {
   public static void main(String[] var0) {
      parseAttributes(
         "{frame:22,\ntarget:'widget1',\neasing:'easeIn',\ncurveFit:'spline',\nprogress:0.3,\nalpha:0.2,\nelevation:0.7,\nrotationZ:23,\nrotationX:25.0,\nrotationY:27.0,\npivotX:15,\npivotY:17,\npivotTarget:'32',\npathRotate:23,\nscaleX:0.5,\nscaleY:0.7,\ntranslationX:5,\ntranslationY:7,\ntranslationZ:11,\n}"
      );
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static TypedBundle parse(String var0, KeyParser.Ids var1, KeyParser.DataType var2) {
      TypedBundle var7 = new TypedBundle();

      CLParsingException var10000;
      label73: {
         int var4;
         CLObject var8;
         try {
            var8 = CLParser.parse(var0);
            var4 = var8.size();
         } catch (CLParsingException var19) {
            var10000 = var19;
            boolean var10001 = false;
            break label73;
         }

         int var3 = 0;

         while (true) {
            if (var3 >= var4) {
               return var7;
            }

            int var5;
            CLElement var22;
            try {
               CLKey var9 = (CLKey)var8.get(var3);
               var0 = var9.content();
               var22 = var9.getValue();
               var5 = var1.get(var0);
            } catch (CLParsingException var18) {
               var10000 = var18;
               boolean var29 = false;
               break;
            }

            if (var5 == -1) {
               try {
                  PrintStream var10 = System.err;
                  StringBuilder var23 = new StringBuilder();
                  var23.append("unknown type ");
                  var23.append(var0);
                  var10.println(var23.toString());
               } catch (CLParsingException var17) {
                  var10000 = var17;
                  boolean var30 = false;
                  break;
               }
            } else {
               int var6;
               try {
                  var6 = var2.get(var5);
               } catch (CLParsingException var16) {
                  var10000 = var16;
                  boolean var31 = false;
                  break;
               }

               if (var6 != 1) {
                  if (var6 != 2) {
                     if (var6 != 4) {
                        if (var6 == 8) {
                           try {
                              var7.add(var5, var22.content());
                              PrintStream var24 = System.out;
                              StringBuilder var11 = new StringBuilder();
                              var11.append("parse ");
                              var11.append(var0);
                              var11.append(" STRING_MASK > ");
                              var11.append(var22.content());
                              var24.println(var11.toString());
                           } catch (CLParsingException var15) {
                              var10000 = var15;
                              boolean var32 = false;
                              break;
                           }
                        }
                     } else {
                        try {
                           var7.add(var5, var22.getFloat());
                           PrintStream var25 = System.out;
                           StringBuilder var27 = new StringBuilder();
                           var27.append("parse ");
                           var27.append(var0);
                           var27.append(" FLOAT_MASK > ");
                           var27.append(var22.getFloat());
                           var25.println(var27.toString());
                        } catch (CLParsingException var14) {
                           var10000 = var14;
                           boolean var33 = false;
                           break;
                        }
                     }
                  } else {
                     try {
                        var7.add(var5, var22.getInt());
                        PrintStream var26 = System.out;
                        StringBuilder var28 = new StringBuilder();
                        var28.append("parse ");
                        var28.append(var0);
                        var28.append(" INT_MASK > ");
                        var28.append(var22.getInt());
                        var26.println(var28.toString());
                     } catch (CLParsingException var13) {
                        var10000 = var13;
                        boolean var34 = false;
                        break;
                     }
                  }
               } else {
                  try {
                     var7.add(var5, var8.getBoolean(var3));
                  } catch (CLParsingException var12) {
                     var10000 = var12;
                     boolean var35 = false;
                     break;
                  }
               }
            }

            var3++;
         }
      }

      CLParsingException var21 = var10000;
      var21.printStackTrace();
      return var7;
   }

   public static TypedBundle parseAttributes(String var0) {
      return parse(var0, KeyParser$$ExternalSyntheticLambda1.INSTANCE, KeyParser$$ExternalSyntheticLambda0.INSTANCE);
   }

   private interface DataType {
      int get(int var1);
   }

   private interface Ids {
      int get(String var1);
   }
}
