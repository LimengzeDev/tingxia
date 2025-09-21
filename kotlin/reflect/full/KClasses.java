package kotlin.reflect.full

import java.lang.reflect.Type
import java.util.ArrayList
import java.util.Objects
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.reflect.KCallable
import kotlin.reflect.KClass
import kotlin.reflect.KClassifier
import kotlin.reflect.KFunction
import kotlin.reflect.KParameter
import kotlin.reflect.KProperty0
import kotlin.reflect.KProperty1
import kotlin.reflect.KProperty2
import kotlin.reflect.KType
import kotlin.reflect.jvm.internal.KCallableImpl
import kotlin.reflect.jvm.internal.KClassImpl
import kotlin.reflect.jvm.internal.KFunctionImpl
import kotlin.reflect.jvm.internal.KTypeImpl
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
import kotlin.reflect.jvm.internal.impl.types.SimpleType
import kotlin.reflect.jvm.internal.impl.utils.DFS

public final val allSuperclasses: Collection<KClass<*>>
   public final get() {
      var var5: java.lang.Iterable = getAllSupertypes(var0);
      var var3: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10));

      for (KType var2 : var5) {
         var var1: KClassifier = var2.getClassifier();
         var var6: KClassifier = var1;
         if (var1 !is KClass) {
            var6 = null;
         }

         var0 = var6 as KClass;
         if (var6 as KClass == null) {
            var var8: StringBuilder = new StringBuilder();
            var8.append("Supertype not a class: ");
            var8.append(var2);
            throw (new KotlinReflectionInternalError(var8.toString())) as java.lang.Throwable;
         }

         var3.add(var0);
      }

      return var3;
   }

public final val allSupertypes: Collection<KType>
   public final get() {
      var var1: Any = DFS.dfs(var0.getSupertypes(), <unrepresentable>.INSTANCE, new DFS.VisitedWithSet<>(), new DFS.NodeHandlerWithListResult<KType, KType>() {
         public boolean beforeChildren(KType var1) {
            this.result.add(var1);
            return true;
         }
      });
      return var1 as java.util.Collection<KType>;
   }

public final val companionObject: KClass<*>?
   public final get() {
      var var1: java.util.Iterator = var0.getNestedClasses().iterator();

      var var2: KClass;
      do {
         if (!var1.hasNext()) {
            var3 = null;
            break;
         }

         var3 = var1.next();
         var2 = var3 as KClass;
         Objects.requireNonNull(var3 as KClass, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
      } while (!((KClassImpl)var2).getDescriptor().isCompanionObject());

      return var3 as KClass<?>;
   }

public final val companionObjectInstance: Any?
   public final get() {
      var0 = getCompanionObject(var0);
      var var2: Any;
      if (var0 != null) {
         var2 = var0.getObjectInstance();
      } else {
         var2 = null;
      }

      return var2;
   }

public final val declaredFunctions: Collection<KFunction<*>>
   public final get() {
      var var1: java.lang.Iterable = (var0 as KClassImpl).getData().invoke().getDeclaredMembers();
      var var3: java.util.Collection = new ArrayList();

      for (var1 : var1) {
         if (var1 is KFunction) {
            var3.add(var1);
         }
      }

      return var3;
   }

public final val declaredMemberExtensionFunctions: Collection<KFunction<*>>
   public final get() {
      var var2: java.lang.Iterable = (var0 as KClassImpl).getData().invoke().getDeclaredNonStaticMembers();
      var var5: java.util.Collection = new ArrayList();

      for (Object var3 : var2) {
         var var1: Boolean;
         if (isExtension(var3 as KCallableImpl<?>) && var3 as KCallableImpl is KFunction) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var3);
         }
      }

      return var5;
   }

public final val declaredMemberExtensionProperties: Collection<KProperty2<T, *, *>>
   public final get() {
      var var2: java.lang.Iterable = (var0 as KClassImpl).getData().invoke().getDeclaredNonStaticMembers();
      var var5: java.util.Collection = new ArrayList();

      for (Object var4 : var2) {
         var var1: Boolean;
         if (isExtension(var4 as KCallableImpl<?>) && var4 as KCallableImpl is KProperty2) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var4);
         }
      }

      return var5;
   }

public final val declaredMemberFunctions: Collection<KFunction<*>>
   public final get() {
      var var2: java.lang.Iterable = (var0 as KClassImpl).getData().invoke().getDeclaredNonStaticMembers();
      var var5: java.util.Collection = new ArrayList();

      for (Object var3 : var2) {
         var var1: Boolean;
         if (isNotExtension(var3 as KCallableImpl<?>) && var3 as KCallableImpl is KFunction) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var3);
         }
      }

      return var5;
   }

