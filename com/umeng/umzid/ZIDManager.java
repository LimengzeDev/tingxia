package com.umeng.umzid;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Environment;
import android.os.Build.VERSION;
import android.provider.Settings.System;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.util.Calendar;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

public class ZIDManager {
   public static ZIDManager c;
   public boolean a = false;
   public boolean b = false;

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ZIDManager getInstance() {
      Class<ZIDManager> var0 = ZIDManager.class;
      synchronized (var0){} // $VF: monitorenter 

      ZIDManager var4;
      try {
         if (c == null) {
            var4 = new ZIDManager();
            c = var4;
         }

         var4 = c;
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   public static String getSDKVersion() {
      return "1.4.1";
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final JSONObject a(Context var1, JSONObject var2) {
      String var11 = "";
      var2.putOpt("zdata_ver", Spy.getVersion());

      String var498;
      label3168: {
         label3161: {
            Class var10;
            try {
               var10 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
            } catch (Throwable var492) {
               boolean var10001 = false;
               break label3161;
            }

            label3141:
            if (var10 != null) {
               try {
                  var9 = var10.getDeclaredMethod("getAndroidId", Context.class);
               } catch (Throwable var491) {
                  boolean var525 = false;
                  break label3141;
               }

               label3140:
               if (var9 != null) {
                  try {
                     var9.setAccessible(true);
                     var498 = (String)var9.invoke(var10, var1);
                  } catch (Throwable var490) {
                     boolean var526 = false;
                     break label3140;
                  }

                  if (var498 != null) {
                     label3143:
                     try {
                        if (var498 instanceof String) {
                           var498 = var498;
                           break label3168;
                        }
                     } catch (Throwable var489) {
                        boolean var527 = false;
                        break label3143;
                     }
                  }
               }
            }
         }

         var498 = "";
      }

      var2.putOpt("android_id", var498);
      long var6 = 0L;
      var498 = Environment.getExternalStorageState();
      boolean var3;
      if (!"mounted".equals(var498) && !"mounted_ro".equals(var498)) {
         var3 = 0;
      } else {
         var3 = 1;
      }

      long var4 = var6;
      if (var3) {
         var4 = var6;
         if (VERSION.SDK_INT >= 9) {
            var4 = Environment.getExternalStorageDirectory().getFreeSpace();
         }
      }

      Object var12;
      label3128: {
         var2.putOpt("storage", var4);
         var2.putOpt("os_version", VERSION.RELEASE);
         var12 = null;
         label3127:
         if (var1 != null) {
            try {
               Configuration var500 = new Configuration();
               var500.setToDefaults();
               System.getConfiguration(var1.getContentResolver(), var500);
               var501 = var500.locale;
            } finally {
               ;
            }

            Locale var518 = var501;
            if (var501 == null) {
               try {
                  var518 = Locale.getDefault();
               } catch (Throwable var488) {
                  boolean var528 = false;
                  break label3127;
               }
            }

            try {
               var502 = Calendar.getInstance(var518);
            } catch (Throwable var487) {
               boolean var529 = false;
               break label3127;
            }

            if (var502 != null) {
               label3114:
               try {
                  var3 = var502.getTimeZone().getRawOffset() / 3600000;
                  break label3128;
               } catch (Throwable var486) {
                  boolean var530 = false;
                  break label3114;
               }
            }
         }

         var3 = 8;
      }

      var2.putOpt("timezone", var3);
      var2.putOpt("model", Build.MODEL);

      label3169: {
         label3164: {
            try {
               var503 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
            } catch (Throwable var485) {
               boolean var531 = false;
               break label3164;
            }

            label3093:
            if (var503 != null) {
               Method var519;
               try {
                  var519 = var503.getDeclaredMethod("getImeiNew", Context.class);
               } catch (Throwable var484) {
                  boolean var532 = false;
                  break label3093;
               }

               label3092:
               if (var519 != null) {
                  try {
                     var519.setAccessible(true);
                     var498 = (String)var519.invoke(var503, var1);
                  } catch (Throwable var483) {
                     boolean var533 = false;
                     break label3092;
                  }

                  if (var498 != null) {
                     label3095:
                     try {
                        if (var498 instanceof String) {
                           var498 = var498;
                           break label3169;
                        }
                     } catch (Throwable var482) {
                        boolean var534 = false;
                        break label3095;
                     }
                  }
               }
            }
         }

         var498 = "";
      }

      var2.putOpt("imei", var498);

      label3085: {
         String var520;
         try {
            Method var507 = Build.class.getDeclaredMethod("getString", String.class);
            var507.setAccessible(true);
            var520 = var507.invoke(null, "net.hostname").toString();
         } catch (Exception var481) {
            var498 = null;
            break label3085;
         }

         var498 = var520;
         label3082:
         if (var520 != null) {
            boolean var8;
            try {
               var8 = var520.equalsIgnoreCase("");
            } catch (Exception var480) {
               var498 = var520;
               break label3082;
            }

            var498 = var520;
            label3078:
            if (!var8) {
               label3165: {
                  try {
                     MessageDigest var508 = MessageDigest.getInstance("MD5");
                     var508.update(var520.getBytes());
                     var521 = var508.digest();
                     var509 = new StringBuffer();
                  } catch (Throwable var479) {
                     boolean var535 = false;
                     break label3165;
                  }

                  var3 = 0;

                  while (true) {
                     try {
                        if (var3 >= var521.length) {
                           break;
                        }

                        var509.append(Integer.toHexString(var521[var3] & 255));
                     } catch (Throwable var478) {
                        boolean var536 = false;
                        break label3165;
                     }

                     var3++;
                  }

                  label3064:
                  try {
                     var498 = var509.toString();
                     break label3078;
                  } catch (Throwable var477) {
                     boolean var537 = false;
                     break label3064;
                  }
               }

               var498 = "";
            }
         }
      }

      var2.putOpt("hostname", var498);
      var2.putOpt("sdk_version", "1.4.1");
      if (var1 == null) {
         var498 = null;
      } else {
         var498 = var1.getPackageName();
      }

      var2.putOpt("package_name", var498);
      var2.putOpt("sdk_type", "Android");
      SharedPreferences var511 = com.umeng.umzid.a.a(var1);
      if (var511 != null) {
         var498 = var511.getString("uuid", "");
      } else {
         var498 = "";
      }

      var2.putOpt("uuid", var498);
      var2.putOpt("source_id", "umeng");

      try {
         var498 = var1.getPackageManager().getPackageInfo(var1.getPackageName(), 0).versionName;
      } catch (Exception var471) {
         var471.printStackTrace();
         var498 = null;
      }

      var2.putOpt("app_version", var498);

      try {
         var3 = var1.getPackageManager().getPackageInfo(var1.getPackageName(), 0).applicationInfo.labelRes;
         var498 = var1.getResources().getString(var3);
      } catch (Exception var470) {
         var470.printStackTrace();
         var498 = null;
      }

      var2.putOpt("app_name", var498);

      try {
         var498 = var1.getResources().getConfiguration().locale.getCountry();
      } catch (Exception var469) {
         var469.printStackTrace();
         var498 = null;
      }

      var2.putOpt("country", var498);
      var498 = var12;
      if (var1 != null) {
         SharedPreferences var522 = com.umeng.umzid.a.a(var1);
         var498 = var12;
         if (var522 != null) {
            var498 = var522.getString("appkey", null);
         }
      }

      var2.putOpt("appkey", var498);

      label3056: {
         label3166: {
            Class var523;
            try {
               var523 = Class.forName("com.umeng.commonsdk.statistics.common.DeviceConfig");
            } catch (Throwable var476) {
               boolean var538 = false;
               break label3166;
            }

            var498 = var11;
            if (var523 == null) {
               break label3056;
            }

            try {
               var12 = var523.getDeclaredMethod("getIdfa", Context.class);
            } catch (Throwable var475) {
               boolean var539 = false;
               break label3166;
            }

            var498 = var11;
            if (var12 == null) {
               break label3056;
            }

            try {
               var12.setAccessible(true);
               var493 = var12.invoke(var523, var1);
            } catch (Throwable var474) {
               boolean var540 = false;
               break label3166;
            }

            var498 = var11;
            if (var493 == null) {
               break label3056;
            }

            var498 = var11;

            label3043:
            try {
               if (var493 instanceof String) {
                  var498 = (String)var493;
               }
               break label3056;
            } catch (Throwable var473) {
               boolean var541 = false;
               break label3043;
            }
         }

         var498 = var11;
      }

      var2.putOpt("gaid", var498);
      return var2;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String getZID(Context var1) {
      synchronized (this){} // $VF: monitorenter 
      if (var1 == null) {
         // $VF: monitorexit
         return "";
      } else {
         String var2;
         try {
            var1 = var1.getApplicationContext();
            var2 = com.umeng.umzid.c.a(var1);
            if (TextUtils.isEmpty(var2)) {
               Runnable var6 = new Runnable(this, var1) {
                  public final Context a;
                  public final ZIDManager b;

                  {
                     this.b = var1;
                     this.a = var2;
                  }

                  @Override
                  public void run() {
                     ZIDManager.a(this.b, this.a);
                  }
               };
               com.umeng.umzid.b.a(var6);
               return "";
            }
         } finally {
            // $VF: monitorexit
         }

         return var2;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void init(Context var1, String var2, IZIDCompletionCallback var3) {
      Throwable var10000;
      synchronized (this){} // $VF: monitorenter 
      label1587:
      if (var1 == null) {
         if (var3 != null) {
            try {
               var3.onFailure("1001", "传入参数Context为null");
            } catch (Throwable var331) {
               var10000 = var331;
               boolean var10001 = false;
               break label1587;
            }
         }

         // $VF: monitorexit
         return;
      } else {
         label1589: {
            label1590: {
               try {
                  if (TextUtils.isEmpty(var2)) {
                     break label1590;
                  }
               } catch (Throwable var347) {
                  var10000 = var347;
                  boolean var359 = false;
                  break label1589;
               }

               Context var4;
               try {
                  var4 = var1.getApplicationContext();
               } catch (Throwable var346) {
                  var10000 = var346;
                  boolean var360 = false;
                  break label1589;
               }

               label1576:
               if (var4 != null && var2 != null) {
                  SharedPreferences var5;
                  try {
                     if (TextUtils.isEmpty(var2)) {
                        break label1576;
                     }

                     var5 = com.umeng.umzid.a.a(var4);
                  } catch (Throwable var345) {
                     var10000 = var345;
                     boolean var361 = false;
                     break label1589;
                  }

                  if (var5 != null) {
                     try {
                        var357 = var5.edit();
                     } catch (Throwable var344) {
                        var10000 = var344;
                        boolean var362 = false;
                        break label1589;
                     }

                     if (var357 != null) {
                        try {
                           var357.putString("appkey", var2).commit();
                        } catch (Throwable var343) {
                           var10000 = var343;
                           boolean var363 = false;
                           break label1589;
                        }
                     }
                  }
               }

               String var358;
               try {
                  var358 = com.umeng.umzid.c.a(var4);
               } catch (Throwable var342) {
                  var10000 = var342;
                  boolean var364 = false;
                  break label1589;
               }

               label1594: {
                  label1557:
                  if (var358 != null) {
                     try {
                        if (TextUtils.isEmpty(var358)) {
                           break label1557;
                        }
                     } catch (Throwable var341) {
                        var10000 = var341;
                        boolean var365 = false;
                        break label1589;
                     }

                     try {
                        Runnable var351 = new Runnable(this, var4) {
                           public final Context a;
                           public final ZIDManager b;

                           {
                              this.b = var1;
                              this.a = var2;
                           }

                           // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
                           // $VF: Could not inline inconsistent finally blocks
                           // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                           @Override
                           public void run() {
                              ZIDManager var4 = this.b;
                              Context var5 = this.a;
                              if (!var4.b) {
                                 label2275: {
                                    String var2;
                                    JSONObject var6;
                                    String var430;
                                    label2269: {
                                       var4.b = true;
                                       var6 = new JSONObject();
                                       var2 = "";
                                       if (var5 != null) {
                                          try {
                                             var1 = com.umeng.umzid.a.a(var5);
                                          } catch (Throwable var429) {
                                             boolean var10001 = false;
                                             break label2275;
                                          }

                                          if (var1 != null) {
                                             try {
                                                var430 = var1.getString("zdata", null);
                                                break label2269;
                                             } catch (Throwable var428) {
                                                boolean var445 = false;
                                                break label2275;
                                             }
                                          }
                                       }

                                       var430 = "";
                                    }

                                    String var7;
                                    try {
                                       var7 = Spy.getID();
                                       var6.put("zdata", var7);
                                       var6.put("old_zdata", var430);
                                    } catch (Throwable var427) {
                                       boolean var446 = false;
                                       break label2275;
                                    }

                                    label2256: {
                                       if (var5 != null) {
                                          try {
                                             var431 = com.umeng.umzid.a.a(var5);
                                          } catch (Throwable var425) {
                                             boolean var447 = false;
                                             break label2275;
                                          }

                                          if (var431 != null) {
                                             String var3;
                                             try {
                                                var3 = var431.getString("oaid", "");
                                             } catch (Throwable var424) {
                                                boolean var448 = false;
                                                break label2275;
                                             }

                                             var430 = var3;

                                             try {
                                                if (com.umeng.umzid.c.c(var3)) {
                                                   var430 = com.umeng.umzid.c.a(var3);
                                                }
                                                break label2256;
                                             } catch (Throwable var426) {
                                                boolean var449 = false;
                                                break label2275;
                                             }
                                          }
                                       }

                                       var430 = "";
                                    }

                                    String var8;
                                    try {
                                       var8 = com.umeng.umzid.c.c(var5);
                                       var6.put("old_oaid", var430);
                                       var6.put("oaid", var8);
                                    } catch (Throwable var423) {
                                       boolean var450 = false;
                                       break label2275;
                                    }

                                    label2237: {
                                       if (var5 != null) {
                                          try {
                                             var433 = com.umeng.umzid.a.a(var5);
                                          } catch (Throwable var421) {
                                             boolean var451 = false;
                                             break label2275;
                                          }

                                          if (var433 != null) {
                                             String var443;
                                             try {
                                                var443 = var433.getString("mac", "");
                                             } catch (Throwable var420) {
                                                boolean var452 = false;
                                                break label2275;
                                             }

                                             var430 = var443;

                                             try {
                                                if (com.umeng.umzid.c.c(var443)) {
                                                   var430 = com.umeng.umzid.c.a(var443);
                                                }
                                                break label2237;
                                             } catch (Throwable var422) {
                                                boolean var453 = false;
                                                break label2275;
                                             }
                                          }
                                       }

                                       var430 = "";
                                    }

                                    String var444;
                                    try {
                                       var444 = com.umeng.umzid.c.b(var5);
                                       var6.put("mac", var444);
                                       var6.put("old_mac", var430);
                                       var4.a(var5, var6);
                                       var6.put("aaid", com.umeng.umzid.c.a(var5));
                                    } catch (Throwable var419) {
                                       boolean var454 = false;
                                       break label2275;
                                    }

                                    label2218: {
                                       if (var5 != null) {
                                          try {
                                             var435 = com.umeng.umzid.a.a(var5);
                                          } catch (Throwable var418) {
                                             boolean var455 = false;
                                             break label2275;
                                          }

                                          if (var435 != null) {
                                             try {
                                                var430 = var435.getString("uabc", "");
                                                break label2218;
                                             } catch (Throwable var417) {
                                                boolean var456 = false;
                                                break label2275;
                                             }
                                          }
                                       }

                                       var430 = "";
                                    }

                                    try {
                                       var6.put("uabc", var430);
                                    } catch (Throwable var416) {
                                       boolean var457 = false;
                                       break label2275;
                                    }

                                    var430 = var2;
                                    if (var5 != null) {
                                       SharedPreferences var9;
                                       try {
                                          var9 = com.umeng.umzid.a.a(var5);
                                       } catch (Throwable var415) {
                                          boolean var458 = false;
                                          break label2275;
                                       }

                                       var430 = var2;
                                       if (var9 != null) {
                                          try {
                                             var430 = var9.getString("resetToken", "");
                                          } catch (Throwable var414) {
                                             boolean var459 = false;
                                             break label2275;
                                          }
                                       }
                                    }

                                    try {
                                       if (!TextUtils.isEmpty(var430)) {
                                          var6.put("resetToken", var430);
                                       }
                                    } catch (Throwable var413) {
                                       boolean var460 = false;
                                       break label2275;
                                    }

                                    try {
                                       var2 = com.umeng.umzid.a.a("https://aaid.umeng.com/api/updateZdata", var6.toString());
                                       if (TextUtils.isEmpty(var2)) {
                                          break label2275;
                                       }

                                       var438 = new JSONObject(var2);
                                       if (!Boolean.valueOf(var438.optBoolean("suc"))) {
                                          break label2275;
                                       }

                                       com.umeng.umzid.c.f(var5, var7);
                                       com.umeng.umzid.c.a(var5, var444);
                                       com.umeng.umzid.c.b(var5, var8);
                                       var2 = var438.optString("aaid");
                                       if (!TextUtils.isEmpty(var2)) {
                                          com.umeng.umzid.c.e(var5, var2);
                                       }
                                    } catch (Throwable var412) {
                                       boolean var461 = false;
                                       break label2275;
                                    }

                                    try {
                                       var2 = var438.getString("uabc");
                                       if (!TextUtils.isEmpty(var2)) {
                                          com.umeng.umzid.c.d(var5, var2);
                                       }
                                    } catch (Throwable var411) {
                                       boolean var462 = false;
                                       break label2275;
                                    }

                                    label2190:
                                    try {
                                       var430 = var438.getString("resetToken");
                                       if (!TextUtils.isEmpty(var430)) {
                                          com.umeng.umzid.c.c(var5, var430);
                                       }
                                    } catch (Throwable var410) {
                                       boolean var463 = false;
                                       break label2190;
                                    }
                                 }

                                 var4.b = false;
                              }
                           }
                        };
                        com.umeng.umzid.b.a(var351);
                     } catch (Throwable var340) {
                        var10000 = var340;
                        boolean var366 = false;
                        break label1589;
                     }

                     if (var3 != null) {
                        try {
                           var3.onSuccess(var358);
                        } catch (Throwable var339) {
                           var10000 = var339;
                           boolean var367 = false;
                           break label1589;
                        }
                     }
                     break label1594;
                  }

                  try {
                     Runnable var352 = new Runnable(this, var4, var3) {
                        public final Context a;
                        public final IZIDCompletionCallback b;
                        public final ZIDManager c;

                        {
                           this.c = var1;
                           this.a = var2;
                           this.b = var3;
                        }

                        @Override
                        public void run() {
                           String var1 = ZIDManager.a(this.c, this.a);
                           if (TextUtils.isEmpty(var1)) {
                              IZIDCompletionCallback var3 = this.b;
                              if (var3 != null) {
                                 var3.onFailure("1002", "获取zid失败");
                              }
                           } else {
                              IZIDCompletionCallback var2 = this.b;
                              if (var2 != null) {
                                 var2.onSuccess(var1);
                              }
                           }
                        }
                     };
                     com.umeng.umzid.b.a(var352);
                  } catch (Throwable var338) {
                     var10000 = var338;
                     boolean var368 = false;
                     break label1589;
                  }
               }

               var2 = "";

               try {
                  var355 = com.umeng.umzid.a.a(var1);
               } catch (Throwable var337) {
                  var10000 = var337;
                  boolean var369 = false;
                  break label1589;
               }

               if (var355 != null) {
                  try {
                     var2 = var355.getString("uuid", "");
                  } catch (Throwable var336) {
                     var10000 = var336;
                     boolean var370 = false;
                     break label1589;
                  }
               }

               label1592: {
                  try {
                     if (!TextUtils.isEmpty(var2)) {
                        break label1592;
                     }
                  } catch (Throwable var335) {
                     var10000 = var335;
                     boolean var371 = false;
                     break label1589;
                  }

                  var2 = "";

                  try {
                     var356 = com.umeng.umzid.a.a(var1);
                     var348 = UUID.randomUUID();
                  } catch (Throwable var334) {
                     var10000 = var334;
                     boolean var372 = false;
                     break label1589;
                  }

                  try {
                     var349 = var348.toString();
                  } finally {
                     ;
                  }

                  if (var356 != null) {
                     try {
                        var356.edit().putString("uuid", var349).commit();
                     } catch (Throwable var333) {
                        var10000 = var333;
                        boolean var373 = false;
                        break label1589;
                     }
                  }
               }

               // $VF: monitorexit
               return;
            }

            if (var3 != null) {
               try {
                  var3.onFailure("1003", "传入参数appkey为空");
               } catch (Throwable var332) {
                  var10000 = var332;
                  boolean var374 = false;
                  break label1589;
               }
            }

            // $VF: monitorexit
            return;
         }
      }

      Throwable var350 = var10000;
      // $VF: monitorexit
      throw var350;
   }
}
