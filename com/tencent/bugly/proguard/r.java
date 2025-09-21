package com.tencent.bugly.proguard;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import com.tencent.bugly.crashreport.biz.UserInfoBean;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import java.io.BufferedReader;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class r {
   private static boolean e;
   private Context a;
   private long b;
   private int c;
   private boolean d = true;

   public r(Context var1, boolean var2) {
      this.a = var1;
      this.d = var2;
   }

   private static int a(List<UserInfoBean> var0) {
      long var2 = System.currentTimeMillis();
      Iterator var5 = var0.iterator();
      int var1 = 0;

      while (var5.hasNext()) {
         UserInfoBean var4 = (UserInfoBean)var5.next();
         if (var4.e > var2 - 600000L && (var4.b == 1 || var4.b == 4 || var4.b == 3)) {
            var1++;
         }
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static UserInfoBean a(Cursor var0) {
      if (var0 == null) {
         return null;
      } else {
         Throwable var10000;
         label111: {
            byte[] var3;
            try {
               var3 = var0.getBlob(var0.getColumnIndex("_dt"));
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label111;
            }

            if (var3 == null) {
               return null;
            }

            long var1;
            try {
               var1 = var0.getLong(var0.getColumnIndex("_id"));
               var16 = ap.a(var3, UserInfoBean.CREATOR);
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var18 = false;
               break label111;
            }

            if (var16 != null) {
               try {
                  var16.a = var1;
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var19 = false;
                  break label111;
               }
            }

            return var16;
         }

         Throwable var17 = var10000;
         if (!al.a(var17)) {
            var17.printStackTrace();
         }

         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static List<UserInfoBean> a(String var0) {
      Throwable var119;
      label734: {
         label730: {
            Throwable var10000;
            label729: {
               label728: {
                  label727: {
                     try {
                        if (ap.b(var0)) {
                           break label727;
                        }
                     } catch (Throwable var116) {
                        var10000 = var116;
                        boolean var10001 = false;
                        break label729;
                     }

                     try {
                        StringBuilder var3 = new StringBuilder("_pc = '");
                        var3.append(var0);
                        var3.append("'");
                        var0 = var3.toString();
                        break label728;
                     } catch (Throwable var115) {
                        var10000 = var115;
                        boolean var126 = false;
                        break label729;
                     }
                  }

                  var0 = null;
               }

               label720:
               try {
                  var118 = w.a().a("t_ui", null, var0);
                  break label730;
               } catch (Throwable var114) {
                  var10000 = var114;
                  boolean var127 = false;
                  break label720;
               }
            }

            var119 = var10000;
            var118 = null;
            break label734;
         }

         if (var118 == null) {
            if (var118 != null) {
               var118.close();
            }

            return null;
         }

         Throwable var125;
         label735: {
            StringBuilder var4;
            try {
               var4 = new StringBuilder();
               var120 = new ArrayList();
            } catch (Throwable var111) {
               var125 = var111;
               boolean var128 = false;
               break label735;
            }

            while (true) {
               UserInfoBean var5;
               try {
                  if (!var118.moveToNext()) {
                     break;
                  }

                  var5 = a(var118);
               } catch (Throwable var113) {
                  var125 = var113;
                  boolean var129 = false;
                  break label735;
               }

               if (var5 != null) {
                  try {
                     var120.add(var5);
                  } catch (Throwable var110) {
                     var125 = var110;
                     boolean var131 = false;
                     break label735;
                  }
               } else {
                  boolean var46 = false /* VF: Semaphore variable */;

                  try {
                     var46 = true;
                     long var1 = var118.getLong(var118.getColumnIndex("_id"));
                     var4.append(" or _id = ");
                     var4.append(var1);
                     var46 = false;
                  } finally {
                     if (var46) {
                        try {
                           al.d("[Database] unknown id.");
                           continue;
                        } catch (Throwable var109) {
                           var125 = var109;
                           boolean var130 = false;
                           break label735;
                        }
                     }
                  }
               }
            }

            try {
               String var121 = var4.toString();
               if (var121.length() > 0) {
                  String var122 = var121.substring(4);
                  al.d("[Database] deleted %s error data %d", "t_ui", w.a().a("t_ui", var122));
               }
            } catch (Throwable var108) {
               var125 = var108;
               boolean var132 = false;
               break label735;
            }

            if (var118 != null) {
               var118.close();
            }

            return var120;
         }

         var119 = var125;
      }

      try {
         if (!al.a(var119)) {
            var119.printStackTrace();
         }
      } finally {
         if (var118 != null) {
            var118.close();
         }
      }

      return null;
   }

   private void a(UserInfoBean var1, boolean var2) {
      if (var1 != null) {
         if (!var2 && var1.b != 1) {
            List var5 = a(aa.a(this.a).d);
            if (var5 != null && var5.size() >= 20) {
               al.a("[UserInfo] There are too many user info in local: %d", var5.size());
               return;
            }
         }

         ContentValues var6 = b(var1);
         long var3 = w.a().a("t_ui", var6, null);
         if (var3 >= 0L) {
            al.c("[Database] insert %s success with ID: %d", "t_ui", var3);
            var1.a = var3;
         }
      }
   }

   private static void a(List<UserInfoBean> var0, List<UserInfoBean> var1) {
      int var6 = var0.size() - 20;
      if (var6 > 0) {
         byte var5 = 0;
         int var2 = 0;

         while (true) {
            int var3 = var5;
            if (var2 >= var0.size() - 1) {
               while (var3 < var6) {
                  var1.add(var0.get(var3));
                  var3++;
               }
               break;
            }

            var3 = var2 + 1;

            for (int var4 = var3; var4 < var0.size(); var4++) {
               if (((UserInfoBean)var0.get(var2)).e > ((UserInfoBean)var0.get(var4)).e) {
                  UserInfoBean var7 = (UserInfoBean)var0.get(var2);
                  var0.set(var2, var0.get(var4));
                  var0.set(var4, var7);
               }
            }

            var2 = var3;
         }
      }
   }

   private void a(List<UserInfoBean> var1, boolean var2) {
      if (!this.b(var2)) {
         long var4 = System.currentTimeMillis();

         for (UserInfoBean var17 : var1) {
            var17.f = var4;
            this.a(var17, true);
         }

         al.d("uploadCheck failed");
      } else {
         byte var3;
         if (this.c == 1) {
            var3 = 1;
         } else {
            var3 = 2;
         }

         Object var7 = null;
         bv var6 = (bv)var7;
         if (var1 != null) {
            if (var1.size() == 0) {
               var6 = (bv)var7;
            } else {
               aa var8 = aa.b();
               if (var8 == null) {
                  var6 = (bv)var7;
               } else {
                  var8.o();
                  var6 = new bv();
                  var6.b = var8.d;
                  var6.c = var8.g();
                  ArrayList var10 = new ArrayList();
                  Iterator var11 = var1.iterator();

                  while (var11.hasNext()) {
                     bu var9 = ae.a((UserInfoBean)var11.next());
                     if (var9 != null) {
                        var10.add(var9);
                     }
                  }

                  var6.d = var10;
                  var6.e = new HashMap<>();
                  Map var22 = var6.e;
                  StringBuilder var35 = new StringBuilder();
                  var8.getClass();
                  var22.put("A7", var35.toString());
                  var22 = var6.e;
                  StringBuilder var36 = new StringBuilder();
                  var36.append(aa.n());
                  var22.put("A6", var36.toString());
                  Map var37 = var6.e;
                  StringBuilder var24 = new StringBuilder();
                  var24.append(var8.m());
                  var37.put("A5", var24.toString());
                  var22 = var6.e;
                  StringBuilder var38 = new StringBuilder();
                  var38.append(var8.k());
                  var22.put("A2", var38.toString());
                  var22 = var6.e;
                  StringBuilder var39 = new StringBuilder();
                  var39.append(var8.k());
                  var22.put("A1", var39.toString());
                  Map var40 = var6.e;
                  StringBuilder var27 = new StringBuilder();
                  var27.append(var8.k);
                  var40.put("A24", var27.toString());
                  Map var41 = var6.e;
                  StringBuilder var28 = new StringBuilder();
                  var28.append(var8.l());
                  var41.put("A17", var28.toString());
                  Map var42 = var6.e;
                  StringBuilder var29 = new StringBuilder();
                  var29.append(var8.q());
                  var42.put("A15", var29.toString());
                  var22 = var6.e;
                  StringBuilder var43 = new StringBuilder();
                  var43.append(var8.r());
                  var22.put("A13", var43.toString());
                  Map var44 = var6.e;
                  StringBuilder var31 = new StringBuilder();
                  var31.append(var8.E);
                  var44.put("F08", var31.toString());
                  var22 = var6.e;
                  StringBuilder var45 = new StringBuilder();
                  var45.append(var8.F);
                  var22.put("F09", var45.toString());
                  Map var19 = var8.y();
                  if (var19 != null && var19.size() > 0) {
                     for (Entry var33 : var19.entrySet()) {
                        Map var47 = var6.e;
                        StringBuilder var46 = new StringBuilder("C04_");
                        var46.append((String)var33.getKey());
                        var47.put(var46.toString(), var33.getValue());
                     }
                  }

                  if (var3 != 1) {
                     if (var3 != 2) {
                        al.e("unknown up type %d ", Integer.valueOf(var3));
                        var6 = (bv)var7;
                     } else {
                        var6.a = 2;
                     }
                  } else {
                     var6.a = 1;
                  }
               }
            }
         }

         if (var6 == null) {
            al.d("[UserInfo] Failed to create UserInfoPackage.");
         } else {
            byte[] var15 = ae.a((m)var6);
            if (var15 == null) {
               al.d("[UserInfo] Failed to encode data.");
            } else {
               bq var16 = ae.a(this.a, 840, var15);
               if (var16 == null) {
                  al.d("[UserInfo] Request package is null.");
               } else {
                  ah var12 = new ah(this, var1) {
                     final List a;
                     final r b;

                     {
                        this.b = var1;
                        this.a = var2;
                     }

                     @Override
                     public final void a(boolean var1, String var2) {
                        if (var1) {
                           al.c("[UserInfo] Successfully uploaded user info.");
                           long var3 = System.currentTimeMillis();

                           for (UserInfoBean var6 : this.a) {
                              var6.f = var3;
                              this.b.a(var6, true);
                           }
                        }
                     }
                  };
                  var7 = ac.a().c().q;
                  String var21 = StrategyBean.a;
                  ai var34 = ai.a();
                  if (this.c == 1) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  var34.a(1001, var16, (String)var7, var21, var12, var2);
               }
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void a(boolean var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label928: {
         boolean var2;
         label923: {
            label929: {
               try {
                  if (!this.d) {
                     break label929;
                  }
               } catch (Throwable var161) {
                  var10000 = var161;
                  boolean var10001 = false;
                  break label928;
               }

               ai var4;
               try {
                  var4 = ai.a();
               } catch (Throwable var160) {
                  var10000 = var160;
                  boolean var169 = false;
                  break label928;
               }

               if (var4 != null) {
                  ac var5;
                  try {
                     var5 = ac.a();
                  } catch (Throwable var159) {
                     var10000 = var159;
                     boolean var170 = false;
                     break label928;
                  }

                  label908:
                  if (var5 != null) {
                     label920: {
                        boolean var3;
                        try {
                           if (!var5.b()) {
                              break label920;
                           }

                           var3 = var4.b(1001);
                        } catch (Throwable var162) {
                           var10000 = var162;
                           boolean var171 = false;
                           break label928;
                        }

                        if (!var3) {
                           break label908;
                        }
                     }

                     var2 = 1;
                     break label923;
                  }
               }
            }

            var2 = 0;
         }

         if (!var2) {
            // $VF: monitorexit
            return;
         }

         ArrayList var6;
         List var168;
         try {
            String var165 = aa.a(this.a).d;
            var6 = new ArrayList();
            var168 = a(var165);
         } catch (Throwable var158) {
            var10000 = var158;
            boolean var172 = false;
            break label928;
         }

         Object var166;
         label895: {
            if (var168 != null) {
               try {
                  a(var168, var6);
                  b(var168, var6);
                  var2 = a(var168);
               } catch (Throwable var157) {
                  var10000 = var157;
                  boolean var173 = false;
                  break label928;
               }

               var166 = var168;
               if (var2 > 15) {
                  try {
                     al.d("[UserInfo] Upload user info too many times in 10 min: %d", var2);
                  } catch (Throwable var156) {
                     var10000 = var156;
                     boolean var174 = false;
                     break label928;
                  }

                  var2 = (boolean)0;
                  var166 = var168;
                  break label895;
               }
            } else {
               try {
                  var166 = new ArrayList();
               } catch (Throwable var155) {
                  var10000 = var155;
                  boolean var175 = false;
                  break label928;
               }
            }

            var2 = (boolean)1;
         }

         try {
            if (var6.size() > 0) {
               b(var6);
            }
         } catch (Throwable var154) {
            var10000 = var154;
            boolean var176 = false;
            break label928;
         }

         label930: {
            if (var2) {
               try {
                  if (var166.size() != 0) {
                     break label930;
                  }
               } catch (Throwable var153) {
                  var10000 = var153;
                  boolean var177 = false;
                  break label928;
               }
            }

            try {
               al.c("[UserInfo] There is no user info in local database.");
            } catch (Throwable var152) {
               var10000 = var152;
               boolean var178 = false;
               break label928;
            }

            // $VF: monitorexit
            return;
         }

         try {
            al.c("[UserInfo] Upload user info(size: %d)", var166.size());
            this.a((List<UserInfoBean>)var166, var1);
         } catch (Throwable var151) {
            var10000 = var151;
            boolean var179 = false;
            break label928;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var167 = var10000;
      // $VF: monitorexit
      throw var167;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static ContentValues b(UserInfoBean var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            ContentValues var1 = new ContentValues();
            if (var0.a > 0L) {
               var1.put("_id", var0.a);
            }

            var1.put("_tm", var0.e);
            var1.put("_ut", var0.f);
            var1.put("_tp", var0.b);
            var1.put("_pc", var0.c);
            var1.put("_dt", ap.a(var0));
            return var1;
         } catch (Throwable var3) {
            if (!al.a(var3)) {
               var3.printStackTrace();
            }

            return null;
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void b(List<UserInfoBean> var0) {
      if (var0.size() != 0) {
         StringBuilder var3 = new StringBuilder();

         for (int var1 = 0; var1 < var0.size() && var1 < 50; var1++) {
            UserInfoBean var2 = (UserInfoBean)var0.get(var1);
            var3.append(" or _id = ");
            var3.append(var2.a);
         }

         String var7 = var3.toString();
         String var6 = var7;
         if (var7.length() > 0) {
            var6 = var7.substring(4);
         }

         var3.setLength(0);

         try {
            al.c("[Database] deleted %s data %d", "t_ui", w.a().a("t_ui", var6));
         } catch (Throwable var5) {
            if (!al.a(var5)) {
               var5.printStackTrace();
            }

            return;
         }
      }
   }

   private static void b(List<UserInfoBean> var0, List<UserInfoBean> var1) {
      Iterator var3 = var0.iterator();

      while (var3.hasNext()) {
         UserInfoBean var2 = (UserInfoBean)var3.next();
         if (var2.f != -1L) {
            var3.remove();
            if (var2.e < ap.b()) {
               var1.add(var2);
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean b(boolean var1) {
      boolean var6 = e;
      boolean var3 = true;
      boolean var4 = true;
      boolean var5 = true;
      if (!var6) {
         return true;
      } else {
         File var13 = new File(this.a.getFilesDir(), "bugly_last_us_up_tm");
         long var7 = System.currentTimeMillis();
         if (var1) {
            am.a(var13, String.valueOf(var7), 1024L, false);
            return true;
         } else {
            if (!var13.exists()) {
               am.a(var13, String.valueOf(var7), 1024L, false);
               var3 = var4;
            } else {
               label304: {
                  Exception var44;
                  label294: {
                     BufferedReader var11;
                     var11 = ap.a(var13);
                     var1 = var3;
                     label258:
                     if (var11 != null) {
                        label305: {
                           label297: {
                              long var9;
                              try {
                                 var9 = Long.valueOf(var11.readLine().trim());
                              } catch (Throwable var38) {
                                 var44 = var38;
                                 boolean var10001 = false;
                                 break label297;
                              }

                              boolean var2;
                              if (var7 >= var9 && var7 - var9 <= 86400000L) {
                                 var2 = true;
                              } else {
                                 var2 = false;
                              }

                              if (var2 && var7 - var9 < 300000L) {
                                 var1 = false;
                                 break label258;
                              }

                              label270:
                              try {
                                 am.a(var13, String.valueOf(var7), 1024L, false);
                                 break label305;
                              } catch (Throwable var37) {
                                 var44 = var37;
                                 boolean var45 = false;
                                 break label270;
                              }
                           }

                           Throwable var12 = var44;
                           boolean var20 = false /* VF: Semaphore variable */;

                           try {
                              var20 = true;
                              al.b(var12);
                              am.a(var13, String.valueOf(var7), 1024L, false);
                              var20 = false;
                           } finally {
                              if (var20) {
                                 if (var11 != null) {
                                    try {
                                       var11.close();
                                    } catch (Exception var33) {
                                       al.a(var33);
                                    }
                                 }
                              }
                           }

                           if (var11 == null) {
                              return var4;
                           }

                           var3 = var5;

                           try {
                              var11.close();
                           } catch (Exception var35) {
                              var44 = var35;
                              boolean var46 = false;
                              break label294;
                           }

                           return var4;
                        }

                        var1 = var3;
                     }

                     if (var11 == null) {
                        return var1;
                     }

                     var3 = var1;

                     try {
                        var11.close();
                        break label304;
                     } catch (Exception var36) {
                        var44 = var36;
                        boolean var47 = false;
                     }
                  }

                  Exception var41 = var44;
                  al.a(var41);
                  return var3;
               }

               var3 = var1;
            }

            return var3;
         }
      }
   }

   public final void a() {
      this.b = ap.b() + 86400000L;
      ak.a().a(new r.b(this), this.b - System.currentTimeMillis() + 5000L);
   }

   public final void a(int var1, boolean var2) {
      ac var4 = ac.a();
      byte var3 = 0;
      if (var4 != null && !var4.c().g && var1 != 1 && var1 != 3) {
         al.e("UserInfo is disable");
      } else {
         if (var1 == 1 || var1 == 3) {
            this.c++;
         }

         aa var5 = aa.a(this.a);
         UserInfoBean var6 = new UserInfoBean();
         var6.b = var1;
         var6.c = var5.d;
         var6.d = var5.f();
         var6.e = System.currentTimeMillis();
         var6.f = -1L;
         var6.n = var5.o;
         if (var1 == 1) {
            var3 = 1;
         }

         var6.o = var3;
         var6.l = var5.a();
         var6.m = var5.y;
         var6.g = var5.z;
         var6.h = var5.A;
         var6.i = var5.B;
         var6.k = var5.C;
         var6.r = var5.t();
         var6.s = var5.y();
         var6.p = var5.z();
         var6.q = var5.x;
         ak.a().a(new r.a(this, var6, var2), 0L);
      }
   }

   public final void a(long var1) {
      ak.a().a(new r.c(this, var1), var1);
   }

   public final void b() {
      ak var1 = ak.a();
      if (var1 != null) {
         var1.a(
            new Runnable(this) {
               final boolean a;
               final r b;

               {
                  this.b = var1;
                  this.a = false;
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public final void run() {
                  try {
                     this.b.a(this.a);
                  } catch (Throwable var3) {
                     al.a(var3);
                     return;
                  }
               }
            }
         );
      }
   }

   final class a implements Runnable {
      final r a;
      private boolean b;
      private UserInfoBean c;

      public a(r var1, UserInfoBean var2, boolean var3) {
         this.a = var1;
         this.c = var2;
         this.b = var3;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public final void run() {
         if (this.a.d) {
            Throwable var10000;
            label106: {
               UserInfoBean var1;
               try {
                  var1 = this.c;
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var10001 = false;
                  break label106;
               }

               if (var1 != null) {
                  try {
                     r.a(var1);
                     al.c("[UserInfo] Record user info.");
                     this.a.a(this.c, false);
                  } catch (Throwable var12) {
                     var10000 = var12;
                     boolean var15 = false;
                     break label106;
                  }
               }

               label94:
               try {
                  if (this.b) {
                     this.a.b();
                  }

                  return;
               } catch (Throwable var11) {
                  var10000 = var11;
                  boolean var16 = false;
                  break label94;
               }
            }

            Throwable var14 = var10000;
            if (!al.a(var14)) {
               var14.printStackTrace();
            }
         }
      }
   }

   final class b implements Runnable {
      final r a;

      b(r var1) {
         this.a = var1;
      }

      @Override
      public final void run() {
         long var1 = System.currentTimeMillis();
         if (var1 < this.a.b) {
            ak.a().a(this.a.new b(this.a), this.a.b - var1 + 5000L);
         } else {
            this.a.a(3, false);
            this.a.a();
         }
      }
   }

   final class c implements Runnable {
      final r a;
      private long b;

      public c(r var1, long var2) {
         this.a = var1;
         this.b = 21600000L;
         this.b = var2;
      }

      @Override
      public final void run() {
         this.a.b();
         this.a.a(this.b);
      }
   }
}
