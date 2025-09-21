package com.google.android.gms.dynamic;

import android.os.IBinder;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.reflect.Field;

public final class ObjectWrapper<T> extends IObjectWrapper.Stub {
   private final T zza;

   private ObjectWrapper(T var1) {
      this.zza = (T)var1;
   }

   public static <T> T unwrap(IObjectWrapper var0) {
      if (var0 instanceof ObjectWrapper) {
         return ((ObjectWrapper)var0).zza;
      } else {
         IBinder var7 = var0.asBinder();
         Field[] var6 = var7.getClass().getDeclaredFields();
         int var4 = var6.length;
         Field var10 = null;
         int var1 = 0;
         int var2 = 0;

         while (var1 < var4) {
            Field var5 = var6[var1];
            int var3 = var2;
            if (!var5.isSynthetic()) {
               var3 = var2 + 1;
               var10 = var5;
            }

            var1++;
            var2 = var3;
         }

         if (var2 == 1) {
            Preconditions.checkNotNull(var10);
            if (!var10.isAccessible()) {
               var10.setAccessible(true);

               try {
                  return (T)var10.get(var7);
               } catch (NullPointerException var8) {
                  throw new IllegalArgumentException("Binder object is null.", var8);
               } catch (IllegalAccessException var9) {
                  throw new IllegalArgumentException("Could not access the field in remoteBinder.", var9);
               }
            } else {
               throw new IllegalArgumentException("IObjectWrapper declared field not private!");
            }
         } else {
            var1 = var6.length;
            StringBuilder var11 = new StringBuilder(64);
            var11.append("Unexpected number of IObjectWrapper declared fields: ");
            var11.append(var1);
            throw new IllegalArgumentException(var11.toString());
         }
      }
   }

   public static <T> IObjectWrapper wrap(T var0) {
      return new ObjectWrapper<>(var0);
   }
}
