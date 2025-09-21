package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

@Deprecated
final class ClassesInfoCache {
   private static final int CALL_TYPE_NO_ARG = 0;
   private static final int CALL_TYPE_PROVIDER = 1;
   private static final int CALL_TYPE_PROVIDER_WITH_EVENT = 2;
   static ClassesInfoCache sInstance = new ClassesInfoCache();
   private final Map<Class<?>, ClassesInfoCache.CallbackInfo> mCallbackMap = new HashMap<>();
   private final Map<Class<?>, Boolean> mHasLifecycleMethods = new HashMap<>();

   private ClassesInfoCache.CallbackInfo createInfo(Class<?> var1, Method[] var2) {
      Class var8 = var1.getSuperclass();
      HashMap var7 = new HashMap();
      if (var8 != null) {
         ClassesInfoCache.CallbackInfo var14 = this.getInfo(var8);
         if (var14 != null) {
            var7.putAll(var14.mHandlerToEvent);
         }
      }

      Class[] var10 = var1.getInterfaces();
      int var4 = var10.length;

      for (int var3 = 0; var3 < var4; var3++) {
         for (Entry var15 : this.getInfo(var10[var3]).mHandlerToEvent.entrySet()) {
            this.verifyAndPutHandler(var7, (ClassesInfoCache.MethodReference)var15.getKey(), (Lifecycle.Event)var15.getValue(), var1);
         }
      }

      if (var2 == null) {
         var2 = this.getDeclaredMethods(var1);
      }

      int var5 = var2.length;
      var4 = 0;

      boolean var6;
      for (var6 = false; var4 < var5; var4++) {
         Method var17 = var2[var4];
         OnLifecycleEvent var18 = var17.getAnnotation(OnLifecycleEvent.class);
         if (var18 != null) {
            Class[] var16 = var17.getParameterTypes();
            byte var12;
            if (var16.length > 0) {
               if (!var16[0].isAssignableFrom(LifecycleOwner.class)) {
                  throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
               }

               var12 = 1;
            } else {
               var12 = 0;
            }

            Lifecycle.Event var19 = var18.value();
            if (var16.length > 1) {
               if (!var16[1].isAssignableFrom(Lifecycle.Event.class)) {
                  throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
               }

               if (var19 != Lifecycle.Event.ON_ANY) {
                  throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
               }

               var12 = 2;
            }

            if (var16.length > 2) {
               throw new IllegalArgumentException("cannot have more than 2 params");
            }

            this.verifyAndPutHandler(var7, new ClassesInfoCache.MethodReference(var12, var17), var19, var1);
            var6 = true;
         }
      }

      ClassesInfoCache.CallbackInfo var11 = new ClassesInfoCache.CallbackInfo(var7);
      this.mCallbackMap.put(var1, var11);
      this.mHasLifecycleMethods.put(var1, var6);
      return var11;
   }

   private Method[] getDeclaredMethods(Class<?> var1) {
      try {
         return var1.getDeclaredMethods();
      } catch (NoClassDefFoundError var2) {
         throw new IllegalArgumentException(
            "The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.",
            var2
         );
      }
   }

   private void verifyAndPutHandler(
      Map<ClassesInfoCache.MethodReference, Lifecycle.Event> var1, ClassesInfoCache.MethodReference var2, Lifecycle.Event var3, Class<?> var4
   ) {
      Lifecycle.Event var5 = (Lifecycle.Event)var1.get(var2);
      if (var5 != null && var3 != var5) {
         Method var7 = var2.mMethod;
         StringBuilder var6 = new StringBuilder();
         var6.append("Method ");
         var6.append(var7.getName());
         var6.append(" in ");
         var6.append(var4.getName());
         var6.append(" already declared with different @OnLifecycleEvent value: previous value ");
         var6.append(var5);
         var6.append(", new value ");
         var6.append(var3);
         throw new IllegalArgumentException(var6.toString());
      } else {
         if (var5 == null) {
            var1.put(var2, var3);
         }
      }
   }

   ClassesInfoCache.CallbackInfo getInfo(Class<?> var1) {
      ClassesInfoCache.CallbackInfo var2 = this.mCallbackMap.get(var1);
      return var2 != null ? var2 : this.createInfo(var1, null);
   }

