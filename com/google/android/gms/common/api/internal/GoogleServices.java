package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.common.R;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.internal.zzag;

@Deprecated
public final class GoogleServices {
   private static final Object zza = new Object();
   private static GoogleServices zzb;
   private final String zzc;
   private final Status zzd;
   private final boolean zze;
   private final boolean zzf;

   GoogleServices(Context var1) {
      Resources var5 = var1.getResources();
      int var2 = var5.getIdentifier("google_app_measurement_enable", "integer", var5.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
      boolean var4 = true;
      boolean var3 = true;
      if (var2 != 0) {
         var2 = var5.getInteger(var2);
         if (var2 != 0) {
            var4 = false;
         } else {
            var4 = true;
         }

         if (var2 == 0) {
            var3 = false;
         }

         this.zzf = var4;
      } else {
         this.zzf = false;
         var3 = var4;
      }

      this.zze = var3;
      String var6 = zzag.zzb(var1);
      String var9 = var6;
      if (var6 == null) {
         var9 = new StringResourceValueReader(var1).getString("google_app_id");
      }

      if (TextUtils.isEmpty(var9)) {
         this.zzd = new Status(10, "Missing google app id value from from string resources with name google_app_id.");
         this.zzc = null;
      } else {
         this.zzc = var9;
         this.zzd = Status.RESULT_SUCCESS;
      }
   }

   GoogleServices(String var1, boolean var2) {
      this.zzc = var1;
      this.zzd = Status.RESULT_SUCCESS;
      this.zze = var2;
      this.zzf = var2 ^ true;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static GoogleServices checkInitialized(String var0) {
      Object var2 = zza;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label115: {
         GoogleServices var3;
         try {
            var3 = zzb;
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label115;
         }

         if (var3 != null) {
            label109:
            try {
               // $VF: monitorexit
               return var3;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var27 = false;
               break label109;
            }
         } else {
            label111:
            try {
               int var1 = String.valueOf(var0).length();
               StringBuilder var4 = new StringBuilder(var1 + 34);
               var4.append("Initialize must be called before ");
               var4.append(var0);
               var4.append(".");
               IllegalStateException var26 = new IllegalStateException(var4.toString());
               throw var26;
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var28 = false;
               break label111;
            }
         }
      }

      while (true) {
         Throwable var25 = var10000;

         try {
            // $VF: monitorexit
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var29 = false;
            continue;
         }
      }
   }

   static void clearInstanceForTest() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: getstatic com/google/android/gms/common/api/internal/GoogleServices.zza Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: aconst_null
      // 07: putstatic com/google/android/gms/common/api/internal/GoogleServices.zzb Lcom/google/android/gms/common/api/internal/GoogleServices;
      // 0a: aload 1
      // 0b: monitorexit
      // 0c: return
      // 0d: astore 0
      // 0e: aload 1
      // 0f: monitorexit
      // 10: aload 0
      // 11: athrow
   }

   public static String getGoogleAppId() {
      return checkInitialized("getGoogleAppId").zzc;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Status initialize(Context var0) {
      Preconditions.checkNotNull(var0, "Context must not be null.");
      Object var1 = zza;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (zzb == null) {
               GoogleServices var2 = new GoogleServices(var0);
               zzb = var2;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            Status var16 = zzb.zzd;
            // $VF: monitorexit
            return var16;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var17 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var18 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Status initialize(Context var0, String var1, boolean var2) {
      Preconditions.checkNotNull(var0, "Context must not be null.");
      Preconditions.checkNotEmpty(var1, "App ID must be nonempty.");
      Object var24 = zza;
      synchronized (var24){} // $VF: monitorenter 

      Throwable var10000;
      label116: {
         GoogleServices var3;
         try {
            var3 = zzb;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var10001 = false;
            break label116;
         }

         if (var3 != null) {
            label110:
            try {
               Status var25 = var3.checkGoogleAppId(var1);
               // $VF: monitorexit
               return var25;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var29 = false;
               break label110;
            }
         } else {
            label112:
            try {
               var3 = new GoogleServices(var1, var2);
               zzb = var3;
               Status var27 = var3.zzd;
               // $VF: monitorexit
               return var27;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var30 = false;
               break label112;
            }
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var31 = false;
            continue;
         }
      }
   }

   public static boolean isMeasurementEnabled() {
      GoogleServices var0 = checkInitialized("isMeasurementEnabled");
      return var0.zzd.isSuccess() && var0.zze;
   }

   public static boolean isMeasurementExplicitlyDisabled() {
      return checkInitialized("isMeasurementExplicitlyDisabled").zzf;
   }

   Status checkGoogleAppId(String var1) {
      String var2 = this.zzc;
      if (var2 != null && !var2.equals(var1)) {
         var2 = this.zzc;
         StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 97);
         var3.append("Initialize was called with two different Google App IDs.  Only the first app ID will be used: '");
         var3.append(var2);
         var3.append("'.");
         return new Status(10, var3.toString());
      } else {
         return Status.RESULT_SUCCESS;
      }
   }
}
