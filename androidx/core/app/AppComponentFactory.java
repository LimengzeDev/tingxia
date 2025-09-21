package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
import java.lang.reflect.InvocationTargetException;

public class AppComponentFactory extends android.app.AppComponentFactory {
   public final Activity instantiateActivity(ClassLoader var1, String var2, Intent var3) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      return CoreComponentFactory.checkCompatWrapper(this.instantiateActivityCompat(var1, var2, var3));
   }

   public Activity instantiateActivityCompat(ClassLoader var1, String var2, Intent var3) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      try {
         return Class.forName(var2, false, var1).asSubclass(Activity.class).getDeclaredConstructor().newInstance();
      } catch (InvocationTargetException var4) {
         var6 = var4;
      } catch (NoSuchMethodException var5) {
         var6 = var5;
      }

      throw new RuntimeException("Couldn't call constructor", (Throwable)var6);
   }

   public final Application instantiateApplication(ClassLoader var1, String var2) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      return CoreComponentFactory.checkCompatWrapper(this.instantiateApplicationCompat(var1, var2));
   }

   public Application instantiateApplicationCompat(ClassLoader var1, String var2) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      try {
         return Class.forName(var2, false, var1).asSubclass(Application.class).getDeclaredConstructor().newInstance();
      } catch (InvocationTargetException var3) {
         var5 = var3;
      } catch (NoSuchMethodException var4) {
         var5 = var4;
      }

      throw new RuntimeException("Couldn't call constructor", (Throwable)var5);
   }

   public final ContentProvider instantiateProvider(ClassLoader var1, String var2) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      return CoreComponentFactory.checkCompatWrapper(this.instantiateProviderCompat(var1, var2));
   }

   public ContentProvider instantiateProviderCompat(ClassLoader var1, String var2) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      try {
         return Class.forName(var2, false, var1).asSubclass(ContentProvider.class).getDeclaredConstructor().newInstance();
      } catch (InvocationTargetException var3) {
         var5 = var3;
      } catch (NoSuchMethodException var4) {
         var5 = var4;
      }

      throw new RuntimeException("Couldn't call constructor", (Throwable)var5);
   }

   public final BroadcastReceiver instantiateReceiver(ClassLoader var1, String var2, Intent var3) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      return CoreComponentFactory.checkCompatWrapper(this.instantiateReceiverCompat(var1, var2, var3));
   }

   public BroadcastReceiver instantiateReceiverCompat(ClassLoader var1, String var2, Intent var3) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      try {
         return Class.forName(var2, false, var1).asSubclass(BroadcastReceiver.class).getDeclaredConstructor().newInstance();
      } catch (InvocationTargetException var4) {
         var6 = var4;
      } catch (NoSuchMethodException var5) {
         var6 = var5;
      }

      throw new RuntimeException("Couldn't call constructor", (Throwable)var6);
   }

   public final Service instantiateService(ClassLoader var1, String var2, Intent var3) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      return CoreComponentFactory.checkCompatWrapper(this.instantiateServiceCompat(var1, var2, var3));
   }

   public Service instantiateServiceCompat(ClassLoader var1, String var2, Intent var3) throws InstantiationException, IllegalAccessException, ClassNotFoundException {
      try {
         return Class.forName(var2, false, var1).asSubclass(Service.class).getDeclaredConstructor().newInstance();
      } catch (InvocationTargetException var4) {
         var6 = var4;
      } catch (NoSuchMethodException var5) {
         var6 = var5;
      }

      throw new RuntimeException("Couldn't call constructor", (Throwable)var6);
   }
}
