package androidx.lifecycle;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Lifecycling {
   private static final int GENERATED_CALLBACK = 2;
   private static final int REFLECTIVE_CALLBACK = 1;
   private static Map<Class<?>, Integer> sCallbackCache = new HashMap<>();
   private static Map<Class<?>, List<Constructor<? extends GeneratedAdapter>>> sClassToAdapters = new HashMap<>();

   private Lifecycling() {
   }

   private static GeneratedAdapter createGeneratedAdapter(Constructor<? extends GeneratedAdapter> var0, Object var1) {
      try {
         return (GeneratedAdapter)var0.newInstance(var1);
      } catch (IllegalAccessException var2) {
         throw new RuntimeException(var2);
      } catch (InstantiationException var3) {
         throw new RuntimeException(var3);
      } catch (InvocationTargetException var4) {
         throw new RuntimeException(var4);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static Constructor<? extends GeneratedAdapter> generatedConstructor(Class<?> var0) {
      NoSuchMethodException var10000;
      label83: {
         Package var1;
         String var2;
         try {
            var1 = var0.getPackage();
            var2 = var0.getCanonicalName();
         } catch (ClassNotFoundException var16) {
            boolean var23 = false;
            return null;
         } catch (NoSuchMethodException var17) {
            var10000 = var17;
            boolean var10001 = false;
            break label83;
         }

         String var20;
         if (var1 != null) {
            try {
               var20 = var1.getName();
            } catch (ClassNotFoundException var14) {
               boolean var25 = false;
               return null;
            } catch (NoSuchMethodException var15) {
               var10000 = var15;
               boolean var24 = false;
               break label83;
            }
         } else {
            var20 = "";
         }

         label69: {
            try {
               if (var20.isEmpty()) {
                  break label69;
               }
            } catch (ClassNotFoundException var12) {
               boolean var27 = false;
               return null;
            } catch (NoSuchMethodException var13) {
               var10000 = var13;
               boolean var26 = false;
               break label83;
            }

            try {
               var2 = var2.substring(var20.length() + 1);
            } catch (ClassNotFoundException var10) {
               boolean var29 = false;
               return null;
            } catch (NoSuchMethodException var11) {
               var10000 = var11;
               boolean var28 = false;
               break label83;
            }
         }

         label61: {
            label60: {
               try {
                  var2 = getAdapterName(var2);
                  if (var20.isEmpty()) {
                     break label60;
                  }
               } catch (ClassNotFoundException var8) {
                  boolean var31 = false;
                  return null;
               } catch (NoSuchMethodException var9) {
                  var10000 = var9;
                  boolean var30 = false;
                  break label83;
               }

               try {
                  StringBuilder var3 = new StringBuilder();
                  var3.append(var20);
                  var3.append(".");
                  var3.append(var2);
                  var21 = var3.toString();
                  break label61;
               } catch (ClassNotFoundException var6) {
                  boolean var33 = false;
                  return null;
               } catch (NoSuchMethodException var7) {
                  var10000 = var7;
                  boolean var32 = false;
                  break label83;
               }
            }

            var21 = var2;
         }

         try {
            Constructor var19 = Class.forName(var21).getDeclaredConstructor(var0);
            if (!var19.isAccessible()) {
               var19.setAccessible(true);
            }

            return var19;
         } catch (ClassNotFoundException var4) {
            boolean var35 = false;
            return null;
         } catch (NoSuchMethodException var5) {
            var10000 = var5;
            boolean var34 = false;
         }
      }

      NoSuchMethodException var18 = var10000;
      throw new RuntimeException(var18);
   }

   public static String getAdapterName(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append(var0.replace(".", "_"));
      var1.append("_LifecycleAdapter");
      return var1.toString();
   }

   @Deprecated
   static GenericLifecycleObserver getCallback(Object var0) {
      return new GenericLifecycleObserver(lifecycleEventObserver(var0)) {
         final LifecycleEventObserver val$observer;

         {
            this.val$observer = var1;
         }

         @Override
         public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
            this.val$observer.onStateChanged(var1, var2);
         }
      };
   }

   private static int getObserverConstructorType(Class<?> var0) {
      Integer var2 = sCallbackCache.get(var0);
      if (var2 != null) {
         return var2;
      } else {
         int var1 = resolveObserverCallbackType(var0);
         sCallbackCache.put(var0, var1);
         return var1;
      }
   }

   private static boolean isLifecycleParent(Class<?> var0) {
      boolean var1;
      if (var0 != null && LifecycleObserver.class.isAssignableFrom(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   static LifecycleEventObserver lifecycleEventObserver(Object var0) {
      boolean var4 = var0 instanceof LifecycleEventObserver;
      boolean var3 = var0 instanceof FullLifecycleObserver;
      if (var4 && var3) {
         return new FullLifecycleObserverAdapter((FullLifecycleObserver)var0, (LifecycleEventObserver)var0);
      } else if (var3) {
         return new FullLifecycleObserverAdapter((FullLifecycleObserver)var0, null);
      } else if (var4) {
         return (LifecycleEventObserver)var0;
      } else {
         Class var5 = var0.getClass();
         if (getObserverConstructorType(var5) != 2) {
            return new ReflectiveGenericLifecycleObserver(var0);
         } else {
            List var7 = sClassToAdapters.get(var5);
            int var2 = var7.size();
            int var1 = 0;
            if (var2 == 1) {
               return new SingleGeneratedAdapterObserver(createGeneratedAdapter((Constructor<? extends GeneratedAdapter>)var7.get(0), var0));
            } else {
               GeneratedAdapter[] var6;
               for (var6 = new GeneratedAdapter[var7.size()]; var1 < var7.size(); var1++) {
                  var6[var1] = createGeneratedAdapter((Constructor<? extends GeneratedAdapter>)var7.get(var1), var0);
               }

               return new CompositeGeneratedAdaptersObserver(var6);
            }
         }
      }
   }

   private static int resolveObserverCallbackType(Class<?> var0) {
      if (var0.getCanonicalName() == null) {
         return 1;
      } else {
         Constructor var3 = generatedConstructor(var0);
         if (var3 != null) {
            sClassToAdapters.put(var0, Collections.singletonList(var3));
            return 2;
         } else if (ClassesInfoCache.sInstance.hasLifecycleMethods(var0)) {
            return 1;
         } else {
            Class var4 = var0.getSuperclass();
            ArrayList var7 = null;
            if (isLifecycleParent(var4)) {
               if (getObserverConstructorType(var4) == 1) {
                  return 1;
               }

               var7 = new ArrayList<>(sClassToAdapters.get(var4));
            }

            for (Class var6 : var0.getInterfaces()) {
               if (isLifecycleParent(var6)) {
                  if (getObserverConstructorType(var6) == 1) {
                     return 1;
                  }

                  ArrayList var8 = var7;
                  if (var7 == null) {
                     var8 = new ArrayList();
                  }

                  var8.addAll(sClassToAdapters.get(var6));
                  var7 = var8;
               }
            }

            if (var7 != null) {
               sClassToAdapters.put(var0, var7);
               return 2;
            } else {
               return 1;
            }
         }
      }
   }
}