public final val declaredMemberProperties: Collection<KProperty1<T, *>>
   public final get() {
      var var2: java.lang.Iterable = (var0 as KClassImpl).getData().invoke().getDeclaredNonStaticMembers();
      var var5: java.util.Collection = new ArrayList();

      for (var2 : var2) {
         var var1: Boolean;
         if (isNotExtension(var2 as KCallableImpl<?>) && var2 as KCallableImpl is KProperty1) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var2);
         }
      }

      return var5;
   }

public final val declaredMembers: Collection<KCallable<*>>
   public final get() {
      return (var0 as KClassImpl).getData().invoke().getDeclaredMembers();
   }

public final val defaultType: KType
   public final get() {
      var var1: SimpleType = (var0 as KClassImpl).getDescriptor().getDefaultType();
      return new KTypeImpl(var1, (new Function0<Type>(var0) {
         final KClass $this_defaultType;

         {
            super(0);
            this.$this_defaultType = var1;
         }

         public final Type invoke() {
            return (this.$this_defaultType as KClassImpl).getJClass();
         }
      }) as Function0<? extends Type>);
   }

public final val functions: Collection<KFunction<*>>
   public final get() {
      var var1: java.lang.Iterable = var0.getMembers();
      var var3: java.util.Collection = new ArrayList();

      for (Object var2 : var1) {
         if (var2 is KFunction) {
            var3.add(var2);
         }
      }

      return var3;
   }

private final val isExtension: Boolean
   private final get() {
      var var1: Boolean;
      if (var0.getDescriptor().getExtensionReceiverParameter() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

private final val isNotExtension: Boolean
   private final get() {
      return isExtension(var0) xor true;
   }

public final val memberExtensionFunctions: Collection<KFunction<*>>
   public final get() {
      var var2: java.lang.Iterable = (var0 as KClassImpl).getData().invoke().getAllNonStaticMembers();
      var var5: java.util.Collection = new ArrayList();

      for (var2 : var2) {
         var var1: Boolean;
         if (isExtension(var2 as KCallableImpl<?>) && var2 as KCallableImpl is KFunction) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var2);
         }
      }

      return var5;
   }

public final val memberExtensionProperties: Collection<KProperty2<T, *, *>>
   public final get() {
      var var2: java.lang.Iterable = (var0 as KClassImpl).getData().invoke().getAllNonStaticMembers();
      var var5: java.util.Collection = new ArrayList();

      for (Object var4 : var2) {
         var var1: Boolean;
         if (isExtension(var4 as KCallableImpl<?>) && var4 as KCallableImpl is KProperty2) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var4);
         }
      }

      return var5;
   }

public final val memberFunctions: Collection<KFunction<*>>
   public final get() {
      var var2: java.lang.Iterable = (var0 as KClassImpl).getData().invoke().getAllNonStaticMembers();
      var var5: java.util.Collection = new ArrayList();

      for (var2 : var2) {
         var var1: Boolean;
         if (isNotExtension(var2 as KCallableImpl<?>) && var2 as KCallableImpl is KFunction) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var2);
         }
      }

      return var5;
   }

public final val memberProperties: Collection<KProperty1<T, *>>
   public final get() {
      var var2: java.lang.Iterable = (var0 as KClassImpl).getData().invoke().getAllNonStaticMembers();
      var var5: java.util.Collection = new ArrayList();

      for (Object var4 : var2) {
         var var1: Boolean;
         if (isNotExtension(var4 as KCallableImpl<?>) && var4 as KCallableImpl is KProperty1) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var4);
         }
      }

      return var5;
   }

