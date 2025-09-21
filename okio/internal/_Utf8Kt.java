package okio.internal

import java.util.Arrays
import kotlin.jvm.internal.Intrinsics

public fun String.commonAsUtf8ToByteArray(): ByteArray {
   var var8: ByteArray = new byte[var0.length() * 4];
   var var3: Int = var0.length();

   for (int var2 = 0; var2 < var3; var2++) {
      var var4: Int = var0.charAt(var2);
      if (Intrinsics.compare(var4, 128) >= 0) {
         var var5: Int = var0.length();
         var4 = var2;
         var3 = var2;

         while (var3 < var5) {
            var var20: Int = var0.charAt(var3);
            if (Intrinsics.compare(var20, 128) < 0) {
               var var19: Byte = (byte)var20;
               var20 = var4 + 1;
               var8[var4] = var19;
               var3++;

               while (var3 < var5 && Intrinsics.compare(var0.charAt(var3), 128) < 0) {
                  var8[var20] = (byte)var0.charAt(var3);
                  var3++;
                  var20++;
               }

               var4 = var20;
            } else {
               label49: {
                  if (Intrinsics.compare(var20, 2048) < 0) {
                     var var1: Byte = (byte)(var20 shr 6 or 192);
                     var var6: Int = var4 + 1;
                     var8[var4] = var1;
                     var1 = (byte)(var20 and 63 or 128);
                     var20 = var6 + 1;
                     var8[var6] = var1;
                  } else if (55296 <= var20 && 57343 >= var20) {
                     if (Intrinsics.compare(var20, 56319) <= 0) {
                        var var7: Int = var3 + 1;
                        if (var5 > var3 + 1) {
                           var var29: Int = var0.charAt(var7);
                           if (56320 <= var29 && 57343 >= var29) {
                              var20 = (var20 shl 10) + var0.charAt(var7) - 56613888;
                              var var15: Byte = (byte)(var20 shr 18 or 240);
                              var29 = var4 + 1;
                              var8[var4] = var15;
                              var15 = (byte)(var20 shr 12 and 63 or 128);
                              var4 = var29 + 1;
                              var8[var29] = var15;
                              var15 = (byte)(var20 shr 6 and 63 or 128);
                              var29 = var4 + 1;
                              var8[var4] = var15;
                              var15 = (byte)(var20 and 63 or 128);
                              var20 = var29 + 1;
                              var8[var29] = var15;
                              var3 += 2;
                              break label49;
                           }
                        }
                     }

                     var20 = var4 + 1;
                     var8[var4] = 63;
                  } else {
                     var var12: Byte = (byte)(var20 shr 12 or 224);
                     var var28: Int = var4 + 1;
                     var8[var4] = var12;
                     var12 = (byte)(var20 shr 6 and 63 or 128);
                     var4 = var28 + 1;
                     var8[var28] = var12;
                     var12 = (byte)(var20 and 63 or 128);
                     var20 = var4 + 1;
                     var8[var4] = var12;
                  }

                  var3++;
               }

               var4 = var20;
            }
         }

         var var9: ByteArray = Arrays.copyOf(var8, var4);
         return var9;
      }

      var8[var2] = (byte)var4;
   }

   var var10: ByteArray = Arrays.copyOf(var8, var0.length());
   return var10;
}

