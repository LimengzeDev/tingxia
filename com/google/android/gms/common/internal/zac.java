package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import androidx.core.os.ConfigurationCompat;
import com.google.android.gms.base.R;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import java.util.Locale;

public final class zac {
   private static final SimpleArrayMap<String, String> zaa = new SimpleArrayMap();
   private static Locale zab;

   public static String zaa(Context var0) {
      String var1 = var0.getPackageName();

      try {
         return Wrappers.packageManager(var0).getApplicationLabel(var1).toString();
      } catch (NullPointerException | NameNotFoundException var3) {
         String var4 = var0.getApplicationInfo().name;
         return TextUtils.isEmpty(var4) ? var1 : var4;
      }
   }

   public static String zab(Context var0) {
      return var0.getResources().getString(R.string.common_google_play_services_notification_channel_name);
   }

   public static String zac(Context var0, int var1) {
      Resources var2 = var0.getResources();
      if (var1 != 1) {
         if (var1 != 2) {
            return var1 != 3 ? var2.getString(17039370) : var2.getString(R.string.common_google_play_services_enable_button);
         } else {
            return var2.getString(R.string.common_google_play_services_update_button);
         }
      } else {
         return var2.getString(R.string.common_google_play_services_install_button);
      }
   }

   public static String zad(Context var0, int var1) {
      Resources var2 = var0.getResources();
      String var3 = zaa(var0);
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 != 5) {
                  if (var1 != 7) {
                     if (var1 != 9) {
                        if (var1 != 20) {
                           switch (var1) {
                              case 16:
                                 return zah(var0, "common_google_play_services_api_unavailable_text", var3);
                              case 17:
                                 return zah(var0, "common_google_play_services_sign_in_failed_text", var3);
                              case 18:
                                 return var2.getString(R.string.common_google_play_services_updating_text, new Object[]{var3});
                              default:
                                 return var2.getString(com.google.android.gms.common.R.string.common_google_play_services_unknown_issue, new Object[]{var3});
                           }
                        } else {
                           return zah(var0, "common_google_play_services_restricted_profile_text", var3);
                        }
                     } else {
                        return var2.getString(R.string.common_google_play_services_unsupported_text, new Object[]{var3});
                     }
                  } else {
                     return zah(var0, "common_google_play_services_network_error_text", var3);
                  }
               } else {
                  return zah(var0, "common_google_play_services_invalid_account_text", var3);
               }
            } else {
               return var2.getString(R.string.common_google_play_services_enable_text, new Object[]{var3});
            }
         } else {
            return DeviceProperties.isWearableWithoutPlayStore(var0)
               ? var2.getString(R.string.common_google_play_services_wear_update_text)
               : var2.getString(R.string.common_google_play_services_update_text, new Object[]{var3});
         }
      } else {
         return var2.getString(R.string.common_google_play_services_install_text, new Object[]{var3});
      }
   }

   public static String zae(Context var0, int var1) {
      return var1 != 6 && var1 != 19 ? zad(var0, var1) : zah(var0, "common_google_play_services_resolution_required_text", zaa(var0));
   }

   public static String zaf(Context var0, int var1) {
      String var2;
      if (var1 == 6) {
         var2 = zai(var0, "common_google_play_services_resolution_required_title");
      } else {
         var2 = zag(var0, var1);
      }

      return var2 == null ? var0.getResources().getString(R.string.common_google_play_services_notification_ticker) : var2;
   }

   public static String zag(Context var0, int var1) {
      Resources var2 = var0.getResources();
      switch (var1) {
         case 1:
            return var2.getString(R.string.common_google_play_services_install_title);
         case 2:
            return var2.getString(R.string.common_google_play_services_update_title);
         case 3:
            return var2.getString(R.string.common_google_play_services_enable_title);
         case 4:
         case 6:
         case 18:
            return null;
         case 5:
            Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
            return zai(var0, "common_google_play_services_invalid_account_title");
         case 7:
            Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
            return zai(var0, "common_google_play_services_network_error_title");
         case 8:
            Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
            return null;
         case 9:
            Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
            return null;
         case 10:
            Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
            return null;
         case 11:
            Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
            return null;
         case 12:
         case 13:
         case 14:
         case 15:
         case 19:
         default:
            StringBuilder var3 = new StringBuilder(33);
            var3.append("Unexpected error code ");
            var3.append(var1);
            Log.e("GoogleApiAvailability", var3.toString());
            return null;
         case 16:
            Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
            return null;
         case 17:
            Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
            return zai(var0, "common_google_play_services_sign_in_failed_title");
         case 20:
            Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
            return zai(var0, "common_google_play_services_restricted_profile_title");
      }
   }

   private static String zah(Context var0, String var1, String var2) {
      Resources var3 = var0.getResources();
      var1 = zai(var0, var1);
      String var4 = var1;
      if (var1 == null) {
         var4 = var3.getString(com.google.android.gms.common.R.string.common_google_play_services_unknown_issue);
      }

      return String.format(var3.getConfiguration().locale, var4, var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String zai(Context var0, String var1) {
      SimpleArrayMap var3 = zaa;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label1079: {
         try {
            Locale var4 = ConfigurationCompat.getLocales(var0.getResources().getConfiguration()).get(0);
            if (!var4.equals(zab)) {
               var3.clear();
               zab = var4;
            }
         } catch (Throwable var214) {
            var10000 = var214;
            boolean var10001 = false;
            break label1079;
         }

         String var220;
         try {
            var220 = (String)var3.get(var1);
         } catch (Throwable var213) {
            var10000 = var213;
            boolean var221 = false;
            break label1079;
         }

         if (var220 != null) {
            label1026:
            try {
               // $VF: monitorexit
               return var220;
            } catch (Throwable var202) {
               var10000 = var202;
               boolean var222 = false;
               break label1026;
            }
         } else {
            label1068: {
               try {
                  var215 = GooglePlayServicesUtil.getRemoteResource(var0);
               } catch (Throwable var212) {
                  var10000 = var212;
                  boolean var223 = false;
                  break label1068;
               }

               if (var215 == null) {
                  label1028:
                  try {
                     // $VF: monitorexit
                     return null;
                  } catch (Throwable var203) {
                     var10000 = var203;
                     boolean var224 = false;
                     break label1028;
                  }
               } else {
                  label1064: {
                     int var2;
                     try {
                        var2 = var215.getIdentifier(var1, "string", "com.google.android.gms");
                     } catch (Throwable var211) {
                        var10000 = var211;
                        boolean var225 = false;
                        break label1064;
                     }

                     label1061:
                     if (var2 == 0) {
                        label1039: {
                           try {
                              if (var1.length() != 0) {
                                 var216 = "Missing resource: ".concat(var1);
                                 break label1039;
                              }
                           } catch (Throwable var206) {
                              var10000 = var206;
                              boolean var226 = false;
                              break label1061;
                           }

                           try {
                              var216 = new String("Missing resource: ");
                           } catch (Throwable var205) {
                              var10000 = var205;
                              boolean var227 = false;
                              break label1061;
                           }
                        }

                        label1030:
                        try {
                           Log.w("GoogleApiAvailability", var216);
                           // $VF: monitorexit
                           return null;
                        } catch (Throwable var204) {
                           var10000 = var204;
                           boolean var228 = false;
                           break label1030;
                        }
                     } else {
                        label1060: {
                           label1059: {
                              label1082: {
                                 try {
                                    var217 = var215.getString(var2);
                                    if (!TextUtils.isEmpty(var217)) {
                                       break label1082;
                                    }

                                    if (var1.length() != 0) {
                                       var218 = "Got empty resource: ".concat(var1);
                                       break label1059;
                                    }
                                 } catch (Throwable var210) {
                                    var10000 = var210;
                                    boolean var229 = false;
                                    break label1060;
                                 }

                                 try {
                                    var218 = new String("Got empty resource: ");
                                    break label1059;
                                 } catch (Throwable var209) {
                                    var10000 = var209;
                                    boolean var230 = false;
                                    break label1060;
                                 }
                              }

                              try {
                                 var3.put(var1, var217);
                                 // $VF: monitorexit
                                 return var217;
                              } catch (Throwable var208) {
                                 var10000 = var208;
                                 boolean var232 = false;
                                 break label1060;
                              }
                           }

                           label1043:
                           try {
                              Log.w("GoogleApiAvailability", var218);
                              // $VF: monitorexit
                              return null;
                           } catch (Throwable var207) {
                              var10000 = var207;
                              boolean var231 = false;
                              break label1043;
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      while (true) {
         Throwable var219 = var10000;

         try {
            // $VF: monitorexit
            throw var219;
         } catch (Throwable var201) {
            var10000 = var201;
            boolean var233 = false;
            continue;
         }
      }
   }
}