public final val primaryConstructor: KFunction<T>?
   public final get() {
      var var1: java.util.Iterator = (var0 as KClassImpl).getConstructors().iterator();

      var var4: FunctionDescriptor;
      do {
         if (!var1.hasNext()) {
            var3 = null;
            break;
         }

         var3 = var1.next();
         var var2: KFunction = var3 as KFunction;
         Objects.requireNonNull(var3 as KFunction, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KFunctionImpl");
         var4 = (var2 as KFunctionImpl).getDescriptor();
         Objects.requireNonNull(var4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ConstructorDescriptor");
      } while (!((ConstructorDescriptor)var4).isPrimary());

      return var3 as KFunction<T>;
   }

public final val staticFunctions: Collection<KFunction<*>>
   public final get() {
      var var1: java.lang.Iterable = (var0 as KClassImpl).getData().invoke().getAllStaticMembers();
      var var3: java.util.Collection = new ArrayList();

      for (var1 : var1) {
         if (var1 is KFunction) {
            var3.add(var1);
         }
      }

      return var3;
   }

public final val staticProperties: Collection<KProperty0<*>>
   public final get() {
      var var2: java.lang.Iterable = (var0 as KClassImpl).getData().invoke().getAllStaticMembers();
      var var5: java.util.Collection = new ArrayList();

      for (Object var4 : var2) {
         var var1: Boolean;
         if (isNotExtension(var4 as KCallableImpl<?>) && var4 as KCallableImpl is KProperty0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var5.add(var4);
         }
      }

      return var5;
   }

public final val superclasses: List<KClass<*>>
   public final get() {
      var var4: java.lang.Iterable = var0.getSupertypes();
      var var2: java.util.Collection = new ArrayList();
      var var3: java.util.Iterator = var4.iterator();

      while (var3.hasNext()) {
         var var1: KClassifier = (var3.next() as KType).getClassifier();
         var var5: KClassifier = var1;
         if (var1 !is KClass) {
            var5 = null;
         }

         var0 = var5 as KClass;
         if (var5 as KClass != null) {
            var2.add(var0);
         }
      }

      return var2 as java.util.List<KClass<?>>;
   }

public fun <T : Any> KClass<T>.cast(value: Any?): T {
   if (var0.isInstance(var1)) {
      Objects.requireNonNull(var1, "null cannot be cast to non-null type T");
      return (T)var1;
   } else {
      var1 = new StringBuilder();
      var1.append("Value cannot be cast to ");
      var1.append(var0.getQualifiedName());
      throw (new TypeCastException(var1.toString())) as java.lang.Throwable;
   }
}

public fun <T : Any> KClass<T>.createInstance(): T {
   var var6: java.util.Iterator = var0.getConstructors().iterator();
   var var3: StringBuilder = null;
   var var1: Boolean = false;

   while (true) {
      if (!var6.hasNext()) {
         if (!var1) {
            var3 = null;
         }
         break;
      }

      var var2: Boolean;
      var var5: Any;
      label53: {
         var5 = var6.next();
         var var7: java.lang.Iterable = (var5 as KFunction).getParameters();
         if (var7 !is java.util.Collection || !(var7 as java.util.Collection).isEmpty()) {
            var var10: java.util.Iterator = var7.iterator();

            while (var10.hasNext()) {
               if (!(var10.next() as KParameter).isOptional()) {
                  var2 = false;
                  break label53;
               }
            }
         }

         var2 = true;
      }

      if (var2) {
         if (var1) {
            var3 = null;
            break;
         }

         var3 = (StringBuilder)var5;
         var1 = true;
      }
   }

   var3 = var3 as KFunction;
   if (var3 as KFunction != null) {
      return (T)((KFunction)var3).callBy(MapsKt.emptyMap());
   } else {
      var3 = new StringBuilder();
      var3.append("Class should have a single no-arg constructor: ");
      var3.append(var0);
      throw (new IllegalArgumentException(var3.toString())) as java.lang.Throwable;
   }
}

@JvmSynthetic
fun `getAllSuperclasses$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getAllSupertypes$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getCompanionObject$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getCompanionObjectInstance$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getDeclaredFunctions$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getDeclaredMemberExtensionFunctions$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getDeclaredMemberExtensionProperties$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getDeclaredMemberFunctions$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getDeclaredMemberProperties$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getDeclaredMembers$annotations`(var0: KClass) {
}

@Deprecated(message = "This function creates a type which rarely makes sense for generic classes. For example, such type can only be used in signatures of members of that class. Use starProjectedType or createType() for clearer semantics.")
@JvmSynthetic
fun `getDefaultType$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getFunctions$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getMemberExtensionFunctions$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getMemberExtensionProperties$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getMemberFunctions$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getMemberProperties$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getPrimaryConstructor$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getStaticFunctions$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getStaticProperties$annotations`(var0: KClass) {
}

@JvmSynthetic
fun `getSuperclasses$annotations`(var0: KClass) {
}

public fun KClass<*>.isSubclassOf(base: KClass<*>): Boolean {
   if (!(var0 == var1)) {
      var var4: java.util.Collection = CollectionsKt.listOf(var0);
      var var3: Function1 = KClasses$isSubclassOf$1.INSTANCE;
      var var5: Any = KClasses$isSubclassOf$1.INSTANCE;
      if (var3 != null) {
         var5 = new DFS.Neighbors(var3) {
            private final Function1 function;

            {
               this.function = var1;
            }
         };
      }

      var5 = DFS.ifAny(var4, var5 as DFS.Neighbors, (new Function1<KClass<?>, java.lang.Boolean>(var1) {
         final KClass $base;

         {
            super(1);
            this.$base = var1;
         }

         public final java.lang.Boolean invoke(KClass<?> var1) {
            return var1 == this.$base;
         }
      }) as Function1);
      if (!var5) {
         return false;
      }
   }

   return true;
}

public fun KClass<*>.isSuperclassOf(derived: KClass<*>): Boolean {
   return isSubclassOf(var1, var0);
}

public fun <T : Any> KClass<T>.safeCast(value: Any?): T? {
   if (var0.isInstance(var1)) {
      Objects.requireNonNull(var1, "null cannot be cast to non-null type T");
   } else {
      var1 = null;
   }

   return (T)var1;
}

