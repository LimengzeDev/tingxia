package com.efs.sdk.base.newsharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.util.Log;
import java.io.File;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class SharedPreferencesUtils {
   private static final HashMap<String, SharedPreferencesUtils.SharedPreferencesWrapper> sSpCache = new HashMap<>();

   private static SharedPreferences getNewSharedPreferences(Context var0, String var1, boolean var2) {
      return getNewSharedPreferences(var0, var1, var2, false);
   }

   private static SharedPreferences getNewSharedPreferences(Context param0, String param1, boolean param2, boolean param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils.sSpCache Ljava/util/HashMap;
      // 03: astore 6
      // 05: aload 6
      // 07: monitorenter
      // 08: aload 6
      // 0a: aload 1
      // 0b: invokevirtual java/util/HashMap.get (Ljava/lang/Object;)Ljava/lang/Object;
      // 0e: checkcast com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper
      // 11: astore 5
      // 13: aload 5
      // 15: astore 4
      // 17: aload 5
      // 19: ifnonnull 30
      // 1c: new com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper
      // 1f: astore 4
      // 21: aload 4
      // 23: aconst_null
      // 24: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper.<init> (Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$1;)V
      // 27: aload 6
      // 29: aload 1
      // 2a: aload 4
      // 2c: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 2f: pop
      // 30: aload 6
      // 32: monitorexit
      // 33: aload 4
      // 35: invokestatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper.access$100 (Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper;)Landroid/content/SharedPreferences;
      // 38: ifnonnull 7c
      // 3b: aload 4
      // 3d: monitorenter
      // 3e: aload 4
      // 40: invokestatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper.access$100 (Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper;)Landroid/content/SharedPreferences;
      // 43: ifnonnull 70
      // 46: iload 3
      // 47: ifne 50
      // 4a: aload 0
      // 4b: aload 1
      // 4c: iload 2
      // 4d: invokestatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils.handleReplace (Landroid/content/Context;Ljava/lang/String;Z)V
      // 50: aload 4
      // 52: invokestatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper.access$100 (Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper;)Landroid/content/SharedPreferences;
      // 55: ifnonnull 70
      // 58: new com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl
      // 5b: astore 5
      // 5d: aload 5
      // 5f: aload 0
      // 60: aload 1
      // 61: invokestatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils.getNewSharedPrefsFile (Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;
      // 64: iload 2
      // 65: invokespecial com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.<init> (Ljava/io/File;Z)V
      // 68: aload 4
      // 6a: aload 5
      // 6c: invokestatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper.access$102 (Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper;Landroid/content/SharedPreferences;)Landroid/content/SharedPreferences;
      // 6f: pop
      // 70: aload 4
      // 72: monitorexit
      // 73: goto 7c
      // 76: astore 0
      // 77: aload 4
      // 79: monitorexit
      // 7a: aload 0
      // 7b: athrow
      // 7c: aload 4
      // 7e: invokestatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper.access$100 (Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper;)Landroid/content/SharedPreferences;
      // 81: areturn
      // 82: astore 0
      // 83: aload 6
      // 85: monitorexit
      // 86: aload 0
      // 87: athrow
   }

   public static File getNewSharedPrefsFile(Context var0, String var1) {
      String var2 = var0.getApplicationInfo().dataDir;
      StringBuilder var3 = new StringBuilder("shared_prefs");
      var3.append(File.separatorChar);
      var3.append(var1);
      var3.append(".sp");
      return new File(var2, var3.toString());
   }

   public static SharedPreferences getSharedPreferences(Context var0, String var1) {
      return getSharedPreferences(var0, var1, false);
   }

   public static SharedPreferences getSharedPreferences(Context var0, String var1, boolean var2) {
      return getNewSharedPreferences(var0, var1, var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void handleReplace(Context var0, String var1, boolean var2) {
      Class<SharedPreferencesUtils> var3 = SharedPreferencesUtils.class;
      synchronized (var3){} // $VF: monitorenter 
      if (var0 == null) {
         // $VF: monitorexit
      } else {
         label922: {
            Throwable var10000;
            label921: {
               SharedPreferences var5;
               label926: {
                  Editor var4;
                  try {
                     var5 = getNewSharedPreferences(var0, "sp_replace_flag", var2, true);
                     if (var5.contains(var1)) {
                        break label922;
                     }

                     SharedPreferences var6 = getNewSharedPreferences(var0, var1, var2, true);
                     var4 = var6.edit();
                     if (((SharedPreferencesNewImpl)var6).getModifyID() > 1) {
                        break label926;
                     }

                     Map var118 = var0.getSharedPreferences(var1, 0).getAll();
                     StringBuilder var7 = new StringBuilder("replace ");
                     var7.append(var1);
                     var7.append("   ");
                     var7.append(var118.size());
                     var7.append("   ");
                     var7.append(var6.hashCode());
                     Log.e("caisq", var7.toString());
                     if (var118.size() <= 0) {
                        break label926;
                     }

                     var119 = var118.entrySet().iterator();
                  } catch (Throwable var116) {
                     var10000 = var116;
                     boolean var10001 = false;
                     break label921;
                  }

                  while (true) {
                     String var121;
                     Entry var123;
                     try {
                        if (!var119.hasNext()) {
                           break;
                        }

                        var123 = (Entry)var119.next();
                        var121 = (String)var123.getKey();
                        var123 = (Entry)var123.getValue();
                     } catch (Throwable var117) {
                        var10000 = var117;
                        boolean var124 = false;
                        break label921;
                     }

                     if (var121 != null) {
                        try {
                           if (var121.trim().length() <= 0) {
                              continue;
                           }
                        } catch (Throwable var115) {
                           var10000 = var115;
                           boolean var125 = false;
                           break label921;
                        }

                        if (var123 != null) {
                           try {
                              if (var123 instanceof String) {
                                 var4.putString(var121, (String)var123);
                                 continue;
                              }
                           } catch (Throwable var114) {
                              var10000 = var114;
                              boolean var126 = false;
                              break label921;
                           }

                           try {
                              if (var123 instanceof Long) {
                                 var4.putLong(var121, (Long)var123);
                                 continue;
                              }
                           } catch (Throwable var113) {
                              var10000 = var113;
                              boolean var127 = false;
                              break label921;
                           }

                           try {
                              if (var123 instanceof Integer) {
                                 var4.putInt(var121, (Integer)var123);
                                 continue;
                              }
                           } catch (Throwable var112) {
                              var10000 = var112;
                              boolean var128 = false;
                              break label921;
                           }

                           try {
                              if (var123 instanceof Float) {
                                 var4.putFloat(var121, (Float)var123);
                                 continue;
                              }
                           } catch (Throwable var111) {
                              var10000 = var111;
                              boolean var129 = false;
                              break label921;
                           }

                           try {
                              if (var123 instanceof Boolean) {
                                 var4.putBoolean(var121, (Boolean)var123);
                              }
                           } catch (Throwable var110) {
                              var10000 = var110;
                              boolean var130 = false;
                              break label921;
                           }
                        }
                     }
                  }

                  try {
                     var4.apply();
                  } catch (Throwable var109) {
                     var10000 = var109;
                     boolean var131 = false;
                     break label921;
                  }
               }

               label859:
               try {
                  var5.edit().putBoolean(var1, true).apply();
                  break label922;
               } catch (Throwable var108) {
                  var10000 = var108;
                  boolean var132 = false;
                  break label859;
               }
            }

            Throwable var120 = var10000;
            // $VF: monitorexit
            throw var120;
         }

         // $VF: monitorexit
      }
   }

   private static Object invokeObjectMethod(Object var0, String var1, Class[] var2, Object[] var3) {
      try {
         Method var6 = var0.getClass().getMethod(var1, var2);
         var6.setAccessible(true);
         var0 = var6.invoke(var0, var3);
      } catch (Exception var4) {
         var4.printStackTrace();
         var0 = null;
      }

      return var0;
   }

   public static void onDestroy() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils.sSpCache Ljava/util/HashMap;
      // 03: astore 0
      // 04: aload 0
      // 05: monitorenter
      // 06: aload 0
      // 07: invokevirtual java/util/HashMap.size ()I
      // 0a: ifle 3b
      // 0d: aload 0
      // 0e: invokevirtual java/util/HashMap.values ()Ljava/util/Collection;
      // 11: invokeinterface java/util/Collection.iterator ()Ljava/util/Iterator; 1
      // 16: astore 2
      // 17: aload 2
      // 18: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 1d: ifeq 3b
      // 20: aload 2
      // 21: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 26: checkcast com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper
      // 29: invokestatic com/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper.access$100 (Lcom/efs/sdk/base/newsharedpreferences/SharedPreferencesUtils$SharedPreferencesWrapper;)Landroid/content/SharedPreferences;
      // 2c: astore 1
      // 2d: aload 1
      // 2e: ifnull 17
      // 31: aload 1
      // 32: checkcast com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl
      // 35: invokevirtual com/efs/sdk/base/newsharedpreferences/SharedPreferencesNewImpl.onDestroy ()V
      // 38: goto 17
      // 3b: aload 0
      // 3c: monitorexit
      // 3d: return
      // 3e: astore 1
      // 3f: aload 0
      // 40: monitorexit
      // 41: aload 1
      // 42: athrow
   }

   static class SharedPreferencesWrapper {
      private volatile SharedPreferences mSharedPreferences;

      private SharedPreferencesWrapper() {
      }
   }
}
