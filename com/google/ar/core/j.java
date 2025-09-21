package com.google.ar.core;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender.SendIntentException;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.SystemClock;
import android.os.Build.VERSION;
import android.util.Log;
import com.google.ar.core.exceptions.FatalException;
import com.google.ar.core.exceptions.UnavailableDeviceNotCompatibleException;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;

final class j extends ArCoreApk {
   private static final j c = new j();
   Exception a;
   boolean b = true;
   private boolean d;
   private int e;
   private long f;
   private ArCoreApk.Availability g;
   private boolean h;
   private u i;
   private boolean j;
   private boolean k;
   private int l;

   public static j a() {
      return c;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static int g(Context var0) {
      int var2;
      try {
         var5 = var0.getPackageManager().getPackageInfo("com.google.ar.core", 4);
         var2 = var5.versionCode;
      } catch (NameNotFoundException var4) {
         boolean var10001 = false;
         return -1;
      }

      int var1 = var2;
      if (var2 == 0) {
         try {
            if (var5.services == null) {
               return -1;
            }

            var1 = var5.services.length;
         } catch (NameNotFoundException var3) {
            boolean var7 = false;
            return -1;
         }

         if (var1 == 0) {
            return -1;
         }

         var1 = 0;
      }

      return var1;
   }

   private final void h(Context param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: monitorenter
      // 002: aload 0
      // 003: getfield com/google/ar/core/j.j Z
      // 006: istore 4
      // 008: iload 4
      // 00a: ifeq 010
      // 00d: aload 0
      // 00e: monitorexit
      // 00f: return
      // 010: aload 1
      // 011: invokevirtual android/content/Context.getPackageManager ()Landroid/content/pm/PackageManager;
      // 014: astore 5
      // 016: aload 1
      // 017: invokevirtual android/content/Context.getPackageName ()Ljava/lang/String;
      // 01a: astore 7
      // 01c: aload 5
      // 01e: aload 7
      // 020: sipush 128
      // 023: invokevirtual android/content/pm/PackageManager.getApplicationInfo (Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;
      // 026: getfield android/content/pm/ApplicationInfo.metaData Landroid/os/Bundle;
      // 029: astore 1
      // 02a: aload 1
      // 02b: ldc "com.google.ar.core"
      // 02d: invokevirtual android/os/Bundle.containsKey (Ljava/lang/String;)Z
      // 030: ifeq 0e7
      // 033: aload 1
      // 034: ldc "com.google.ar.core"
      // 036: invokevirtual android/os/Bundle.getString (Ljava/lang/String;)Ljava/lang/String;
      // 039: astore 6
      // 03b: aload 6
      // 03d: invokevirtual java/lang/Object.getClass ()Ljava/lang/Class;
      // 040: pop
      // 041: aload 0
      // 042: aload 6
      // 044: ldc "required"
      // 046: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 049: putfield com/google/ar/core/j.k Z
      // 04c: aload 1
      // 04d: ldc "com.google.ar.core.min_apk_version"
      // 04f: invokevirtual android/os/Bundle.containsKey (Ljava/lang/String;)Z
      // 052: ifeq 0db
      // 055: aload 0
      // 056: aload 1
      // 057: ldc "com.google.ar.core.min_apk_version"
      // 059: invokevirtual android/os/Bundle.getInt (Ljava/lang/String;)I
      // 05c: putfield com/google/ar/core/j.l I
      // 05f: aload 5
      // 061: aload 7
      // 063: bipush 1
      // 064: invokevirtual android/content/pm/PackageManager.getPackageInfo (Ljava/lang/String;I)Landroid/content/pm/PackageInfo;
      // 067: getfield android/content/pm/PackageInfo.activities [Landroid/content/pm/ActivityInfo;
      // 06a: astore 5
      // 06c: ldc com/google/ar/core/InstallActivity
      // 06e: invokevirtual java/lang/Class.getCanonicalName ()Ljava/lang/String;
      // 071: astore 1
      // 072: aload 5
      // 074: arraylength
      // 075: istore 3
      // 076: bipush 0
      // 077: istore 2
      // 078: iload 2
      // 079: iload 3
      // 07a: if_icmpge 09d
      // 07d: aload 1
      // 07e: aload 5
      // 080: iload 2
      // 081: aaload
      // 082: getfield android/content/pm/ActivityInfo.name Ljava/lang/String;
      // 085: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 088: istore 4
      // 08a: iload 4
      // 08c: ifeq 097
      // 08f: aload 0
      // 090: bipush 1
      // 091: putfield com/google/ar/core/j.j Z
      // 094: aload 0
      // 095: monitorexit
      // 096: return
      // 097: iinc 2 1
      // 09a: goto 078
      // 09d: new com/google/ar/core/exceptions/FatalException
      // 0a0: astore 5
      // 0a2: aload 1
      // 0a3: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0a6: astore 1
      // 0a7: aload 1
      // 0a8: invokevirtual java/lang/String.length ()I
      // 0ab: ifeq 0b8
      // 0ae: ldc "Application manifest must contain activity "
      // 0b0: aload 1
      // 0b1: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 0b4: astore 1
      // 0b5: goto 0c2
      // 0b8: new java/lang/String
      // 0bb: dup
      // 0bc: ldc "Application manifest must contain activity "
      // 0be: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 0c1: astore 1
      // 0c2: aload 5
      // 0c4: aload 1
      // 0c5: invokespecial com/google/ar/core/exceptions/FatalException.<init> (Ljava/lang/String;)V
      // 0c8: aload 5
      // 0ca: athrow
      // 0cb: astore 5
      // 0cd: new com/google/ar/core/exceptions/FatalException
      // 0d0: astore 1
      // 0d1: aload 1
      // 0d2: ldc "Could not load application package info"
      // 0d4: aload 5
      // 0d6: invokespecial com/google/ar/core/exceptions/FatalException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 0d9: aload 1
      // 0da: athrow
      // 0db: new com/google/ar/core/exceptions/FatalException
      // 0de: astore 1
      // 0df: aload 1
      // 0e0: ldc "Application manifest must contain meta-data com.google.ar.core.min_apk_version"
      // 0e2: invokespecial com/google/ar/core/exceptions/FatalException.<init> (Ljava/lang/String;)V
      // 0e5: aload 1
      // 0e6: athrow
      // 0e7: new com/google/ar/core/exceptions/FatalException
      // 0ea: astore 1
      // 0eb: aload 1
      // 0ec: ldc "Application manifest must contain meta-data com.google.ar.core"
      // 0ee: invokespecial com/google/ar/core/exceptions/FatalException.<init> (Ljava/lang/String;)V
      // 0f1: aload 1
      // 0f2: athrow
      // 0f3: astore 1
      // 0f4: new com/google/ar/core/exceptions/FatalException
      // 0f7: astore 5
      // 0f9: aload 5
      // 0fb: ldc "Could not load application package metadata"
      // 0fd: aload 1
      // 0fe: invokespecial com/google/ar/core/exceptions/FatalException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 101: aload 5
      // 103: athrow
      // 104: astore 1
      // 105: aload 0
      // 106: monitorexit
      // 107: aload 1
      // 108: athrow
   }

   private static boolean i() {
      return VERSION.SDK_INT >= 24;
   }

   private final boolean j(Context var1) {
      this.h(var1);
      return this.k;
   }

   private static final ArCoreApk.InstallStatus k(Activity var0) throws UnavailableDeviceNotCompatibleException, UnavailableUserDeclinedInstallationException {
      PendingIntent var1 = ag.a(var0);
      if (var1 != null) {
         try {
            Log.i("ARCore-ArCoreApk", "Starting setup activity");
            var0.startIntentSender(var1.getIntentSender(), null, 0, 0, 0);
            return ArCoreApk.InstallStatus.INSTALL_REQUESTED;
         } catch (SendIntentException var2) {
            var4 = var2;
         } catch (RuntimeException var3) {
            var4 = var3;
         }

         Log.w("ARCore-ArCoreApk", "Setup activity launch failed", (Throwable)var4);
      }

      return ArCoreApk.InstallStatus.INSTALLED;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   final u b(Context var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.i == null) {
            u var2 = new u(null);
            var2.a(var1.getApplicationContext());
            this.i = var2;
         }

         var5 = this.i;
      } finally {
         // $VF: monitorexit
      }

      return var5;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final ArCoreApk.Availability checkAvailability(Context var1) {
      if (!i()) {
         return ArCoreApk.Availability.UNSUPPORTED_DEVICE_NOT_CAPABLE;
      } else {
         FatalException var10000;
         label1272: {
            label1292: {
               try {
                  if (!this.e(var1)) {
                     break label1292;
                  }

                  this.d();
               } catch (FatalException var218) {
                  var10000 = var218;
                  boolean var10001 = false;
                  break label1272;
               }

               label1275: {
                  label1258: {
                     try {
                        if (ag.a(var1) != null) {
                           ArCoreApk.Availability var245 = ArCoreApk.Availability.SUPPORTED_APK_TOO_OLD;
                           return var245;
                        }
                     } catch (UnavailableDeviceNotCompatibleException var216) {
                        boolean var228 = false;
                        break label1275;
                     } catch (RuntimeException | UnavailableUserDeclinedInstallationException var217) {
                        boolean var227 = false;
                        break label1258;
                     }

                     try {
                        ArCoreApk.Availability var244 = ArCoreApk.Availability.SUPPORTED_INSTALLED;
                        return var244;
                     } catch (UnavailableDeviceNotCompatibleException var214) {
                        boolean var231 = false;
                        break label1275;
                     } catch (RuntimeException | UnavailableUserDeclinedInstallationException var215) {
                        boolean var229 = false;
                     }
                  }

                  try {
                     return ArCoreApk.Availability.UNKNOWN_ERROR;
                  } catch (FatalException var213) {
                     var10000 = var213;
                     boolean var230 = false;
                     break label1272;
                  }
               }

               try {
                  var219 = ArCoreApk.Availability.UNSUPPORTED_DEVICE_NOT_CAPABLE;
               } catch (FatalException var212) {
                  var10000 = var212;
                  boolean var232 = false;
                  break label1272;
               }

               return var219;
            }

            synchronized (this){} // $VF: monitorenter 

            label1276: {
               ArCoreApk.Availability var2;
               try {
                  var2 = this.g;
               } catch (Throwable var206) {
                  var10000 = var206;
                  boolean var233 = false;
                  break label1276;
               }

               label1281: {
                  if (var2 != null) {
                     try {
                        if (!var2.isUnknown()) {
                           break label1281;
                        }
                     } catch (Throwable var211) {
                        var10000 = var211;
                        boolean var234 = false;
                        break label1276;
                     }
                  }

                  try {
                     if (this.h) {
                        break label1281;
                     }

                     this.h = true;
                     var225 = new i(this);
                     if (this.e(var1)) {
                        var225.a(ArCoreApk.Availability.SUPPORTED_INSTALLED);
                        break label1281;
                     }
                  } catch (Throwable var210) {
                     var10000 = var210;
                     boolean var235 = false;
                     break label1276;
                  }

                  try {
                     if (g(var1) != -1) {
                        var225.a(ArCoreApk.Availability.SUPPORTED_APK_TOO_OLD);
                        break label1281;
                     }
                  } catch (Throwable var209) {
                     var10000 = var209;
                     boolean var236 = false;
                     break label1276;
                  }

                  try {
                     if (this.j(var1)) {
                        var225.a(ArCoreApk.Availability.SUPPORTED_NOT_INSTALLED);
                        break label1281;
                     }
                  } catch (Throwable var208) {
                     var10000 = var208;
                     boolean var237 = false;
                     break label1276;
                  }

                  try {
                     this.b(var1).b(var1, var225);
                  } catch (Throwable var205) {
                     var10000 = var205;
                     boolean var238 = false;
                     break label1276;
                  }
               }

               try {
                  var221 = this.g;
               } catch (Throwable var204) {
                  var10000 = var204;
                  boolean var239 = false;
                  break label1276;
               }

               if (var221 != null) {
                  label1192:
                  try {
                     // $VF: monitorexit
                     return var221;
                  } catch (Throwable var202) {
                     var10000 = var202;
                     boolean var242 = false;
                     break label1192;
                  }
               } else {
                  label1283: {
                     try {
                        if (this.h) {
                           ArCoreApk.Availability var223 = ArCoreApk.Availability.UNKNOWN_CHECKING;
                           // $VF: monitorexit
                           return var223;
                        }
                     } catch (Throwable var207) {
                        var10000 = var207;
                        boolean var240 = false;
                        break label1283;
                     }

                     label1194:
                     try {
                        Log.e("ARCore-ArCoreApk", "request not running but result is null?");
                        ArCoreApk.Availability var222 = ArCoreApk.Availability.UNKNOWN_ERROR;
                        // $VF: monitorexit
                        return var222;
                     } catch (Throwable var203) {
                        var10000 = var203;
                        boolean var241 = false;
                        break label1194;
                     }
                  }
               }
            }

            while (true) {
               Throwable var224 = var10000;

               try {
                  // $VF: monitorexit
                  throw var224;
               } catch (Throwable var201) {
                  var10000 = var201;
                  boolean var243 = false;
                  continue;
               }
            }
         }

         FatalException var220 = var10000;
         Log.e("ARCore-ArCoreApk", "Error while checking app details and ARCore status", var220);
         return ArCoreApk.Availability.UNKNOWN_ERROR;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   final void d() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label104: {
         try {
            if (this.a == null) {
               this.e = 0;
            }
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label104;
         }

         u var1;
         try {
            this.d = false;
            var1 = this.i;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var15 = false;
            break label104;
         }

         if (var1 == null) {
            // $VF: monitorexit
            return;
         }

         try {
            var1.c();
            this.i = null;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var16 = false;
            break label104;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var14 = var10000;
      // $VF: monitorexit
      throw var14;
   }

   final boolean e(Context var1) {
      this.h(var1);
      return g(var1) == 0 || g(var1) >= this.l;
   }

   @Override
   public final ArCoreApk.InstallStatus requestInstall(Activity var1, boolean var2) throws UnavailableDeviceNotCompatibleException, UnavailableUserDeclinedInstallationException {
      ArCoreApk.InstallBehavior var3;
      if (this.j(var1)) {
         var3 = ArCoreApk.InstallBehavior.REQUIRED;
      } else {
         var3 = ArCoreApk.InstallBehavior.OPTIONAL;
      }

      ArCoreApk.UserMessageType var4;
      if (this.j(var1)) {
         var4 = ArCoreApk.UserMessageType.APPLICATION;
      } else {
         var4 = ArCoreApk.UserMessageType.USER_ALREADY_INFORMED;
      }

      return this.requestInstall(var1, var2, var3, var4);
   }

   @Override
   public final ArCoreApk.InstallStatus requestInstall(Activity var1, boolean var2, ArCoreApk.InstallBehavior var3, ArCoreApk.UserMessageType var4) throws UnavailableDeviceNotCompatibleException, UnavailableUserDeclinedInstallationException {
      if (i()) {
         if (this.e(var1)) {
            this.d();
            return k(var1);
         } else if (this.d) {
            return ArCoreApk.InstallStatus.INSTALL_REQUESTED;
         } else {
            Exception var8 = this.a;
            if (var8 != null) {
               if (!var2) {
                  if (!(var8 instanceof UnavailableDeviceNotCompatibleException)) {
                     if (!(var8 instanceof UnavailableUserDeclinedInstallationException)) {
                        if (var8 instanceof RuntimeException) {
                           throw (RuntimeException)var8;
                        }

                        throw new RuntimeException("Unexpected exception type", var8);
                     }

                     throw (UnavailableUserDeclinedInstallationException)var8;
                  }

                  throw (UnavailableDeviceNotCompatibleException)var8;
               }

               Log.w("ARCore-ArCoreApk", "Clearing previous failure: ", var8);
               this.a = null;
            }

            long var6 = SystemClock.uptimeMillis();
            if (var6 - this.f > 5000L) {
               this.e = 0;
            }

            int var5 = this.e + 1;
            this.e = var5;
            this.f = var6;
            if (var5 <= 2) {
               try {
                  Intent var10 = new Intent(var1, InstallActivity.class);
                  var1.startActivity(var10.putExtra("message", var4).putExtra("behavior", var3));
               } catch (ActivityNotFoundException var9) {
                  throw new FatalException("Failed to launch InstallActivity", var9);
               }

               this.d = true;
               return ArCoreApk.InstallStatus.INSTALL_REQUESTED;
            } else {
               throw new FatalException("Requesting ARCore installation too rapidly.");
            }
         }
      } else {
         throw new UnavailableDeviceNotCompatibleException();
      }
   }
}
