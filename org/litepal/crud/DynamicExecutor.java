package org.litepal.crud;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.litepal.exceptions.LitePalSupportException;

class DynamicExecutor {
   private DynamicExecutor() {
   }

   static Object getField(Object var0, String var1, Class<?> var2) throws IllegalArgumentException, IllegalAccessException {
      if (var2 != LitePalSupport.class && var2 != Object.class) {
         try {
            Field var3 = var2.getDeclaredField(var1);
            var3.setAccessible(true);
            return var3.get(var0);
         } catch (NoSuchFieldException var4) {
            return getField(var0, var1, var2.getSuperclass());
         }
      } else {
         throw new LitePalSupportException(LitePalSupportException.noSuchFieldExceptioin(var2.getSimpleName(), var1));
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static Object send(Object var0, String var1, Object[] var2, Class<?> var3, Class<?>[] var4) throws SecurityException, IllegalArgumentException, IllegalAccessException, InvocationTargetException {
      NoSuchMethodException var10000;
      label31: {
         Object[] var5 = var2;
         if (var2 == null) {
            try {
               var5 = new Object[0];
            } catch (NoSuchMethodException var8) {
               var10000 = var8;
               boolean var10001 = false;
               break label31;
            }
         }

         Class[] var10 = var4;
         if (var4 == null) {
            try {
               var10 = new Class[0];
            } catch (NoSuchMethodException var7) {
               var10000 = var7;
               boolean var12 = false;
               break label31;
            }
         }

         try {
            Method var11 = var3.getDeclaredMethod(var1, var10);
            var11.setAccessible(true);
            return var11.invoke(var0, var5);
         } catch (NoSuchMethodException var6) {
            var10000 = var6;
            boolean var13 = false;
         }
      }

      var0 = var10000;
      throw new LitePalSupportException(LitePalSupportException.noSuchMethodException(var3.getSimpleName(), var1), var0);
   }

   static void set(Object var0, String var1, Object var2, Class<?> var3) throws SecurityException, IllegalArgumentException, IllegalAccessException, NoSuchFieldException {
      Field var4 = var3.getDeclaredField(var1);
      var4.setAccessible(true);
      var4.set(var0, var2);
   }

   static void setField(Object var0, String var1, Object var2, Class<?> var3) throws SecurityException, IllegalArgumentException, IllegalAccessException {
      if (var3 != LitePalSupport.class && var3 != Object.class) {
         try {
            set(var0, var1, var2, var3);
         } catch (NoSuchFieldException var5) {
            setField(var0, var1, var2, var3.getSuperclass());
         }
      } else {
         throw new LitePalSupportException(LitePalSupportException.noSuchFieldExceptioin(var3.getSimpleName(), var1));
      }
   }
}
