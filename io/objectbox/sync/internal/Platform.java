package io.objectbox.sync.internal;

import io.objectbox.BoxStore;
import io.objectbox.sync.ConnectivityMonitor;
import java.lang.reflect.InvocationTargetException;
import javax.annotation.Nullable;

public class Platform {
   public static Platform findPlatform() {
      Object var1 = BoxStore.getContext();
      if (var1 != null) {
         Object var0 = null;

         try {
            Class var2 = Class.forName("android.content.Context");
            return (Platform)Class.forName("io.objectbox.android.internal.AndroidPlatform").getMethod("create", var2).invoke(null, var1);
         } catch (NoSuchMethodException var3) {
            var0 = var3;
         } catch (IllegalAccessException var4) {
            var0 = var4;
         } catch (InvocationTargetException var5) {
            var0 = var5;
         } catch (ClassNotFoundException var6) {
         }

         if (var0 != null) {
            throw new RuntimeException("AndroidPlatform could not be created.", (Throwable)var0);
         }
      }

      return new Platform();
   }

   @Nullable
   public ConnectivityMonitor getConnectivityMonitor() {
      return null;
   }
}
