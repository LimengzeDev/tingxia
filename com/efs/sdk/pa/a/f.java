package com.efs.sdk.pa.a;

import android.util.Log;
import com.efs.sdk.pa.PAMsgListener;
import java.io.BufferedOutputStream;

final class f implements d {
   PAMsgListener a;
   boolean b;
   String c;
   BufferedOutputStream d;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static com.efs.sdk.pa.b b(String var0, long var1, long var3) {
      if (var0 == null) {
         return null;
      } else {
         com.efs.sdk.pa.b var10 = new com.efs.sdk.pa.b();

         label157: {
            Exception var10000;
            label170: {
               int var5;
               try {
                  var5 = var0.indexOf(":");
               } catch (Exception var24) {
                  var10000 = var24;
                  boolean var10001 = false;
                  break label170;
               }

               String var8;
               String var9;
               label151: {
                  var9 = "";
                  if (var5 != -1) {
                     var5 += 2;

                     try {
                        if (var5 < var0.length()) {
                           var8 = var0.substring(var5, var0.length());
                           break label151;
                        }
                     } catch (Exception var23) {
                        var10000 = var23;
                        boolean var36 = false;
                        break label170;
                     }
                  }

                  var8 = "";
               }

               boolean var7;
               try {
                  var10.a = var8;
                  var7 = var0.contains("(");
               } catch (Exception var22) {
                  var10000 = var22;
                  boolean var37 = false;
                  break label170;
               }

               label139: {
                  label173: {
                     label136:
                     if (var7) {
                        int var6;
                        try {
                           if (!var0.contains(")")) {
                              break label136;
                           }

                           var6 = var0.indexOf("(");
                           var5 = var0.indexOf(")");
                        } catch (Exception var21) {
                           var10000 = var21;
                           boolean var38 = false;
                           break label170;
                        }

                        if (var6 != -1 && var5 != -1) {
                           var6++;

                           try {
                              if (var6 >= var0.length()) {
                                 break label173;
                              }
                           } catch (Exception var20) {
                              var10000 = var20;
                              boolean var39 = false;
                              break label170;
                           }

                           if (var5 > var6) {
                              try {
                                 var8 = var0.substring(var6, var5);
                                 break label139;
                              } catch (Exception var17) {
                                 var10000 = var17;
                                 boolean var40 = false;
                                 break label170;
                              }
                           }
                        }
                        break label173;
                     }

                     int var32;
                     try {
                        if (!var0.contains("{") || !var0.contains("}")) {
                           break label173;
                        }

                        var32 = var0.indexOf("{");
                        var5 = var0.indexOf("}");
                     } catch (Exception var19) {
                        var10000 = var19;
                        boolean var41 = false;
                        break label170;
                     }

                     label115:
                     if (var32 != -1 && var5 != -1) {
                        var32++;

                        try {
                           if (var32 >= var0.length()) {
                              break label115;
                           }
                        } catch (Exception var18) {
                           var10000 = var18;
                           boolean var42 = false;
                           break label170;
                        }

                        if (var5 > var32) {
                           try {
                              var8 = var0.substring(var32, var5);
                              break label139;
                           } catch (Exception var16) {
                              var10000 = var16;
                              boolean var43 = false;
                              break label170;
                           }
                        }
                     }
                  }

                  var8 = "";
               }

               try {
                  var10.b = var8;
               } catch (Exception var15) {
                  var10000 = var15;
                  boolean var44 = false;
                  break label170;
               }

               var8 = var9;

               label169: {
                  try {
                     if (var0.contains("null")) {
                        break label169;
                     }
                  } catch (Exception var14) {
                     var10000 = var14;
                     boolean var45 = false;
                     break label170;
                  }

                  var8 = var9;

                  try {
                     if (!var0.contains("}")) {
                        break label169;
                     }

                     var5 = var0.lastIndexOf("}");
                  } catch (Exception var13) {
                     var10000 = var13;
                     boolean var46 = false;
                     break label170;
                  }

                  var8 = var9;
                  if (var5 != -1) {
                     var5++;
                     var8 = var9;

                     try {
                        if (var5 < var0.length()) {
                           var8 = var0.substring(var5, var0.length());
                        }
                     } catch (Exception var12) {
                        var10000 = var12;
                        boolean var47 = false;
                        break label170;
                     }
                  }
               }

               try {
                  var10.c = var8;
                  break label157;
               } catch (Exception var11) {
                  var10000 = var11;
                  boolean var48 = false;
               }
            }

            Exception var25 = var10000;
            var25.printStackTrace();
            return null;
         }

         var10.d = var1;
         var10.e = var3;
         return var10;
      }
   }

   @Override
   public final void a(String var1, long var2, long var4) {
      com.efs.sdk.pa.b var9 = b(var1, var2, var4);
      if (var9 != null) {
         if (this.b) {
            Log.e("PerformanceAnalyze", var9.toString());
         }

         if (this.c != null) {
            try {
               BufferedOutputStream var6 = this.d;
               StringBuilder var7 = new StringBuilder();
               var7.append(var9.toString());
               var7.append("\n");
               var6.write(var7.toString().getBytes());
            } catch (Exception var8) {
            }
         }

         this.a.msg(var9);
      }
   }
}
