package com.lxj.xpopup.util;

import android.os.Build;
import android.os.Environment;
import android.os.Build.VERSION;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;

public final class FuckRomUtils {
   private static final String[] ROM_360 = new String[]{"360", "qiku"};
   private static final String[] ROM_COOLPAD = new String[]{"coolpad", "yulong"};
   private static final String[] ROM_GIONEE = new String[]{"gionee", "amigo"};
   private static final String[] ROM_GOOGLE = new String[]{"google"};
   private static final String[] ROM_HTC = new String[]{"htc"};
   private static final String[] ROM_HUAWEI = new String[]{"huawei"};
   private static final String[] ROM_LEECO = new String[]{"leeco", "letv"};
   private static final String[] ROM_LENOVO = new String[]{"lenovo"};
   private static final String[] ROM_LG = new String[]{"lg", "lge"};
   private static final String[] ROM_MEIZU = new String[]{"meizu"};
   private static final String[] ROM_MOTOROLA = new String[]{"motorola"};
   private static final String[] ROM_NUBIA = new String[]{"nubia"};
   private static final String[] ROM_ONEPLUS = new String[]{"oneplus"};
   private static final String[] ROM_OPPO = new String[]{"oppo"};
   private static final String[] ROM_SAMSUNG = new String[]{"samsung"};
   private static final String[] ROM_SMARTISAN = new String[]{"smartisan"};
   private static final String[] ROM_SONY = new String[]{"sony"};
   private static final String[] ROM_VIVO = new String[]{"vivo"};
   private static final String[] ROM_XIAOMI = new String[]{"xiaomi"};
   private static final String[] ROM_ZTE = new String[]{"zte"};
   private static final String UNKNOWN = "unknown";
   private static final String VERSION_PROPERTY_360 = "ro.build.uiversion";
   private static final String VERSION_PROPERTY_HUAWEI = "ro.build.version.emui";
   private static final String VERSION_PROPERTY_LEECO = "ro.letv.release.version";
   private static final String VERSION_PROPERTY_NUBIA = "ro.build.rom.id";
   private static final String VERSION_PROPERTY_ONEPLUS = "ro.rom.version";
   private static final String VERSION_PROPERTY_OPPO = "ro.build.version.opporom";
   private static final String VERSION_PROPERTY_VIVO = "ro.vivo.os.build.display.id";
   private static final String VERSION_PROPERTY_XIAOMI = "ro.build.version.incremental";
   private static final String VERSION_PROPERTY_ZTE = "ro.build.MiFavor_version";
   private static FuckRomUtils.RomInfo bean = null;

   private FuckRomUtils() {
      throw new UnsupportedOperationException("u can't instantiate me...");
   }

   private static String getBrand() {
      try {
         String var0 = Build.BRAND;
         if (!TextUtils.isEmpty(var0)) {
            return var0.toLowerCase();
         }
      } finally {
         return "unknown";
      }

      return "unknown";
   }

   private static String getManufacturer() {
      try {
         String var0 = Build.MANUFACTURER;
         if (!TextUtils.isEmpty(var0)) {
            return var0.toLowerCase();
         }
      } finally {
         return "unknown";
      }

      return "unknown";
   }

