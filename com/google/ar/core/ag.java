package com.google.ar.core;

import android.app.PendingIntent;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri.Builder;
import android.util.Log;
import com.google.ar.core.exceptions.UnavailableDeviceNotCompatibleException;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;

final class ag {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static PendingIntent a(Context var0) throws UnavailableDeviceNotCompatibleException, UnavailableUserDeclinedInstallationException {
      label101: {
         ReflectiveOperationException var28;
         label100: {
            label107: {
               try {
                  ContentResolver var1 = var0.getContentResolver();
                  Builder var2 = new Builder();
                  var19 = var1.call(
                     var2.scheme("content").authority("com.google.ar.core.services.arcorecontentprovider").path("").build(),
                     "getSetupIntent",
                     var0.getPackageName(),
                     null
                  );
               } catch (ReflectiveOperationException var17) {
                  var28 = var17;
                  boolean var29 = false;
                  break label100;
               } catch (RuntimeException var18) {
                  var10000 = var18;
                  boolean var10001 = false;
                  break label107;
               }

               if (var19 == null) {
                  return null;
               }

               PendingIntent var25;
               try {
                  var25 = (PendingIntent)var19.getParcelable("intent");
               } catch (ReflectiveOperationException var15) {
                  var28 = var15;
                  boolean var31 = false;
                  break label100;
               } catch (RuntimeException var16) {
                  var10000 = var16;
                  boolean var30 = false;
                  break label107;
               }

               if (var25 != null) {
                  return var25;
               }

               try {
                  var26 = var19.getString("exceptionType", "");
                  if (var26.isEmpty()) {
                     return null;
                  }
               } catch (ReflectiveOperationException var13) {
                  var28 = var13;
                  boolean var33 = false;
                  break label100;
               } catch (RuntimeException var14) {
                  var10000 = var14;
                  boolean var32 = false;
                  break label107;
               }

               label87: {
                  label86: {
                     try {
                        if (!var26.equals(UnavailableDeviceNotCompatibleException.class.getName())) {
                           if (var26.equals(UnavailableUserDeclinedInstallationException.class.getName())) {
                              break label86;
                           }

                           var27 = Class.forName(var26).asSubclass(RuntimeException.class);
                           var21 = var19.getString("exceptionText", null);
                           break label87;
                        }
                     } catch (ReflectiveOperationException var11) {
                        var28 = var11;
                        boolean var35 = false;
                        break label100;
                     } catch (RuntimeException var12) {
                        var10000 = var12;
                        boolean var34 = false;
                        break label107;
                     }

                     try {
                        UnavailableDeviceNotCompatibleException var20 = new UnavailableDeviceNotCompatibleException();
                        throw var20;
                     } catch (ReflectiveOperationException var9) {
                        var28 = var9;
                        boolean var37 = false;
                        break label100;
                     } catch (RuntimeException var10) {
                        var10000 = var10;
                        boolean var36 = false;
                        break label107;
                     }
                  }

                  try {
                     UnavailableUserDeclinedInstallationException var24 = new UnavailableUserDeclinedInstallationException();
                     throw var24;
                  } catch (ReflectiveOperationException var7) {
                     var28 = var7;
                     boolean var43 = false;
                     break label100;
                  } catch (RuntimeException var8) {
                     var10000 = var8;
                     boolean var42 = false;
                     break label107;
                  }
               }

               if (var21 != null) {
                  try {
                     RuntimeException var22 = (RuntimeException)var27.getConstructor(String.class).newInstance(var21);
                     throw var22;
                  } catch (ReflectiveOperationException var3) {
                     var28 = var3;
                     boolean var39 = false;
                     break label100;
                  } catch (RuntimeException var4) {
                     var10000 = var4;
                     boolean var38 = false;
                  }
               } else {
                  try {
                     RuntimeException var44 = (RuntimeException)var27.getConstructor().newInstance();
                     throw var44;
                  } catch (ReflectiveOperationException var5) {
                     var28 = var5;
                     boolean var41 = false;
                     break label100;
                  } catch (RuntimeException var6) {
                     var10000 = var6;
                     boolean var40 = false;
                  }
               }
            }

            var23 = var10000;
            break label101;
         }

         var23 = var28;
      }

      Log.i("ARCore-SetupContentResolver", "Post-install failed", (Throwable)var23);
      return null;
   }
}
