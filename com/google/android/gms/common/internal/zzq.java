package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Message;
import android.os.Handler.Callback;
import android.util.Log;
import java.util.HashMap;

final class zzq implements Callback {
   final zzr zza;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final boolean handleMessage(Message var1) {
      int var2 = var1.what;
      if (var2 != 0) {
         if (var2 != 1) {
            return false;
         } else {
            HashMap var174 = zzr.zzh(this.zza);
            synchronized (var174){} // $VF: monitorenter 

            Throwable var175;
            label910: {
               zzo var5;
               zzn var6;
               try {
                  var6 = (zzn)var1.obj;
                  var5 = (zzo)zzr.zzh(this.zza).get(var6);
               } catch (Throwable var158) {
                  var175 = var158;
                  boolean var180 = false;
                  break label910;
               }

               label877:
               if (var5 != null) {
                  ComponentName var172;
                  try {
                     if (var5.zza() != 3) {
                        break label877;
                     }

                     String var170 = String.valueOf(var6);
                     var2 = String.valueOf(var170).length();
                     StringBuilder var165 = new StringBuilder(var2 + 47);
                     var165.append("Timeout waiting for ServiceConnection callback ");
                     var165.append(var170);
                     Exception var171 = new Exception();
                     Log.e("GmsClientSupervisor", var165.toString(), var171);
                     var172 = var5.zzb();
                  } catch (Throwable var157) {
                     var175 = var157;
                     boolean var181 = false;
                     break label910;
                  }

                  ComponentName var166 = var172;
                  if (var172 == null) {
                     try {
                        var166 = var6.zzb();
                     } catch (Throwable var156) {
                        var175 = var156;
                        boolean var182 = false;
                        break label910;
                     }
                  }

                  var172 = var166;
                  if (var166 == null) {
                     try {
                        String var167 = var6.zzd();
                        Preconditions.checkNotNull(var167);
                        var172 = new ComponentName(var167, "unknown");
                     } catch (Throwable var155) {
                        var175 = var155;
                        boolean var183 = false;
                        break label910;
                     }
                  }

                  try {
                     var5.onServiceDisconnected(var172);
                  } catch (Throwable var154) {
                     var175 = var154;
                     boolean var184 = false;
                     break label910;
                  }
               }

               label863:
               try {
                  // $VF: monitorexit
                  return true;
               } catch (Throwable var153) {
                  var175 = var153;
                  boolean var185 = false;
                  break label863;
               }
            }

            while (true) {
               Throwable var168 = var175;

               try {
                  // $VF: monitorexit
                  throw var168;
               } catch (Throwable var151) {
                  var175 = var151;
                  boolean var186 = false;
                  continue;
               }
            }
         }
      } else {
         HashMap var3 = zzr.zzh(this.zza);
         synchronized (var3){} // $VF: monitorenter 

         Throwable var10000;
         label912: {
            zzo var4;
            try {
               var163 = (zzn)var1.obj;
               var4 = (zzo)zzr.zzh(this.zza).get(var163);
            } catch (Throwable var162) {
               var10000 = var162;
               boolean var10001 = false;
               break label912;
            }

            label899:
            if (var4 != null) {
               try {
                  if (!var4.zzi()) {
                     break label899;
                  }

                  if (var4.zzj()) {
                     var4.zzg("GmsClientSupervisor");
                  }
               } catch (Throwable var161) {
                  var10000 = var161;
                  boolean var176 = false;
                  break label912;
               }

               try {
                  zzr.zzh(this.zza).remove(var163);
               } catch (Throwable var160) {
                  var10000 = var160;
                  boolean var177 = false;
                  break label912;
               }
            }

            label888:
            try {
               // $VF: monitorexit
               return true;
            } catch (Throwable var159) {
               var10000 = var159;
               boolean var178 = false;
               break label888;
            }
         }

         while (true) {
            Throwable var164 = var10000;

            try {
               // $VF: monitorexit
               throw var164;
            } catch (Throwable var152) {
               var10000 = var152;
               boolean var179 = false;
               continue;
            }
         }
      }
   }
}
