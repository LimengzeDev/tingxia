package com.bumptech.glide.module;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@Deprecated
public final class ManifestParser {
   private static final String GLIDE_MODULE_VALUE = "GlideModule";
   private static final String TAG = "ManifestParser";
   private final Context context;

   public ManifestParser(Context var1) {
      this.context = var1;
   }

   private static GlideModule parseModule(String var0) {
      Class var2;
      try {
         var2 = Class.forName(var0);
      } catch (ClassNotFoundException var3) {
         throw new IllegalArgumentException("Unable to find GlideModule implementation", var3);
      }

      Object var8 = null;

      label28: {
         Object var1;
         try {
            var1 = var2.getDeclaredConstructor().newInstance();
         } catch (InstantiationException var4) {
            throwInstantiateGlideModuleException(var2, var4);
            break label28;
         } catch (IllegalAccessException var5) {
            throwInstantiateGlideModuleException(var2, var5);
            break label28;
         } catch (NoSuchMethodException var6) {
            throwInstantiateGlideModuleException(var2, var6);
            break label28;
         } catch (InvocationTargetException var7) {
            throwInstantiateGlideModuleException(var2, var7);
            break label28;
         }

         var8 = var1;
      }

      if (var8 instanceof GlideModule) {
         return (GlideModule)var8;
      } else {
         StringBuilder var9 = new StringBuilder();
         var9.append("Expected instanceof GlideModule, but found: ");
         var9.append(var8);
         throw new RuntimeException(var9.toString());
      }
   }

   private static void throwInstantiateGlideModuleException(Class<?> var0, Exception var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("Unable to instantiate GlideModule implementation for ");
      var2.append(var0);
      throw new RuntimeException(var2.toString(), var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public List<GlideModule> parse() {
      if (Log.isLoggable("ManifestParser", 3)) {
         Log.d("ManifestParser", "Loading Glide modules");
      }

      ArrayList var1 = new ArrayList();

      label64: {
         NameNotFoundException var10000;
         label70: {
            ApplicationInfo var2;
            try {
               var2 = this.context.getPackageManager().getApplicationInfo(this.context.getPackageName(), 128);
               if (var2.metaData == null) {
                  if (Log.isLoggable("ManifestParser", 3)) {
                     Log.d("ManifestParser", "Got null app info metadata");
                  }

                  return var1;
               }
            } catch (NameNotFoundException var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label70;
            }

            try {
               if (Log.isLoggable("ManifestParser", 2)) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Got app info metadata: ");
                  var3.append(var2.metaData);
                  Log.v("ManifestParser", var3.toString());
               }
            } catch (NameNotFoundException var8) {
               var10000 = var8;
               boolean var12 = false;
               break label70;
            }

            Iterator var5;
            try {
               var5 = var2.metaData.keySet().iterator();
            } catch (NameNotFoundException var7) {
               var10000 = var7;
               boolean var13 = false;
               break label70;
            }

            while (true) {
               try {
                  if (!var5.hasNext()) {
                     break label64;
                  }

                  String var11 = (String)var5.next();
                  if ("GlideModule".equals(var2.metaData.get(var11))) {
                     var1.add(parseModule(var11));
                     if (Log.isLoggable("ManifestParser", 3)) {
                        StringBuilder var4 = new StringBuilder();
                        var4.append("Loaded Glide module: ");
                        var4.append(var11);
                        Log.d("ManifestParser", var4.toString());
                     }
                  }
               } catch (NameNotFoundException var6) {
                  var10000 = var6;
                  boolean var14 = false;
                  break;
               }
            }
         }

         NameNotFoundException var10 = var10000;
         throw new RuntimeException("Unable to find metadata to parse GlideModules", var10);
      }

      if (Log.isLoggable("ManifestParser", 3)) {
         Log.d("ManifestParser", "Finished loading Glide modules");
      }

      return var1;
   }
}
