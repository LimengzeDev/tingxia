package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Process;
import android.os.WorkSource;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.wrappers.Wrappers;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

public class WorkSourceUtil {
   private static final int zza = Process.myUid();
   private static final Method zzb;
   private static final Method zzc;
   private static final Method zzd;
   private static final Method zze;
   private static final Method zzf;
   private static final Method zzg;
   private static final Method zzh;
   private static final Method zzi;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static {
      Method var1 = null;
      Object var2 = null;

      Method var0;
      try {
         var0 = WorkSource.class.getMethod("add", int.class);
      } catch (Exception var5) {
         var0 = null;
      }

      label99: {
         zzb = var0;
         if (PlatformVersion.isAtLeastJellyBeanMR2()) {
            try {
               var0 = WorkSource.class.getMethod("add", int.class, String.class);
               break label99;
            } catch (Exception var11) {
            }
         }

         var0 = null;
      }

      zzc = var0;

      try {
         var0 = WorkSource.class.getMethod("size");
      } catch (Exception var4) {
         var0 = null;
      }

      zzd = var0;

      try {
         var0 = WorkSource.class.getMethod("get", int.class);
      } catch (Exception var3) {
         var0 = null;
      }

      label92: {
         zze = var0;
         if (PlatformVersion.isAtLeastJellyBeanMR2()) {
            try {
               var0 = WorkSource.class.getMethod("getName", int.class);
               break label92;
            } catch (Exception var10) {
            }
         }

         var0 = null;
      }

      label86: {
         zzf = var0;
         if (PlatformVersion.isAtLeastP()) {
            try {
               var0 = WorkSource.class.getMethod("createWorkChain");
               break label86;
            } catch (Exception var9) {
               Log.w("WorkSourceUtil", "Missing WorkChain API createWorkChain", var9);
            }
         }

         var0 = null;
      }

      label80: {
         zzg = var0;
         if (PlatformVersion.isAtLeastP()) {
            try {
               var0 = Class.forName("android.os.WorkSource$WorkChain").getMethod("addNode", int.class, String.class);
               break label80;
            } catch (Exception var8) {
               Log.w("WorkSourceUtil", "Missing WorkChain class", var8);
            }
         }

         var0 = null;
      }

      zzh = var0;
      var0 = (Method)var2;
      label74:
      if (PlatformVersion.isAtLeastP()) {
         var0 = var1;

         try {
            var1 = WorkSource.class.getMethod("isEmpty");
         } catch (Exception var7) {
            boolean var10001 = false;
            break label74;
         }

         var0 = var1;

         try {
            var1.setAccessible(true);
         } catch (Exception var6) {
            boolean var20 = false;
            break label74;
         }

         var0 = var1;
      }

      zzi = var0;
   }

   private WorkSourceUtil() {
   }

   public static void add(WorkSource var0, int var1, String var2) {
      Method var4 = zzc;
      if (var4 != null) {
         String var3 = var2;
         if (var2 == null) {
            var3 = "";
         }

         try {
            var4.invoke(var0, var1, var3);
         } catch (Exception var5) {
            Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", var5);
         }
      } else {
         Method var7 = zzb;
         if (var7 != null) {
            try {
               var7.invoke(var0, var1);
               return;
            } catch (Exception var6) {
               Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", var6);
            }
         }
      }
   }

