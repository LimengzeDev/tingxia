package com.google.vr.dynamite.client;

import android.os.IBinder;
import java.lang.reflect.Field;

public final class ObjectWrapper<T> extends c {
   private final T wrappedObject;

   private ObjectWrapper(Object var1) {
      this.wrappedObject = (T)var1;
   }

   public static IObjectWrapper b(Object var0) {
      return new ObjectWrapper(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static <T> T unwrap(IObjectWrapper var0, Class<T> var1) {
      if (var0 == null) {
         return null;
      } else if (var0 instanceof ObjectWrapper) {
         return ((ObjectWrapper)var0).wrappedObject;
      } else {
         IBinder var5 = var0.asBinder();
         Field[] var6 = var5.getClass().getDeclaredFields();
         int var3 = var6.length;
         int var2 = 0;
         Field var16 = null;

         Field var4;
         while (true) {
            var4 = var16;
            if (var2 >= var3) {
               break;
            }

            var4 = var6[var2];
            if (!var4.isSynthetic()) {
               if (var16 != null) {
                  var4 = null;
                  break;
               }

               var16 = var4;
            }

            var2++;
         }

         if (var4 == null) {
            throw new IllegalArgumentException(
               "The concrete class implementing IObjectWrapper must have exactly *one* declared private field for the wrapped object.  Preferably, this is an instance of the ObjectWrapper<T> class."
            );
         } else if (!var4.isAccessible()) {
            var4.setAccessible(true);

            NullPointerException var24;
            label71: {
               label70: {
                  label90: {
                     try {
                        var17 = var4.get(var5);
                     } catch (NullPointerException var13) {
                        var24 = var13;
                        boolean var26 = false;
                        break label71;
                     } catch (IllegalArgumentException var14) {
                        var23 = var14;
                        boolean var25 = false;
                        break label70;
                     } catch (IllegalAccessException var15) {
                        var10000 = var15;
                        boolean var10001 = false;
                        break label90;
                     }

                     if (var17 == null) {
                        return null;
                     }

                     try {
                        if (var1.isInstance(var17)) {
                           return (T)var1.cast(var17);
                        }
                     } catch (NullPointerException var10) {
                        var24 = var10;
                        boolean var29 = false;
                        break label71;
                     } catch (IllegalArgumentException var11) {
                        var23 = var11;
                        boolean var28 = false;
                        break label70;
                     } catch (IllegalAccessException var12) {
                        var10000 = var12;
                        boolean var27 = false;
                        break label90;
                     }

                     try {
                        IllegalArgumentException var21 = new IllegalArgumentException("remoteBinder is the wrong class.");
                        throw var21;
                     } catch (NullPointerException var7) {
                        var24 = var7;
                        boolean var32 = false;
                        break label71;
                     } catch (IllegalArgumentException var8) {
                        var23 = var8;
                        boolean var31 = false;
                        break label70;
                     } catch (IllegalAccessException var9) {
                        var10000 = var9;
                        boolean var30 = false;
                     }
                  }

                  IllegalAccessException var18 = var10000;
                  throw new IllegalArgumentException("Could not access the field in remoteBinder.", var18);
               }

               IllegalArgumentException var19 = var23;
               throw new IllegalArgumentException("remoteBinder is the wrong class.", var19);
            }

            NullPointerException var20 = var24;
            throw new IllegalArgumentException("Binder object is null.", var20);
         } else {
            throw new IllegalArgumentException(
               "The concrete class implementing IObjectWrapper must have exactly one declared *private* field for the wrapped object. Preferably, this is an instance of the ObjectWrapper<T> class."
            );
         }
      }
   }
}