   public static FuckRomUtils.RomInfo getRomInfo() {
      FuckRomUtils.RomInfo var0 = bean;
      if (var0 != null) {
         return var0;
      } else {
         bean = new FuckRomUtils.RomInfo();
         String var3 = getBrand();
         String var1 = getManufacturer();
         String[] var2 = ROM_HUAWEI;
         if (isRightRom(var3, var1, var2)) {
            bean.name = var2[0];
            String var4 = getRomVersion("ro.build.version.emui");
            String[] var5 = var4.split("_");
            if (var5.length > 1) {
               bean.version = var5[1];
            } else {
               bean.version = var4;
            }

            return bean;
         } else {
            var2 = ROM_VIVO;
            if (isRightRom(var3, var1, var2)) {
               bean.name = var2[0];
               bean.version = getRomVersion("ro.vivo.os.build.display.id");
               return bean;
            } else {
               var2 = ROM_XIAOMI;
               if (isRightRom(var3, var1, var2)) {
                  bean.name = var2[0];
                  bean.version = getRomVersion("ro.build.version.incremental");
                  return bean;
               } else {
                  var2 = ROM_OPPO;
                  if (isRightRom(var3, var1, var2)) {
                     bean.name = var2[0];
                     bean.version = getRomVersion("ro.build.version.opporom");
                     return bean;
                  } else {
                     var2 = ROM_LEECO;
                     if (isRightRom(var3, var1, var2)) {
                        bean.name = var2[0];
                        bean.version = getRomVersion("ro.letv.release.version");
                        return bean;
                     } else {
                        var2 = ROM_360;
                        if (isRightRom(var3, var1, var2)) {
                           bean.name = var2[0];
                           bean.version = getRomVersion("ro.build.uiversion");
                           return bean;
                        } else {
                           var2 = ROM_ZTE;
                           if (isRightRom(var3, var1, var2)) {
                              bean.name = var2[0];
                              bean.version = getRomVersion("ro.build.MiFavor_version");
                              return bean;
                           } else {
                              var2 = ROM_ONEPLUS;
                              if (isRightRom(var3, var1, var2)) {
                                 bean.name = var2[0];
                                 bean.version = getRomVersion("ro.rom.version");
                                 return bean;
                              } else {
                                 var2 = ROM_NUBIA;
                                 if (isRightRom(var3, var1, var2)) {
                                    bean.name = var2[0];
                                    bean.version = getRomVersion("ro.build.rom.id");
                                    return bean;
                                 } else {
                                    var2 = ROM_COOLPAD;
                                    if (isRightRom(var3, var1, var2)) {
                                       bean.name = var2[0];
                                    } else {
                                       var2 = ROM_LG;
                                       if (isRightRom(var3, var1, var2)) {
                                          bean.name = var2[0];
                                       } else {
                                          var2 = ROM_GOOGLE;
                                          if (isRightRom(var3, var1, var2)) {
                                             bean.name = var2[0];
                                          } else {
                                             var2 = ROM_SAMSUNG;
                                             if (isRightRom(var3, var1, var2)) {
                                                bean.name = var2[0];
                                             } else {
                                                var2 = ROM_MEIZU;
                                                if (isRightRom(var3, var1, var2)) {
                                                   bean.name = var2[0];
                                                } else {
                                                   var2 = ROM_LENOVO;
                                                   if (isRightRom(var3, var1, var2)) {
                                                      bean.name = var2[0];
                                                   } else {
                                                      var2 = ROM_SMARTISAN;
                                                      if (isRightRom(var3, var1, var2)) {
                                                         bean.name = var2[0];
                                                      } else {
                                                         var2 = ROM_HTC;
                                                         if (isRightRom(var3, var1, var2)) {
                                                            bean.name = var2[0];
                                                         } else {
                                                            var2 = ROM_SONY;
                                                            if (isRightRom(var3, var1, var2)) {
                                                               bean.name = var2[0];
                                                            } else {
                                                               var2 = ROM_GIONEE;
                                                               if (isRightRom(var3, var1, var2)) {
                                                                  bean.name = var2[0];
                                                               } else {
                                                                  var2 = ROM_MOTOROLA;
                                                                  if (isRightRom(var3, var1, var2)) {
                                                                     bean.name = var2[0];
                                                                  } else {
                                                                     bean.name = var1;
                                                                  }
                                                               }
                                                            }
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }

                                    bean.version = getRomVersion("");
                                    return bean;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String getRomVersion(String var0) {
      if (!TextUtils.isEmpty(var0)) {
         var0 = getSystemProperty(var0);
      } else {
         var0 = "";
      }

      if (!TextUtils.isEmpty(var0) && !var0.equals("unknown")) {
         return TextUtils.isEmpty(var0) ? "unknown" : var0;
      } else {
         String var2;
         try {
            var2 = Build.DISPLAY;
         } catch (Throwable var8) {
            boolean var10001 = false;
            return TextUtils.isEmpty(var0) ? "unknown" : var0;
         }

         String var1 = var0;

         try {
            if (!TextUtils.isEmpty(var2)) {
               var1 = var2.toLowerCase();
            }

            return TextUtils.isEmpty(var1) ? "unknown" : var1;
         } catch (Throwable var7) {
            boolean var10 = false;
            return TextUtils.isEmpty(var0) ? "unknown" : var0;
         }
      }
   }

   private static String getSystemProperty(String var0) {
      String var1 = getSystemPropertyByShell(var0);
      if (!TextUtils.isEmpty(var1)) {
         return var1;
      } else {
         var1 = getSystemPropertyByStream(var0);
         if (!TextUtils.isEmpty(var1)) {
            return var1;
         } else {
            return VERSION.SDK_INT < 28 ? getSystemPropertyByReflect(var0) : var1;
         }
      }
   }

   private static String getSystemPropertyByReflect(String var0) {
      try {
         Class var1 = Class.forName("android.os.SystemProperties");
         return (String)var1.getMethod("get", String.class, String.class).invoke(var1, var0, "");
      } catch (Exception var2) {
         return "";
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String getSystemPropertyByShell(String var0) {
      String var1 = null;
      Object var2 = null;

      label167: {
         label172: {
            label153: {
               label152: {
                  try {
                     Runtime var4 = Runtime.getRuntime();
                     StringBuilder var3 = new StringBuilder();
                     var3.append("getprop ");
                     var3.append((String)var0);
                     Process var31 = var4.exec(var3.toString());
                     InputStreamReader var30 = new InputStreamReader(var31.getInputStream());
                     var0 = new BufferedReader(var30, 1024);
                     break label152;
                  } catch (IOException var27) {
                     var0 = var27;
                  } finally {
                     break label167;
                  }

                  var0 = var1;
                  break label153;
               }

               try {
                  try {
                     var1 = var0.readLine();
                     break label172;
                  } catch (IOException var25) {
                  }
               } catch (Throwable var26) {
                  var2 = var0;
                  var0 = var26;
                  break label167;
               }
            }

            if (var0 != null) {
               try {
                  var0.close();
               } catch (IOException var23) {
                  boolean var10001 = false;
               }

               return "";
            }

            return "";
         }

         if (var1 == null) {
            try {
               var0.close();
            } catch (IOException var24) {
               boolean var32 = false;
            }

            return "";
         }

         try {
            var0.close();
         } catch (IOException var22) {
         }

         return var1;
      }

      if (var2 != null) {
         try {
            var2.close();
         } catch (IOException var21) {
         }
      }

      throw var0;
   }

   private static String getSystemPropertyByStream(String var0) {
      try {
         Properties var1 = new Properties();
         File var2 = new File(Environment.getRootDirectory(), "build.prop");
         FileInputStream var3 = new FileInputStream(var2);
         var1.load(var3);
         return var1.getProperty(var0, "");
      } catch (Exception var4) {
         return "";
      }
   }

   public static boolean is360() {
      return ROM_360[0].equals(getRomInfo().name);
   }

   public static boolean isCoolpad() {
      return ROM_COOLPAD[0].equals(getRomInfo().name);
   }

   public static boolean isGionee() {
      return ROM_GIONEE[0].equals(getRomInfo().name);
   }

   public static boolean isGoogle() {
      return ROM_GOOGLE[0].equals(getRomInfo().name);
   }

   public static boolean isHtc() {
      return ROM_HTC[0].equals(getRomInfo().name);
   }

   public static boolean isHuawei() {
      return ROM_HUAWEI[0].equals(getRomInfo().name);
   }

   public static boolean isLeeco() {
      return ROM_LEECO[0].equals(getRomInfo().name);
   }

   public static boolean isLenovo() {
      return ROM_LENOVO[0].equals(getRomInfo().name);
   }

   public static boolean isLg() {
      return ROM_LG[0].equals(getRomInfo().name);
   }

   public static boolean isMeizu() {
      return ROM_MEIZU[0].equals(getRomInfo().name);
   }

   public static boolean isMotorola() {
      return ROM_MOTOROLA[0].equals(getRomInfo().name);
   }

   public static boolean isNubia() {
      return ROM_NUBIA[0].equals(getRomInfo().name);
   }

   public static boolean isOneplus() {
      return ROM_ONEPLUS[0].equals(getRomInfo().name);
   }

   public static boolean isOppo() {
      return ROM_OPPO[0].equals(getRomInfo().name);
   }

   private static boolean isRightRom(String var0, String var1, String... var2) {
      for (String var5 : var2) {
         if (var0.contains(var5) || var1.contains(var5)) {
            return true;
         }
      }

      return false;
   }

   public static boolean isSamsung() {
      return ROM_SAMSUNG[0].equals(getRomInfo().name);
   }

   public static boolean isSmartisan() {
      return ROM_SMARTISAN[0].equals(getRomInfo().name);
   }

   public static boolean isSony() {
      return ROM_SONY[0].equals(getRomInfo().name);
   }

   public static boolean isVivo() {
      return ROM_VIVO[0].equals(getRomInfo().name);
   }

   public static boolean isXiaomi() {
      return ROM_XIAOMI[0].equals(getRomInfo().name);
   }

   public static boolean isZte() {
      return ROM_ZTE[0].equals(getRomInfo().name);
   }

   public static class RomInfo {
      private String name;
      private String version;

      public String getName() {
         return this.name;
      }

      public String getVersion() {
         return this.version;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("RomInfo{name=");
         var1.append(this.name);
         var1.append(", version=");
         var1.append(this.version);
         var1.append("}");
         return var1.toString();
      }
   }
}