   public static WorkSource fromPackage(Context var0, String var1) {
      if (var0 != null && var0.getPackageManager() != null && var1 != null) {
         try {
            var5 = Wrappers.packageManager(var0).getApplicationInfo(var1, 0);
         } catch (NameNotFoundException var3) {
            String var4;
            if (var1.length() != 0) {
               var4 = "Could not find package: ".concat(var1);
            } else {
               var4 = new String("Could not find package: ");
            }

            Log.e("WorkSourceUtil", var4);
            return null;
         }

         if (var5 == null) {
            String var7;
            if (var1.length() != 0) {
               var7 = "Could not get applicationInfo from package: ".concat(var1);
            } else {
               var7 = new String("Could not get applicationInfo from package: ");
            }

            Log.e("WorkSourceUtil", var7);
            return null;
         } else {
            int var2 = var5.uid;
            WorkSource var6 = new WorkSource();
            add(var6, var2, var1);
            return var6;
         }
      } else {
         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static WorkSource fromPackageAndModuleExperimentalPi(Context var0, String var1, String var2) {
      if (var0 != null && var0.getPackageManager() != null && var2 != null && var1 != null) {
         int var3 = -1;

         label70: {
            try {
               var12 = Wrappers.packageManager(var0).getApplicationInfo(var1, 0);
            } catch (NameNotFoundException var10) {
               String var11;
               if (var1.length() != 0) {
                  var11 = "Could not find package: ".concat(var1);
               } else {
                  var11 = new String("Could not find package: ");
               }

               Log.e("WorkSourceUtil", var11);
               break label70;
            }

            if (var12 == null) {
               String var13;
               if (var1.length() != 0) {
                  var13 = "Could not get applicationInfo from package: ".concat(var1);
               } else {
                  var13 = new String("Could not get applicationInfo from package: ");
               }

               Log.e("WorkSourceUtil", var13);
            } else {
               var3 = var12.uid;
            }
         }

         if (var3 < 0) {
            return null;
         } else {
            WorkSource var14 = new WorkSource();
            Method var6 = zzg;
            if (var6 != null) {
               Method var5 = zzh;
               if (var5 != null) {
                  Exception var10000;
                  label79: {
                     int var4;
                     try {
                        var16 = var6.invoke(var14);
                        var4 = zza;
                     } catch (Exception var9) {
                        var10000 = var9;
                        boolean var10001 = false;
                        break label79;
                     }

                     if (var3 != var4) {
                        try {
                           var5.invoke(var16, var3, var1);
                        } catch (Exception var8) {
                           var10000 = var8;
                           boolean var17 = false;
                           break label79;
                        }
                     }

                     try {
                        var5.invoke(var16, var4, var2);
                        return var14;
                     } catch (Exception var7) {
                        var10000 = var7;
                        boolean var18 = false;
                     }
                  }

                  Exception var15 = var10000;
                  Log.w("WorkSourceUtil", "Unable to assign chained blame through WorkSource", var15);
                  return var14;
               }
            }

            add(var14, var3, var1);
            return var14;
         }
      } else {
         Log.w("WorkSourceUtil", "Unexpected null arguments");
         return null;
      }
   }

   public static List<String> getNames(WorkSource var0) {
      ArrayList var5 = new ArrayList();
      int var1;
      if (var0 == null) {
         var1 = 0;
      } else {
         var1 = zza(var0);
      }

      if (var1 != 0) {
         for (int var2 = 0; var2 < var1; var2++) {
            Method var6 = zzf;
            Object var4 = null;
            String var3 = (String)var4;
            if (var6 != null) {
               try {
                  var3 = (String)var6.invoke(var0, var2);
               } catch (Exception var7) {
                  Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", var7);
                  var3 = (String)var4;
               }
            }

            if (!Strings.isEmptyOrWhitespace(var3)) {
               Preconditions.checkNotNull(var3);
               var5.add(var3);
            }
         }
      }

      return var5;
   }

   public static boolean hasWorkSourcePermission(Context var0) {
      if (var0 == null) {
         return false;
      } else {
         return var0.getPackageManager() == null
            ? false
            : Wrappers.packageManager(var0).checkPermission("android.permission.UPDATE_DEVICE_STATS", var0.getPackageName()) == 0;
      }
   }

   public static boolean isEmpty(WorkSource var0) {
      Method var2 = zzi;
      if (var2 != null) {
         try {
            Object var4 = var2.invoke(var0);
            Preconditions.checkNotNull(var4);
            return (Boolean)var4;
         } catch (Exception var3) {
            Log.e("WorkSourceUtil", "Unable to check WorkSource emptiness", var3);
         }
      }

      return zza(var0) == 0;
   }

   public static int zza(WorkSource var0) {
      Method var2 = zzd;
      if (var2 != null) {
         try {
            Object var4 = var2.invoke(var0);
            Preconditions.checkNotNull(var4);
            return (Integer)var4;
         } catch (Exception var3) {
            Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", var3);
         }
      }

      return 0;
   }
}
