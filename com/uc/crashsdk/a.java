package com.uc.crashsdk;

import android.content.pm.PackageInfo;
import android.util.Log;
import android.util.SparseArray;
import com.uc.crashsdk.export.LogType;
import java.io.File;
import java.io.OutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;

public class a {
   private static final HashMap<String, Object[]> A = new HashMap<>();
   private static final List<String> B = new ArrayList<>();
   private static int C = 0;
   private static int D = 0;
   private static int E = 0;
   private static Runnable F = new com.uc.crashsdk.a.e(201);
   private static boolean G = false;
   private static boolean H = false;
   private static boolean I = false;
   public static String a;
   public static String b;
   static boolean c = false;
   static final boolean d = true;
   private static final Map<String, String> e = new HashMap<>();
   private static final List<String> f = new ArrayList<>();
   private static String g = "";
   private static String h = null;
   private static int i = -1;
   private static long j = 0L;
   private static final HashMap<String, Object[]> k = new HashMap<>();
   private static final List<String> l = new ArrayList<>();
   private static int m = 0;
   private static int n = 0;
   private static int o = 0;
   private static int p = 0;
   private static final HashMap<String, Object[]> q = new HashMap<>();
   private static final List<String> r = new ArrayList<>();
   private static int s = 0;
   private static int t = 0;
   private static int u = 0;
   private static int v = 0;
   private static int w = 0;
   private static int x = 0;
   private static final SparseArray<Object[]> y = new SparseArray();
   private static final List<Integer> z = new ArrayList<>();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int a(int var0, String var1) {
      String var6 = var1;
      if (com.uc.crashsdk.a.g.a(var1)) {
         var6 = Thread.currentThread().getName();
      }

      int var2;
      label94: {
         byte var3 = 0;
         if (!LogType.isForNative(var0)) {
            var2 = var3;
            if (!LogType.isForANR(var0)) {
               break label94;
            }
         }

         if (com.uc.crashsdk.b.d) {
            SparseArray var13 = y;
            synchronized (var13){} // $VF: monitorenter 
            long var4 = (long)var0;

            try {
               JNIBridge.nativeCmd(4, var4, var6, null);
               // $VF: monitorexit
            } catch (Throwable var12) {
               Throwable var10000 = var12;
               boolean var10001 = false;

               while (true) {
                  Throwable var16 = var10000;

                  try {
                     // $VF: monitorexit
                     throw var16;
                  } catch (Throwable var11) {
                     var10000 = var11;
                     var10001 = false;
                     continue;
                  }
               }
            }

            var3 = LogType.isForNative(var0);
            var2 = var3;
            if (LogType.isForANR(var0)) {
               var2 = var3 | 1048576;
            }
         } else {
            com.uc.crashsdk.a.a.a("crashsdk", "crashsdk so has not loaded!", null);
            var2 = var3;
         }
      }

      int var15 = var2;
      if (LogType.isForJava(var0)) {
         a(var6, Thread.currentThread());
         var15 = var2 | 16;
      }

      return var15;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int a(String var0, int var1, int var2) {
      if (var0 == null || var1 <= 0) {
         return 0;
      } else if (var1 > 1500) {
         com.uc.crashsdk.a.a.a("crashsdk", "createCachedInfo: capacity is too large!", null);
         return 0;
      } else {
         HashMap var7 = A;
         synchronized (var7){} // $VF: monitorenter 

         Throwable var10000;
         label2566: {
            int var3;
            int var6;
            label2556: {
               try {
                  if (var7.containsKey(var0)) {
                     var6 = (Integer)((Object[])var7.get(var0))[1];
                     var3 = LogType.addType(var6, var2);
                     break label2556;
                  }
               } catch (Throwable var470) {
                  var10000 = var470;
                  boolean var10001 = false;
                  break label2566;
               }

               var3 = var2;
               var6 = 0;
            }

            int var4 = var3;

            label2567: {
               try {
                  if (!LogType.isForJava(var3)) {
                     break label2567;
                  }
               } catch (Throwable var469) {
                  var10000 = var469;
                  boolean var480 = false;
                  break label2566;
               }

               var4 = var3;

               try {
                  if (LogType.isForJava(var6)) {
                     break label2567;
                  }

                  var4 = C;
               } catch (Throwable var468) {
                  var10000 = var468;
                  boolean var481 = false;
                  break label2566;
               }

               if (var4 >= 8) {
                  try {
                     var4 = LogType.removeType(var3, 16);
                  } catch (Throwable var467) {
                     var10000 = var467;
                     boolean var482 = false;
                     break label2566;
                  }
               } else {
                  try {
                     C = var4 + 1;
                  } catch (Throwable var466) {
                     var10000 = var466;
                     boolean var483 = false;
                     break label2566;
                  }

                  var4 = var3;
               }
            }

            int var5 = var4;

            label2568: {
               try {
                  if (!LogType.isForNative(var4)) {
                     break label2568;
                  }
               } catch (Throwable var465) {
                  var10000 = var465;
                  boolean var484 = false;
                  break label2566;
               }

               var5 = var4;

               try {
                  if (LogType.isForNative(var6)) {
                     break label2568;
                  }

                  var3 = D;
               } catch (Throwable var464) {
                  var10000 = var464;
                  boolean var485 = false;
                  break label2566;
               }

               if (var3 >= 8) {
                  try {
                     var5 = LogType.removeType(var4, 1);
                  } catch (Throwable var463) {
                     var10000 = var463;
                     boolean var486 = false;
                     break label2566;
                  }
               } else {
                  try {
                     D = var3 + 1;
                  } catch (Throwable var462) {
                     var10000 = var462;
                     boolean var487 = false;
                     break label2566;
                  }

                  var5 = var4;
               }
            }

            var3 = var5;

            label2569: {
               try {
                  if (!LogType.isForANR(var5)) {
                     break label2569;
                  }
               } catch (Throwable var461) {
                  var10000 = var461;
                  boolean var488 = false;
                  break label2566;
               }

               var3 = var5;

               try {
                  if (LogType.isForANR(var6)) {
                     break label2569;
                  }

                  var3 = E;
               } catch (Throwable var460) {
                  var10000 = var460;
                  boolean var489 = false;
                  break label2566;
               }

               if (var3 >= 8) {
                  try {
                     var3 = LogType.removeType(var5, 1048576);
                  } catch (Throwable var459) {
                     var10000 = var459;
                     boolean var490 = false;
                     break label2566;
                  }
               } else {
                  try {
                     E = var3 + 1;
                  } catch (Throwable var458) {
                     var10000 = var458;
                     boolean var491 = false;
                     break label2566;
                  }

                  var3 = var5;
               }
            }

            boolean var477;
            if ((1048849 & var3) == 0) {
               var477 = 0;
            } else {
               if (var6 == 0) {
                  try {
                     B.add(var0);
                  } catch (Throwable var457) {
                     var10000 = var457;
                     boolean var492 = false;
                     break label2566;
                  }
               }

               var477 = 1;
            }

            if (!var477) {
               label2471:
               try {
                  // $VF: monitorexit
                  return var3;
               } catch (Throwable var451) {
                  var10000 = var451;
                  boolean var493 = false;
                  break label2471;
               }
            } else {
               label2570: {
                  var477 = var3;

                  label2489: {
                     try {
                        if (!com.uc.crashsdk.b.d) {
                           break label2489;
                        }
                     } catch (Throwable var456) {
                        var10000 = var456;
                        boolean var494 = false;
                        break label2570;
                     }

                     var477 = var3;
                     if ((var2 & 1048577) != 0) {
                        try {
                           var5 = JNIBridge.nativeCreateCachedInfo(var0, var1, var3);
                        } catch (Throwable var454) {
                           var10000 = var454;
                           boolean var495 = false;
                           break label2570;
                        }

                        var2 = var3;

                        try {
                           if (!LogType.isForNative(var5)) {
                              var2 = LogType.removeType(var3, 1);
                           }
                        } catch (Throwable var455) {
                           var10000 = var455;
                           boolean var496 = false;
                           break label2570;
                        }

                        var477 = var2;

                        try {
                           if (!LogType.isForANR(var5)) {
                              var477 = LogType.removeType(var2, 1048576);
                           }
                        } catch (Throwable var453) {
                           var10000 = var453;
                           boolean var497 = false;
                           break label2570;
                        }
                     }
                  }

                  label2473:
                  try {
                     ArrayList var8 = new ArrayList();
                     var7.put(var0, new Object[]{var1, var477, var8});
                     // $VF: monitorexit
                     return var477;
                  } catch (Throwable var452) {
                     var10000 = var452;
                     boolean var498 = false;
                     break label2473;
                  }
               }
            }
         }

         while (true) {
            Throwable var471 = var10000;

            try {
               // $VF: monitorexit
               throw var471;
            } catch (Throwable var450) {
               var10000 = var450;
               boolean var499 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int a(String var0, int var1, Callable<String> var2, long var3, int var5) {
      if (var0 == null) {
         return 0;
      } else {
         HashMap var14 = q;
         synchronized (var14){} // $VF: monitorenter 

         Throwable var10000;
         label7496: {
            int var6;
            int var10;
            label7489: {
               label7488: {
                  int var7;
                  int var8;
                  try {
                     if (!var14.containsKey(var0)) {
                        break label7488;
                     }

                     var7 = (Integer)((Object[])var14.get(var0))[0];
                     var8 = LogType.addType(var7, var1);
                  } catch (Throwable var1346) {
                     var10000 = var1346;
                     boolean var10001 = false;
                     break label7496;
                  }

                  var10 = var7;
                  var6 = var8;
                  if (var7 == var8) {
                     try {
                        // $VF: monitorexit
                        return var7;
                     } catch (Throwable var1312) {
                        var10000 = var1312;
                        boolean var1371 = false;
                        break label7496;
                     }
                  }
                  break label7489;
               }

               var6 = var1;
               var10 = 0;
            }

            int var1357 = var6;

            label7497: {
               try {
                  if (!LogType.isForJava(var6)) {
                     break label7497;
                  }
               } catch (Throwable var1345) {
                  var10000 = var1345;
                  boolean var1372 = false;
                  break label7496;
               }

               var1357 = var6;

               int var1365;
               try {
                  if (LogType.isForJava(var10)) {
                     break label7497;
                  }

                  var1365 = s;
               } catch (Throwable var1344) {
                  var10000 = var1344;
                  boolean var1373 = false;
                  break label7496;
               }

               label7511: {
                  label7465:
                  if (var1365 < 8) {
                     if (var3 != 0L) {
                        try {
                           var1357 = w;
                        } catch (Throwable var1342) {
                           var10000 = var1342;
                           boolean var1374 = false;
                           break label7496;
                        }

                        if (var1357 >= 6) {
                           break label7465;
                        }

                        try {
                           w = var1357 + 1;
                        } catch (Throwable var1341) {
                           var10000 = var1341;
                           boolean var1375 = false;
                           break label7496;
                        }
                     } else {
                        try {
                           if (var1365 - w >= 6) {
                              break label7465;
                           }
                        } catch (Throwable var1343) {
                           var10000 = var1343;
                           boolean var1376 = false;
                           break label7496;
                        }
                     }

                     try {
                        s = var1365 + 1;
                     } catch (Throwable var1340) {
                        var10000 = var1340;
                        boolean var1377 = false;
                        break label7496;
                     }

                     var1366 = false;
                     break label7511;
                  }

                  var1366 = true;
               }

               var1357 = var6;
               if (var1366) {
                  try {
                     var1357 = LogType.removeType(var6, 16);
                  } catch (Throwable var1339) {
                     var10000 = var1339;
                     boolean var1378 = false;
                     break label7496;
                  }
               }
            }

            boolean var11;
            boolean var12;
            label7446: {
               label7500: {
                  try {
                     if (!LogType.isForNative(var1357) || LogType.isForNative(var10)) {
                        break label7500;
                     }

                     var6 = t;
                  } catch (Throwable var1338) {
                     var10000 = var1338;
                     boolean var1379 = false;
                     break label7496;
                  }

                  boolean var9;
                  boolean var13;
                  int var1367;
                  label7436: {
                     label7512: {
                        if (var6 < 6) {
                           if (var3 != 0L) {
                              try {
                                 var1367 = x;
                              } catch (Throwable var1336) {
                                 var10000 = var1336;
                                 boolean var1382 = false;
                                 break label7496;
                              }

                              if (var1367 < 4) {
                                 try {
                                    x = var1367 + 1;
                                    t = var6 + 1;
                                 } catch (Throwable var1334) {
                                    var10000 = var1334;
                                    boolean var1383 = false;
                                    break label7496;
                                 }

                                 var13 = false;
                                 var1367 = 1;
                                 var9 = true;
                                 break label7436;
                              }
                           } else {
                              label7510: {
                                 try {
                                    if (var6 - x >= 4) {
                                       break label7510;
                                    }
                                 } catch (Throwable var1337) {
                                    var10000 = var1337;
                                    boolean var1380 = false;
                                    break label7496;
                                 }

                                 try {
                                    t = var6 + 1;
                                 } catch (Throwable var1335) {
                                    var10000 = var1335;
                                    boolean var1381 = false;
                                    break label7496;
                                 }

                                 var1352 = false;
                                 var1367 = 1;
                                 break label7512;
                              }
                           }
                        }

                        var1352 = true;
                        var1367 = 0;
                     }

                     var9 = false;
                     var13 = var1352;
                  }

                  var6 = var1357;
                  var12 = (boolean)var1367;
                  var11 = var9;
                  if (var13) {
                     try {
                        var6 = LogType.removeType(var1357, 1);
                     } catch (Throwable var1333) {
                        var10000 = var1333;
                        boolean var1384 = false;
                        break label7496;
                     }

                     var12 = (boolean)var1367;
                     var11 = var9;
                  }
                  break label7446;
               }

               var12 = false;
               var11 = false;
               var6 = var1357;
            }

            var1357 = var6;

            boolean var1369;
            label7411: {
               label7503: {
                  try {
                     if (!LogType.isForANR(var6)) {
                        break label7503;
                     }
                  } catch (Throwable var1332) {
                     var10000 = var1332;
                     boolean var1385 = false;
                     break label7496;
                  }

                  var1357 = var6;

                  try {
                     if (LogType.isForANR(var10)) {
                        break label7503;
                     }

                     var1357 = v;
                  } catch (Throwable var1331) {
                     var10000 = var1331;
                     boolean var1386 = false;
                     break label7496;
                  }

                  if (var1357 < 6) {
                     try {
                        v = var1357 + 1;
                     } catch (Throwable var1330) {
                        var10000 = var1330;
                        boolean var1388 = false;
                        break label7496;
                     }

                     var1369 = true;
                     break label7411;
                  }

                  try {
                     var1357 = LogType.removeType(var6, 1048576);
                  } catch (Throwable var1329) {
                     var10000 = var1329;
                     boolean var1387 = false;
                     break label7496;
                  }
               }

               var1369 = false;
               var6 = var1357;
            }

            var1357 = var6;

            boolean var1370;
            label7391: {
               label7504: {
                  try {
                     if (!LogType.isForUnexp(var6)) {
                        break label7504;
                     }
                  } catch (Throwable var1328) {
                     var10000 = var1328;
                     boolean var1389 = false;
                     break label7496;
                  }

                  var1357 = var6;

                  try {
                     if (LogType.isForUnexp(var10)) {
                        break label7504;
                     }

                     var1357 = u;
                  } catch (Throwable var1327) {
                     var10000 = var1327;
                     boolean var1390 = false;
                     break label7496;
                  }

                  if (var1357 < 6) {
                     try {
                        u = var1357 + 1;
                     } catch (Throwable var1326) {
                        var10000 = var1326;
                        boolean var1392 = false;
                        break label7496;
                     }

                     var1370 = true;
                     break label7391;
                  }

                  try {
                     var1357 = LogType.removeType(var6, 256);
                  } catch (Throwable var1325) {
                     var10000 = var1325;
                     boolean var1391 = false;
                     break label7496;
                  }
               }

               var1370 = false;
               var6 = var1357;
            }

            boolean var1363;
            if ((1048849 & var6) == 0) {
               var1363 = 0;
            } else {
               if (var10 == 0) {
                  try {
                     r.add(var0);
                  } catch (Throwable var1324) {
                     var10000 = var1324;
                     boolean var1393 = false;
                     break label7496;
                  }
               }

               var1363 = 1;
            }

            if (!var1363) {
               label7321:
               try {
                  // $VF: monitorexit
                  return var6;
               } catch (Throwable var1313) {
                  var10000 = var1313;
                  boolean var1394 = false;
                  break label7321;
               }
            } else {
               label7366: {
                  label7365: {
                     label7364: {
                        try {
                           if (!com.uc.crashsdk.b.d) {
                              break label7364;
                           }
                        } catch (Throwable var1323) {
                           var10000 = var1323;
                           boolean var1395 = false;
                           break label7366;
                        }

                        if ((1048833 & var1) != 0) {
                           try {
                              var1363 = JNIBridge.nativeAddCallbackInfo(var0, var1, var3, var5);
                           } catch (Throwable var1319) {
                              var10000 = var1319;
                              boolean var1396 = false;
                              break label7366;
                           }

                           var1 = var6;

                           label7506: {
                              try {
                                 if (LogType.isForNative(var1363)) {
                                    break label7506;
                                 }

                                 var6 = LogType.removeType(var6, 1);
                              } catch (Throwable var1322) {
                                 var10000 = var1322;
                                 boolean var1397 = false;
                                 break label7366;
                              }

                              if (var12) {
                                 try {
                                    t--;
                                 } catch (Throwable var1318) {
                                    var10000 = var1318;
                                    boolean var1398 = false;
                                    break label7366;
                                 }
                              }

                              var1 = var6;
                              if (var11) {
                                 try {
                                    x--;
                                 } catch (Throwable var1317) {
                                    var10000 = var1317;
                                    boolean var1399 = false;
                                    break label7366;
                                 }

                                 var1 = var6;
                              }
                           }

                           var6 = var1;

                           label7349: {
                              try {
                                 if (LogType.isForANR(var1363)) {
                                    break label7349;
                                 }

                                 var1 = LogType.removeType(var1, 1048576);
                              } catch (Throwable var1321) {
                                 var10000 = var1321;
                                 boolean var1400 = false;
                                 break label7366;
                              }

                              var6 = var1;
                              if (var1369) {
                                 try {
                                    v--;
                                 } catch (Throwable var1316) {
                                    var10000 = var1316;
                                    boolean var1401 = false;
                                    break label7366;
                                 }

                                 var6 = var1;
                              }
                           }

                           var1 = var6;

                           try {
                              if (LogType.isForUnexp(var1363)) {
                                 break label7365;
                              }

                              var6 = LogType.removeType(var6, 256);
                           } catch (Throwable var1320) {
                              var10000 = var1320;
                              boolean var1402 = false;
                              break label7366;
                           }

                           var1 = var6;
                           if (var1370) {
                              try {
                                 u--;
                              } catch (Throwable var1315) {
                                 var10000 = var1315;
                                 boolean var1403 = false;
                                 break label7366;
                              }

                              var1 = var6;
                           }
                           break label7365;
                        }
                     }

                     var1 = var6;
                  }

                  label7323:
                  try {
                     var14.put(var0, new Object[]{var1, var2, var3, var5});
                     // $VF: monitorexit
                     return var1;
                  } catch (Throwable var1314) {
                     var10000 = var1314;
                     boolean var1404 = false;
                     break label7323;
                  }
               }
            }
         }

         while (true) {
            Throwable var1347 = var10000;

            try {
               // $VF: monitorexit
               throw var1347;
            } catch (Throwable var1311) {
               var10000 = var1311;
               boolean var1405 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int a(String var0, String var1, boolean var2, boolean var3, int var4, boolean var5) {
      if (var0 != null && var1 != null) {
         if (var0.length() > 256) {
            com.uc.crashsdk.a.a.a("crashsdk", "addDumpFile: description is too long!", null);
            return 0;
         } else {
            HashMap var9 = k;
            synchronized (var9){} // $VF: monitorenter 

            Throwable var10000;
            label3796: {
               int var6;
               int var8;
               label3786: {
                  try {
                     if (var9.containsKey(var0)) {
                        var8 = (Integer)((Object[])var9.get(var0))[0];
                        var6 = LogType.addType(var8, var4);
                        break label3786;
                     }
                  } catch (Throwable var711) {
                     var10000 = var711;
                     boolean var10001 = false;
                     break label3796;
                  }

                  var6 = var4;
                  var8 = 0;
               }

               int var7 = var6;

               label3797: {
                  try {
                     if (!LogType.isForJava(var6)) {
                        break label3797;
                     }
                  } catch (Throwable var710) {
                     var10000 = var710;
                     boolean var725 = false;
                     break label3796;
                  }

                  var7 = var6;

                  try {
                     if (LogType.isForJava(var8)) {
                        break label3797;
                     }

                     var7 = m;
                  } catch (Throwable var709) {
                     var10000 = var709;
                     boolean var726 = false;
                     break label3796;
                  }

                  if (var7 >= 10) {
                     try {
                        var7 = LogType.removeType(var6, 16);
                     } catch (Throwable var708) {
                        var10000 = var708;
                        boolean var727 = false;
                        break label3796;
                     }
                  } else {
                     try {
                        m = var7 + 1;
                     } catch (Throwable var707) {
                        var10000 = var707;
                        boolean var728 = false;
                        break label3796;
                     }

                     var7 = var6;
                  }
               }

               var6 = var7;

               label3798: {
                  try {
                     if (!LogType.isForNative(var7)) {
                        break label3798;
                     }
                  } catch (Throwable var706) {
                     var10000 = var706;
                     boolean var729 = false;
                     break label3796;
                  }

                  var6 = var7;

                  try {
                     if (LogType.isForNative(var8)) {
                        break label3798;
                     }

                     var6 = n;
                  } catch (Throwable var705) {
                     var10000 = var705;
                     boolean var730 = false;
                     break label3796;
                  }

                  if (var6 >= 10) {
                     try {
                        var6 = LogType.removeType(var7, 1);
                     } catch (Throwable var704) {
                        var10000 = var704;
                        boolean var731 = false;
                        break label3796;
                     }
                  } else {
                     try {
                        n = var6 + 1;
                     } catch (Throwable var703) {
                        var10000 = var703;
                        boolean var732 = false;
                        break label3796;
                     }

                     var6 = var7;
                  }
               }

               var7 = var6;

               label3799: {
                  try {
                     if (!LogType.isForUnexp(var6)) {
                        break label3799;
                     }
                  } catch (Throwable var702) {
                     var10000 = var702;
                     boolean var733 = false;
                     break label3796;
                  }

                  var7 = var6;

                  try {
                     if (LogType.isForUnexp(var8)) {
                        break label3799;
                     }

                     var7 = o;
                  } catch (Throwable var701) {
                     var10000 = var701;
                     boolean var734 = false;
                     break label3796;
                  }

                  if (var7 >= 10) {
                     try {
                        var7 = LogType.removeType(var6, 256);
                     } catch (Throwable var700) {
                        var10000 = var700;
                        boolean var735 = false;
                        break label3796;
                     }
                  } else {
                     try {
                        o = var7 + 1;
                     } catch (Throwable var699) {
                        var10000 = var699;
                        boolean var736 = false;
                        break label3796;
                     }

                     var7 = var6;
                  }
               }

               var6 = var7;

               label3800: {
                  try {
                     if (!LogType.isForANR(var7)) {
                        break label3800;
                     }
                  } catch (Throwable var698) {
                     var10000 = var698;
                     boolean var737 = false;
                     break label3796;
                  }

                  var6 = var7;

                  try {
                     if (LogType.isForANR(var8)) {
                        break label3800;
                     }

                     var6 = p;
                  } catch (Throwable var697) {
                     var10000 = var697;
                     boolean var738 = false;
                     break label3796;
                  }

                  if (var6 >= 10) {
                     try {
                        var6 = LogType.removeType(var7, 1048576);
                     } catch (Throwable var696) {
                        var10000 = var696;
                        boolean var739 = false;
                        break label3796;
                     }
                  } else {
                     try {
                        p = var6 + 1;
                     } catch (Throwable var695) {
                        var10000 = var695;
                        boolean var740 = false;
                        break label3796;
                     }

                     var6 = var7;
                  }
               }

               boolean var722;
               if ((1048849 & var6) == 0) {
                  var722 = 0;
               } else {
                  if (var8 == 0) {
                     try {
                        l.add(var0);
                     } catch (Throwable var694) {
                        var10000 = var694;
                        boolean var741 = false;
                        break label3796;
                     }
                  }

                  var722 = 1;
               }

               if (!var722) {
                  label3678:
                  try {
                     // $VF: monitorexit
                     return var6;
                  } catch (Throwable var687) {
                     var10000 = var687;
                     boolean var742 = false;
                     break label3678;
                  }
               } else {
                  label3801: {
                     var722 = var6;

                     label3702: {
                        try {
                           if (!com.uc.crashsdk.b.d) {
                              break label3702;
                           }
                        } catch (Throwable var693) {
                           var10000 = var693;
                           boolean var743 = false;
                           break label3801;
                        }

                        var722 = var6;
                        if ((1048833 & var4) != 0) {
                           try {
                              var8 = JNIBridge.nativeAddDumpFile(var0, var1, var2, var3, var4, var5);
                           } catch (Throwable var690) {
                              var10000 = var690;
                              boolean var744 = false;
                              break label3801;
                           }

                           var4 = var6;

                           try {
                              if (!LogType.isForNative(var8)) {
                                 var4 = LogType.removeType(var6, 1);
                              }
                           } catch (Throwable var692) {
                              var10000 = var692;
                              boolean var745 = false;
                              break label3801;
                           }

                           var6 = var4;

                           try {
                              if (!LogType.isForUnexp(var8)) {
                                 var6 = LogType.removeType(var4, 256);
                              }
                           } catch (Throwable var691) {
                              var10000 = var691;
                              boolean var746 = false;
                              break label3801;
                           }

                           var722 = var6;

                           try {
                              if (!LogType.isForANR(var8)) {
                                 var722 = LogType.removeType(var6, 1048576);
                              }
                           } catch (Throwable var689) {
                              var10000 = var689;
                              boolean var747 = false;
                              break label3801;
                           }
                        }
                     }

                     label3680:
                     try {
                        var9.put(var0, new Object[]{var722, var1, var2, var3, var5});
                        // $VF: monitorexit
                        return var722;
                     } catch (Throwable var688) {
                        var10000 = var688;
                        boolean var748 = false;
                        break label3680;
                     }
                  }
               }
            }

            while (true) {
               Throwable var712 = var10000;

               try {
                  // $VF: monitorexit
                  throw var712;
               } catch (Throwable var686) {
                  var10000 = var686;
                  boolean var749 = false;
                  continue;
               }
            }
         }
      } else {
         return 0;
      }
   }

   public static String a() {
      String var0 = h;
      if (var0 != null) {
         return var0;
      } else {
         return o() ? h : "";
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static String a(String var0) {
      HashMap var5 = k;
      synchronized (var5){} // $VF: monitorenter 

      Throwable var10000;
      label211: {
         Object[] var6;
         try {
            var6 = (Object[])var5.get(var0);
         } catch (Throwable var36) {
            var10000 = var36;
            boolean var10001 = false;
            break label211;
         }

         if (var6 == null) {
            label200:
            try {
               // $VF: monitorexit
               return null;
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var41 = false;
               break label200;
            }
         } else {
            label216: {
               byte var2 = 1;

               boolean var3;
               boolean var4;
               try {
                  var0 = (String)var6[1];
                  var3 = (Boolean)var6[2];
                  var4 = (Boolean)var6[3];
                  var6 = Locale.US;
               } catch (Throwable var35) {
                  var10000 = var35;
                  boolean var42 = false;
                  break label216;
               }

               byte var1;
               if (var3) {
                  var1 = 1;
               } else {
                  var1 = 0;
               }

               if (!var4) {
                  var2 = 0;
               }

               label202:
               try {
                  var0 = String.format(var6, "%s%s%d%d", var0, "`", Integer.valueOf(var1), Integer.valueOf(var2));
                  // $VF: monitorexit
                  return var0;
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var43 = false;
                  break label202;
               }
            }
         }
      }

      while (true) {
         Throwable var38 = var10000;

         try {
            // $VF: monitorexit
            throw var38;
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var44 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static String a(String var0, boolean var1) {
      HashMap var4 = q;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label166: {
         long var2;
         Object[] var5;
         try {
            var5 = (Object[])var4.get(var0);
            var2 = (Long)var5[2];
         } catch (Throwable var35) {
            var10000 = var35;
            boolean var10001 = false;
            break label166;
         }

         if (var2 != 0L) {
            try {
               var0 = JNIBridge.nativeGetCallbackInfo(var0, var2, (Integer)var5[3], var1);
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var38 = false;
               break label166;
            }
         } else {
            try {
               var0 = b(var0, var1).toString();
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var39 = false;
               break label166;
            }
         }

         label153:
         try {
            // $VF: monitorexit
            return var0;
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var40 = false;
            break label153;
         }
      }

      while (true) {
         Throwable var37 = var10000;

         try {
            // $VF: monitorexit
            throw var37;
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var41 = false;
            continue;
         }
      }
   }

   public static void a(int var0) {
      if (var0 != 201) {
         if (var0 != 202) {
            if (!d) {
               throw new AssertionError();
            }
         } else {
            p();
            String var5 = String.format(Locale.US, "%s/%s/%s", com.uc.crashsdk.g.R(), com.uc.crashsdk.g.S(), com.uc.crashsdk.g.T());
            g = m();
            if (com.uc.crashsdk.b.d) {
               JNIBridge.set(128, g);
            }

            boolean var4 = var5.equals(g) ^ true;
            if (var4) {
               com.uc.crashsdk.a.b.a(com.uc.crashsdk.b.m(), var5);
            }

            if (var4 && com.uc.crashsdk.g.u()) {
               com.uc.crashsdk.a.a.a("crashsdk", String.format(Locale.US, "Is new version ('%s' -> '%s'), deleting old stats data!", g, var5));
               com.uc.crashsdk.b.v();
            }
         }
      } else {
         com.uc.crashsdk.a.a.a("crashsdk", "Begin update info ...");
         long var1 = System.currentTimeMillis();
         if (com.uc.crashsdk.b.d && c) {
            JNIBridge.nativeCmd(11, (long)com.uc.crashsdk.g.E(), String.valueOf(com.uc.crashsdk.g.F()), null);
         }

         StringBuilder var3 = new StringBuilder("Update info took ");
         var3.append(System.currentTimeMillis() - var1);
         var3.append(" ms");
         com.uc.crashsdk.a.a.a("crashsdk", var3.toString());
         a(false);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void a(OutputStream var0, String var1) {
      Map var2 = e;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label410: {
         Iterator var3;
         try {
            var3 = f.iterator();
         } catch (Throwable var73) {
            var10000 = var73;
            boolean var10001 = false;
            break label410;
         }

         while (true) {
            String var5;
            try {
               if (!var3.hasNext()) {
                  break;
               }

               var5 = (String)var3.next();
            } catch (Throwable var77) {
               var10000 = var77;
               boolean var82 = false;
               break label410;
            }

            label412: {
               StringBuilder var4;
               try {
                  var4 = new StringBuilder(11);
                  var4.append(var5);
                  var4.append(": ");
                  var5 = e.get(var5);
               } catch (Throwable var76) {
                  var10000 = var76;
                  boolean var83 = false;
                  break label412;
               }

               if (var5 != null) {
                  try {
                     var4.append(var5);
                  } catch (Throwable var75) {
                     var10000 = var75;
                     boolean var84 = false;
                     break label412;
                  }
               }

               label390:
               try {
                  var4.append("\n");
                  var0.write(var4.toString().getBytes(var1));
                  continue;
               } catch (Throwable var74) {
                  var10000 = var74;
                  boolean var85 = false;
                  break label390;
               }
            }

            Throwable var79 = var10000;

            try {
               com.uc.crashsdk.e.a(var79, var0);
            } catch (Throwable var72) {
               var10000 = var72;
               boolean var86 = false;
               break label410;
            }
         }

         label381:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var71) {
            var10000 = var71;
            boolean var87 = false;
            break label381;
         }
      }

      while (true) {
         Throwable var78 = var10000;

         try {
            // $VF: monitorexit
            throw var78;
         } catch (Throwable var70) {
            var10000 = var70;
            boolean var88 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void a(OutputStream var0, String var1, String var2) {
      SparseArray var9 = y;
      synchronized (var9){} // $VF: monitorenter 

      Throwable var10000;
      label2078: {
         Iterator var10;
         Thread var11;
         try {
            var11 = Thread.currentThread();
            var10 = z.iterator();
         } catch (Throwable var380) {
            var10000 = var380;
            boolean var10001 = false;
            break label2078;
         }

         while (true) {
            int var3;
            try {
               if (!var10.hasNext()) {
                  break;
               }

               var3 = (Integer)var10.next();
            } catch (Throwable var391) {
               var10000 = var391;
               boolean var403 = false;
               break label2078;
            }

            Object var7;
            Thread var8;
            String var394;
            label2065: {
               label2080: {
                  label2063: {
                     label2081: {
                        try {
                           var394 = (Object[])y.get(var3);
                        } catch (Throwable var390) {
                           var10000 = var390;
                           boolean var404 = false;
                           break label2081;
                        }

                        if (var394 == null) {
                           continue;
                        }

                        label2058:
                        try {
                           var8 = (Thread)((WeakReference)((Object[])var394)[0]).get();
                           break label2063;
                        } catch (Throwable var389) {
                           var10000 = var389;
                           boolean var405 = false;
                           break label2058;
                        }
                     }

                     var7 = var10000;
                     var8 = null;
                     var394 = null;
                     break label2080;
                  }

                  try {
                     var394 = ((Object[])var394)[1];
                  } finally {
                     ;
                  }

                  if (var8 != null) {
                     if (var11 == var8) {
                        continue;
                     }
                     break label2065;
                  }

                  label2050:
                  try {
                     var7 = new StringBuilder("Thread (");
                     var7.append(var394);
                     var7.append(", ");
                     var7.append(var3);
                     var7.append(") has exited!");
                     com.uc.crashsdk.a.a.b(var7.toString());
                     continue;
                  } finally {
                     break label2050;
                  }
               }

               try {
                  com.uc.crashsdk.e.a((Throwable)var7, var0);
               } catch (Throwable var379) {
                  var10000 = var379;
                  boolean var406 = false;
                  break label2078;
               }
            }

            label2082: {
               label2045: {
                  label2044: {
                     label2043: {
                        try {
                           var0.write(String.format(Locale.US, "Thread Name: '%s'\n", var394).getBytes(var1));
                           if (var8.isDaemon()) {
                              break label2043;
                           }
                        } catch (Throwable var387) {
                           var10000 = var387;
                           boolean var407 = false;
                           break label2045;
                        }

                        var394 = "";
                        break label2044;
                     }

                     var394 = " daemon";
                  }

                  label2037:
                  try {
                     var0.write(
                        String.format(Locale.US, "\"%s\"%s prio=%d tid=%d %s\n", var8.getName(), var394, var8.getPriority(), var3, var8.getState().toString())
                           .getBytes(var1)
                     );
                     break label2082;
                  } catch (Throwable var386) {
                     var10000 = var386;
                     boolean var408 = false;
                     break label2037;
                  }
               }

               Throwable var396 = var10000;

               try {
                  com.uc.crashsdk.e.a(var396, var0);
               } catch (Throwable var378) {
                  var10000 = var378;
                  boolean var409 = false;
                  break label2078;
               }
            }

            label2083: {
               label2084: {
                  try {
                     var397 = var8.getStackTrace();
                     if (var397.length == 0) {
                        var0.write("  (no stack frames)".getBytes(var1));
                     }
                  } catch (Throwable var385) {
                     var10000 = var385;
                     boolean var410 = false;
                     break label2084;
                  }

                  int var5;
                  try {
                     var5 = var397.length;
                  } catch (Throwable var384) {
                     var10000 = var384;
                     boolean var411 = false;
                     break label2084;
                  }

                  var3 = 0;
                  boolean var4 = true;

                  while (true) {
                     if (var3 >= var5) {
                        break label2083;
                     }

                     var7 = var397[var3];
                     if (!var4) {
                        try {
                           var0.write("\n".getBytes(var1));
                        } catch (Throwable var383) {
                           var10000 = var383;
                           boolean var412 = false;
                           break;
                        }
                     }

                     try {
                        var0.write(String.format(Locale.US, "  at %s", var7.toString()).getBytes(var1));
                     } catch (Throwable var382) {
                        var10000 = var382;
                        boolean var413 = false;
                        break;
                     }

                     var3++;
                     var4 = false;
                  }
               }

               Throwable var398 = var10000;

               try {
                  com.uc.crashsdk.e.a(var398, var0);
               } catch (Throwable var377) {
                  var10000 = var377;
                  boolean var414 = false;
                  break label2078;
               }
            }

            try {
               var0.write("\n".getBytes(var1));
               var0.write(var2.getBytes(var1));
            } catch (Throwable var381) {
               Throwable var399 = var381;

               try {
                  com.uc.crashsdk.e.a(var399, var0);
                  continue;
               } catch (Throwable var376) {
                  var10000 = var376;
                  boolean var415 = false;
                  break label2078;
               }
            }
         }

         label1999:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var375) {
            var10000 = var375;
            boolean var416 = false;
            break label1999;
         }
      }

      while (true) {
         Throwable var392 = var10000;

         try {
            // $VF: monitorexit
            throw var392;
         } catch (Throwable var374) {
            var10000 = var374;
            boolean var417 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void a(OutputStream var0, String var1, String var2, ArrayList<String> var3) {
      HashMap var8 = q;
      synchronized (var8){} // $VF: monitorenter 

      Throwable var10000;
      label1528: {
         Iterator var9;
         try {
            var9 = r.iterator();
         } catch (Throwable var307) {
            var10000 = var307;
            boolean var10001 = false;
            break label1528;
         }

         while (true) {
            String var10;
            try {
               if (!var9.hasNext()) {
                  break;
               }

               var10 = (String)var9.next();
            } catch (Throwable var317) {
               var10000 = var317;
               boolean var325 = false;
               break label1528;
            }

            label1530: {
               label1531: {
                  int var4;
                  Object[] var11;
                  try {
                     var11 = q.get(var10);
                     var4 = (Integer)var11[0];
                  } catch (Throwable var316) {
                     var10000 = var316;
                     boolean var326 = false;
                     break label1531;
                  }

                  if (var3 == null) {
                     try {
                        if (!LogType.isForJava(var4)) {
                           continue;
                        }
                     } catch (Throwable var314) {
                        var10000 = var314;
                        boolean var327 = false;
                        break label1531;
                     }
                  } else {
                     try {
                        if (!a(var3, var10)) {
                           continue;
                        }
                     } catch (Throwable var315) {
                        var10000 = var315;
                        boolean var328 = false;
                        break label1531;
                     }
                  }

                  long var5;
                  try {
                     StringBuilder var7 = new StringBuilder();
                     var7.append(var10);
                     var7.append("\n");
                     var0.write(var7.toString().getBytes(var1));
                     var5 = (Long)var11[2];
                  } catch (Throwable var313) {
                     var10000 = var313;
                     boolean var329 = false;
                     break label1531;
                  }

                  String var321;
                  if (var5 != 0L) {
                     try {
                        var321 = JNIBridge.nativeGetCallbackInfo(var10, var5, (Integer)var11[3], false);
                     } catch (Throwable var312) {
                        var10000 = var312;
                        boolean var330 = false;
                        break label1531;
                     }
                  } else {
                     try {
                        var321 = b(var10, false).toString();
                     } catch (Throwable var311) {
                        var10000 = var311;
                        boolean var331 = false;
                        break label1531;
                     }
                  }

                  if (var321 != null) {
                     try {
                        if (var321.length() > 0) {
                           var0.write(var321.getBytes(var1));
                           break label1530;
                        }
                     } catch (Throwable var310) {
                        var10000 = var310;
                        boolean var332 = false;
                        break label1531;
                     }
                  }

                  label1494:
                  try {
                     var0.write("(data is null)\n".getBytes(var1));
                     break label1530;
                  } catch (Throwable var309) {
                     var10000 = var309;
                     boolean var333 = false;
                     break label1494;
                  }
               }

               Throwable var322 = var10000;

               try {
                  com.uc.crashsdk.e.a(var322, var0);
               } catch (Throwable var306) {
                  var10000 = var306;
                  boolean var334 = false;
                  break label1528;
               }
            }

            try {
               var0.write("\n".getBytes(var1));
               var0.write(var2.getBytes(var1));
            } catch (Throwable var308) {
               Throwable var323 = var308;

               try {
                  com.uc.crashsdk.e.a(var323, var0);
                  continue;
               } catch (Throwable var305) {
                  var10000 = var305;
                  boolean var335 = false;
                  break label1528;
               }
            }
         }

         label1478:
         if (var3 != null) {
            try {
               if (!com.uc.crashsdk.e.F()) {
                  break label1478;
               }

               var319 = var3.iterator();
            } catch (Throwable var303) {
               var10000 = var303;
               boolean var336 = false;
               break label1528;
            }

            while (true) {
               try {
                  if (!var319.hasNext()) {
                     break;
                  }

                  var2 = (String)var319.next();
                  if (!a(r, var2)) {
                     com.uc.crashsdk.e.a(var0, "CUSTOMCALLBACKINFO", var2);
                  }
               } catch (Throwable var304) {
                  var10000 = var304;
                  boolean var337 = false;
                  break label1528;
               }
            }
         }

         label1462:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var302) {
            var10000 = var302;
            boolean var338 = false;
            break label1462;
         }
      }

      while (true) {
         Throwable var318 = var10000;

         try {
            // $VF: monitorexit
            throw var318;
         } catch (Throwable var301) {
            var10000 = var301;
            boolean var339 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void a(OutputStream var0, String var1, ArrayList<String> var2) {
      boolean var6;
      if (var2 == null) {
         var6 = true;
      } else {
         var6 = false;
      }

      boolean var9 = com.uc.crashsdk.e.F();
      HashMap var11 = k;
      synchronized (var11){} // $VF: monitorenter 

      Throwable var10000;
      label2595: {
         Iterator var12;
         try {
            var12 = l.iterator();
         } catch (Throwable var434) {
            var10000 = var434;
            boolean var10001 = false;
            break label2595;
         }

         int var3 = 0;

         while (true) {
            String var13;
            try {
               if (!var12.hasNext()) {
                  break;
               }

               var13 = (String)var12.next();
            } catch (Throwable var420) {
               var10000 = var420;
               boolean var447 = false;
               break label2595;
            }

            int var5;
            label2597: {
               Throwable var440;
               label2581: {
                  int var4;
                  label2601: {
                     label2579: {
                        label2599: {
                           try {
                              var440 = k.get(var13);
                           } catch (Throwable var433) {
                              var10000 = var433;
                              boolean var448 = false;
                              break label2599;
                           }

                           if (var2 == null) {
                              try {
                                 if (!LogType.isForJava((Integer)((Object[])var440)[0])) {
                                    continue;
                                 }
                              } catch (Throwable var431) {
                                 var10000 = var431;
                                 boolean var449 = false;
                                 break label2599;
                              }
                           } else {
                              try {
                                 if (!a(var2, var13)) {
                                    continue;
                                 }
                              } catch (Throwable var432) {
                                 var10000 = var432;
                                 boolean var450 = false;
                                 break label2599;
                              }
                           }

                           try {
                              if (!(Boolean)((Object[])var440)[3]) {
                                 break label2579;
                              }

                              StringBuilder var14 = new StringBuilder();
                              var14.append(var13);
                              var14.append("\n");
                              var13 = var14.toString();
                           } catch (Throwable var430) {
                              var10000 = var430;
                              boolean var451 = false;
                              break label2599;
                           }

                           var4 = var3;

                           try {
                              var0.write(var13.getBytes(var1));
                              break label2579;
                           } catch (Throwable var425) {
                              var10000 = var425;
                              boolean var452 = false;
                              break label2601;
                           }
                        }

                        var440 = var10000;
                        break label2581;
                     }

                     if (var3 > 153600) {
                        var3 = 153600;
                     }

                     boolean var8;
                     label2562: {
                        label2600: {
                           boolean var7;
                           try {
                              var4 = Math.min(20480, 153600 - var3);
                              var7 = (Boolean)((Object[])var440)[2];
                              var13 = (String)((Object[])var440)[1];
                              var8 = (Boolean)((Object[])var440)[4];
                           } catch (Throwable var429) {
                              var10000 = var429;
                              boolean var453 = false;
                              break label2600;
                           }

                           if (var9) {
                              try {
                                 if (!var13.startsWith("/proc/")) {
                                    com.uc.crashsdk.e.a(var0, "FILE", var13, var4, var7, var8);
                                    break label2562;
                                 }
                              } catch (Throwable var428) {
                                 var10000 = var428;
                                 boolean var454 = false;
                                 break label2600;
                              }
                           }

                           if (var7) {
                              try {
                                 var4 = com.uc.crashsdk.e.a(var0, var13, var4);
                              } catch (Throwable var427) {
                                 var10000 = var427;
                                 boolean var455 = false;
                                 break label2600;
                              }
                           } else {
                              try {
                                 var4 = com.uc.crashsdk.e.b(var0, var13, var4);
                              } catch (Throwable var426) {
                                 var10000 = var426;
                                 boolean var456 = false;
                                 break label2600;
                              }
                           }

                           var3 += var4;
                           break label2562;
                        }

                        var440 = var10000;
                        break label2581;
                     }

                     var5 = var3;
                     var3 = var3;
                     if (!var8) {
                        continue;
                     }

                     var3 = var5;
                     if (!var6) {
                        continue;
                     }

                     var3 = var5;
                     if (var9) {
                        continue;
                     }

                     var4 = var5;

                     try {
                        var441 = new File;
                     } catch (Throwable var424) {
                        var10000 = var424;
                        boolean var457 = false;
                        break label2601;
                     }

                     var4 = var5;

                     try {
                        var441./* $VF: Unable to resugar constructor */<init>(var13);
                     } catch (Throwable var423) {
                        var10000 = var423;
                        boolean var458 = false;
                        break label2601;
                     }

                     var3 = var5;
                     var4 = var5;

                     try {
                        if (!var441.exists()) {
                           continue;
                        }
                     } catch (Throwable var422) {
                        var10000 = var422;
                        boolean var459 = false;
                        break label2601;
                     }

                     var4 = var5;

                     label2532:
                     try {
                        var441.delete();
                        break label2597;
                     } catch (Throwable var421) {
                        var10000 = var421;
                        boolean var460 = false;
                        break label2532;
                     }
                  }

                  var440 = var10000;
                  var3 = var4;
               }

               try {
                  com.uc.crashsdk.e.a(var440, var0);
                  continue;
               } catch (Throwable var419) {
                  var10000 = var419;
                  boolean var461 = false;
                  break label2595;
               }
            }

            var3 = var5;
         }

         if (var2 != null && var9) {
            try {
               var436 = var2.iterator();
            } catch (Throwable var417) {
               var10000 = var417;
               boolean var462 = false;
               break label2595;
            }

            while (true) {
               try {
                  if (!var436.hasNext()) {
                     break;
                  }

                  String var437 = (String)var436.next();
                  if (!a(l, var437)) {
                     com.uc.crashsdk.e.a(var0, "CUSTOMDUMPFILE", var437);
                  }
               } catch (Throwable var418) {
                  var10000 = var418;
                  boolean var463 = false;
                  break label2595;
               }
            }
         }

         label2493:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var416) {
            var10000 = var416;
            boolean var464 = false;
            break label2493;
         }
      }

      while (true) {
         Throwable var435 = var10000;

         try {
            // $VF: monitorexit
            throw var435;
         } catch (Throwable var415) {
            var10000 = var415;
            boolean var465 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void a(String var0, String var1) {
      Map var2 = e;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label144: {
         try {
            if (!var2.containsKey(var0)) {
               f.add(var0);
            }
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label144;
         }

         try {
            var2.put(var0, var1);
            if (com.uc.crashsdk.b.d) {
               JNIBridge.nativeAddHeaderInfo(var0, var1);
            }
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var24 = false;
            break label144;
         }

         label134:
         try {
            com.uc.crashsdk.e.y();
            // $VF: monitorexit
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var25 = false;
            break label134;
         }
      }

      while (true) {
         Throwable var23 = var10000;

         try {
            // $VF: monitorexit
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var26 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean a(String var0, Thread var1) {
      if (var1 == null) {
         return false;
      } else {
         SparseArray var3 = y;
         synchronized (var3){} // $VF: monitorenter 

         Throwable var10000;
         label104: {
            try {
               int var2 = (int)var1.getId();
               if ((Object[])var3.get(var2) == null) {
                  z.add(var2);
               }

               WeakReference var4 = new WeakReference<>(var1);
               var3.put(var2, new Object[]{var4, var0});
               // $VF: monitorexit
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var10001 = false;
               break label104;
            }

            label101:
            try {
               return true;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var18 = false;
               break label101;
            }
         }

         while (true) {
            Throwable var17 = var10000;

            try {
               // $VF: monitorexit
               throw var17;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var19 = false;
               continue;
            }
         }
      }
   }

   private static boolean a(List<String> var0, String var1) {
      if (com.uc.crashsdk.a.g.a(var1)) {
         return false;
      } else {
         Iterator var2 = var0.iterator();

         while (var2.hasNext()) {
            if (var1.equals((String)var2.next())) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean a(boolean var0) {
      if (!com.uc.crashsdk.b.c) {
         com.uc.crashsdk.a.a.a("crashsdk", "Unexp log not enabled, skip update unexp info!");
         return false;
      } else if (!com.uc.crashsdk.e.F() && !com.uc.crashsdk.b.L()) {
         int var1;
         if (var0) {
            com.uc.crashsdk.a.f.a(F);
            var1 = 0;
         } else {
            if (!com.uc.crashsdk.b.B()) {
               com.uc.crashsdk.a.a.a("crashsdk", "Stop update unexp info in background!");
               return false;
            }

            if (com.uc.crashsdk.g.E() <= 0) {
               return false;
            }

            if (com.uc.crashsdk.a.f.b(F)) {
               return true;
            }

            var1 = com.uc.crashsdk.g.E() * 1000;
         }

         com.uc.crashsdk.a.f.a(0, F, (long)var1);
         return true;
      } else {
         return false;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int b(String var0, String var1) {
      int var5 = 0;
      int var2 = 0;
      if (var0 != null && var1 != null) {
         String var6 = var1;
         if (var1.length() > 2048) {
            var6 = var1.substring(0, 2048);
         }

         HashMap var191 = A;
         synchronized (var191){} // $VF: monitorenter 

         Throwable var10000;
         label1141: {
            Object[] var7;
            try {
               var7 = (Object[])var191.get(var0);
            } catch (Throwable var189) {
               var10000 = var189;
               boolean var10001 = false;
               break label1141;
            }

            if (var7 != null) {
               try {
                  int var3 = (Integer)((Object[])var7)[0];
                  var5 = (Integer)((Object[])var7)[1];
                  var7 = ((Object[])var7)[2];
                  if (var7.size() >= var3) {
                     var7.remove(0);
                  }
               } catch (Throwable var188) {
                  var10000 = var188;
                  boolean var197 = false;
                  break label1141;
               }

               try {
                  var7.add(var6);
               } catch (Throwable var184) {
                  var10000 = var184;
                  boolean var198 = false;
                  break label1141;
               }

               try {
                  if (LogType.isForJava(var5)) {
                     var2 = LogType.addType(0, 16);
                  }
               } catch (Throwable var187) {
                  var10000 = var187;
                  boolean var199 = false;
                  break label1141;
               }

               int var193 = var2;

               label1143: {
                  try {
                     if (com.uc.crashsdk.b.d) {
                        break label1143;
                     }
                  } catch (Throwable var185) {
                     var10000 = var185;
                     boolean var200 = false;
                     break label1141;
                  }

                  int var4 = var2;

                  try {
                     if (LogType.isForNative(var5)) {
                        var4 = LogType.addType(var2, 1);
                     }
                  } catch (Throwable var186) {
                     var10000 = var186;
                     boolean var201 = false;
                     break label1141;
                  }

                  var193 = var4;

                  try {
                     if (LogType.isForANR(var5)) {
                        var193 = LogType.addType(var4, 1048576);
                     }
                  } catch (Throwable var183) {
                     var10000 = var183;
                     boolean var202 = false;
                     break label1141;
                  }
               }

               var2 = var193;
            } else {
               var2 = 0;
            }

            int var194 = var2;

            label1144: {
               try {
                  if (!com.uc.crashsdk.b.d) {
                     break label1144;
                  }
               } catch (Throwable var182) {
                  var10000 = var182;
                  boolean var203 = false;
                  break label1141;
               }

               var194 = var2;

               try {
                  if (!JNIBridge.nativeAddCachedInfo(var0, var6)) {
                     break label1144;
                  }
               } catch (Throwable var181) {
                  var10000 = var181;
                  boolean var204 = false;
                  break label1141;
               }

               int var195 = var2;

               try {
                  if (LogType.isForNative(var5)) {
                     var195 = LogType.addType(var2, 1);
                  }
               } catch (Throwable var180) {
                  var10000 = var180;
                  boolean var205 = false;
                  break label1141;
               }

               var194 = var195;

               try {
                  if (LogType.isForANR(var5)) {
                     var194 = LogType.addType(var195, 1048576);
                  }
               } catch (Throwable var179) {
                  var10000 = var179;
                  boolean var206 = false;
                  break label1141;
               }
            }

            label1080:
            try {
               // $VF: monitorexit
               return var194;
            } catch (Throwable var178) {
               var10000 = var178;
               boolean var207 = false;
               break label1080;
            }
         }

         while (true) {
            Throwable var190 = var10000;

            try {
               // $VF: monitorexit
               throw var190;
            } catch (Throwable var177) {
               var10000 = var177;
               boolean var208 = false;
               continue;
            }
         }
      } else {
         return 0;
      }
   }

   static long b() {
      return j;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static String b(String var0) {
      StringBuilder var3 = new StringBuilder();
      HashMap var2 = A;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label154: {
         try {
            Object[] var4 = (Object[])var2.get(var0);
            int var1 = (Integer)var4[0];
            List var27 = (List)var4[2];
            var3.append(String.format(Locale.US, "%s (%d/%d)\n", var0, var27.size(), var1));
            var25 = var27.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label154;
         }

         while (true) {
            try {
               if (var25.hasNext()) {
                  var3.append((String)var25.next());
                  var3.append("\n");
                  continue;
               }
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var28 = false;
               break;
            }

            try {
               // $VF: monitorexit
               return var3.toString();
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var29 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var30 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static StringBuilder b(String var0, boolean var1) {
      StringBuilder var2 = new StringBuilder();

      label348: {
         Throwable var10000;
         label352: {
            Object[] var3;
            try {
               var3 = q.get(var0);
            } catch (Throwable var75) {
               var10000 = var75;
               boolean var10001 = false;
               break label352;
            }

            label353: {
               if (var3 == null) {
                  try {
                     StringBuilder var79 = new StringBuilder("Unknown callback: ");
                     var79.append(var0);
                     var0 = var79.toString();
                  } catch (Throwable var74) {
                     var10000 = var74;
                     boolean var82 = false;
                     break label353;
                  }
               } else {
                  try {
                     var3 = ((Object[])var3)[1];
                  } catch (Throwable var73) {
                     var10000 = var73;
                     boolean var83 = false;
                     break label353;
                  }

                  if (var3 != null) {
                     try {
                        var0 = (String)var3.call();
                     } catch (Throwable var72) {
                        var10000 = var72;
                        boolean var84 = false;
                        break label353;
                     }
                  } else {
                     try {
                        var0 = com.uc.crashsdk.d.a(var0, var1);
                     } catch (Throwable var71) {
                        var10000 = var71;
                        boolean var85 = false;
                        break label353;
                     }
                  }
               }

               if (var0 == null) {
                  break label348;
               }

               label332:
               try {
                  var2.append(var0);
                  break label348;
               } catch (Throwable var70) {
                  var10000 = var70;
                  boolean var86 = false;
                  break label332;
               }
            }

            Throwable var77 = var10000;

            label329:
            try {
               var2.append("[DEBUG] Callback occurred new exception:\n");
               var2.append(Log.getStackTraceString(var77));
               break label348;
            } catch (Throwable var69) {
               var10000 = var69;
               boolean var87 = false;
               break label329;
            }
         }

         Throwable var78 = var10000;
         com.uc.crashsdk.a.g.a(var78);
      }

      try {
         if (var2.length() == 0) {
            var2.append("(data is null)\n");
         }
      } catch (Throwable var68) {
         com.uc.crashsdk.a.g.a(var68);
         return var2;
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void b(OutputStream var0, String var1, String var2, ArrayList<String> var3) {
      HashMap var7 = A;
      synchronized (var7){} // $VF: monitorenter 

      Throwable var10000;
      label1341: {
         Iterator var8;
         try {
            var8 = B.iterator();
         } catch (Throwable var244) {
            var10000 = var244;
            boolean var10001 = false;
            break label1341;
         }

         while (true) {
            int var4;
            int var5;
            String var9;
            List var258;
            try {
               if (!var8.hasNext()) {
                  break;
               }

               var9 = (String)var8.next();
               Object[] var10 = A.get(var9);
               var5 = (Integer)var10[0];
               var4 = (Integer)var10[1];
               var258 = (List)var10[2];
            } catch (Throwable var250) {
               var10000 = var250;
               boolean var260 = false;
               break label1341;
            }

            if (var3 == null) {
               try {
                  if (!LogType.isForJava(var4)) {
                     continue;
                  }
               } catch (Throwable var249) {
                  var10000 = var249;
                  boolean var261 = false;
                  break label1341;
               }
            } else {
               boolean var6;
               try {
                  var6 = a(var3, var9);
               } catch (Throwable var243) {
                  var10000 = var243;
                  boolean var262 = false;
                  break label1341;
               }

               if (!var6) {
                  continue;
               }
            }

            try {
               var0.write(String.format(Locale.US, "%s (%d/%d)\n", var9, var258.size(), var5).getBytes(var1));
            } catch (Throwable var248) {
               Throwable var254 = var248;

               label1300:
               try {
                  com.uc.crashsdk.e.a(var254, var0);
                  break label1300;
               } catch (Throwable var242) {
                  var10000 = var242;
                  boolean var263 = false;
                  break label1341;
               }
            }

            label1344: {
               label1317: {
                  try {
                     var255 = var258.iterator();
                  } catch (Throwable var247) {
                     var10000 = var247;
                     boolean var264 = false;
                     break label1317;
                  }

                  while (true) {
                     try {
                        if (!var255.hasNext()) {
                           break label1344;
                        }

                        var0.write(((String)var255.next()).getBytes(var1));
                        var0.write("\n".getBytes(var1));
                     } catch (Throwable var246) {
                        var10000 = var246;
                        boolean var265 = false;
                        break;
                     }
                  }
               }

               Throwable var256 = var10000;

               try {
                  com.uc.crashsdk.e.a(var256, var0);
               } catch (Throwable var241) {
                  var10000 = var241;
                  boolean var266 = false;
                  break label1341;
               }
            }

            try {
               var0.write("\n".getBytes(var1));
               var0.write(var2.getBytes(var1));
            } catch (Throwable var245) {
               Throwable var257 = var245;

               try {
                  com.uc.crashsdk.e.a(var257, var0);
                  continue;
               } catch (Throwable var240) {
                  var10000 = var240;
                  boolean var267 = false;
                  break label1341;
               }
            }
         }

         label1292:
         if (var3 != null) {
            try {
               if (!com.uc.crashsdk.e.F()) {
                  break label1292;
               }

               var253 = var3.iterator();
            } catch (Throwable var238) {
               var10000 = var238;
               boolean var268 = false;
               break label1341;
            }

            while (true) {
               try {
                  if (!var253.hasNext()) {
                     break;
                  }

                  var1 = (String)var253.next();
                  if (!a(B, var1)) {
                     com.uc.crashsdk.e.a(var0, "CUSTOMCACHEDINFO", var1);
                  }
               } catch (Throwable var239) {
                  var10000 = var239;
                  boolean var269 = false;
                  break label1341;
               }
            }
         }

         label1276:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var237) {
            var10000 = var237;
            boolean var270 = false;
            break label1276;
         }
      }

      while (true) {
         Throwable var251 = var10000;

         try {
            // $VF: monitorexit
            throw var251;
         } catch (Throwable var236) {
            var10000 = var236;
            boolean var271 = false;
            continue;
         }
      }
   }

   static int c() {
      if (i == -1) {
         o();
      }

      return i;
   }

   static ArrayList<String> c(String var0) {
      if (com.uc.crashsdk.a.g.a(var0)) {
         return null;
      } else {
         String[] var5 = var0.split(";", 20);
         ArrayList var4 = new ArrayList();

         for (String var3 : var5) {
            if (!com.uc.crashsdk.a.g.a(var3)) {
               var4.add(var3);
            }
         }

         return var4;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void d() {
      StringBuilder var1 = new StringBuilder();
      Map var0 = e;
      synchronized (var0){} // $VF: monitorenter 

      label262: {
         Throwable var10000;
         label263: {
            Iterator var3;
            try {
               var3 = f.iterator();
            } catch (Throwable var45) {
               var10000 = var45;
               boolean var10001 = false;
               break label263;
            }

            while (true) {
               String var2;
               try {
                  if (!var3.hasNext()) {
                     break;
                  }

                  String var4 = (String)var3.next();
                  var2 = e.get(var4);
                  var1.append(var4);
                  var1.append(": ");
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var48 = false;
                  break label263;
               }

               if (var2 != null) {
                  try {
                     var1.append(var2);
                  } catch (Throwable var44) {
                     var10000 = var44;
                     boolean var49 = false;
                     break label263;
                  }
               }

               try {
                  var1.append("\n");
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var50 = false;
                  break label263;
               }
            }

            label241:
            try {
               // $VF: monitorexit
               break label262;
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var51 = false;
               break label241;
            }
         }

         while (true) {
            Throwable var47 = var10000;

            try {
               // $VF: monitorexit
               throw var47;
            } catch (Throwable var41) {
               var10000 = var41;
               boolean var52 = false;
               continue;
            }
         }
      }

      var1.append(String.format(Locale.US, "(saved at %s)\n", com.uc.crashsdk.e.n()));
      com.uc.crashsdk.a.b.a(com.uc.crashsdk.b.h(), var1.toString());
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void e() {
      if (!d && !com.uc.crashsdk.b.d) {
         throw new AssertionError();
      } else {
         Map var0 = e;
         synchronized (var0){} // $VF: monitorenter 

         Throwable var10000;
         label163: {
            Iterator var2;
            try {
               var2 = f.iterator();
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var10001 = false;
               break label163;
            }

            while (true) {
               try {
                  if (var2.hasNext()) {
                     String var23 = (String)var2.next();
                     JNIBridge.nativeAddHeaderInfo(var23, e.get(var23));
                     continue;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var24 = false;
                  break;
               }

               try {
                  // $VF: monitorexit
                  return;
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var25 = false;
                  break;
               }
            }
         }

         while (true) {
            Throwable var1 = var10000;

            try {
               // $VF: monitorexit
               throw var1;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var26 = false;
               continue;
            }
         }
      }
   }

   public static byte[] f() {
      return new byte[]{24, 99, 121, 60};
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void g() {
      if (!d && !com.uc.crashsdk.b.d) {
         throw new AssertionError();
      } else {
         HashMap var1 = k;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label219: {
            Iterator var4;
            try {
               var4 = l.iterator();
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var10001 = false;
               break label219;
            }

            while (true) {
               int var0;
               Object[] var2;
               String var3;
               try {
                  if (!var4.hasNext()) {
                     break;
                  }

                  var3 = (String)var4.next();
                  var2 = k.get(var3);
                  var0 = (Integer)var2[0];
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var36 = false;
                  break label219;
               }

               if ((1048833 & var0) != 0) {
                  try {
                     JNIBridge.nativeAddDumpFile(var3, (String)var2[1], (Boolean)var2[2], (Boolean)var2[3], var0, (Boolean)var2[4]);
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var37 = false;
                     break label219;
                  }
               }
            }

            label199:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var38 = false;
               break label199;
            }
         }

         while (true) {
            Throwable var35 = var10000;

            try {
               // $VF: monitorexit
               throw var35;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var39 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static String h() {
      StringBuilder var2 = new StringBuilder();
      HashMap var1 = k;
      synchronized (var1){} // $VF: monitorenter 
      boolean var0 = true;

      Throwable var10000;
      label284: {
         Iterator var3;
         try {
            var3 = l.iterator();
         } catch (Throwable var45) {
            var10000 = var45;
            boolean var10001 = false;
            break label284;
         }

         label276:
         while (true) {
            String var4;
            try {
               do {
                  if (!var3.hasNext()) {
                     break label276;
                  }

                  var4 = (String)var3.next();
               } while (!LogType.isForJava((Integer)k.get(var4)[0]));
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var48 = false;
               break label284;
            }

            if (!var0) {
               try {
                  var2.append("`");
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var49 = false;
                  break label284;
               }
            }

            try {
               var2.append(var4);
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var50 = false;
               break label284;
            }

            var0 = false;
         }

         label259:
         try {
            // $VF: monitorexit
            return var2.toString();
         } catch (Throwable var42) {
            var10000 = var42;
            boolean var51 = false;
            break label259;
         }
      }

      while (true) {
         Throwable var47 = var10000;

         try {
            // $VF: monitorexit
            throw var47;
         } catch (Throwable var41) {
            var10000 = var41;
            boolean var52 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void i() {
      if (!d && !com.uc.crashsdk.b.d) {
         throw new AssertionError();
      } else {
         HashMap var1 = q;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label219: {
            Iterator var2;
            try {
               var2 = r.iterator();
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var10001 = false;
               break label219;
            }

            while (true) {
               int var0;
               String var3;
               Object[] var4;
               try {
                  if (!var2.hasNext()) {
                     break;
                  }

                  var3 = (String)var2.next();
                  var4 = q.get(var3);
                  var0 = (Integer)var4[0];
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var36 = false;
                  break label219;
               }

               if ((1048833 & var0) != 0) {
                  try {
                     JNIBridge.nativeAddCallbackInfo(var3, var0, (Long)var4[2], (Integer)var4[3]);
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var37 = false;
                     break label219;
                  }
               }
            }

            label199:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var38 = false;
               break label199;
            }
         }

         while (true) {
            Throwable var35 = var10000;

            try {
               // $VF: monitorexit
               throw var35;
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var39 = false;
               continue;
            }
         }
      }
   }

   static String j() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/uc/crashsdk/a.q Ljava/util/HashMap;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: new java/lang/StringBuilder
      // 09: astore 3
      // 0a: aload 3
      // 0b: invokespecial java/lang/StringBuilder.<init> ()V
      // 0e: getstatic com/uc/crashsdk/a.r Ljava/util/List;
      // 11: astore 2
      // 12: aload 2
      // 13: monitorenter
      // 14: bipush 1
      // 15: istore 0
      // 16: aload 2
      // 17: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1c: astore 4
      // 1e: aload 4
      // 20: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 25: ifeq 65
      // 28: aload 4
      // 2a: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2f: checkcast java/lang/String
      // 32: astore 5
      // 34: getstatic com/uc/crashsdk/a.q Ljava/util/HashMap;
      // 37: aload 5
      // 39: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 3c: checkcast [Ljava/lang/Object;
      // 3f: bipush 0
      // 40: aaload
      // 41: checkcast java/lang/Integer
      // 44: invokevirtual java/lang/Integer.intValue ()I
      // 47: invokestatic com/uc/crashsdk/export/LogType.isForJava (I)Z
      // 4a: ifeq 1e
      // 4d: iload 0
      // 4e: ifne 59
      // 51: aload 3
      // 52: ldc_w "`"
      // 55: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 58: pop
      // 59: aload 3
      // 5a: aload 5
      // 5c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 5f: pop
      // 60: bipush 0
      // 61: istore 0
      // 62: goto 1e
      // 65: aload 2
      // 66: monitorexit
      // 67: aload 3
      // 68: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 6b: astore 2
      // 6c: aload 1
      // 6d: monitorexit
      // 6e: aload 2
      // 6f: areturn
      // 70: astore 3
      // 71: aload 2
      // 72: monitorexit
      // 73: aload 3
      // 74: athrow
      // 75: astore 2
      // 76: aload 1
      // 77: monitorexit
      // 78: aload 2
      // 79: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static void k() {
      if (!d && !com.uc.crashsdk.b.d) {
         throw new AssertionError();
      } else {
         HashMap var2 = A;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label332: {
            Iterator var3;
            try {
               var3 = B.iterator();
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var10001 = false;
               break label332;
            }

            while (true) {
               int var0;
               int var1;
               String var4;
               List var49;
               try {
                  if (!var3.hasNext()) {
                     break;
                  }

                  var4 = (String)var3.next();
                  Object[] var5 = A.get(var4);
                  var1 = (Integer)var5[0];
                  var0 = (Integer)var5[1];
                  var49 = (List)var5[2];
               } catch (Throwable var47) {
                  var10000 = var47;
                  boolean var51 = false;
                  break label332;
               }

               if ((1048577 & var0) != 0) {
                  try {
                     if (JNIBridge.nativeCreateCachedInfo(var4, var1, var0) == 0) {
                        continue;
                     }

                     var50 = var49.iterator();
                  } catch (Throwable var45) {
                     var10000 = var45;
                     boolean var52 = false;
                     break label332;
                  }

                  try {
                     while (var50.hasNext() && JNIBridge.nativeAddCachedInfo(var4, (String)var50.next())) {
                     }
                  } catch (Throwable var46) {
                     var10000 = var46;
                     boolean var53 = false;
                     break label332;
                  }
               }
            }

            label302:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var54 = false;
               break label302;
            }
         }

         while (true) {
            Throwable var48 = var10000;

            try {
               // $VF: monitorexit
               throw var48;
            } catch (Throwable var42) {
               var10000 = var42;
               boolean var55 = false;
               continue;
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static String l() {
      StringBuilder var2 = new StringBuilder();
      HashMap var1 = A;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label292: {
         Iterator var3;
         try {
            var3 = B.iterator();
         } catch (Throwable var46) {
            var10000 = var46;
            boolean var10001 = false;
            break label292;
         }

         boolean var0 = true;

         label281:
         while (true) {
            String var4;
            try {
               do {
                  if (!var3.hasNext()) {
                     break label281;
                  }

                  var4 = (String)var3.next();
               } while (!LogType.isForJava((Integer)A.get(var4)[1]));
            } catch (Throwable var45) {
               var10000 = var45;
               boolean var48 = false;
               break label292;
            }

            if (!var0) {
               try {
                  var2.append("`");
               } catch (Throwable var44) {
                  var10000 = var44;
                  boolean var49 = false;
                  break label292;
               }
            }

            try {
               var2.append(var4);
            } catch (Throwable var43) {
               var10000 = var43;
               boolean var50 = false;
               break label292;
            }

            var0 = false;
         }

         label266:
         try {
            // $VF: monitorexit
            return var2.toString();
         } catch (Throwable var42) {
            var10000 = var42;
            boolean var51 = false;
            break label266;
         }
      }

      while (true) {
         Throwable var47 = var10000;

         try {
            // $VF: monitorexit
            throw var47;
         } catch (Throwable var41) {
            var10000 = var41;
            boolean var52 = false;
            continue;
         }
      }
   }

   static String m() {
      if (!G) {
         String var0 = com.uc.crashsdk.a.b.a(com.uc.crashsdk.b.m());
         g = var0;
         G = true;
         if (var0 == null) {
            g = "";
         }
      }

      return g;
   }

   public static void n() {
      p();
      if (H) {
         if (com.uc.crashsdk.b.d) {
            JNIBridge.set(128, g);
         }
      } else {
         H = true;
         com.uc.crashsdk.a.f.a(0, new com.uc.crashsdk.a.e(202));
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean o() {
      try {
         PackageInfo var0 = com.uc.crashsdk.a.g.a().getPackageManager().getPackageInfo(a, 0);
         h = var0.versionName;
         j = var0.lastUpdateTime;
         i = var0.versionCode;
         return true;
      } catch (Throwable var2) {
         com.uc.crashsdk.a.g.b(var2);
         return false;
      }
   }

   private static void p() {
      if (!I) {
         if (com.uc.crashsdk.e.a()) {
            if (com.uc.crashsdk.b.d || !com.uc.crashsdk.b.g) {
               String var0 = String.format(Locale.US, "%s/%s/%s", com.uc.crashsdk.g.R(), com.uc.crashsdk.g.S(), com.uc.crashsdk.g.T());
               StringBuilder var1 = new StringBuilder("UUID: ");
               var1.append(com.uc.crashsdk.e.q());
               com.uc.crashsdk.a.a.b("crashsdk", var1.toString());
               var1 = new StringBuilder("Version: ");
               var1.append(var0);
               com.uc.crashsdk.a.a.b("crashsdk", var1.toString());
               StringBuilder var2 = new StringBuilder("Process Name: ");
               var2.append(com.uc.crashsdk.e.h());
               com.uc.crashsdk.a.a.b("crashsdk", var2.toString());
               I = true;
            }
         }
      }
   }
}
