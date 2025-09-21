package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;

public class CoreComponentFactory extends android.app.AppComponentFactory {
   static <T> T checkCompatWrapper(T var0) {
      if (var0 instanceof CoreComponentFactory.CompatWrapped) {
         Object var1 = ((CoreComponentFactory.CompatWrapped)var0).getWrapper();
         if (var1 != null) {
            return (T)var1;
         }
      }

      return (T)var0;
   }

   public Activity instantiateActivity(ClassLoader var1, String var2, Intent var3) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      return checkCompatWrapper(super.instantiateActivity(var1, var2, var3));
   }

   public Application instantiateApplication(ClassLoader var1, String var2) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      return checkCompatWrapper(super.instantiateApplication(var1, var2));
   }

   public ContentProvider instantiateProvider(ClassLoader var1, String var2) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      return checkCompatWrapper(super.instantiateProvider(var1, var2));
   }

   public BroadcastReceiver instantiateReceiver(ClassLoader var1, String var2, Intent var3) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      return checkCompatWrapper(super.instantiateReceiver(var1, var2, var3));
   }

   public Service instantiateService(ClassLoader var1, String var2, Intent var3) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      return checkCompatWrapper(super.instantiateService(var1, var2, var3));
   }

   public interface CompatWrapped {
      Object getWrapper();
   }
}
