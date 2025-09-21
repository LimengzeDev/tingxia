package androidx.core.graphics;

import android.graphics.Path;
import android.util.Log;
import java.util.ArrayList;

public class PathParser {
   private static final String LOGTAG = "PathParser";

   private PathParser() {
   }

   private static void addNode(ArrayList<PathParser.PathDataNode> var0, char var1, float[] var2) {
      var0.add(new PathParser.PathDataNode(var1, var2));
   }

   public static boolean canMorph(PathParser.PathDataNode[] var0, PathParser.PathDataNode[] var1) {
      if (var0 != null && var1 != null) {
         if (var0.length != var1.length) {
            return false;
         } else {
            for (int var2 = 0; var2 < var0.length; var2++) {
               if (var0[var2].mType != var1[var2].mType || var0[var2].mParams.length != var1[var2].mParams.length) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   static float[] copyOfRange(float[] var0, int var1, int var2) {
      if (var1 <= var2) {
         int var3 = var0.length;
         if (var1 >= 0 && var1 <= var3) {
            var2 -= var1;
            var3 = Math.min(var2, var3 - var1);
            float[] var4 = new float[var2];
            System.arraycopy(var0, var1, var4, 0, var3);
            return var4;
         } else {
            throw new ArrayIndexOutOfBoundsException();
         }
      } else {
         throw new IllegalArgumentException();
      }
   }

   public static PathParser.PathDataNode[] createNodesFromPathData(String var0) {
      if (var0 == null) {
         return null;
      } else {
         ArrayList var3 = new ArrayList();
         int var6 = 1;

         int var1;
         for (var1 = 0; var6 < var0.length(); var1 = var6++) {
            var6 = nextStart(var0, var6);
            String var4 = var0.substring(var1, var6).trim();
            if (var4.length() > 0) {
               float[] var5 = getFloats(var4);
               addNode(var3, var4.charAt(0), var5);
            }
         }

         if (var6 - var1 == 1 && var1 < var0.length()) {
            addNode(var3, var0.charAt(var1), new float[0]);
         }

         return var3.toArray(new PathParser.PathDataNode[var3.size()]);
      }
   }

   public static Path createPathFromPathData(String var0) {
      Path var2 = new Path();
      PathParser.PathDataNode[] var1 = createNodesFromPathData(var0);
      if (var1 != null) {
         try {
            PathParser.PathDataNode.nodesToPath(var1, var2);
            return var2;
         } catch (RuntimeException var3) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Error in parsing ");
            var4.append(var0);
            throw new RuntimeException(var4.toString(), var3);
         }
      } else {
         return null;
      }
   }

   public static PathParser.PathDataNode[] deepCopyNodes(PathParser.PathDataNode[] var0) {
      if (var0 == null) {
         return null;
      } else {
         PathParser.PathDataNode[] var2 = new PathParser.PathDataNode[var0.length];

         for (int var1 = 0; var1 < var0.length; var1++) {
            var2[var1] = new PathParser.PathDataNode(var0[var1]);
         }

         return var2;
      }
   }

   private static void extract(String var0, int var1, PathParser.ExtractFloatResult var2) {
      var2.mEndWithNegOrDot = false;
      int var4 = var1;
      boolean var3 = false;
      boolean var6 = false;

      for (boolean var5 = false; var4 < var0.length(); var4++) {
         label58: {
            label45: {
               char var7 = var0.charAt(var4);
               if (var7 != ' ') {
                  if (var7 == 'E' || var7 == 'e') {
                     var3 = true;
                     break label58;
                  }

                  switch (var7) {
                     case ',':
                        break;
                     case '-':
                        if (var4 == var1 || var3) {
                           break label45;
                        }

                        var2.mEndWithNegOrDot = true;
                        break;
                     case '.':
                        if (!var6) {
                           var3 = false;
                           var6 = true;
                           break label58;
                        }

                        var2.mEndWithNegOrDot = true;
                        break;
                     default:
                        break label45;
                  }
               }

               var3 = false;
               var5 = true;
               break label58;
            }

            var3 = false;
         }

         if (var5) {
            break;
         }
      }

      var2.mEndPosition = var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static float[] getFloats(String var0) {
      if (var0.charAt(0) != 'z' && var0.charAt(0) != 'Z') {
         NumberFormatException var10000;
         label61: {
            int var5;
            PathParser.ExtractFloatResult var6;
            float[] var7;
            try {
               var7 = new float[var0.length()];
               var6 = new PathParser.ExtractFloatResult();
               var5 = var0.length();
            } catch (NumberFormatException var12) {
               var10000 = var12;
               boolean var10001 = false;
               break label61;
            }

            int var1 = 1;
            int var3 = 0;

            while (var1 < var5) {
               int var4;
               try {
                  extract(var0, var1, var6);
                  var4 = var6.mEndPosition;
               } catch (NumberFormatException var10) {
                  var10000 = var10;
                  boolean var15 = false;
                  break label61;
               }

               int var2 = var3;
               if (var1 < var4) {
                  try {
                     var7[var3] = Float.parseFloat(var0.substring(var1, var4));
                  } catch (NumberFormatException var9) {
                     var10000 = var9;
                     boolean var16 = false;
                     break label61;
                  }

                  var2 = var3 + 1;
               }

               label48: {
                  try {
                     if (var6.mEndWithNegOrDot) {
                        break label48;
                     }
                  } catch (NumberFormatException var11) {
                     var10000 = var11;
                     boolean var17 = false;
                     break label61;
                  }

                  var1 = var4 + 1;
                  var3 = var2;
                  continue;
               }

               var1 = var4;
               var3 = var2;
            }

            try {
               return copyOfRange(var7, 0, var3);
            } catch (NumberFormatException var8) {
               var10000 = var8;
               boolean var18 = false;
            }
         }

         NumberFormatException var13 = var10000;
         StringBuilder var14 = new StringBuilder();
         var14.append("error in parsing \"");
         var14.append(var0);
         var14.append("\"");
         throw new RuntimeException(var14.toString(), var13);
      } else {
         return new float[0];
      }
   }

   public static boolean interpolatePathDataNodes(PathParser.PathDataNode[] var0, PathParser.PathDataNode[] var1, PathParser.PathDataNode[] var2, float var3) {
      if (var0 != null && var1 != null && var2 != null) {
         if (var0.length == var1.length && var1.length == var2.length) {
            boolean var5 = canMorph(var1, var2);
            int var4 = 0;
            if (!var5) {
               return false;
            } else {
               while (var4 < var0.length) {
                  var0[var4].interpolatePathDataNode(var1[var4], var2[var4], var3);
                  var4++;
               }

               return true;
            }
         } else {
            throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes must have the same length");
         }
      } else {
         throw new IllegalArgumentException("The nodes to be interpolated and resulting nodes cannot be null");
      }
   }

   private static int nextStart(String var0, int var1) {
      while (var1 < var0.length()) {
         char var2 = var0.charAt(var1);
         if (((var2 - 'A') * (var2 - 'Z') <= 0 || (var2 - 'a') * (var2 - 'z') <= 0) && var2 != 'e' && var2 != 'E') {
            return var1;
         }

         var1++;
      }

      return var1;
   }

   public static void updateNodes(PathParser.PathDataNode[] var0, PathParser.PathDataNode[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         var0[var2].mType = var1[var2].mType;

         for (int var3 = 0; var3 < var1[var2].mParams.length; var3++) {
            var0[var2].mParams[var3] = var1[var2].mParams[var3];
         }
      }
   }

   private static class ExtractFloatResult {
      int mEndPosition;
      boolean mEndWithNegOrDot;

      ExtractFloatResult() {
      }
   }

   public static class PathDataNode {
      public float[] mParams;
      public char mType;

      PathDataNode(char var1, float[] var2) {
         this.mType = var1;
         this.mParams = var2;
      }

      PathDataNode(PathParser.PathDataNode var1) {
         this.mType = var1.mType;
         float[] var2 = var1.mParams;
         this.mParams = PathParser.copyOfRange(var2, 0, var2.length);
      }

      private static void addCommand(Path var0, float[] var1, char var2, char var3, float[] var4) {
         float var5;
         float var6;
         float var7;
         float var8;
         float var9;
         float var10;
         byte var15;
         label189: {
            float var12 = var1[0];
            float var13 = var1[1];
            float var14 = var1[2];
            float var11 = var1[3];
            var10 = var1[4];
            var9 = var1[5];
            var5 = var12;
            var6 = var13;
            var7 = var14;
            var8 = var11;
            switch (var3) {
               case 'A':
               case 'a':
                  var15 = 7;
                  var8 = var11;
                  var7 = var14;
                  var6 = var13;
                  var5 = var12;
                  break label189;
               case 'C':
               case 'c':
                  var15 = 6;
                  var5 = var12;
                  var6 = var13;
                  var7 = var14;
                  var8 = var11;
                  break label189;
               case 'H':
               case 'V':
               case 'h':
               case 'v':
                  var15 = 1;
                  var5 = var12;
                  var6 = var13;
                  var7 = var14;
                  var8 = var11;
                  break label189;
               case 'L':
               case 'M':
               case 'T':
               case 'l':
               case 'm':
               case 't':
                  break;
               case 'Q':
               case 'S':
               case 'q':
               case 's':
                  var15 = 4;
                  var5 = var12;
                  var6 = var13;
                  var7 = var14;
                  var8 = var11;
                  break label189;
               case 'Z':
               case 'z':
                  var0.close();
                  var0.moveTo(var10, var9);
                  var5 = var10;
                  var7 = var10;
                  var6 = var9;
                  var8 = var9;
                  break;
               default:
                  var8 = var11;
                  var7 = var14;
                  var6 = var13;
                  var5 = var12;
            }

            var15 = 2;
         }

         int var17 = 0;
         int var16 = var2;
         float var74 = var9;
         float var75 = var10;

         for (byte var22 = (byte)var17; var22 < var4.length; var16 = var3) {
            label181: {
               if (var3 != 'A') {
                  if (var3 == 'C') {
                     var7 = var4[var22 + 0];
                     var9 = var4[var22 + 1];
                     var17 = var22 + 2;
                     var8 = var4[var17];
                     int var116 = var22 + 3;
                     var5 = var4[var116];
                     var16 = var22 + 4;
                     var6 = var4[var16];
                     int var121 = var22 + 5;
                     var0.cubicTo(var7, var9, var8, var5, var6, var4[var121]);
                     var5 = var4[var16];
                     var6 = var4[var121];
                     var7 = var4[var17];
                     var8 = var4[var116];
                     break label181;
                  }

                  if (var3 == 'H') {
                     var16 = var22 + 0;
                     var0.lineTo(var4[var16], var6);
                     var5 = var4[var16];
                     break label181;
                  }

                  if (var3 == 'Q') {
                     var17 = var22 + 0;
                     var5 = var4[var17];
                     int var115 = var22 + 1;
                     var6 = var4[var115];
                     var16 = var22 + 2;
                     var7 = var4[var16];
                     int var120 = var22 + 3;
                     var0.quadTo(var5, var6, var7, var4[var120]);
                     var7 = var4[var17];
                     var8 = var4[var115];
                     var5 = var4[var16];
                     var6 = var4[var120];
                     break label181;
                  }

                  if (var3 == 'V') {
                     var16 = var22 + 0;
                     var0.lineTo(var5, var4[var16]);
                     var6 = var4[var16];
                     break label181;
                  }

                  if (var3 != 'a') {
                     label167: {
                        label166: {
                           label165: {
                              if (var3 != 'c') {
                                 if (var3 == 'h') {
                                    var16 = var22 + 0;
                                    var0.rLineTo(var4[var16], 0.0F);
                                    var5 += var4[var16];
                                    break label181;
                                 }

                                 if (var3 != 'q') {
                                    if (var3 == 'v') {
                                       var16 = var22 + 0;
                                       var0.rLineTo(0.0F, var4[var16]);
                                       var9 = var4[var16];
                                       break label167;
                                    }

                                    if (var3 == 'L') {
                                       var16 = var22 + 0;
                                       var5 = var4[var16];
                                       var17 = var22 + 1;
                                       var0.lineTo(var5, var4[var17]);
                                       var5 = var4[var16];
                                       var6 = var4[var17];
                                       break label181;
                                    }

                                    if (var3 == 'M') {
                                       var17 = var22 + 0;
                                       var5 = var4[var17];
                                       var16 = var22 + 1;
                                       var6 = var4[var16];
                                       if (var22 > 0) {
                                          var0.lineTo(var4[var17], var4[var16]);
                                          break label181;
                                       }

                                       var0.moveTo(var4[var17], var4[var16]);
                                       break label166;
                                    }

                                    if (var3 == 'S') {
                                       label137: {
                                          if (var16 != 99 && var16 != 115 && var16 != 67) {
                                             var10 = var6;
                                             var9 = var5;
                                             if (var16 != 83) {
                                                break label137;
                                             }
                                          }

                                          var9 = var5 * 2.0F - var7;
                                          var10 = var6 * 2.0F - var8;
                                       }

                                       int var112 = var22 + 0;
                                       var5 = var4[var112];
                                       var16 = var22 + 1;
                                       var6 = var4[var16];
                                       var17 = var22 + 2;
                                       var7 = var4[var17];
                                       int var117 = var22 + 3;
                                       var0.cubicTo(var9, var10, var5, var6, var7, var4[var117]);
                                       var5 = var4[var112];
                                       var7 = var4[var16];
                                       var9 = var4[var17];
                                       var6 = var4[var117];
                                       break label165;
                                    }

                                    if (var3 == 'T') {
                                       label113: {
                                          if (var16 != 113 && var16 != 116 && var16 != 81) {
                                             var10 = var6;
                                             var9 = var5;
                                             if (var16 != 84) {
                                                break label113;
                                             }
                                          }

                                          var9 = var5 * 2.0F - var7;
                                          var10 = var6 * 2.0F - var8;
                                       }

                                       var16 = var22 + 0;
                                       var5 = var4[var16];
                                       var17 = var22 + 1;
                                       var0.quadTo(var9, var10, var5, var4[var17]);
                                       var5 = var4[var16];
                                       var6 = var4[var17];
                                       var8 = var10;
                                       var7 = var9;
                                       break label181;
                                    }

                                    if (var3 == 'l') {
                                       var17 = var22 + 0;
                                       var9 = var4[var17];
                                       var16 = var22 + 1;
                                       var0.rLineTo(var9, var4[var16]);
                                       var5 += var4[var17];
                                       var9 = var4[var16];
                                       break label167;
                                    }

                                    if (var3 == 'm') {
                                       var16 = var22 + 0;
                                       var5 += var4[var16];
                                       var17 = var22 + 1;
                                       var6 += var4[var17];
                                       if (var22 > 0) {
                                          var0.rLineTo(var4[var16], var4[var17]);
                                          break label181;
                                       }

                                       var0.rMoveTo(var4[var16], var4[var17]);
                                       break label166;
                                    }

                                    if (var3 != 's') {
                                       if (var3 == 't') {
                                          if (var16 != 113 && var16 != 116 && var16 != 81 && var16 != 84) {
                                             var8 = 0.0F;
                                             var7 = 0.0F;
                                          } else {
                                             var7 = var5 - var7;
                                             var8 = var6 - var8;
                                          }

                                          var17 = var22 + 0;
                                          var9 = var4[var17];
                                          var16 = var22 + 1;
                                          var0.rQuadTo(var7, var8, var9, var4[var16]);
                                          var9 = var5 + var4[var17];
                                          var10 = var6 + var4[var16];
                                          var8 += var6;
                                          var7 += var5;
                                          var6 = var10;
                                          var5 = var9;
                                       }
                                       break label181;
                                    }

                                    if (var16 != 99 && var16 != 115 && var16 != 67 && var16 != 83) {
                                       var7 = 0.0F;
                                       var8 = 0.0F;
                                    } else {
                                       var8 = var6 - var8;
                                       var7 = var5 - var7;
                                    }

                                    int var19 = var22 + 0;
                                    float var77 = var4[var19];
                                    int var18 = var22 + 1;
                                    var9 = var4[var18];
                                    var16 = var22 + 2;
                                    var10 = var4[var16];
                                    var17 = var22 + 3;
                                    var0.rCubicTo(var7, var8, var77, var9, var10, var4[var17]);
                                    var10 = var4[var19] + var5;
                                    var7 = var4[var18] + var6;
                                    var8 = var5 + var4[var16];
                                    var9 = var4[var17];
                                    var5 = var10;
                                 } else {
                                    int var118 = var22 + 0;
                                    var7 = var4[var118];
                                    var17 = var22 + 1;
                                    var8 = var4[var17];
                                    var16 = var22 + 2;
                                    var9 = var4[var16];
                                    int var113 = var22 + 3;
                                    var0.rQuadTo(var7, var8, var9, var4[var113]);
                                    var10 = var4[var118] + var5;
                                    var7 = var4[var17] + var6;
                                    var8 = var5 + var4[var16];
                                    var9 = var4[var113];
                                    var5 = var10;
                                 }
                              } else {
                                 var10 = var4[var22 + 0];
                                 var9 = var4[var22 + 1];
                                 int var114 = var22 + 2;
                                 var7 = var4[var114];
                                 int var119 = var22 + 3;
                                 float var78 = var4[var119];
                                 var17 = var22 + 4;
                                 var8 = var4[var17];
                                 var16 = var22 + 5;
                                 var0.rCubicTo(var10, var9, var7, var78, var8, var4[var16]);
                                 var10 = var4[var114] + var5;
                                 var7 = var4[var119] + var6;
                                 var8 = var5 + var4[var17];
                                 var9 = var4[var16];
                                 var5 = var10;
                              }

                              var6 += var9;
                              var9 = var8;
                           }

                           var8 = var7;
                           var7 = var5;
                           var5 = var9;
                           break label181;
                        }

                        var74 = var6;
                        var75 = var5;
                        break label181;
                     }

                     var6 += var9;
                     break label181;
                  }

                  var17 = var22 + 5;
                  var9 = var4[var17];
                  var16 = var22 + 6;
                  float var76 = var4[var16];
                  var10 = var4[var22 + 0];
                  var7 = var4[var22 + 1];
                  var8 = var4[var22 + 2];
                  boolean var20;
                  if (var4[var22 + 3] != 0.0F) {
                     var20 = true;
                  } else {
                     var20 = false;
                  }

                  boolean var21;
                  if (var4[var22 + 4] != 0.0F) {
                     var21 = true;
                  } else {
                     var21 = false;
                  }

                  drawArc(var0, var5, var6, var9 + var5, var76 + var6, var10, var7, var8, var20, var21);
                  var5 += var4[var17];
                  var6 += var4[var16];
               } else {
                  var16 = var22 + 5;
                  var9 = var4[var16];
                  var17 = var22 + 6;
                  var10 = var4[var17];
                  var7 = var4[var22 + 0];
                  float var79 = var4[var22 + 1];
                  var8 = var4[var22 + 2];
                  boolean var122;
                  if (var4[var22 + 3] != 0.0F) {
                     var122 = true;
                  } else {
                     var122 = false;
                  }

                  boolean var123;
                  if (var4[var22 + 4] != 0.0F) {
                     var123 = true;
                  } else {
                     var123 = false;
                  }

                  drawArc(var0, var5, var6, var9, var10, var7, var79, var8, var122, var123);
                  var5 = var4[var16];
                  var6 = var4[var17];
               }

               var8 = var6;
               var7 = var5;
            }

            var22 += var15;
         }

         var1[0] = var5;
         var1[1] = var6;
         var1[2] = var7;
         var1[3] = var8;
         var1[4] = var75;
         var1[5] = var74;
      }

      private static void arcToBezier(
         Path var0, double var1, double var3, double var5, double var7, double var9, double var11, double var13, double var15, double var17
      ) {
         int var43 = (int)Math.ceil(Math.abs(var17 * 4.0 / Math.PI));
         double var25 = Math.cos(var13);
         var13 = Math.sin(var13);
         double var21 = Math.cos(var15);
         double var29 = Math.sin(var15);
         double var19 = -var5;
         double var35 = var19 * var25;
         double var37 = var7 * var13;
         double var27 = var19 * var13;
         double var39 = var7 * var25;
         var17 /= (double)var43;
         double var23 = var15;
         var19 = var29 * var27 + var21 * var39;
         var15 = var35 * var29 - var37 * var21;
         int var44 = 0;
         var21 = var9;
         var9 = var11;
         var7 = var27;
         var11 = var13;
         var13 = var25;

         while (var44 < var43) {
            var29 = var23 + var17;
            double var41 = Math.sin(var29);
            double var31 = Math.cos(var29);
            double var33 = var1 + var5 * var13 * var31 - var37 * var41;
            var25 = var3 + var5 * var11 * var31 + var39 * var41;
            var27 = var35 * var41 - var37 * var31;
            var31 = var41 * var7 + var31 * var39;
            var23 = var29 - var23;
            var41 = Math.tan(var23 / 2.0);
            var23 = Math.sin(var23) * (Math.sqrt(var41 * 3.0 * var41 + 4.0) - 1.0) / 3.0;
            var0.rLineTo(0.0F, 0.0F);
            var0.cubicTo(
               (float)(var21 + var15 * var23),
               (float)(var9 + var19 * var23),
               (float)(var33 - var23 * var27),
               (float)(var25 - var23 * var31),
               (float)var33,
               (float)var25
            );
            var44++;
            var21 = var33;
            var23 = var29;
            var19 = var31;
            var15 = var27;
            var9 = var25;
         }
      }

      private static void drawArc(Path var0, float var1, float var2, float var3, float var4, float var5, float var6, float var7, boolean var8, boolean var9) {
         double var26 = Math.toRadians((double)var7);
         double var28 = Math.cos(var26);
         double var20 = Math.sin(var26);
         double var22 = (double)var1;
         double var18 = (double)var2;
         double var24 = (double)var5;
         double var10 = (var22 * var28 + var18 * var20) / var24;
         double var12 = (double)(-var1);
         double var30 = (double)var6;
         double var32 = (var12 * var20 + var18 * var28) / var30;
         double var14 = (double)var3;
         var12 = (double)var4;
         double var16 = (var14 * var28 + var12 * var20) / var24;
         double var34 = ((double)(-var3) * var20 + var12 * var28) / var30;
         double var36 = var10 - var16;
         double var38 = var32 - var34;
         var14 = (var10 + var16) / 2.0;
         var12 = (var32 + var34) / 2.0;
         double var42 = var36 * var36 + var38 * var38;
         if (var42 == 0.0) {
            Log.w("PathParser", " Points are coincident");
         } else {
            double var40 = 1.0 / var42 - 0.25;
            if (var40 < 0.0) {
               StringBuilder var46 = new StringBuilder();
               var46.append("Points are too far apart ");
               var46.append(var42);
               Log.w("PathParser", var46.toString());
               float var44 = (float)(Math.sqrt(var42) / 1.99999);
               drawArc(var0, var1, var2, var3, var4, var5 * var44, var6 * var44, var7, var8, var9);
            } else {
               var40 = Math.sqrt(var40);
               var36 *= var40;
               var38 = var40 * var38;
               if (var8 == var9) {
                  var14 -= var38;
                  var12 += var36;
               } else {
                  var14 += var38;
                  var12 -= var36;
               }

               var32 = Math.atan2(var32 - var12, var10 - var14);
               var16 = Math.atan2(var34 - var12, var16 - var14) - var32;
               double var61;
               int var45 = (var61 = var16 - 0.0) == 0.0 ? 0 : (var61 < 0.0 ? -1 : 1);
               if (var45 >= 0) {
                  var8 = true;
               } else {
                  var8 = false;
               }

               var10 = var16;
               if (var9 != var8) {
                  if (var45 > 0) {
                     var10 = var16 - (Math.PI * 2);
                  } else {
                     var10 = var16 + (Math.PI * 2);
                  }
               }

               var14 *= var24;
               var12 *= var30;
               arcToBezier(var0, var14 * var28 - var12 * var20, var14 * var20 + var12 * var28, var24, var30, var22, var18, var26, var32, var10);
            }
         }
      }

      public static void nodesToPath(PathParser.PathDataNode[] var0, Path var1) {
         float[] var4 = new float[6];
         char var2 = 'm';

         for (int var3 = 0; var3 < var0.length; var3++) {
            addCommand(var1, var4, var2, var0[var3].mType, var0[var3].mParams);
            var2 = var0[var3].mType;
         }
      }

      public void interpolatePathDataNode(PathParser.PathDataNode var1, PathParser.PathDataNode var2, float var3) {
         this.mType = var1.mType;
         int var4 = 0;

         while (true) {
            float[] var5 = var1.mParams;
            if (var4 >= var5.length) {
               return;
            }

            this.mParams[var4] = var5[var4] * (1.0F - var3) + var2.mParams[var4] * var3;
            var4++;
         }
      }
   }
}
