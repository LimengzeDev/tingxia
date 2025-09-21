package com.one.security.http.util;

import com.one.security.http.entity.ResponseData;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.net.ProtocolException;
import java.util.HashMap;

public class Utils {
   private static byte[] addCapacity(byte[] var0) {
      byte[] var1 = new byte[var0.length + 1024];
      System.arraycopy(var0, 0, var1, 0, var0.length);
      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static ResponseData getResponseData(String var0) {
      Exception var10000;
      label264: {
         BufferedInputStream var7;
         HashMap var8;
         try {
            ByteArrayInputStream var6 = new ByteArrayInputStream(var0.getBytes());
            var7 = new BufferedInputStream(var6);
            var8 = new HashMap();
            var37 = new byte[1024];
         } catch (Exception var36) {
            var10000 = var36;
            boolean var10001 = false;
            break label264;
         }

         int var2 = 0;

         int var1;
         while (true) {
            int var3;
            try {
               var3 = var7.read();
            } catch (Exception var34) {
               var10000 = var34;
               boolean var61 = false;
               break label264;
            }

            var1 = var3;
            if (var3 == -1) {
               break;
            }

            if (var3 == 13 || var3 == 10) {
               try {
                  var3 = var7.read();
               } catch (Exception var33) {
                  var10000 = var33;
                  boolean var63 = false;
                  break label264;
               }

               var1 = var3;
               if (var3 == 10) {
                  try {
                     var1 = var7.read();
                  } catch (Exception var32) {
                     var10000 = var32;
                     boolean var64 = false;
                     break label264;
                  }
               }
               break;
            }

            byte[] var54 = var37;

            try {
               if (var2 == var37.length) {
                  var54 = addCapacity(var37);
               }
            } catch (Exception var35) {
               var10000 = var35;
               boolean var62 = false;
               break label264;
            }

            var54[var2] = (byte)var3;
            var2++;
            var37 = var54;
         }

         String var9;
         try {
            var9 = new String(var37, 0, var2);
            var2 = var9.indexOf(32);
         } catch (Exception var31) {
            var10000 = var31;
            boolean var65 = false;
            break label264;
         }

         try {
            var9.substring(0, var2);
         } catch (Exception var28) {
            Exception var55 = var28;

            try {
               var55.printStackTrace();
            } catch (Exception var27) {
               var10000 = var27;
               boolean var66 = false;
               break label264;
            }
         }

         while (true) {
            try {
               if (var2 >= var9.length()) {
                  break;
               }
            } catch (Exception var30) {
               var10000 = var30;
               boolean var67 = false;
               break label264;
            }

            int var50 = var2 + 1;

            try {
               if (var9.charAt(var50) != ' ') {
                  break;
               }
            } catch (Exception var29) {
               var10000 = var29;
               boolean var68 = false;
               break label264;
            }

            var2 = var50;
         }

         int var51 = var2 + 4;

         int var5;
         try {
            var5 = Integer.parseInt(var9.substring(var2 + 1, var51));
            var9 = var9.substring(var51, var9.length()).trim();
         } catch (Exception var26) {
            var10000 = var26;
            boolean var69 = false;
            break label264;
         }

         if (var1 == -1) {
            try {
               ProtocolException var39 = new ProtocolException("信息接收异常终止");
               throw var39;
            } catch (Exception var15) {
               var10000 = var15;
               boolean var84 = false;
            }
         } else {
            label273: {
               while (var1 != 13 && var1 != 10 && var1 > -1) {
                  var2 = var1;
                  if (var1 == 9) {
                     var2 = 32;
                  }

                  byte[] var56 = var37;

                  try {
                     if (var37.length == 0) {
                        var56 = addCapacity(var37);
                     }
                  } catch (Exception var25) {
                     var10000 = var25;
                     boolean var70 = false;
                     break label273;
                  }

                  var56[0] = (byte)var2;
                  var51 = 1;
                  var37 = var56;

                  while (true) {
                     try {
                        var2 = var7.read();
                     } catch (Exception var22) {
                        var10000 = var22;
                        boolean var71 = false;
                        break label273;
                     }

                     if (var2 <= -1) {
                        var2 = -1;
                        break;
                     }

                     label198: {
                        if (var2 != 9) {
                           if (var2 != 10 && var2 != 13) {
                              var1 = var2;
                              break label198;
                           }

                           int var4;
                           try {
                              var4 = var7.read();
                           } catch (Exception var21) {
                              var10000 = var21;
                              boolean var72 = false;
                              break label273;
                           }

                           var1 = var4;
                           if (var2 == 13) {
                              var1 = var4;
                              if (var4 == 10) {
                                 try {
                                    var2 = var7.read();
                                 } catch (Exception var20) {
                                    var10000 = var20;
                                    boolean var73 = false;
                                    break label273;
                                 }

                                 var1 = var2;
                                 if (var2 == 13) {
                                    try {
                                       var1 = var7.read();
                                    } catch (Exception var19) {
                                       var10000 = var19;
                                       boolean var74 = false;
                                       break label273;
                                    }
                                 }
                              }
                           }

                           var2 = var1;
                           if (var1 == 13) {
                              break;
                           }

                           var2 = var1;
                           if (var1 == 10) {
                              break;
                           }

                           if (var1 > 32) {
                              var2 = var1;
                              break;
                           }
                        }

                        var1 = 32;
                     }

                     var56 = var37;

                     try {
                        if (var51 == var37.length) {
                           var56 = addCapacity(var37);
                        }
                     } catch (Exception var24) {
                        var10000 = var24;
                        boolean var75 = false;
                        break label273;
                     }

                     var56[var51] = (byte)var1;
                     var51++;
                     var37 = var56;
                  }

                  String var10;
                  try {
                     var10 = new String(var37, 0, var51);
                     var51 = var10.indexOf(58);
                  } catch (Exception var18) {
                     var10000 = var18;
                     boolean var76 = false;
                     break label273;
                  }

                  String var58 = null;
                  var1 = var51;
                  if (var51 > 0) {
                     try {
                        var58 = var10.substring(0, var51);
                     } catch (Exception var17) {
                        var10000 = var17;
                        boolean var77 = false;
                        break label273;
                     }

                     var1 = var51;
                  }

                  while (true) {
                     var1++;

                     try {
                        if (var1 < var10.length() && var10.charAt(var1) <= ' ') {
                           continue;
                        }
                     } catch (Exception var23) {
                        var10000 = var23;
                        boolean var78 = false;
                        break label273;
                     }

                     try {
                        var8.put(var58, var10.substring(var1, var10.length()));
                     } catch (Exception var16) {
                        var10000 = var16;
                        boolean var79 = false;
                        break label273;
                     }

                     var1 = var2;
                     break;
                  }
               }

               ByteArrayOutputStream var59;
               try {
                  var59 = new ByteArrayOutputStream();
               } catch (Exception var14) {
                  var10000 = var14;
                  boolean var80 = false;
                  break label273;
               }

               while (true) {
                  try {
                     var1 = var7.read(var37);
                  } catch (Exception var12) {
                     var10000 = var12;
                     boolean var81 = false;
                     break;
                  }

                  if (var1 == -1) {
                     try {
                        return new ResponseData(var5, var9, var8, var59.toString());
                     } catch (Exception var11) {
                        var10000 = var11;
                        boolean var83 = false;
                        break;
                     }
                  }

                  try {
                     var59.write(var37, 0, var1);
                  } catch (Exception var13) {
                     var10000 = var13;
                     boolean var82 = false;
                     break;
                  }
               }
            }
         }
      }

      Exception var38 = var10000;
      var38.printStackTrace();
      return new ResponseData();
   }

   public static boolean isResponseSucceed(int var0) {
      return var0 == ResponseData.ERROR_CODE ? false : var0 != 404 && var0 < 500;
   }
}
