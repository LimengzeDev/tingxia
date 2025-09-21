package com.google.firebase.components;

import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.inject.Provider;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class ComponentDiscovery<T> {
   private static final String COMPONENT_KEY_PREFIX = "com.google.firebase.components:";
   private static final String COMPONENT_SENTINEL_VALUE = "com.google.firebase.components.ComponentRegistrar";
   static final String TAG = "ComponentDiscovery";
   private final T context;
   private final ComponentDiscovery.RegistrarNameRetriever<T> retriever;

   ComponentDiscovery(T var1, ComponentDiscovery.RegistrarNameRetriever<T> var2) {
      this.context = (T)var1;
      this.retriever = var2;
   }

   public static ComponentDiscovery<Context> forContext(Context var0, Class<? extends Service> var1) {
      return new ComponentDiscovery<>(var0, new ComponentDiscovery.MetadataRegistrarNameRetriever(var1));
   }

   private static ComponentRegistrar instantiate(String var0) {
      try {
         Class var1 = Class.forName(var0);
         if (ComponentRegistrar.class.isAssignableFrom(var1)) {
            return (ComponentRegistrar)var1.getDeclaredConstructor().newInstance();
         } else {
            InvalidRegistrarException var7 = new InvalidRegistrarException(
               String.format("Class %s is not an instance of %s", var0, "com.google.firebase.components.ComponentRegistrar")
            );
            throw var7;
         }
      } catch (ClassNotFoundException var2) {
         Log.w("ComponentDiscovery", String.format("Class %s is not an found.", var0));
         return null;
      } catch (IllegalAccessException var3) {
         throw new InvalidRegistrarException(String.format("Could not instantiate %s.", var0), var3);
      } catch (InstantiationException var4) {
         throw new InvalidRegistrarException(String.format("Could not instantiate %s.", var0), var4);
      } catch (NoSuchMethodException var5) {
         throw new InvalidRegistrarException(String.format("Could not instantiate %s", var0), var5);
      } catch (InvocationTargetException var6) {
         throw new InvalidRegistrarException(String.format("Could not instantiate %s", var0), var6);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Deprecated
   public List<ComponentRegistrar> discover() {
      ArrayList var2 = new ArrayList();

      for (String var3 : this.retriever.retrieve(this.context)) {
         InvalidRegistrarException var10000;
         label36: {
            try {
               var6 = instantiate(var3);
            } catch (InvalidRegistrarException var5) {
               var10000 = var5;
               boolean var10001 = false;
               break label36;
            }

            if (var6 == null) {
               continue;
            }

            try {
               var2.add(var6);
               continue;
            } catch (InvalidRegistrarException var4) {
               var10000 = var4;
               boolean var8 = false;
            }
         }

         InvalidRegistrarException var7 = var10000;
         Log.w("ComponentDiscovery", "Invalid component registrar.", var7);
      }

      return var2;
   }

   public List<Provider<ComponentRegistrar>> discoverLazy() {
      ArrayList var1 = new ArrayList();
      Iterator var2 = this.retriever.retrieve(this.context).iterator();

      while (var2.hasNext()) {
         var1.add(new ComponentDiscovery$$ExternalSyntheticLambda0((String)var2.next()));
      }

      return var1;
   }

   private static class MetadataRegistrarNameRetriever implements ComponentDiscovery.RegistrarNameRetriever<Context> {
      private final Class<? extends Service> discoveryService;

      private MetadataRegistrarNameRetriever(Class<? extends Service> var1) {
         this.discoveryService = var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      private Bundle getMetadata(Context var1) {
         label39: {
            PackageManager var3;
            try {
               var3 = var1.getPackageManager();
            } catch (NameNotFoundException var8) {
               boolean var10001 = false;
               break label39;
            }

            if (var3 == null) {
               try {
                  Log.w("ComponentDiscovery", "Context has no PackageManager.");
                  return null;
               } catch (NameNotFoundException var4) {
                  boolean var11 = false;
               }
            } else {
               label35: {
                  try {
                     ComponentName var2 = new ComponentName(var1, this.discoveryService);
                     var9 = var3.getServiceInfo(var2, 128);
                  } catch (NameNotFoundException var7) {
                     boolean var12 = false;
                     break label35;
                  }

                  if (var9 == null) {
                     try {
                        StringBuilder var10 = new StringBuilder();
                        var10.append(this.discoveryService);
                        var10.append(" has no service info.");
                        Log.w("ComponentDiscovery", var10.toString());
                        return null;
                     } catch (NameNotFoundException var5) {
                        boolean var13 = false;
                     }
                  } else {
                     try {
                        return var9.metaData;
                     } catch (NameNotFoundException var6) {
                        boolean var14 = false;
                     }
                  }
               }
            }
         }

         Log.w("ComponentDiscovery", "Application info not found.");
         return null;
      }

      public List<String> retrieve(Context var1) {
         Bundle var3 = this.getMetadata(var1);
         if (var3 == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            return Collections.emptyList();
         } else {
            ArrayList var4 = new ArrayList();

            for (String var2 : var3.keySet()) {
               if ("com.google.firebase.components.ComponentRegistrar".equals(var3.get(var2)) && var2.startsWith("com.google.firebase.components:")) {
                  var4.add(var2.substring(31));
               }
            }

            return var4;
         }
      }
   }

   interface RegistrarNameRetriever<T> {
      List<String> retrieve(T var1);
   }
}
