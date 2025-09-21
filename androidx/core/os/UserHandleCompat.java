package androidx.core.os;

import android.os.UserHandle;
import android.os.Build.VERSION;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class UserHandleCompat {
   private static Method sGetUserIdMethod;
   private static Constructor<UserHandle> sUserHandleConstructor;

   private UserHandleCompat() {
   }

   private static Method getGetUserIdMethod() throws NoSuchMethodException {
      if (sGetUserIdMethod == null) {
         Method var0 = UserHandle.class.getDeclaredMethod("getUserId", int.class);
         sGetUserIdMethod = var0;
         var0.setAccessible(true);
      }

      return sGetUserIdMethod;
   }

   private static Constructor<UserHandle> getUserHandleConstructor() throws NoSuchMethodException {
      if (sUserHandleConstructor == null) {
         Constructor var0 = UserHandle.class.getDeclaredConstructor(int.class);
         sUserHandleConstructor = var0;
         var0.setAccessible(true);
      }

      return sUserHandleConstructor;
   }

   public static UserHandle getUserHandleForUid(int var0) {
      if (VERSION.SDK_INT >= 24) {
         return UserHandleCompat.Api24Impl.getUserHandleForUid(var0);
      } else {
         try {
            Integer var8 = (Integer)getGetUserIdMethod().invoke(null, var0);
            return getUserHandleConstructor().newInstance(var8);
         } catch (NoSuchMethodException var3) {
            NoSuchMethodError var7 = new NoSuchMethodError();
            var7.initCause(var3);
            throw var7;
         } catch (IllegalAccessException var4) {
            IllegalAccessError var2 = new IllegalAccessError();
            var2.initCause(var4);
            throw var2;
         } catch (InstantiationException var5) {
            InstantiationError var1 = new InstantiationError();
            var1.initCause(var5);
            throw var1;
         } catch (InvocationTargetException var6) {
            throw new RuntimeException(var6);
         }
      }
   }

   private static class Api24Impl {
      static UserHandle getUserHandleForUid(int var0) {
         return UserHandle.getUserHandleForUid(var0);
      }
   }
}
