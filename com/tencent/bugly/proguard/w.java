package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class w {
   public static boolean a;
   private static w b;
   private static x c;

   private w(Context var1, List<o> var2) {
      c = new x(var1, var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private int a(String var1, String var2, String[] var3, v var4) {
      synchronized (this){} // $VF: monitorenter 
      byte var7 = 0;
      byte var8 = 0;
      int var5 = 0;
      SQLiteDatabase var10 = null;

      int var6;
      label659: {
         label658: {
            Throwable var108;
            label657: {
               label663: {
                  SQLiteDatabase var11;
                  label664: {
                     label665: {
                        try {
                           var11 = c.getWritableDatabase();
                        } catch (Throwable var102) {
                           var108 = var102;
                           boolean var10001 = false;
                           break label665;
                        }

                        if (var11 == null) {
                           break label664;
                        }

                        var10 = var11;

                        label650:
                        try {
                           var5 = var11.delete(var1, var2, var3);
                           break label664;
                        } catch (Throwable var101) {
                           var108 = var101;
                           boolean var109 = false;
                           break label650;
                        }
                     }

                     Throwable var103 = var108;
                     boolean var75 = false /* VF: Semaphore variable */;

                     try {
                        var75 = true;
                        if (!al.a(var103)) {
                           var103.printStackTrace();
                           var75 = false;
                        } else {
                           var75 = false;
                        }
                     } finally {
                        if (var75) {
                           if (var4 != null) {
                           }

                           label627: {
                              try {
                                 if (!a) {
                                    break label627;
                                 }
                              } catch (Throwable var96) {
                                 var108 = var96;
                                 boolean var110 = false;
                                 break label657;
                              }

                              if (var10 != null) {
                                 try {
                                    var10.close();
                                 } catch (Throwable var95) {
                                    var108 = var95;
                                    boolean var111 = false;
                                    break label657;
                                 }
                              }
                           }

                           try {
                              ;
                           } catch (Throwable var94) {
                              var108 = var94;
                              boolean var112 = false;
                              break label657;
                           }
                        }
                     }

                     if (var4 != null) {
                     }

                     boolean var9;
                     try {
                        var9 = a;
                     } catch (Throwable var99) {
                        var108 = var99;
                        boolean var113 = false;
                        break label657;
                     }

                     var6 = var8;
                     if (!var9) {
                        break label659;
                     }

                     var6 = var8;
                     if (var10 == null) {
                        break label659;
                     }

                     var5 = var7;
                     break label663;
                  }

                  if (var4 != null) {
                  }

                  var6 = var5;

                  try {
                     if (!a) {
                        break label659;
                     }
                  } catch (Throwable var98) {
                     var108 = var98;
                     boolean var114 = false;
                     break label657;
                  }

                  var6 = var5;
                  if (var11 == null) {
                     break label659;
                  }

                  var10 = var11;
               }

               label631:
               try {
                  var10.close();
                  break label658;
               } catch (Throwable var97) {
                  var108 = var97;
                  boolean var115 = false;
                  break label631;
               }
            }

            Throwable var104 = var108;
            // $VF: monitorexit
            throw var104;
         }

         var6 = var5;
      }

      // $VF: monitorexit
      return var6;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Cursor a(boolean var1, String var2, String[] var3, String var4, String[] var5, String var6, String var7, String var8, String var9, v var10) {
      synchronized (this){} // $VF: monitorenter 
      Object var11 = null;

      label138: {
         Throwable var10000;
         label139: {
            SQLiteDatabase var12;
            try {
               var12 = c.getWritableDatabase();
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var10001 = false;
               break label139;
            }

            var31 = (Cursor)var11;
            if (var12 == null) {
               break label138;
            }

            label129:
            try {
               var31 = var12.query(var1, var2, var3, var4, var5, var6, var7, var8, var9);
               break label138;
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var32 = false;
               break label129;
            }
         }

         Throwable var30 = var10000;
         var31 = (Cursor)var11;

         try {
            if (al.a(var30)) {
               break label138;
            }

            var30.printStackTrace();
         } finally {
            ;
         }

         var31 = (Cursor)var11;
      }

      // $VF: monitorexit
      return var31;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static w a() {
      Class<w> var0 = w.class;
      synchronized (var0){} // $VF: monitorenter 

      w var1;
      try {
         var1 = b;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static w a(Context var0, List<o> var1) {
      Class<w> var2 = w.class;
      synchronized (var2){} // $VF: monitorenter 

      try {
         if (b == null) {
            w var3 = new w(var0, var1);
            b = var3;
         }

         var6 = b;
      } finally {
         // $VF: monitorexit
      }

      return var6;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static y a(Cursor var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            y var1 = new y();
            var1.a = var0.getLong(var0.getColumnIndex("_id"));
            var1.b = var0.getInt(var0.getColumnIndex("_tp"));
            var1.c = var0.getString(var0.getColumnIndex("_pc"));
            var1.d = var0.getString(var0.getColumnIndex("_th"));
            var1.e = var0.getLong(var0.getColumnIndex("_tm"));
            var1.g = var0.getBlob(var0.getColumnIndex("_dt"));
            return var1;
         } catch (Throwable var3) {
            if (!al.a(var3)) {
               var3.printStackTrace();
            }

            return null;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean a(int var1, String var2, v var3) {
      synchronized (this){} // $VF: monitorenter 
      Object var9 = null;
      boolean var6 = false;
      boolean var5 = false;

      SQLiteDatabase var8;
      try {
         var8 = c.getWritableDatabase();
      } finally {
         ;
      }

      label1311: {
         boolean var4;
         label1310: {
            Throwable var232;
            label1320: {
               var4 = var5;
               if (var8 != null) {
                  label1317: {
                     label1305: {
                        label1304: {
                           try {
                              if (ap.b(var2)) {
                                 var2 = "_id = ".concat(String.valueOf(var1));
                                 break label1304;
                              }
                           } catch (Throwable var220) {
                              var232 = var220;
                              boolean var10001 = false;
                              break label1305;
                           }

                           try {
                              StringBuilder var7 = new StringBuilder("_id = ");
                              var7.append(var1);
                              var7.append(" and _tp = \"");
                              var7.append(var2);
                              var7.append("\"");
                              var2 = var7.toString();
                           } catch (Throwable var219) {
                              var232 = var219;
                              boolean var233 = false;
                              break label1305;
                           }
                        }

                        label1296:
                        try {
                           var1 = var8.delete("t_pf", var2, null);
                           al.c("[Database] deleted %s data %d", "t_pf", var1);
                           break label1317;
                        } catch (Throwable var218) {
                           var232 = var218;
                           boolean var234 = false;
                           break label1296;
                        }
                     }

                     Throwable var228 = var232;
                     SQLiteDatabase var223 = var8;
                     boolean var150 = false /* VF: Semaphore variable */;

                     try {
                        var150 = true;
                        if (!al.a(var228)) {
                           var228.printStackTrace();
                           var150 = false;
                        } else {
                           var150 = false;
                        }
                     } finally {
                        if (var150) {
                           if (var3 != null) {
                              try {
                                 Boolean var225 = Boolean.FALSE;
                              } catch (Throwable var211) {
                                 var232 = var211;
                                 boolean var235 = false;
                                 break label1320;
                              }
                           }

                           label1261: {
                              try {
                                 if (!a) {
                                    break label1261;
                                 }
                              } catch (Throwable var210) {
                                 var232 = var210;
                                 boolean var236 = false;
                                 break label1320;
                              }

                              if (var8 != null) {
                                 try {
                                    var223.close();
                                 } catch (Throwable var209) {
                                    var232 = var209;
                                    boolean var237 = false;
                                    break label1320;
                                 }
                              }
                           }

                           try {
                              ;
                           } catch (Throwable var208) {
                              var232 = var208;
                              boolean var238 = false;
                              break label1320;
                           }
                        }
                     }

                     if (var3 != null) {
                        try {
                           Boolean var226 = Boolean.FALSE;
                        } catch (Throwable var214) {
                           var232 = var214;
                           boolean var239 = false;
                           break label1320;
                        }
                     }

                     var5 = var6;

                     try {
                        if (!a) {
                           break label1311;
                        }
                     } catch (Throwable var213) {
                        var232 = var213;
                        boolean var240 = false;
                        break label1320;
                     }

                     var5 = var6;
                     if (var8 == null) {
                        break label1311;
                     }

                     try {
                        var223.close();
                     } catch (Throwable var212) {
                        var232 = var212;
                        boolean var241 = false;
                        break label1320;
                     }

                     var5 = var6;
                     break label1311;
                  }

                  var4 = var5;
                  if (var1 > 0) {
                     var4 = true;
                  }
               }

               if (var3 != null) {
               }

               var5 = var4;

               try {
                  if (!a) {
                     break label1311;
                  }
               } catch (Throwable var217) {
                  var232 = var217;
                  boolean var242 = false;
                  break label1320;
               }

               var5 = var4;
               if (var8 == null) {
                  break label1311;
               }

               label1284:
               try {
                  var8.close();
                  break label1310;
               } catch (Throwable var216) {
                  var232 = var216;
                  boolean var243 = false;
                  break label1284;
               }
            }

            Throwable var224 = var232;
            // $VF: monitorexit
            throw var224;
         }

         var5 = var4;
      }

      // $VF: monitorexit
      return var5;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean a(int var1, String var2, byte[] var3, v var4) {
      boolean var6;
      try {
         y var7 = new y();
         var7.a = (long)var1;
         var7.f = var2;
         var7.e = System.currentTimeMillis();
         var7.g = var3;
         var6 = this.b(var7);
      } catch (Throwable var13) {
         Throwable var14 = var13;

         try {
            if (!al.a(var14)) {
               var14.printStackTrace();
            }
         } finally {
            if (var4 != null) {
               Boolean var15 = Boolean.FALSE;
            }
         }

         return false;
      }

      boolean var5 = var6;
      if (var4 != null) {
         var5 = var6;
      }

      return var5;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static y b(Cursor var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            y var1 = new y();
            var1.a = var0.getLong(var0.getColumnIndex("_id"));
            var1.e = var0.getLong(var0.getColumnIndex("_tm"));
            var1.f = var0.getString(var0.getColumnIndex("_tp"));
            var1.g = var0.getBlob(var0.getColumnIndex("_dt"));
            return var1;
         } catch (Throwable var3) {
            if (!al.a(var3)) {
               var3.printStackTrace();
            }

            return null;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean b(y var1) {
      synchronized (this){} // $VF: monitorenter 
      SQLiteDatabase var4 = null;

      Throwable var291;
      label1527: {
         label1528: {
            SQLiteDatabase var5;
            try {
               var5 = c.getWritableDatabase();
            } catch (Throwable var288) {
               var291 = var288;
               boolean var10001 = false;
               break label1528;
            }

            if (var5 != null) {
               var4 = var5;

               ContentValues var6;
               try {
                  var6 = d(var1);
               } catch (Throwable var287) {
                  var291 = var287;
                  boolean var292 = false;
                  break label1528;
               }

               if (var6 != null) {
                  var4 = var5;

                  long var2;
                  try {
                     var2 = var5.replace("t_pf", "_id", var6);
                  } catch (Throwable var286) {
                     var291 = var286;
                     boolean var295 = false;
                     break label1528;
                  }

                  if (var2 < 0L) {
                     label1489: {
                        try {
                           if (!a) {
                              break label1489;
                           }
                        } catch (Throwable var281) {
                           var291 = var281;
                           boolean var303 = false;
                           break label1527;
                        }

                        if (var5 != null) {
                           try {
                              var5.close();
                           } catch (Throwable var280) {
                              var291 = var280;
                              boolean var304 = false;
                              break label1527;
                           }
                        }
                     }

                     // $VF: monitorexit
                     return false;
                  }

                  var4 = var5;

                  try {
                     al.c("[Database] insert %s success.", "t_pf");
                  } catch (Throwable var285) {
                     var291 = var285;
                     boolean var296 = false;
                     break label1528;
                  }

                  var4 = var5;

                  try {
                     var1.a = var2;
                  } catch (Throwable var284) {
                     var291 = var284;
                     boolean var297 = false;
                     break label1528;
                  }

                  label1481: {
                     try {
                        if (!a) {
                           break label1481;
                        }
                     } catch (Throwable var279) {
                        var291 = var279;
                        boolean var301 = false;
                        break label1527;
                     }

                     if (var5 != null) {
                        try {
                           var5.close();
                        } catch (Throwable var278) {
                           var291 = var278;
                           boolean var302 = false;
                           break label1527;
                        }
                     }
                  }

                  // $VF: monitorexit
                  return true;
               }
            }

            label1497: {
               try {
                  if (!a) {
                     break label1497;
                  }
               } catch (Throwable var283) {
                  var291 = var283;
                  boolean var293 = false;
                  break label1527;
               }

               if (var5 != null) {
                  try {
                     var5.close();
                  } catch (Throwable var282) {
                     var291 = var282;
                     boolean var294 = false;
                     break label1527;
                  }
               }
            }

            // $VF: monitorexit
            return false;
         }

         Throwable var289 = var291;

         try {
            if (!al.a(var289)) {
               var289.printStackTrace();
            }
         } finally {
            label1468: {
               try {
                  if (!a) {
                     break label1468;
                  }
               } catch (Throwable var276) {
                  var291 = var276;
                  boolean var298 = false;
                  break label1527;
               }

               if (var4 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var275) {
                     var291 = var275;
                     boolean var299 = false;
                     break label1527;
                  }
               }
            }

            try {
               ;
            } catch (Throwable var274) {
               var291 = var274;
               boolean var300 = false;
               break label1527;
            }
         }

         // $VF: monitorexit
         return false;
      }

      Throwable var290 = var291;
      // $VF: monitorexit
      throw var290;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static ContentValues c(y var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            ContentValues var1 = new ContentValues();
            if (var0.a > 0L) {
               var1.put("_id", var0.a);
            }

            var1.put("_tp", var0.b);
            var1.put("_pc", var0.c);
            var1.put("_th", var0.d);
            var1.put("_tm", var0.e);
            if (var0.g != null) {
               var1.put("_dt", var0.g);
            }

            return var1;
         } catch (Throwable var3) {
            if (!al.a(var3)) {
               var3.printStackTrace();
            }

            return null;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private List<y> c(int var1) {
      synchronized (this){} // $VF: monitorenter 
      boolean var540 = false /* VF: Semaphore variable */;

      label2718: {
         Throwable var574;
         label2704: {
            SQLiteDatabase var3;
            label2711: {
               Cursor var4;
               Throwable var565;
               label2712: {
                  try {
                     var540 = true;
                     var3 = c.getWritableDatabase();
                     var540 = false;
                  } finally {
                     if (var540) {
                        var3 = null;
                        var4 = null;
                        break label2712;
                     }
                  }

                  if (var3 == null) {
                     try {
                        if (!a) {
                           break label2718;
                        }
                     } catch (Throwable var553) {
                        var574 = var553;
                        boolean var591 = false;
                        break label2704;
                     }

                     if (var3 == null) {
                        break label2718;
                     }
                     break label2711;
                  }

                  String var7;
                  try {
                     var7 = "_id = ".concat(String.valueOf(var1));
                     var4 = var3.query("t_pf", null, var7, null, null, null, null);
                  } finally {
                     ;
                  }

                  if (var4 == null) {
                     if (var4 != null) {
                        try {
                           var4.close();
                        } catch (Throwable var548) {
                           var574 = var548;
                           boolean var588 = false;
                           break label2704;
                        }
                     }

                     label2635: {
                        try {
                           if (!a) {
                              break label2635;
                           }
                        } catch (Throwable var547) {
                           var574 = var547;
                           boolean var589 = false;
                           break label2704;
                        }

                        if (var3 != null) {
                           try {
                              var3.close();
                           } catch (Throwable var546) {
                              var574 = var546;
                              boolean var590 = false;
                              break label2704;
                           }
                        }
                     }

                     // $VF: monitorexit
                     return null;
                  }

                  label2713: {
                     ArrayList var6;
                     try {
                        var5 = new StringBuilder();
                        var6 = new ArrayList();
                     } catch (Throwable var560) {
                        var574 = var560;
                        boolean var10001 = false;
                        break label2713;
                     }

                     while (true) {
                        y var8;
                        try {
                           if (!var4.moveToNext()) {
                              break;
                           }

                           var8 = b(var4);
                        } catch (Throwable var562) {
                           var574 = var562;
                           boolean var575 = false;
                           break label2713;
                        }

                        if (var8 != null) {
                           try {
                              var6.add(var8);
                           } catch (Throwable var559) {
                              var574 = var559;
                              boolean var577 = false;
                              break label2713;
                           }
                        } else {
                           boolean var401 = false /* VF: Semaphore variable */;

                           try {
                              var401 = true;
                              String var566 = var4.getString(var4.getColumnIndex("_tp"));
                              var5.append(" or _tp = ");
                              var5.append(var566);
                              var401 = false;
                           } finally {
                              if (var401) {
                                 try {
                                    al.d("[Database] unknown id.");
                                    continue;
                                 } catch (Throwable var558) {
                                    var574 = var558;
                                    boolean var576 = false;
                                    break label2713;
                                 }
                              }
                           }
                        }
                     }

                     try {
                        if (var5.length() > 0) {
                           var5.append(" and _id = ");
                           var5.append(var1);
                           al.d("[Database] deleted %s illegal data %d.", "t_pf", var3.delete("t_pf", var7.substring(4), null));
                        }
                     } catch (Throwable var557) {
                        var574 = var557;
                        boolean var578 = false;
                        break label2713;
                     }

                     if (var4 != null) {
                        try {
                           var4.close();
                        } catch (Throwable var551) {
                           var574 = var551;
                           boolean var585 = false;
                           break label2704;
                        }
                     }

                     label2647: {
                        try {
                           if (!a) {
                              break label2647;
                           }
                        } catch (Throwable var550) {
                           var574 = var550;
                           boolean var586 = false;
                           break label2704;
                        }

                        if (var3 != null) {
                           try {
                              var3.close();
                           } catch (Throwable var549) {
                              var574 = var549;
                              boolean var587 = false;
                              break label2704;
                           }
                        }
                     }

                     // $VF: monitorexit
                     return var6;
                  }

                  var565 = var574;
               }

               boolean var262 = false /* VF: Semaphore variable */;

               try {
                  var262 = true;
                  if (!al.a(var565)) {
                     var565.printStackTrace();
                     var262 = false;
                  } else {
                     var262 = false;
                  }
               } finally {
                  if (var262) {
                     if (var4 != null) {
                        try {
                           var4.close();
                        } catch (Throwable var545) {
                           var574 = var545;
                           boolean var579 = false;
                           break label2704;
                        }
                     }

                     label2623: {
                        try {
                           if (!a) {
                              break label2623;
                           }
                        } catch (Throwable var544) {
                           var574 = var544;
                           boolean var580 = false;
                           break label2704;
                        }

                        if (var3 != null) {
                           try {
                              var3.close();
                           } catch (Throwable var543) {
                              var574 = var543;
                              boolean var581 = false;
                              break label2704;
                           }
                        }
                     }

                     try {
                        ;
                     } catch (Throwable var542) {
                        var574 = var542;
                        boolean var582 = false;
                        break label2704;
                     }
                  }
               }

               if (var4 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var555) {
                     var574 = var555;
                     boolean var583 = false;
                     break label2704;
                  }
               }

               boolean var2;
               try {
                  var2 = a;
               } catch (Throwable var554) {
                  var574 = var554;
                  boolean var584 = false;
                  break label2704;
               }

               if (!var2 || var3 == null) {
                  break label2718;
               }
            }

            label2660:
            try {
               var3.close();
               break label2718;
            } catch (Throwable var552) {
               var574 = var552;
               boolean var592 = false;
               break label2660;
            }
         }

         Throwable var564 = var574;
         // $VF: monitorexit
         throw var564;
      }

      // $VF: monitorexit
      return null;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static ContentValues d(y var0) {
      if (var0 != null && !ap.b(var0.f)) {
         label42:
         try {
            ContentValues var1 = new ContentValues();
            if (var0.a > 0L) {
               var1.put("_id", var0.a);
            }

            var1.put("_tp", var0.f);
            var1.put("_tm", var0.e);
            if (var0.g != null) {
               var1.put("_dt", var0.g);
            }

            return var1;
         } catch (Throwable var3) {
            if (!al.a(var3)) {
               var3.printStackTrace();
            }
            break label42;
         }
      }

      return null;
   }

   public final int a(String var1, String var2) {
      return this.a(var1, var2, null, null);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final long a(String var1, ContentValues var2, v var3) {
      synchronized (this){} // $VF: monitorenter 
      long var7 = -1L;
      SQLiteDatabase var11 = null;

      long var9;
      label914: {
         long var5;
         label913: {
            Throwable var151;
            label912: {
               label918: {
                  SQLiteDatabase var12;
                  label919: {
                     label920: {
                        try {
                           var12 = c.getWritableDatabase();
                        } catch (Throwable var145) {
                           var151 = var145;
                           boolean var10001 = false;
                           break label920;
                        }

                        var5 = var7;
                        if (var12 == null) {
                           break label919;
                        }

                        var5 = var7;
                        if (var2 == null) {
                           break label919;
                        }

                        var11 = var12;

                        try {
                           var5 = var12.replace(var1, "_id", var2);
                        } catch (Throwable var144) {
                           var151 = var144;
                           boolean var152 = false;
                           break label920;
                        }

                        if (var5 >= 0L) {
                           var11 = var12;

                           label897:
                           try {
                              al.c("[Database] insert %s success.", var1);
                           } catch (Throwable var142) {
                              var151 = var142;
                              boolean var153 = false;
                              break label897;
                           }
                        } else {
                           var11 = var12;

                           label900:
                           try {
                              al.d("[Database] replace %s error.", var1);
                           } catch (Throwable var143) {
                              var151 = var143;
                              boolean var154 = false;
                              break label900;
                           }
                        }
                        break label919;
                     }

                     Throwable var146 = var151;
                     boolean var90 = false /* VF: Semaphore variable */;

                     try {
                        var90 = true;
                        if (!al.a(var146)) {
                           var146.printStackTrace();
                           var90 = false;
                        } else {
                           var90 = false;
                        }
                     } finally {
                        if (var90) {
                           if (var3 != null) {
                           }

                           label872: {
                              try {
                                 if (!a) {
                                    break label872;
                                 }
                              } catch (Throwable var137) {
                                 var151 = var137;
                                 boolean var155 = false;
                                 break label912;
                              }

                              if (var11 != null) {
                                 try {
                                    var11.close();
                                 } catch (Throwable var136) {
                                    var151 = var136;
                                    boolean var156 = false;
                                    break label912;
                                 }
                              }
                           }

                           try {
                              ;
                           } catch (Throwable var135) {
                              var151 = var135;
                              boolean var157 = false;
                              break label912;
                           }
                        }
                     }

                     if (var3 != null) {
                     }

                     boolean var4;
                     try {
                        var4 = a;
                     } catch (Throwable var140) {
                        var151 = var140;
                        boolean var158 = false;
                        break label912;
                     }

                     var9 = var7;
                     if (!var4) {
                        break label914;
                     }

                     var9 = var7;
                     if (var11 == null) {
                        break label914;
                     }

                     var5 = var7;
                     break label918;
                  }

                  if (var3 != null) {
                  }

                  var9 = var5;

                  try {
                     if (!a) {
                        break label914;
                     }
                  } catch (Throwable var139) {
                     var151 = var139;
                     boolean var159 = false;
                     break label912;
                  }

                  var9 = var5;
                  if (var12 == null) {
                     break label914;
                  }

                  var11 = var12;
               }

               label876:
               try {
                  var11.close();
                  break label913;
               } catch (Throwable var138) {
                  var151 = var138;
                  boolean var160 = false;
                  break label876;
               }
            }

            Throwable var147 = var151;
            // $VF: monitorexit
            throw var147;
         }

         var9 = var5;
      }

      // $VF: monitorexit
      return var9;
   }

   public final Cursor a(String var1, String[] var2, String var3) {
      return this.a(var1, var2, var3, null, null);
   }

   public final Cursor a(String var1, String[] var2, String var3, String var4, String var5) {
      return this.a(false, var1, var2, var3, null, null, null, var4, var5, null);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final List<y> a(int var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label2534: {
         SQLiteDatabase var6;
         try {
            var6 = c.getWritableDatabase();
         } catch (Throwable var505) {
            var10000 = var505;
            boolean var10001 = false;
            break label2534;
         }

         if (var6 != null) {
            Throwable var5;
            Cursor var514;
            label2527: {
               label2516: {
                  label2515: {
                     String var4;
                     if (var1 >= 0) {
                        try {
                           var4 = "_tp = ".concat(String.valueOf(var1));
                        } catch (Throwable var513) {
                           var10000 = var513;
                           boolean var522 = false;
                           break label2515;
                        }
                     } else {
                        var4 = null;
                     }

                     label2511:
                     try {
                        var514 = var6.query("t_lr", null, var4, null, null, null, null);
                        break label2516;
                     } catch (Throwable var512) {
                        var10000 = var512;
                        boolean var523 = false;
                        break label2511;
                     }
                  }

                  var5 = var10000;
                  var514 = null;
                  break label2527;
               }

               if (var514 == null) {
                  if (var514 != null) {
                     try {
                        var514.close();
                     } catch (Throwable var500) {
                        var10000 = var500;
                        boolean var536 = false;
                        break label2534;
                     }
                  }

                  label2460: {
                     try {
                        if (!a) {
                           break label2460;
                        }
                     } catch (Throwable var499) {
                        var10000 = var499;
                        boolean var537 = false;
                        break label2534;
                     }

                     if (var6 != null) {
                        try {
                           var6.close();
                        } catch (Throwable var498) {
                           var10000 = var498;
                           boolean var538 = false;
                           break label2534;
                        }
                     }
                  }

                  // $VF: monitorexit
                  return null;
               }

               label2529: {
                  StringBuilder var7;
                  try {
                     var7 = new StringBuilder();
                     var516 = new ArrayList();
                  } catch (Throwable var509) {
                     var10000 = var509;
                     boolean var524 = false;
                     break label2529;
                  }

                  while (true) {
                     y var8;
                     try {
                        if (!var514.moveToNext()) {
                           break;
                        }

                        var8 = a(var514);
                     } catch (Throwable var511) {
                        var10000 = var511;
                        boolean var525 = false;
                        break label2529;
                     }

                     if (var8 != null) {
                        try {
                           var516.add(var8);
                        } catch (Throwable var508) {
                           var10000 = var508;
                           boolean var527 = false;
                           break label2529;
                        }
                     } else {
                        boolean var313 = false /* VF: Semaphore variable */;

                        try {
                           var313 = true;
                           long var2 = var514.getLong(var514.getColumnIndex("_id"));
                           var7.append(" or _id = ");
                           var7.append(var2);
                           var313 = false;
                        } finally {
                           if (var313) {
                              try {
                                 al.d("[Database] unknown id.");
                                 continue;
                              } catch (Throwable var507) {
                                 var10000 = var507;
                                 boolean var526 = false;
                                 break label2529;
                              }
                           }
                        }
                     }
                  }

                  try {
                     String var517 = var7.toString();
                     if (var517.length() > 0) {
                        al.d("[Database] deleted %s illegal data %d", "t_lr", var6.delete("t_lr", var517.substring(4), null));
                     }
                  } catch (Throwable var506) {
                     var10000 = var506;
                     boolean var528 = false;
                     break label2529;
                  }

                  if (var514 != null) {
                     try {
                        var514.close();
                     } catch (Throwable var503) {
                        var10000 = var503;
                        boolean var533 = false;
                        break label2534;
                     }
                  }

                  label2472: {
                     try {
                        if (!a) {
                           break label2472;
                        }
                     } catch (Throwable var502) {
                        var10000 = var502;
                        boolean var534 = false;
                        break label2534;
                     }

                     if (var6 != null) {
                        try {
                           var6.close();
                        } catch (Throwable var501) {
                           var10000 = var501;
                           boolean var535 = false;
                           break label2534;
                        }
                     }
                  }

                  // $VF: monitorexit
                  return var516;
               }

               var5 = var10000;
            }

            try {
               if (!al.a(var5)) {
                  var5.printStackTrace();
               }
            } finally {
               if (var514 != null) {
                  try {
                     var514.close();
                  } catch (Throwable var497) {
                     var10000 = var497;
                     boolean var529 = false;
                     break label2534;
                  }
               }

               label2448: {
                  try {
                     if (!a) {
                        break label2448;
                     }
                  } catch (Throwable var496) {
                     var10000 = var496;
                     boolean var530 = false;
                     break label2534;
                  }

                  if (var6 != null) {
                     try {
                        var6.close();
                     } catch (Throwable var495) {
                        var10000 = var495;
                        boolean var531 = false;
                        break label2534;
                     }
                  }
               }

               try {
                  ;
               } catch (Throwable var494) {
                  var10000 = var494;
                  boolean var532 = false;
                  break label2534;
               }
            }
         }

         // $VF: monitorexit
         return null;
      }

      Throwable var515 = var10000;
      // $VF: monitorexit
      throw var515;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final Map<String, byte[]> a(int var1, v var2) {
      Map var48 = null;
      HashMap var3 = null;

      Throwable var50;
      label324: {
         label317: {
            Throwable var10000;
            label325: {
               try {
                  var4 = this.c(var1);
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var10001 = false;
                  break label325;
               }

               if (var4 == null) {
                  return var48;
               }

               label312:
               try {
                  var48 = new HashMap();
                  break label317;
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var53 = false;
                  break label312;
               }
            }

            var50 = var10000;
            break label324;
         }

         Throwable var52;
         label307: {
            try {
               var51 = var4.iterator();
            } catch (Throwable var45) {
               var52 = var45;
               boolean var54 = false;
               break label307;
            }

            while (true) {
               y var5;
               try {
                  if (!var51.hasNext()) {
                     return var48;
                  }

                  var5 = (y)var51.next();
                  var49 = var5.g;
               } catch (Throwable var44) {
                  var52 = var44;
                  boolean var55 = false;
                  break;
               }

               if (var49 != null) {
                  try {
                     var48.put(var5.f, var49);
                  } catch (Throwable var43) {
                     var52 = var43;
                     boolean var56 = false;
                     break;
                  }
               }
            }
         }

         var50 = var52;
         var3 = var48;
      }

      HashMap var58 = var3;

      try {
         if (al.a(var50)) {
            return var58;
         }

         var50.printStackTrace();
      } finally {
         ;
      }

      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void a(List<y> var1) {
      synchronized (this){} // $VF: monitorenter 
      label956:
      if (var1 != null) {
         Throwable var10000;
         label964: {
            try {
               if (var1.size() == 0) {
                  break label956;
               }
            } catch (Throwable var177) {
               var10000 = var177;
               boolean var10001 = false;
               break label964;
            }

            SQLiteDatabase var3;
            try {
               var3 = c.getWritableDatabase();
            } catch (Throwable var176) {
               var10000 = var176;
               boolean var183 = false;
               break label964;
            }

            label949: {
               if (var3 != null) {
                  StringBuilder var4;
                  try {
                     var4 = new StringBuilder();
                     var178 = var1.iterator();
                  } catch (Throwable var172) {
                     var10000 = var172;
                     boolean var184 = false;
                     break label964;
                  }

                  while (true) {
                     try {
                        if (!var178.hasNext()) {
                           break;
                        }

                        y var2 = (y)var178.next();
                        var4.append(" or _id = ");
                        var4.append(var2.a);
                     } catch (Throwable var175) {
                        var10000 = var175;
                        boolean var185 = false;
                        break label964;
                     }
                  }

                  String var182;
                  try {
                     var182 = var4.toString();
                  } catch (Throwable var171) {
                     var10000 = var171;
                     boolean var186 = false;
                     break label964;
                  }

                  String var179 = var182;

                  try {
                     if (var182.length() > 0) {
                        var179 = var182.substring(4);
                     }
                  } catch (Throwable var174) {
                     var10000 = var174;
                     boolean var187 = false;
                     break label964;
                  }

                  try {
                     var4.setLength(0);
                  } catch (Throwable var170) {
                     var10000 = var170;
                     boolean var188 = false;
                     break label964;
                  }

                  try {
                     al.c("[Database] deleted %s data %d", "t_lr", var3.delete("t_lr", var179, null));
                  } catch (Throwable var169) {
                     Throwable var180 = var169;

                     try {
                        if (!al.a(var180)) {
                           var180.printStackTrace();
                        }
                     } finally {
                        try {
                           if (a) {
                              var3.close();
                           }
                        } catch (Throwable var167) {
                           var10000 = var167;
                           boolean var189 = false;
                           break label964;
                        }

                        try {
                           ;
                        } catch (Throwable var166) {
                           var10000 = var166;
                           boolean var190 = false;
                           break label964;
                        }
                     }

                     // $VF: monitorexit
                     return;
                  }

                  try {
                     if (a) {
                        var3.close();
                        break label949;
                     }
                  } catch (Throwable var173) {
                     var10000 = var173;
                     boolean var191 = false;
                     break label964;
                  }
               }

               // $VF: monitorexit
               return;
            }

            // $VF: monitorexit
            return;
         }

         Throwable var181 = var10000;
         // $VF: monitorexit
         throw var181;
      }

      // $VF: monitorexit
   }

   public final boolean a(int var1, String var2, byte[] var3, boolean var4) {
      if (!var4) {
         w.a var5 = new w.a(this);
         var5.a(var1, var2, var3);
         ak.a().a(var5);
         return true;
      } else {
         return this.a(var1, var2, var3, null);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final boolean a(y var1) {
      synchronized (this){} // $VF: monitorenter 
      SQLiteDatabase var4 = null;

      Throwable var291;
      label1527: {
         label1528: {
            SQLiteDatabase var5;
            try {
               var5 = c.getWritableDatabase();
            } catch (Throwable var288) {
               var291 = var288;
               boolean var10001 = false;
               break label1528;
            }

            if (var5 != null) {
               var4 = var5;

               ContentValues var6;
               try {
                  var6 = c(var1);
               } catch (Throwable var287) {
                  var291 = var287;
                  boolean var292 = false;
                  break label1528;
               }

               if (var6 != null) {
                  var4 = var5;

                  long var2;
                  try {
                     var2 = var5.replace("t_lr", "_id", var6);
                  } catch (Throwable var286) {
                     var291 = var286;
                     boolean var295 = false;
                     break label1528;
                  }

                  if (var2 < 0L) {
                     label1489: {
                        try {
                           if (!a) {
                              break label1489;
                           }
                        } catch (Throwable var281) {
                           var291 = var281;
                           boolean var303 = false;
                           break label1527;
                        }

                        if (var5 != null) {
                           try {
                              var5.close();
                           } catch (Throwable var280) {
                              var291 = var280;
                              boolean var304 = false;
                              break label1527;
                           }
                        }
                     }

                     // $VF: monitorexit
                     return false;
                  }

                  var4 = var5;

                  try {
                     al.c("[Database] insert %s success.", "t_lr");
                  } catch (Throwable var285) {
                     var291 = var285;
                     boolean var296 = false;
                     break label1528;
                  }

                  var4 = var5;

                  try {
                     var1.a = var2;
                  } catch (Throwable var284) {
                     var291 = var284;
                     boolean var297 = false;
                     break label1528;
                  }

                  label1481: {
                     try {
                        if (!a) {
                           break label1481;
                        }
                     } catch (Throwable var279) {
                        var291 = var279;
                        boolean var301 = false;
                        break label1527;
                     }

                     if (var5 != null) {
                        try {
                           var5.close();
                        } catch (Throwable var278) {
                           var291 = var278;
                           boolean var302 = false;
                           break label1527;
                        }
                     }
                  }

                  // $VF: monitorexit
                  return true;
               }
            }

            label1497: {
               try {
                  if (!a) {
                     break label1497;
                  }
               } catch (Throwable var283) {
                  var291 = var283;
                  boolean var293 = false;
                  break label1527;
               }

               if (var5 != null) {
                  try {
                     var5.close();
                  } catch (Throwable var282) {
                     var291 = var282;
                     boolean var294 = false;
                     break label1527;
                  }
               }
            }

            // $VF: monitorexit
            return false;
         }

         Throwable var289 = var291;

         try {
            if (!al.a(var289)) {
               var289.printStackTrace();
            }
         } finally {
            label1468: {
               try {
                  if (!a) {
                     break label1468;
                  }
               } catch (Throwable var276) {
                  var291 = var276;
                  boolean var298 = false;
                  break label1527;
               }

               if (var4 != null) {
                  try {
                     var4.close();
                  } catch (Throwable var275) {
                     var291 = var275;
                     boolean var299 = false;
                     break label1527;
                  }
               }
            }

            try {
               ;
            } catch (Throwable var274) {
               var291 = var274;
               boolean var300 = false;
               break label1527;
            }
         }

         // $VF: monitorexit
         return false;
      }

      Throwable var290 = var291;
      // $VF: monitorexit
      throw var290;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void b(int var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label754: {
         SQLiteDatabase var3;
         try {
            var3 = c.getWritableDatabase();
         } catch (Throwable var124) {
            var10000 = var124;
            boolean var10001 = false;
            break label754;
         }

         label733:
         if (var3 != null) {
            label751: {
               label740: {
                  String var2;
                  if (var1 >= 0) {
                     try {
                        var2 = "_tp = ".concat(String.valueOf(var1));
                     } catch (Throwable var127) {
                        var10000 = var127;
                        boolean var131 = false;
                        break label740;
                     }
                  } else {
                     var2 = null;
                  }

                  label736:
                  try {
                     al.c("[Database] deleted %s data %d", "t_lr", var3.delete("t_lr", var2, null));
                     break label751;
                  } catch (Throwable var126) {
                     var10000 = var126;
                     boolean var132 = false;
                     break label736;
                  }
               }

               Throwable var128 = var10000;

               try {
                  if (!al.a(var128)) {
                     var128.printStackTrace();
                  }
               } finally {
                  label716: {
                     try {
                        if (!a) {
                           break label716;
                        }
                     } catch (Throwable var121) {
                        var10000 = var121;
                        boolean var133 = false;
                        break label754;
                     }

                     if (var3 != null) {
                        try {
                           var3.close();
                        } catch (Throwable var120) {
                           var10000 = var120;
                           boolean var134 = false;
                           break label754;
                        }
                     }
                  }

                  try {
                     ;
                  } catch (Throwable var119) {
                     var10000 = var119;
                     boolean var135 = false;
                     break label754;
                  }
               }

               // $VF: monitorexit
               return;
            }

            try {
               if (!a) {
                  break label733;
               }
            } catch (Throwable var125) {
               var10000 = var125;
               boolean var136 = false;
               break label754;
            }

            if (var3 != null) {
               try {
                  var3.close();
               } catch (Throwable var123) {
                  var10000 = var123;
                  boolean var137 = false;
                  break label754;
               }

               // $VF: monitorexit
               return;
            }
         }

         // $VF: monitorexit
         return;
      }

      Throwable var129 = var10000;
      // $VF: monitorexit
      throw var129;
   }

   final class a extends Thread {
      final w a;
      private int b;
      private v c;
      private String d;
      private ContentValues e;
      private boolean f;
      private String[] g;
      private String h;
      private String[] i;
      private String j;
      private String k;
      private String l;
      private String m;
      private String n;
      private String[] o;
      private int p;
      private String q;
      private byte[] r;

      public a(w var1) {
         this.a = var1;
         this.b = 4;
         this.c = null;
      }

      public final void a(int var1, String var2, byte[] var3) {
         this.p = var1;
         this.q = var2;
         this.r = var3;
      }

      @Override
      public final void run() {
         switch (this.b) {
            case 1:
               this.a.a(this.d, this.e, this.c);
               break;
            case 2:
               this.a.a(this.d, this.n, this.o, this.c);
               return;
            case 3:
               Cursor var1 = this.a.a(this.f, this.d, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.c);
               if (var1 != null) {
                  var1.close();
                  return;
               }
               break;
            case 4:
               this.a.a(this.p, this.q, this.r, this.c);
               return;
            case 5:
               this.a.a(this.p, this.c);
               return;
            case 6:
               this.a.a(this.p, this.q, this.c);
         }
      }
   }
}
