package kotlin.reflect.jvm

import java.lang.reflect.Constructor
import java.lang.reflect.Field
import java.lang.reflect.Member
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import java.lang.reflect.Type
import java.util.ArrayList
import java.util.Arrays
import kotlin.reflect.KClass
import kotlin.reflect.KDeclarationContainer
import kotlin.reflect.KFunction
import kotlin.reflect.KProperty
import kotlin.reflect.KProperty1
import kotlin.reflect.TypesJVMKt
import kotlin.reflect.full.KClasses
import kotlin.reflect.jvm.internal.KCallableImpl
import kotlin.reflect.jvm.internal.KPackageImpl
import kotlin.reflect.jvm.internal.KPropertyImpl
import kotlin.reflect.jvm.internal.KTypeImpl
import kotlin.reflect.jvm.internal.UtilKt
import kotlin.reflect.jvm.internal.calls.Caller
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader

public final val javaConstructor: Constructor<T>?
   public final get() {
      label16: {
         var var2: KCallableImpl = UtilKt.asKCallableImpl(var0);
         if (var2 != null) {
            var var3: Caller = var2.getCaller();
            if (var3 != null) {
               var4 = var3.getMember();
               break label16;
            }
         }

         var4 = null;
      }

      if (var4 !is Constructor) {
         var4 = null;
      }

      return var4 as Constructor<T>;
   }

public final val javaField: Field?
   public final get() {
      var var1: KPropertyImpl = UtilKt.asKPropertyImpl(var0);
      var var2: Field;
      if (var1 != null) {
         var2 = var1.getJavaField();
      } else {
         var2 = null;
      }

      return var2;
   }

public final val javaGetter: Method?
   public final get() {
      return getJavaMethod(var0.getGetter());
   }

public final val javaMethod: Method?
   public final get() {
      label16: {
         var var2: KCallableImpl = UtilKt.asKCallableImpl(var0);
         if (var2 != null) {
            var var3: Caller = var2.getCaller();
            if (var3 != null) {
               var4 = var3.getMember();
               break label16;
            }
         }

         var4 = null;
      }

      if (var4 !is Method) {
         var4 = null;
      }

      return var4 as Method;
   }

public final val javaSetter: Method?
   public final get() {
      return getJavaMethod(var0.getSetter());
   }

public final val javaType: Type
   public final get() {
      var var1: Type = (var0 as KTypeImpl).getJavaType();
      var var2: Type;
      if (var1 != null) {
         var2 = var1;
      } else {
         var2 = TypesJVMKt.getJavaType(var0);
      }

      return var2;
   }

public final val kotlinFunction: KFunction<T>?
   public final get() {
      var var1: Class = var0.getDeclaringClass();
      var var2: java.util.Iterator = JvmClassMappingKt.getKotlinClass(var1).getConstructors().iterator();

      while (true) {
         if (var2.hasNext()) {
            var1 = (Class)var2.next();
            if (!(getJavaConstructor(var1 as KFunction) == var0)) {
               continue;
            }

            var3 = var1;
            break;
         }

         var3 = null;
         break;
      }

      return var3 as KFunction<T>;
   }

public final val kotlinFunction: KFunction<*>?
   public final get() {
      var var2: Boolean = Modifier.isStatic(var0.getModifiers());
      var var4: java.util.Iterator = null;
      var var5: java.util.Iterator = null;
      if (var2) {
         var var3: KDeclarationContainer = getKPackage(var0);
         if (var3 != null) {
            var4 = var3.getMembers();
            var var14: java.util.Collection = new ArrayList();

            for (Object var21 : var4) {
               if (var21 is KFunction) {
                  var14.add(var21);
               }
            }

            var4 = (var14 as java.util.List).iterator();

            do {
               var15 = var5;
               if (!var4.hasNext()) {
                  break;
               }

               var15 = var4.next();
            } while (!(getJavaMethod((KFunction<?>)var15) == var0));

            return var15 as KFunction<?>;
         }

         var var8: Class = var0.getDeclaringClass();
         var var9: KClass = KClasses.getCompanionObject(JvmClassMappingKt.getKotlinClass(var8));
         if (var9 != null) {
            var5 = KClasses.getFunctions(var9).iterator();

            var var1: Boolean;
            do {
               if (!var5.hasNext()) {
                  var10 = null;
                  break;
               }

               var10 = var5.next();
               var var6: Method = getJavaMethod(var10 as KFunction<?>);
               if (var6 != null && var6.getName() == var0.getName()) {
                  var var7: Array<Class> = var6.getParameterTypes();
                  if (Arrays.equals((Object[])var7, (Object[])var0.getParameterTypes()) && var6.getReturnType() == var0.getReturnType()) {
                     var1 = true;
                     continue;
                  }
               }

               var1 = false;
            } while (!var1);

            var var11: KFunction = var10 as KFunction;
            if (var10 as KFunction != null) {
               return var11;
            }
         }
      }

      var var12: Class = var0.getDeclaringClass();
      var5 = KClasses.getFunctions(JvmClassMappingKt.getKotlinClass(var12)).iterator();

      do {
         var12 = var4;
         if (!var5.hasNext()) {
            break;
         }

         var12 = (Class)var5.next();
      } while (!(getJavaMethod((KFunction<?>)var12) == var0));

      return var12 as KFunction<?>;
   }

public final val kotlinProperty: KProperty<*>?
   public final get() {
      var var1: Boolean = var0.isSynthetic();
      var var4: java.util.Iterator = null;
      var var3: java.util.Iterator = null;
      if (var1) {
         return null;
      } else {
         var var2: KDeclarationContainer = getKPackage(var0);
         if (var2 != null) {
            var4 = var2.getMembers();
            var var8: java.util.Collection = new ArrayList();

            for (var4 : var4) {
               if (var4 is KProperty) {
                  var8.add(var4);
               }
            }

            var4 = (var8 as java.util.List).iterator();

            do {
               var9 = var3;
               if (!var4.hasNext()) {
                  break;
               }

               var9 = var4.next();
            } while (!(getJavaField((KProperty<?>)var9) == var0));

            return var9 as KProperty<?>;
         } else {
            var var6: Class = var0.getDeclaringClass();
            var3 = KClasses.getMemberProperties(JvmClassMappingKt.getKotlinClass(var6)).iterator();

            do {
               var7 = var4;
               if (!var3.hasNext()) {
                  break;
               }

               var7 = var3.next();
            } while (!(getJavaField((KProperty1)var7) == var0));

            return var7 as KProperty<?>;
         }
      }
   }

@JvmSynthetic
fun `getJavaConstructor$annotations`(var0: KFunction) {
}

private fun Member.getKPackage(): KDeclarationContainer? {
   var var8: KotlinClassHeader.Kind;
   label26: {
      var var3: ReflectKotlinClass.Factory = ReflectKotlinClass.Factory;
      var var2: Class = var0.getDeclaringClass();
      var var6: ReflectKotlinClass = var3.create(var2);
      if (var6 != null) {
         var var7: KotlinClassHeader = var6.getClassHeader();
         if (var7 != null) {
            var8 = var7.getKind();
            break label26;
         }
      }

      var8 = null;
   }

   var var4: KDeclarationContainer;
   if (var8 == null) {
      var4 = null;
   } else {
      var var1: Int = ReflectJvmMapping$WhenMappings.$EnumSwitchMapping$0[var8.ordinal()];
      if (var1 != 1 && var1 != 2 && var1 != 3) {
         var4 = null;
      } else {
         var var5: Class = var0.getDeclaringClass();
         var4 = new KPackageImpl(var5, null, 2, null);
      }
   }

   return var4;
}

