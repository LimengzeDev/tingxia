package androidx.lifecycle;

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

public class ViewModelProvider {
   private static final String DEFAULT_KEY = "androidx.lifecycle.ViewModelProvider.DefaultKey";
   private final ViewModelProvider.Factory mFactory;
   private final ViewModelStore mViewModelStore;

   public ViewModelProvider(ViewModelStore var1, ViewModelProvider.Factory var2) {
      this.mFactory = var2;
      this.mViewModelStore = var1;
   }

   public ViewModelProvider(ViewModelStoreOwner var1) {
      ViewModelStore var2 = var1.getViewModelStore();
      Object var3;
      if (var1 instanceof HasDefaultViewModelProviderFactory) {
         var3 = ((HasDefaultViewModelProviderFactory)var1).getDefaultViewModelProviderFactory();
      } else {
         var3 = ViewModelProvider.NewInstanceFactory.getInstance();
      }

      this(var2, (ViewModelProvider.Factory)var3);
   }

   public ViewModelProvider(ViewModelStoreOwner var1, ViewModelProvider.Factory var2) {
      this(var1.getViewModelStore(), var2);
   }

   public <T extends ViewModel> T get(Class<T> var1) {
      String var3 = var1.getCanonicalName();
      if (var3 != null) {
         StringBuilder var2 = new StringBuilder();
         var2.append("androidx.lifecycle.ViewModelProvider.DefaultKey:");
         var2.append(var3);
         return this.get(var2.toString(), var1);
      } else {
         throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
      }
   }

   public <T extends ViewModel> T get(String var1, Class<T> var2) {
      ViewModel var3 = this.mViewModelStore.get(var1);
      if (var2.isInstance(var3)) {
         ViewModelProvider.Factory var4 = this.mFactory;
         if (var4 instanceof ViewModelProvider.OnRequeryFactory) {
            ((ViewModelProvider.OnRequeryFactory)var4).onRequery(var3);
         }

         return (T)var3;
      } else {
         ViewModelProvider.Factory var6 = this.mFactory;
         ViewModel var5;
         if (var6 instanceof ViewModelProvider.KeyedFactory) {
            var5 = ((ViewModelProvider.KeyedFactory)var6).create(var1, var2);
         } else {
            var5 = var6.create(var2);
         }

         this.mViewModelStore.put(var1, var5);
         return (T)var5;
      }
   }

   public static class AndroidViewModelFactory extends ViewModelProvider.NewInstanceFactory {
      private static ViewModelProvider.AndroidViewModelFactory sInstance;
      private Application mApplication;

      public AndroidViewModelFactory(Application var1) {
         this.mApplication = var1;
      }

      public static ViewModelProvider.AndroidViewModelFactory getInstance(Application var0) {
         if (sInstance == null) {
            sInstance = new ViewModelProvider.AndroidViewModelFactory(var0);
         }

         return sInstance;
      }

      @Override
      public <T extends ViewModel> T create(Class<T> var1) {
         if (AndroidViewModel.class.isAssignableFrom(var1)) {
            try {
               return (T)var1.getConstructor(Application.class).newInstance(this.mApplication);
            } catch (NoSuchMethodException var4) {
               StringBuilder var9 = new StringBuilder();
               var9.append("Cannot create an instance of ");
               var9.append(var1);
               throw new RuntimeException(var9.toString(), var4);
            } catch (IllegalAccessException var5) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Cannot create an instance of ");
               var2.append(var1);
               throw new RuntimeException(var2.toString(), var5);
            } catch (InstantiationException var6) {
               StringBuilder var8 = new StringBuilder();
               var8.append("Cannot create an instance of ");
               var8.append(var1);
               throw new RuntimeException(var8.toString(), var6);
            } catch (InvocationTargetException var7) {
               StringBuilder var3 = new StringBuilder();
               var3.append("Cannot create an instance of ");
               var3.append(var1);
               throw new RuntimeException(var3.toString(), var7);
            }
         } else {
            return super.create(var1);
         }
      }
   }

   public interface Factory {
      <T extends ViewModel> T create(Class<T> var1);
   }

   abstract static class KeyedFactory extends ViewModelProvider.OnRequeryFactory implements ViewModelProvider.Factory {
      @Override
      public <T extends ViewModel> T create(Class<T> var1) {
         throw new UnsupportedOperationException("create(String, Class<?>) must be called on implementaions of KeyedFactory");
      }

      public abstract <T extends ViewModel> T create(String var1, Class<T> var2);
   }

   public static class NewInstanceFactory implements ViewModelProvider.Factory {
      private static ViewModelProvider.NewInstanceFactory sInstance;

      static ViewModelProvider.NewInstanceFactory getInstance() {
         if (sInstance == null) {
            sInstance = new ViewModelProvider.NewInstanceFactory();
         }

         return sInstance;
      }

      @Override
      public <T extends ViewModel> T create(Class<T> var1) {
         try {
            return (T)var1.newInstance();
         } catch (InstantiationException var4) {
            StringBuilder var6 = new StringBuilder();
            var6.append("Cannot create an instance of ");
            var6.append(var1);
            throw new RuntimeException(var6.toString(), var4);
         } catch (IllegalAccessException var5) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Cannot create an instance of ");
            var3.append(var1);
            throw new RuntimeException(var3.toString(), var5);
         }
      }
   }

   static class OnRequeryFactory {
      void onRequery(ViewModel var1) {
      }
   }
}