public fun ByteArray.commonToUtf8String(beginIndex: Int, endIndex: Int): String {
   var var5: Int = var1;
   if (var1 >= 0 && var2 <= var0.length && var1 <= var2) {
      var var76: CharArray = new char[var2 - var1];
      var1 = 0;

      while (true) {
         var var65: Int;
         label198:
         while (true) {
            if (var5 >= var2) {
               return new java.lang.String(var76, 0, var1);
            }

            var var4: Int = var0[var5];
            if (var0[var5] >= 0) {
               var var27: Char = (char)var4;
               var4 = var1 + 1;
               var76[var1] = var27;
               var5++;
               var1 = var4;
               var4 = var5;

               while (true) {
                  var5 = var4;
                  var65 = var1;
                  if (var4 >= var2) {
                     break label198;
                  }

                  var5 = var4;
                  var65 = var1;
                  if (var0[var4] < 0) {
                     break label198;
                  }

                  var76[var1] = (char)var0[var4];
                  var4++;
                  var1++;
               }
            }

            label195: {
               label194: {
                  if (var4 shr 5 == -2) {
                     var4 = var5 + 1;
                     if (var2 <= var5 + 1) {
                        var var3: Char = (char)'�';
                        var4 = var1 + 1;
                        var76[var1] = var3;
                        var1 = var4;
                     } else {
                        var var6: Byte = var0[var5];
                        var var7: Byte = var0[var4];
                        var var30: Boolean;
                        if ((var0[var4] and 192) == 128) {
                           var30 = 1;
                        } else {
                           var30 = 0;
                        }

                        if (var30) {
                           var30 = var7 xor 3968 xor var6 shl 6;
                           if ((var7 xor 3968 xor var6 shl 6) < 128) {
                              var var17: Char = (char)'�';
                              var30 = var1 + 1;
                              var76[var1] = var17;
                              var1 = var30;
                           } else {
                              var var18: Char = (char)var30;
                              var30 = var1 + 1;
                              var76[var1] = var18;
                              var1 = var30;
                           }
                        } else {
                           var var16: Char = (char)'�';
                           var30 = var1 + 1;
                           var76[var1] = var16;
                           var1 = var30;
                        }
                     }
                  } else {
                     if (var4 shr 4 != -2) {
                        if (var4 shr 3 != -2) {
                           var4 = var1 + 1;
                           var76[var1] = '�';
                           var5++;
                           var1 = var4;
                           continue;
                        }

                        label169: {
                           label168: {
                              label167: {
                                 var var9: Int = var5 + 3;
                                 if (var2 <= var5 + 3) {
                                    var4 = var1 + 1;
                                    var76[var1] = '�';
                                    var65 = var5 + 1;
                                    var1 = var4;
                                    if (var2 > var65) {
                                       var var14: Boolean;
                                       if ((var0[var65] and 192) == 128) {
                                          var14 = true;
                                       } else {
                                          var14 = false;
                                       }

                                       if (var14) {
                                          var65 = var5 + 2;
                                          var1 = var4;
                                          if (var2 > var65) {
                                             var var68: Boolean;
                                             if ((var0[var65] and 192) == 128) {
                                                var68 = true;
                                             } else {
                                                var68 = false;
                                             }

                                             var1 = var4;
                                             if (var68) {
                                                break label168;
                                             }

                                             var1 = var4;
                                          }
                                          break label167;
                                       }

                                       var1 = var4;
                                    }
                                 } else {
                                    var var69: Int = var0[var5];
                                    var var72: Byte = var0[var5 + 1];
                                    var var46: Boolean;
                                    if ((var0[var5 + 1] and 192) == 128) {
                                       var46 = 1;
                                    } else {
                                       var46 = 0;
                                    }

                                    if (var46) {
                                       var var74: Byte = var0[var5 + 2];
                                       if ((var0[var5 + 2] and 192) == 128) {
                                          var46 = (boolean)1;
                                       } else {
                                          var46 = (boolean)0;
                                       }

                                       if (var46) {
                                          var var75: Byte = var0[var9];
                                          if ((var0[var9] and 192) == 128) {
                                             var46 = (boolean)1;
                                          } else {
                                             var46 = (boolean)0;
                                          }

                                          if (var46) {
                                             var69 = var75 xor 3678080 xor var74 shl 6 xor var72 shl 12 xor var69 shl 18;
                                             if ((var75 xor 3678080 xor var74 shl 6 xor var72 shl 12 xor var69 shl 18) > 1114111) {
                                                var46 = var1 + 1;
                                                var76[var1] = '�';
                                                var1 = var46;
                                             } else if (55296 <= var69 && 57343 >= var69) {
                                                var46 = var1 + 1;
                                                var76[var1] = '�';
                                                var1 = var46;
                                             } else if (var69 < 65536) {
                                                var46 = var1 + 1;
                                                var76[var1] = '�';
                                                var1 = var46;
                                             } else if (var69 != 65533) {
                                                var var25: Char = (char)((var69 ushr 10) + 55232);
                                                var46 = var1 + 1;
                                                var76[var1] = var25;
                                                var25 = (char)((var69 and 1023) + 56320);
                                                var1 = var46 + 1;
                                                var76[var46] = var25;
                                             } else {
                                                var46 = var1 + 1;
                                                var76[var1] = '�';
                                                var1 = var46;
                                             }

                                             var48 = 4;
                                             break label169;
                                          }

                                          var46 = var1 + 1;
                                          var76[var1] = '�';
                                          var1 = var46;
                                          break label168;
                                       }

                                       var46 = var1 + 1;
                                       var76[var1] = '�';
                                       var1 = var46;
                                       break label167;
                                    }

                                    var46 = var1 + 1;
                                    var76[var1] = '�';
                                    var1 = var46;
                                 }

                                 var48 = 1;
                                 break label169;
                              }

                              var48 = 2;
                              break label169;
                           }

                           var48 = 3;
                        }

                        var5 += var48;
                        continue;
                     }

                     var var8: Int = var5 + 2;
                     if (var2 <= var5 + 2) {
                        var var19: Char = (char)'�';
                        var4 = var1 + 1;
                        var76[var1] = var19;
                        var65 = var5 + 1;
                        var1 = var4;
                        if (var2 <= var65) {
                           break label194;
                        }

                        var var63: Boolean;
                        if ((var0[var65] and 192) == 128) {
                           var63 = true;
                        } else {
                           var63 = false;
                        }

                        var1 = var4;
                        if (!var63) {
                           var1 = var4;
                           break label194;
                        }
                     } else {
                        var var71: Byte = var0[var5];
                        var var64: Byte = var0[var5 + 1];
                        var var36: Boolean;
                        if ((var0[var5 + 1] and 192) == 128) {
                           var36 = 1;
                        } else {
                           var36 = 0;
                        }

                        if (!var36) {
                           var var24: Char = (char)'�';
                           var36 = var1 + 1;
                           var76[var1] = var24;
                           var1 = var36;
                           break label194;
                        }

                        var var73: Byte = var0[var8];
                        var var37: Boolean;
                        if ((var0[var8] and 192) == 128) {
                           var37 = 1;
                        } else {
                           var37 = 0;
                        }

                        if (var37) {
                           var37 = var73 xor -123008 xor var64 shl 6 xor var71 shl 12;
                           if ((var73 xor -123008 xor var64 shl 6 xor var71 shl 12) < 2048) {
                              var var23: Char = (char)'�';
                              var37 = var1 + 1;
                              var76[var1] = var23;
                              var1 = var37;
                           } else if (55296 <= var37 && 57343 >= var37) {
                              var var22: Char = (char)'�';
                              var37 = var1 + 1;
                              var76[var1] = var22;
                              var1 = var37;
                           } else {
                              var var21: Char = (char)var37;
                              var37 = var1 + 1;
                              var76[var1] = var21;
                              var1 = var37;
                           }

                           var39 = 3;
                           break label195;
                        }

                        var var20: Char = (char)'�';
                        var37 = var1 + 1;
                        var76[var1] = var20;
                        var1 = var37;
                     }
                  }

                  var39 = 2;
                  break label195;
               }

               var39 = 1;
            }

            var5 += var39;
            var65 = var1;
            break;
         }

         var1 = var65;
      }
   } else {
      var var10: StringBuilder = new StringBuilder();
      var10.append("size=");
      var10.append(var0.length);
      var10.append(" beginIndex=");
      var10.append(var1);
      var10.append(" endIndex=");
      var10.append(var2);
      throw (new ArrayIndexOutOfBoundsException(var10.toString())) as java.lang.Throwable;
   }
}

@JvmSynthetic
fun `commonToUtf8String$default`(var0: ByteArray, var1: Int, var2: Int, var3: Int, var4: Any): java.lang.String {
   if ((var3 and 1) != 0) {
      var1 = 0;
   }

   if ((var3 and 2) != 0) {
      var2 = var0.length;
   }

   return commonToUtf8String(var0, var1, var2);
}