   boolean hasLifecycleMethods(Class<?> var1) {
      Boolean var4 = this.mHasLifecycleMethods.get(var1);
      if (var4 != null) {
         return var4;
      } else {
         Method[] var5 = this.getDeclaredMethods(var1);
         int var3 = var5.length;

         for (int var2 = 0; var2 < var3; var2++) {
            if (var5[var2].getAnnotation(OnLifecycleEvent.class) != null) {
               this.createInfo(var1, var5);
               return true;
            }
         }

         this.mHasLifecycleMethods.put(var1, false);
         return false;
      }
   }

   @Deprecated
   static class CallbackInfo {
      final Map<Lifecycle.Event, List<ClassesInfoCache.MethodReference>> mEventToHandlers;
      final Map<ClassesInfoCache.MethodReference, Lifecycle.Event> mHandlerToEvent;

      CallbackInfo(Map<ClassesInfoCache.MethodReference, Lifecycle.Event> var1) {
         this.mHandlerToEvent = var1;
         this.mEventToHandlers = new HashMap<>();

         for (Entry var3 : var1.entrySet()) {
            Lifecycle.Event var5 = (Lifecycle.Event)var3.getValue();
            List var2 = this.mEventToHandlers.get(var5);
            Object var6 = var2;
            if (var2 == null) {
               var6 = new ArrayList();
               this.mEventToHandlers.put(var5, (List<ClassesInfoCache.MethodReference>)var6);
            }

            var6.add((ClassesInfoCache.MethodReference)var3.getKey());
         }
      }

      private static void invokeMethodsForEvent(List<ClassesInfoCache.MethodReference> var0, LifecycleOwner var1, Lifecycle.Event var2, Object var3) {
         if (var0 != null) {
            for (int var4 = var0.size() - 1; var4 >= 0; var4--) {
               ((ClassesInfoCache.MethodReference)var0.get(var4)).invokeCallback(var1, var2, var3);
            }
         }
      }

      void invokeCallbacks(LifecycleOwner var1, Lifecycle.Event var2, Object var3) {
         invokeMethodsForEvent(this.mEventToHandlers.get(var2), var1, var2, var3);
         invokeMethodsForEvent(this.mEventToHandlers.get(Lifecycle.Event.ON_ANY), var1, var2, var3);
      }
   }

   @Deprecated
   static final class MethodReference {
      final int mCallType;
      final Method mMethod;

      MethodReference(int var1, Method var2) {
         this.mCallType = var1;
         this.mMethod = var2;
         var2.setAccessible(true);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof ClassesInfoCache.MethodReference)) {
            return false;
         } else {
            var1 = var1;
            if (this.mCallType != var1.mCallType || !this.mMethod.getName().equals(var1.mMethod.getName())) {
               var2 = false;
            }

            return var2;
         }
      }

      @Override
      public int hashCode() {
         return this.mCallType * 31 + this.mMethod.getName().hashCode();
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      void invokeCallback(LifecycleOwner var1, Lifecycle.Event var2, Object var3) {
         InvocationTargetException var15;
         label49: {
            label48: {
               int var4;
               try {
                  var4 = this.mCallType;
               } catch (InvocationTargetException var11) {
                  var15 = var11;
                  boolean var16 = false;
                  break label49;
               } catch (IllegalAccessException var12) {
                  var10000 = var12;
                  boolean var10001 = false;
                  break label48;
               }

               if (var4 != 0) {
                  if (var4 != 1) {
                     if (var4 != 2) {
                        return;
                     }

                     try {
                        this.mMethod.invoke(var3, var1, var2);
                        return;
                     } catch (InvocationTargetException var5) {
                        var15 = var5;
                        boolean var18 = false;
                        break label49;
                     } catch (IllegalAccessException var6) {
                        var10000 = var6;
                        boolean var17 = false;
                     }
                  } else {
                     try {
                        this.mMethod.invoke(var3, var1);
                        return;
                     } catch (InvocationTargetException var7) {
                        var15 = var7;
                        boolean var20 = false;
                        break label49;
                     } catch (IllegalAccessException var8) {
                        var10000 = var8;
                        boolean var19 = false;
                     }
                  }
               } else {
                  try {
                     this.mMethod.invoke(var3);
                     return;
                  } catch (InvocationTargetException var9) {
                     var15 = var9;
                     boolean var22 = false;
                     break label49;
                  } catch (IllegalAccessException var10) {
                     var10000 = var10;
                     boolean var21 = false;
                  }
               }
            }

            IllegalAccessException var13 = var10000;
            throw new RuntimeException(var13);
         }

         InvocationTargetException var14 = var15;
         throw new RuntimeException("Failed to call observer method", var14.getCause());
      }
   }
}
