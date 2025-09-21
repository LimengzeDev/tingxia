package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import androidx.savedstate.SavedStateRegistryOwner;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

public final class SavedStateViewModelFactory extends ViewModelProvider.KeyedFactory {
   private static final Class<?>[] ANDROID_VIEWMODEL_SIGNATURE = new Class[]{Application.class, SavedStateHandle.class};
   private static final Class<?>[] VIEWMODEL_SIGNATURE = new Class[]{SavedStateHandle.class};
   private final Application mApplication;
   private final Bundle mDefaultArgs;
   private final ViewModelProvider.Factory mFactory;
   private final Lifecycle mLifecycle;
   private final SavedStateRegistry mSavedStateRegistry;

   public SavedStateViewModelFactory(Application var1, SavedStateRegistryOwner var2) {
      this(var1, var2, null);
   }

   public SavedStateViewModelFactory(Application var1, SavedStateRegistryOwner var2, Bundle var3) {
      this.mSavedStateRegistry = var2.getSavedStateRegistry();
      this.mLifecycle = var2.getLifecycle();
      this.mDefaultArgs = var3;
      this.mApplication = var1;
      Object var4;
      if (var1 != null) {
         var4 = ViewModelProvider.AndroidViewModelFactory.getInstance(var1);
      } else {
         var4 = ViewModelProvider.NewInstanceFactory.getInstance();
      }

      this.mFactory = (ViewModelProvider.Factory)var4;
   }

   private static <T> Constructor<T> findMatchingConstructor(Class<T> var0, Class<?>[] var1) {
      for (Constructor var4 : var0.getConstructors()) {
         if (Arrays.equals((Object[])var1, (Object[])var4.getParameterTypes())) {
            return var4;
         }
      }

      return null;
   }

   @Override
   public <T extends ViewModel> T create(Class<T> var1) {
      String var2 = var1.getCanonicalName();
      if (var2 != null) {
         return this.create(var2, var1);
      } else {
         throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public <T extends ViewModel> T create(String var1, Class<T> var2) {
      boolean var3 = AndroidViewModel.class.isAssignableFrom(var2);
      Constructor var4;
      if (var3 && this.mApplication != null) {
         var4 = findMatchingConstructor(var2, ANDROID_VIEWMODEL_SIGNATURE);
      } else {
         var4 = findMatchingConstructor(var2, VIEWMODEL_SIGNATURE);
      }

      if (var4 == null) {
         return this.mFactory.create(var2);
      } else {
         IllegalAccessException var27;
         label64: {
            label63: {
               label62: {
                  SavedStateHandleController var5;
                  label61: {
                     var5 = SavedStateHandleController.create(this.mSavedStateRegistry, this.mLifecycle, var1, this.mDefaultArgs);
                     if (var3) {
                        try {
                           var18 = this.mApplication;
                        } catch (IllegalAccessException var15) {
                           var27 = var15;
                           boolean var29 = false;
                           break label64;
                        } catch (InstantiationException var16) {
                           var26 = var16;
                           boolean var28 = false;
                           break label63;
                        } catch (InvocationTargetException var17) {
                           var10000 = var17;
                           boolean var10001 = false;
                           break label62;
                        }

                        if (var18 != null) {
                           try {
                              var19 = (ViewModel)var4.newInstance(var18, var5.getHandle());
                              break label61;
                           } catch (IllegalAccessException var12) {
                              var27 = var12;
                              boolean var35 = false;
                              break label64;
                           } catch (InstantiationException var13) {
                              var26 = var13;
                              boolean var34 = false;
                              break label63;
                           } catch (InvocationTargetException var14) {
                              var10000 = var14;
                              boolean var33 = false;
                              break label62;
                           }
                        }
                     }

                     try {
                        var19 = (ViewModel)var4.newInstance(var5.getHandle());
                     } catch (IllegalAccessException var9) {
                        var27 = var9;
                        boolean var32 = false;
                        break label64;
                     } catch (InstantiationException var10) {
                        var26 = var10;
                        boolean var31 = false;
                        break label63;
                     } catch (InvocationTargetException var11) {
                        var10000 = var11;
                        boolean var30 = false;
                        break label62;
                     }
                  }

                  try {
                     var19.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", var5);
                     return (T)var19;
                  } catch (IllegalAccessException var6) {
                     var27 = var6;
                     boolean var38 = false;
                     break label64;
                  } catch (InstantiationException var7) {
                     var26 = var7;
                     boolean var37 = false;
                     break label63;
                  } catch (InvocationTargetException var8) {
                     var10000 = var8;
                     boolean var36 = false;
                  }
               }

               InvocationTargetException var20 = var10000;
               StringBuilder var23 = new StringBuilder();
               var23.append("An exception happened in constructor of ");
               var23.append(var2);
               throw new RuntimeException(var23.toString(), var20.getCause());
            }

            InstantiationException var21 = var26;
            StringBuilder var24 = new StringBuilder();
            var24.append("A ");
            var24.append(var2);
            var24.append(" cannot be instantiated.");
            throw new RuntimeException(var24.toString(), var21);
         }

         IllegalAccessException var25 = var27;
         StringBuilder var22 = new StringBuilder();
         var22.append("Failed to access ");
         var22.append(var2);
         throw new RuntimeException(var22.toString(), var25);
      }
   }

   @Override
   void onRequery(ViewModel var1) {
      SavedStateHandleController.attachHandleIfNeeded(var1, this.mSavedStateRegistry, this.mLifecycle);
   }
}
