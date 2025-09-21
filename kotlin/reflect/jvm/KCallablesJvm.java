package kotlin.reflect.jvm

import java.lang.reflect.AccessibleObject
import java.lang.reflect.Constructor
import java.lang.reflect.Field
import java.lang.reflect.Method
import kotlin.reflect.KFunction
import kotlin.reflect.KMutableProperty
import kotlin.reflect.KProperty
import kotlin.reflect.jvm.internal.KCallableImpl
import kotlin.reflect.jvm.internal.UtilKt
import kotlin.reflect.jvm.internal.calls.Caller

public final var isAccessible: Boolean
   public final get() {
      if (var0 is KMutableProperty) {
         var var4: KProperty = var0 as KProperty;
         var var5: Field = ReflectJvmMapping.getJavaField(var0 as KProperty<?>);
         var var2: Boolean;
         if (var5 != null) {
            var2 = var5.isAccessible();
         } else {
            var2 = true;
         }

         if (!var2) {
            return false;
         }

         var var28: Method = ReflectJvmMapping.getJavaGetter(var4);
         if (var28 != null) {
            var2 = var28.isAccessible();
         } else {
            var2 = true;
         }

         if (!var2) {
            return false;
         }

         var var6: Method = ReflectJvmMapping.getJavaSetter(var0 as KMutableProperty<?>);
         if (var6 != null) {
            var2 = var6.isAccessible();
         } else {
            var2 = true;
         }

         if (!var2) {
            return false;
         }
      } else if (var0 is KProperty) {
         var var29: KProperty = var0 as KProperty;
         var var7: Field = ReflectJvmMapping.getJavaField(var0 as KProperty<?>);
         var var19: Boolean;
         if (var7 != null) {
            var19 = var7.isAccessible();
         } else {
            var19 = true;
         }

         if (!var19) {
            return false;
         }

         var var8: Method = ReflectJvmMapping.getJavaGetter(var29);
         if (var8 != null) {
            var19 = var8.isAccessible();
         } else {
            var19 = true;
         }

         if (!var19) {
            return false;
         }
      } else if (var0 is KProperty.Getter) {
         var var30: Field = ReflectJvmMapping.getJavaField((var0 as KProperty.Getter).getProperty());
         var var21: Boolean;
         if (var30 != null) {
            var21 = var30.isAccessible();
         } else {
            var21 = true;
         }

         if (!var21) {
            return false;
         }

         var var9: Method = ReflectJvmMapping.getJavaMethod(var0 as KFunction<?>);
         if (var9 != null) {
            var21 = var9.isAccessible();
         } else {
            var21 = true;
         }

         if (!var21) {
            return false;
         }
      } else if (var0 is KMutableProperty.Setter) {
         var var31: Field = ReflectJvmMapping.getJavaField((var0 as KMutableProperty.Setter).getProperty());
         var var23: Boolean;
         if (var31 != null) {
            var23 = var31.isAccessible();
         } else {
            var23 = true;
         }

         if (!var23) {
            return false;
         }

         var var10: Method = ReflectJvmMapping.getJavaMethod(var0 as KFunction<?>);
         if (var10 != null) {
            var23 = var10.isAccessible();
         } else {
            var23 = true;
         }

         if (!var23) {
            return false;
         }
      } else {
         if (var0 !is KFunction) {
            var var34: StringBuilder = new StringBuilder();
            var34.append("Unknown callable: ");
            var34.append(var0);
            var34.append(" (");
            var34.append(var0.getClass());
            var34.append(')');
            throw (new UnsupportedOperationException(var34.toString())) as java.lang.Throwable;
         }

         var var35: KFunction = var0 as KFunction;
         var var32: Method = ReflectJvmMapping.getJavaMethod(var0 as KFunction<?>);
         var var25: Boolean;
         if (var32 != null) {
            var25 = var32.isAccessible();
         } else {
            var25 = true;
         }

         if (!var25) {
            return false;
         }

         label121: {
            var var11: KCallableImpl = UtilKt.asKCallableImpl(var0);
            if (var11 != null) {
               var var12: Caller = var11.getDefaultCaller();
               if (var12 != null) {
                  var13 = var12.getMember();
                  break label121;
               }
            }

            var13 = null;
         }

         if (var13 !is AccessibleObject) {
            var13 = null;
         }

         var var14: AccessibleObject = var13 as AccessibleObject;
         if (var13 as AccessibleObject != null) {
            var25 = var14.isAccessible();
         } else {
            var25 = true;
         }

         if (!var25) {
            return false;
         }

         var var15: Constructor = ReflectJvmMapping.getJavaConstructor(var35);
         if (var15 != null) {
            var25 = var15.isAccessible();
         } else {
            var25 = true;
         }

         if (!var25) {
            return false;
         }
      }

      return true;
   }

   public final set(value) {
      if (var0 is KMutableProperty) {
         var var2: KProperty = var0 as KProperty;
         var var3: Field = ReflectJvmMapping.getJavaField(var0 as KProperty<?>);
         if (var3 != null) {
            var3.setAccessible(var1);
         }

         var var14: Method = ReflectJvmMapping.getJavaGetter(var2);
         if (var14 != null) {
            var14.setAccessible(var1);
         }

         var var4: Method = ReflectJvmMapping.getJavaSetter(var0 as KMutableProperty<?>);
         if (var4 != null) {
            var4.setAccessible(var1);
         }
      } else if (var0 is KProperty) {
         var var15: KProperty = var0 as KProperty;
         var var5: Field = ReflectJvmMapping.getJavaField(var0 as KProperty<?>);
         if (var5 != null) {
            var5.setAccessible(var1);
         }

         var var6: Method = ReflectJvmMapping.getJavaGetter(var15);
         if (var6 != null) {
            var6.setAccessible(var1);
         }
      } else if (var0 is KProperty.Getter) {
         var var16: Field = ReflectJvmMapping.getJavaField((var0 as KProperty.Getter).getProperty());
         if (var16 != null) {
            var16.setAccessible(var1);
         }

         var var7: Method = ReflectJvmMapping.getJavaMethod(var0 as KFunction<?>);
         if (var7 != null) {
            var7.setAccessible(var1);
         }
      } else if (var0 is KMutableProperty.Setter) {
         var var17: Field = ReflectJvmMapping.getJavaField((var0 as KMutableProperty.Setter).getProperty());
         if (var17 != null) {
            var17.setAccessible(var1);
         }

         var var8: Method = ReflectJvmMapping.getJavaMethod(var0 as KFunction<?>);
         if (var8 != null) {
            var8.setAccessible(var1);
         }
      } else {
         if (var0 !is KFunction) {
            var var20: StringBuilder = new StringBuilder();
            var20.append("Unknown callable: ");
            var20.append(var0);
            var20.append(" (");
            var20.append(var0.getClass());
            var20.append(')');
            throw (new UnsupportedOperationException(var20.toString())) as java.lang.Throwable;
         }

         var var21: KFunction = var0 as KFunction;
         var var18: Method = ReflectJvmMapping.getJavaMethod(var0 as KFunction<?>);
         if (var18 != null) {
            var18.setAccessible(var1);
         }

         label64: {
            var var9: KCallableImpl = UtilKt.asKCallableImpl(var0);
            if (var9 != null) {
               var var10: Caller = var9.getDefaultCaller();
               if (var10 != null) {
                  var11 = var10.getMember();
                  break label64;
               }
            }

            var11 = null;
         }

         if (var11 !is AccessibleObject) {
            var11 = null;
         }

         var var12: AccessibleObject = var11 as AccessibleObject;
         if (var11 as AccessibleObject != null) {
            var12.setAccessible(true);
         }

         var var13: Constructor = ReflectJvmMapping.getJavaConstructor(var21);
         if (var13 != null) {
            var13.setAccessible(var1);
         }
      }
   }

