package okio

import kotlin.jvm.internal.Intrinsics

internal const val HIGH_SURROGATE_HEADER: Int = 55232
internal const val LOG_SURROGATE_HEADER: Int = 56320
internal const val MASK_2BYTES: Int = 3968
internal const val MASK_3BYTES: Int = -123008
internal const val MASK_4BYTES: Int = 3678080
internal const val REPLACEMENT_BYTE: Byte = 63
internal const val REPLACEMENT_CHARACTER: Char = '�'
internal const val REPLACEMENT_CODE_POINT: Int = 65533

internal inline fun isIsoControl(codePoint: Int): Boolean {
   var var1: Boolean;
   if ((var0 < 0 || 31 < var0) && (127 > var0 || 159 < var0)) {
      var1 = false;
   } else {
      var1 = true;
   }

   return var1;
}

internal inline fun isUtf8Continuation(byte: Byte): Boolean {
   var var1: Boolean;
   if ((var0 and 192) == 128) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

internal inline fun ByteArray.process2Utf8Bytes(beginIndex: Int, endIndex: Int, yield: (Int) -> Unit): Int {
   var var4: Int = var1 + 1;
   var var5: Int = 65533;
   if (var2 <= var4) {
      var3.invoke(var5);
      return 1;
   } else {
      var var8: Byte = var0[var1];
      var var9: Byte = var0[var4];
      var var6: Boolean;
      if ((var0[var4] and 192) == 128) {
         var6 = 1;
      } else {
         var6 = 0;
      }

      if (!var6) {
         var3.invoke(var5);
         return 1;
      } else {
         var6 = var9 xor 3968 xor var8 shl 6;
         if ((var9 xor 3968 xor var8 shl 6) < 128) {
            var3.invoke(var5);
         } else {
            var3.invoke(var6);
         }

         return 2;
      }
   }
}

internal inline fun ByteArray.process3Utf8Bytes(beginIndex: Int, endIndex: Int, yield: (Int) -> Unit): Int {
   var var6: Int = var1 + 2;
   var var7: Int = 65533;
   if (var2 <= var6) {
      var3.invoke(var7);
      var var13: Int = var1 + 1;
      if (var2 > var1 + 1) {
         var var11: Boolean = false;
         if ((var0[var13] and 192) == 128) {
            var11 = true;
         }

         if (var11) {
            return 2;
         }
      }

      return 1;
   } else {
      var var12: Byte = var0[var1];
      var var14: Byte = var0[var1 + 1];
      var var8: Boolean;
      if ((var0[var1 + 1] and 192) == 128) {
         var8 = 1;
      } else {
         var8 = 0;
      }

      if (!var8) {
         var3.invoke(var7);
         return 1;
      } else {
         var var15: Byte = var0[var6];
         var8 = (boolean)0;
         if ((var15 and 192) == 128) {
            var8 = (boolean)1;
         }

         if (!var8) {
            var3.invoke(var7);
            return 2;
         } else {
            var8 = var15 xor -123008 xor var14 shl 6 xor var12 shl 12;
            if ((var15 xor -123008 xor var14 shl 6 xor var12 shl 12) < 2048) {
               var3.invoke(var7);
            } else if (55296 <= var8 && 57343 >= var8) {
               var3.invoke(var7);
            } else {
               var3.invoke(var8);
            }

            return 3;
         }
      }
   }
}

internal inline fun ByteArray.process4Utf8Bytes(beginIndex: Int, endIndex: Int, yield: (Int) -> Unit): Int {
   var var7: Int = var1 + 3;
   var var8: Int = 65533;
   if (var2 <= var7) {
      var3.invoke(var8);
      var var15: Int = var1 + 1;
      if (var2 > var1 + 1) {
         var var16: Boolean;
         if ((var0[var15] and 192) == 128) {
            var16 = 1;
         } else {
            var16 = 0;
         }

         if (var16) {
            var16 = var1 + 2;
            if (var2 > var1 + 2) {
               var var12: Boolean = false;
               if ((var0[var16] and 192) == 128) {
                  var12 = true;
               }

               if (var12) {
                  return 3;
               }
            }

            return 2;
         }
      }

      return 1;
   } else {
      var var6: Byte = var0[var1];
      var var18: Byte = var0[var1 + 1];
      var var13: Boolean;
      if ((var0[var1 + 1] and 192) == 128) {
         var13 = 1;
      } else {
         var13 = 0;
      }

      if (!var13) {
         var3.invoke(var8);
         return 1;
      } else {
         var13 = var0[var1 + 2];
         var var9: Boolean;
         if ((var0[var1 + 2] and 192) == 128) {
            var9 = 1;
         } else {
            var9 = 0;
         }

         if (!var9) {
            var3.invoke(var8);
            return 2;
         } else {
            var var19: Byte = var0[var7];
            var9 = (boolean)0;
            if ((var19 and 192) == 128) {
               var9 = (boolean)1;
            }

            if (!var9) {
               var3.invoke(var8);
               return 3;
            } else {
               var9 = var19 xor 3678080 xor var13 shl 6 xor var18 shl 12 xor var6 shl 18;
               if ((var19 xor 3678080 xor var13 shl 6 xor var18 shl 12 xor var6 shl 18) > 1114111) {
                  var3.invoke(var8);
               } else if (55296 <= var9 && 57343 >= var9) {
                  var3.invoke(var8);
               } else if (var9 < 65536) {
                  var3.invoke(var8);
               } else {
                  var3.invoke(var9);
               }

               return 4;
            }
         }
      }
   }
}

internal inline fun ByteArray.processUtf16Chars(beginIndex: Int, endIndex: Int, yield: (Char) -> Unit) {
   while (var1 < var2) {
      var var10: Int = var0[var1];
      if (var0[var1] >= 0) {
         var3.invoke((char)var10);
         var var26: Int = var1 + 1;

         while (true) {
            var1 = var26;
            if (var26 >= var2) {
               break;
            }

            var1 = var26;
            if (var0[var26] < 0) {
               break;
            }

            var3.invoke((char)var0[var26]);
            var26++;
         }
      } else {
         var var23: Byte;
         label171: {
            label196: {
               var var5: Int = 0;
               label168:
               if (var10 shr 5 == -2) {
                  var var32: Int = var1 + 1;
                  if (var2 > var1 + 1) {
                     var var30: Byte = var0[var1];
                     var var33: Byte = var0[var32];
                     if ((var0[var32] and 192) == 128) {
                        var5 = 1;
                     }

                     if (var5) {
                        var5 = var33 xor 3968 xor var30 shl 6;
                        var var12: Char;
                        if ((var33 xor 3968 xor var30 shl 6) < 128) {
                           var12 = (char)'�';
                        } else {
                           var12 = (char)var5;
                        }

                        var3.invoke(var12);
                        break label168;
                     }
                  }

                  var3.invoke((char)'�');
                  break label196;
               } else {
                  label194: {
                     if (var10 shr 4 == -2) {
                        var10 = var1 + 2;
                        if (var2 <= var1 + 2) {
                           var3.invoke((char)'�');
                           var var28: Int = var1 + 1;
                           if (var2 <= var1 + 1) {
                              break label196;
                           }

                           var var16: Boolean = false;
                           if ((var0[var28] and 192) == 128) {
                              var16 = true;
                           }

                           if (!var16) {
                              break label196;
                           }
                           break label194;
                        }

                        var var34: Byte = var0[var1];
                        var var27: Byte = var0[var1 + 1];
                        var var13: Boolean;
                        if ((var0[var1 + 1] and 192) == 128) {
                           var13 = 1;
                        } else {
                           var13 = 0;
                        }

                        if (!var13) {
                           var3.invoke((char)'�');
                           break label196;
                        }

                        var var36: Byte = var0[var10];
                        var13 = (boolean)0;
                        if ((var36 and 192) == 128) {
                           var13 = (boolean)1;
                        }

                        if (!var13) {
                           var3.invoke((char)'�');
                           break label194;
                        }

                        var13 = var36 xor -123008 xor var27 shl 6 xor var34 shl 12;
                        var var4: Char;
                        if ((var36 xor -123008 xor var27 shl 6 xor var34 shl 12) >= 2048
                           && (55296 > (var36 xor -123008 xor var27 shl 6 xor var34 shl 12) || 57343 < (var36 xor -123008 xor var27 shl 6 xor var34 shl 12))) {
                           var4 = (char)var13;
                        } else {
                           var4 = (char)'�';
                        }

                        var3.invoke(var4);
                     } else {
                        if (var10 shr 3 != -2) {
                           var3.invoke('�');
                           var1++;
                           continue;
                        }

                        var var37: Int = var1 + 3;
                        if (var2 <= var1 + 3) {
                           var3.invoke('�');
                           var5 = var1 + 1;
                           if (var2 <= var1 + 1) {
                              break label196;
                           }

                           var var18: Boolean;
                           if ((var0[var5] and 192) == 128) {
                              var18 = true;
                           } else {
                              var18 = false;
                           }

                           if (!var18) {
                              break label196;
                           }

                           var var29: Int = var1 + 2;
                           if (var2 <= var1 + 2) {
                              break label194;
                           }

                           var18 = false;
                           if ((var0[var29] and 192) == 128) {
                              var18 = true;
                           }

                           if (!var18) {
                              break label194;
                           }
                        } else {
                           var var31: Byte = var0[var1];
                           var var35: Byte = var0[var1 + 1];
                           var var20: Boolean;
                           if ((var0[var1 + 1] and 192) == 128) {
                              var20 = 1;
                           } else {
                              var20 = 0;
                           }

                           if (!var20) {
                              var3.invoke('�');
                              break label196;
                           }

                           var var40: Byte = var0[var1 + 2];
                           if ((var0[var1 + 2] and 192) == 128) {
                              var20 = (boolean)1;
                           } else {
                              var20 = (boolean)0;
                           }

                           if (!var20) {
                              var3.invoke('�');
                              break label194;
                           }

                           var var38: Byte = var0[var37];
                           var20 = (boolean)0;
                           if ((var38 and 192) == 128) {
                              var20 = (boolean)1;
                           }

                           if (var20) {
                              var20 = var38 xor 3678080 xor var40 shl 6 xor var35 shl 12 xor var31 shl 18;
                              if ((var38 xor 3678080 xor var40 shl 6 xor var35 shl 12 xor var31 shl 18) <= 1114111
                                 && (
                                    55296 > (var38 xor 3678080 xor var40 shl 6 xor var35 shl 12 xor var31 shl 18)
                                       || 57343 < (var38 xor 3678080 xor var40 shl 6 xor var35 shl 12 xor var31 shl 18)
                                 )
                                 && (var38 xor 3678080 xor var40 shl 6 xor var35 shl 12 xor var31 shl 18) >= 65536
                                 && (var38 xor 3678080 xor var40 shl 6 xor var35 shl 12 xor var31 shl 18) != 65533) {
                                 var3.invoke((char)((var20 ushr 10) + 55232));
                                 var3.invoke((char)((var20 and 1023) + 56320));
                              } else {
                                 var3.invoke('�');
                              }

                              var23 = 4;
                              break label171;
                           }

                           var3.invoke('�');
                        }
                     }

                     var23 = 3;
                     break label171;
                  }
               }

               var23 = 2;
               break label171;
            }

            var23 = 1;
         }

         var1 += var23;
      }
   }
}

internal inline fun String.processUtf8Bytes(beginIndex: Int, endIndex: Int, yield: (Byte) -> Unit) {
   while (var1 < var2) {
      var var6: Char = var0.charAt(var1);
      if (Intrinsics.compare(var6, 128) < 0) {
         var3.invoke((byte)var6);
         var var8: Int = var1 + 1;

         while (true) {
            var1 = var8;
            if (var8 >= var2) {
               break;
            }

            var1 = var8;
            if (Intrinsics.compare(var0.charAt(var8), 128) >= 0) {
               break;
            }

            var3.invoke((byte)var0.charAt(var8));
            var8++;
         }
      } else {
         if (Intrinsics.compare(var6, 2048) < 0) {
            var3.invoke((byte)(var6 shr 6 or 192));
            var3.invoke((byte)(var6 and 63 or 128));
         } else if ('\ud800' <= var6 && '\udfff' >= var6) {
            if (Intrinsics.compare(var6, 56319) <= 0) {
               var var5: Int = var1 + 1;
               if (var2 > var1 + 1) {
                  var var4: Int = var0.charAt(var5);
                  if (56320 <= var4 && 57343 >= var4) {
                     var4 = (var6 shl 10) + var0.charAt(var5) - 56613888;
                     var3.invoke((byte)(var4 shr 18 or 240));
                     var3.invoke((byte)(var4 shr 12 and 63 or 128));
                     var3.invoke((byte)(var4 shr 6 and 63 or 128));
                     var3.invoke((byte)(var4 and 63 or 128));
                     var1 += 2;
                     continue;
                  }
               }
            }

            var3.invoke((byte)63);
         } else {
            var3.invoke((byte)(var6 shr 12 or 224));
            var3.invoke((byte)(var6 shr 6 and 63 or 128));
            var3.invoke((byte)(var6 and 63 or 128));
         }

         var1++;
      }
   }
}

internal inline fun ByteArray.processUtf8CodePoints(beginIndex: Int, endIndex: Int, yield: (Int) -> Unit) {
   while (var1 < var2) {
      var var9: Int = var0[var1];
      if (var0[var1] >= 0) {
         var3.invoke(var9);
         var var24: Int = var1 + 1;

         while (true) {
            var1 = var24;
            if (var24 >= var2) {
               break;
            }

            var1 = var24;
            if (var0[var24] < 0) {
               break;
            }

            var3.invoke(Integer.valueOf(var0[var24]));
            var24++;
         }
      } else {
         var var21: Byte;
         label169: {
            label194: {
               var var4: Int = 0;
               label166:
               if (var9 shr 5 == -2) {
                  var var30: Int = var1 + 1;
                  if (var2 > var1 + 1) {
                     var var28: Byte = var0[var1];
                     var var31: Byte = var0[var30];
                     if ((var0[var30] and 192) == 128) {
                        var4 = 1;
                     }

                     if (var4) {
                        var4 = var31 xor 3968 xor var28 shl 6;
                        var var50: Int;
                        if ((var31 xor 3968 xor var28 shl 6) < 128) {
                           var50 = 65533;
                        } else {
                           var50 = var4;
                        }

                        var3.invoke(var50);
                        break label166;
                     }
                  }

                  var3.invoke(65533);
                  break label194;
               } else {
                  label192: {
                     if (var9 shr 4 == -2) {
                        var9 = var1 + 2;
                        if (var2 <= var1 + 2) {
                           var3.invoke(65533);
                           var var26: Int = var1 + 1;
                           if (var2 <= var1 + 1) {
                              break label194;
                           }

                           var var14: Boolean = false;
                           if ((var0[var26] and 192) == 128) {
                              var14 = true;
                           }

                           if (!var14) {
                              break label194;
                           }
                           break label192;
                        }

                        var var32: Byte = var0[var1];
                        var var25: Byte = var0[var1 + 1];
                        var var11: Boolean;
                        if ((var0[var1 + 1] and 192) == 128) {
                           var11 = 1;
                        } else {
                           var11 = 0;
                        }

                        if (!var11) {
                           var3.invoke(65533);
                           break label194;
                        }

                        var var34: Byte = var0[var9];
                        var11 = (boolean)0;
                        if ((var34 and 192) == 128) {
                           var11 = (boolean)1;
                        }

                        if (!var11) {
                           var3.invoke(65533);
                           break label192;
                        }

                        var11 = var34 xor -123008 xor var25 shl 6 xor var32 shl 12;
                        var var10: Int;
                        if ((var34 xor -123008 xor var25 shl 6 xor var32 shl 12) >= 2048
                           && (55296 > (var34 xor -123008 xor var25 shl 6 xor var32 shl 12) || 57343 < (var34 xor -123008 xor var25 shl 6 xor var32 shl 12))) {
                           var10 = var11;
                        } else {
                           var10 = 65533;
                        }

                        var3.invoke(var10);
                     } else {
                        if (var9 shr 3 != -2) {
                           var3.invoke(65533);
                           var1++;
                           continue;
                        }

                        var var35: Int = var1 + 3;
                        if (var2 <= var1 + 3) {
                           var3.invoke(65533);
                           var4 = var1 + 1;
                           if (var2 <= var1 + 1) {
                              break label194;
                           }

                           var var16: Boolean;
                           if ((var0[var4] and 192) == 128) {
                              var16 = true;
                           } else {
                              var16 = false;
                           }

                           if (!var16) {
                              break label194;
                           }

                           var var27: Int = var1 + 2;
                           if (var2 <= var1 + 2) {
                              break label192;
                           }

                           var16 = false;
                           if ((var0[var27] and 192) == 128) {
                              var16 = true;
                           }

                           if (!var16) {
                              break label192;
                           }
                        } else {
                           var var33: Byte = var0[var1];
                           var var29: Byte = var0[var1 + 1];
                           var var18: Boolean;
                           if ((var0[var1 + 1] and 192) == 128) {
                              var18 = 1;
                           } else {
                              var18 = 0;
                           }

                           if (!var18) {
                              var3.invoke(65533);
                              break label194;
                           }

                           var var38: Byte = var0[var1 + 2];
                           if ((var0[var1 + 2] and 192) == 128) {
                              var18 = (boolean)1;
                           } else {
                              var18 = (boolean)0;
                           }

                           if (!var18) {
                              var3.invoke(65533);
                              break label192;
                           }

                           var var36: Byte = var0[var35];
                           var18 = (boolean)0;
                           if ((var36 and 192) == 128) {
                              var18 = (boolean)1;
                           }

                           if (var18) {
                              var18 = var36 xor 3678080 xor var38 shl 6 xor var29 shl 12 xor var33 shl 18;
                              var var45: Int;
                              if ((var36 xor 3678080 xor var38 shl 6 xor var29 shl 12 xor var33 shl 18) <= 1114111
                                 && (
                                    55296 > (var36 xor 3678080 xor var38 shl 6 xor var29 shl 12 xor var33 shl 18)
                                       || 57343 < (var36 xor 3678080 xor var38 shl 6 xor var29 shl 12 xor var33 shl 18)
                                 )
                                 && (var36 xor 3678080 xor var38 shl 6 xor var29 shl 12 xor var33 shl 18) >= 65536) {
                                 var45 = var18;
                              } else {
                                 var45 = 65533;
                              }

                              var3.invoke(var45);
                              var21 = 4;
                              break label169;
                           }

                           var3.invoke(65533);
                        }
                     }

                     var21 = 3;
                     break label169;
                  }
               }

               var21 = 2;
               break label169;
            }

            var21 = 1;
         }

         var1 += var21;
      }
   }
}

fun size(var0: java.lang.String): Long {
   return size$default(var0, 0, 0, 3, null);
}

fun size(var0: java.lang.String, var1: Int): Long {
   return size$default(var0, var1, 0, 2, null);
}

public fun String.utf8Size(beginIndex: Int, endIndex: Int): Long {
   var var3: Boolean;
   if (var1 >= 0) {
      var3 = 1;
   } else {
      var3 = 0;
   }

   if (!var3) {
      var var10: StringBuilder = new StringBuilder();
      var10.append("beginIndex < 0: ");
      var10.append(var1);
      throw (new IllegalArgumentException(var10.toString().toString())) as java.lang.Throwable;
   } else {
      if (var2 >= var1) {
         var3 = (boolean)1;
      } else {
         var3 = (boolean)0;
      }

      if (!var3) {
         var var9: StringBuilder = new StringBuilder();
         var9.append("endIndex < beginIndex: ");
         var9.append(var2);
         var9.append(" < ");
         var9.append(var1);
         throw (new IllegalArgumentException(var9.toString().toString())) as java.lang.Throwable;
      } else {
         if (var2 <= var0.length()) {
            var3 = (boolean)1;
         } else {
            var3 = (boolean)0;
         }

         if (!var3) {
            var var8: StringBuilder = new StringBuilder();
            var8.append("endIndex > string.length: ");
            var8.append(var2);
            var8.append(" > ");
            var8.append(var0.length());
            throw (new IllegalArgumentException(var8.toString().toString())) as java.lang.Throwable;
         } else {
            var var6: Long = 0L;

            while (var1 < var2) {
               var var5: Char = var0.charAt(var1);
               if (var5 < 128) {
                  var6++;
               } else {
                  if (var5 < 2048) {
                     var3 = 2;
                  } else {
                     if (var5 >= '\ud800' && var5 <= '\udfff') {
                        var var15: Int = var1 + 1;
                        var var14: Char;
                        if (var1 + 1 < var2) {
                           var14 = var0.charAt(var15);
                        } else {
                           var14 = 0;
                        }

                        if (var5 <= '\udbff' && var14 >= '\udc00' && var14 <= '\udfff') {
                           var6 += (long)4;
                           var1 += 2;
                           continue;
                        }

                        var6++;
                        var1 = var15;
                        continue;
                     }

                     var3 = 3;
                  }

                  var6 += (long)var3;
               }

               var1++;
            }

            return var6;
         }
      }
   }
}

@JvmSynthetic
fun `size$default`(var0: java.lang.String, var1: Int, var2: Int, var3: Int, var4: Any): Long {
   if ((var3 and 1) != 0) {
      var1 = 0;
   }

   if ((var3 and 2) != 0) {
      var2 = var0.length();
   }

   return size(var0, var1, var2);
}

