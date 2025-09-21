package kotlin.reflect.jvm.internal

import java.lang.reflect.Constructor
import java.lang.reflect.Method
import java.util.ArrayList
import java.util.Arrays
import java.util.LinkedHashMap
import java.util.Objects
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.ClassBasedDeclarationContainer
import kotlin.jvm.internal.PropertyReference1Impl
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KProperty
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectJavaClassFinderKt
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt
import kotlin.reflect.jvm.internal.impl.name.Name
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope

internal abstract class KDeclarationContainerImpl : ClassBasedDeclarationContainer {
   @JvmStatic
   public KDeclarationContainerImpl.Companion Companion = new KDeclarationContainerImpl.Companion(null);
   @JvmStatic
   private Class<?> DEFAULT_CONSTRUCTOR_MARKER = Class.forName("kotlin.jvm.internal.DefaultConstructorMarker");
   @JvmStatic
   private Regex LOCAL_PROPERTY_SIGNATURE = new Regex("<v#(\\d+)>");

   public abstract val constructorDescriptors: Collection<ConstructorDescriptor>
   protected open val methodOwner: Class<*>
      protected open get() {
         var var1: Class = ReflectClassUtilKt.getWrapperByPrimitive(this.getJClass());
         if (var1 == null) {
            var1 = this.getJClass();
         }

         return var1;
      }


   private fun addParametersAndMasks(result: MutableList<Class<*>>, desc: String, isConstructor: Boolean) {
      var var6: java.util.List = this.loadParameterTypes(var2);
      var1.addAll(var6);
      var var5: Int = (var6.size() + 32 - 1) / 32;

      for (int var4 = 0; var4 < var5; var4++) {
         var var7: Class = Int::class.javaPrimitiveType;
         var1.add(var7);
      }

      var var8: Class<Object>;
      if (var3) {
         var8 = (Class<Object>)DEFAULT_CONSTRUCTOR_MARKER;
      } else {
         var8 = Object::class.java;
      }

      var1.add(var8);
   }

   private fun loadParameterTypes(desc: String): List<Class<*>> {
      var var5: ArrayList = new ArrayList();
      var var3: Int = 1;

      while (var1.charAt(var3) != ')') {
         var var4: Int = var3;

         while (var1.charAt(var4) == '[') {
            var4++;
         }

         var var2: Char = var1.charAt(var4);
         if (StringsKt.contains$default("VZCBSIFJD", var2, false, 2, null)) {
            var4++;
         } else {
            if (var2 != 'L') {
               var var7: StringBuilder = new StringBuilder();
               var7.append("Unknown type prefix in the method signature: ");
               var7.append(var1);
               throw (new KotlinReflectionInternalError(var7.toString())) as java.lang.Throwable;
            }

            var4 = StringsKt.indexOf$default(var1, ';', var3, false, 4, null) + 1;
         }

         var5.add(this.parseType(var1, var3, var4));
         var3 = var4;
      }

      return var5;
   }

   private fun loadReturnType(desc: String): Class<*> {
      return this.parseType(var1, StringsKt.indexOf$default(var1, ')', 0, false, 6, null) + 1, var1.length());
   }

   private fun Class<*>.lookupMethod(name: String, parameterTypes: Array<Class<*>>, returnType: Class<*>, isStaticDefault: Boolean): Method? {
      if (var5) {
         var3[0] = var1;
      }

      var var8: Method = this.tryGetMethod(var1, var2, var3, var4);
      if (var8 != null) {
         return var8;
      } else {
         var var12: Class = var1.getSuperclass();
         if (var12 != null) {
            var8 = this.lookupMethod(var12, var2, var3, var4, var5);
            if (var8 != null) {
               return var8;
            }
         }

         var var11: Array<Class> = var1.getInterfaces();
         var var7: Int = var11.length;

         for (int var6 = 0; var6 < var7; var6++) {
            var var14: Class = var11[var6];
            var var9: Method = this.lookupMethod(var14, var2, var3, var4, var5);
            if (var9 != null) {
               return var9;
            }

            if (var5) {
               var var16: ClassLoader = ReflectClassUtilKt.getSafeClassLoader(var14);
               var var10: StringBuilder = new StringBuilder();
               var10.append(var14.getName());
               var10.append("$DefaultImpls");
               var var17: Class = ReflectJavaClassFinderKt.tryLoadClass(var16, var10.toString());
               if (var17 != null) {
                  var3[0] = var14;
                  var8 = this.tryGetMethod(var17, var2, var3, var4);
                  if (var8 != null) {
                     return var8;
                  }
               }
            }
         }

         return null;
      }
   }

   private fun parseType(desc: String, begin: Int, end: Int): Class<*> {
      var var4: Char = var1.charAt(var2);
      var var6: Class;
      if (var4 != 'F') {
         if (var4 != 'L') {
            if (var4 != 'S') {
               if (var4 != 'V') {
                  if (var4 != 'I') {
                     if (var4 != 'J') {
                        if (var4 != 'Z') {
                           if (var4 != '[') {
                              switch (var4) {
                                 case 'B':
                                    var6 = java.lang.Byte::class.javaPrimitiveType;
                                    break;
                                 case 'C':
                                    var6 = Character::class.javaPrimitiveType;
                                    break;
                                 case 'D':
                                    var6 = java.lang.Double::class.javaPrimitiveType;
                                    break;
                                 default:
                                    var var5: StringBuilder = new StringBuilder();
                                    var5.append("Unknown type prefix in the method signature: ");
                                    var5.append(var1);
                                    throw (new KotlinReflectionInternalError(var5.toString())) as java.lang.Throwable;
                              }
                           } else {
                              var6 = UtilKt.createArrayType(this.parseType(var1, var2 + 1, var3));
                           }
                        } else {
                           var6 = java.lang.Boolean::class.javaPrimitiveType;
                        }
                     } else {
                        var6 = java.lang.Long::class.javaPrimitiveType;
                     }
                  } else {
                     var6 = Int::class.javaPrimitiveType;
                  }
               } else {
                  var6 = Void::class.javaPrimitiveType;
               }
            } else {
               var6 = java.lang.Short::class.javaPrimitiveType;
            }
         } else {
            var var8: ClassLoader = ReflectClassUtilKt.getSafeClassLoader(this.getJClass());
            Objects.requireNonNull(var1, "null cannot be cast to non-null type java.lang.String");
            var1 = var1.substring(var2 + 1, var3 - 1);
            var6 = var8.loadClass(StringsKt.replace$default(var1, '/', '.', false, 4, null));
         }
      } else {
         var6 = java.lang.Float::class.javaPrimitiveType;
      }

      return var6;
   }

   private fun Class<*>.tryGetConstructor(parameterTypes: List<Class<*>>): Constructor<*>? {
      try {
         var8 = var2.toArray(new Class[0]);
      } catch (NoSuchMethodException var5) {
         return null;
      }

      if (var8 != null) {
         try {
            return var1.getDeclaredConstructor(Arrays.copyOf(var8 as Class<?>[], (var8 as Class[]).length));
         } catch (NoSuchMethodException var4) {
         }
      } else {
         try {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
         } catch (NoSuchMethodException var3) {
         }
      }

      return null;
   }

   private fun Class<*>.tryGetMethod(name: String, parameterTypes: Array<Class<*>>, returnType: Class<*>): Method? {
      try {
         var var10: Method = var1.getDeclaredMethod(var2, Arrays.copyOf(var3, var3.length));
         if (var10.getReturnType() == var4) {
            return var10;
         }
      } catch (NoSuchMethodException var14) {
         return null;
      }

      var var7: Int;
      var var16: Array<Method>;
      try {
         var16 = var1.getDeclaredMethods();
         var7 = var16.length;
      } catch (NoSuchMethodException var13) {
         return null;
      }

      for (int var5 = 0; var5 < var7; var5++) {
         var var15: Method = var16[var5];

         var var6: Boolean;
         label44: {
            label43: {
               var var8: Boolean;
               try {
                  if (!(var15.getName() == var2) || !(var15.getReturnType() == var4)) {
                     break label43;
                  }

                  var var11: Array<Class> = var15.getParameterTypes();
                  var8 = Arrays.equals((Object[])var11, (Object[])var3);
               } catch (NoSuchMethodException var12) {
                  return null;
               }

               if (var8) {
                  var6 = true;
                  break label44;
               }
            }

            var6 = false;
         }

         if (var6) {
            return var16[var5];
         }
      }

      return null;
   }

   public fun findConstructorBySignature(desc: String): Constructor<*>? {
      return this.tryGetConstructor(this.getJClass(), this.loadParameterTypes(var1));
   }

   public fun findDefaultConstructor(desc: String): Constructor<*>? {
      var var2: Class = this.getJClass();
      var var3: java.util.List = new ArrayList();
      this.addParametersAndMasks(var3, var1, true);
      return this.tryGetConstructor(var2, var3);
   }

   public fun findDefaultMethod(name: String, desc: String, isMember: Boolean): Method? {
      if (var1 == "<init>") {
         return null;
      } else {
         var var5: ArrayList = new ArrayList();
         if (var3) {
            var5.add(this.getJClass());
         }

         this.addParametersAndMasks(var5, var2, false);
         var var4: Class = this.getMethodOwner();
         var var6: StringBuilder = new StringBuilder();
         var6.append(var1);
         var6.append("$default");
         var1 = var6.toString();
         var var8: Array<Any> = var5.toArray(new Class[0]);
         Objects.requireNonNull(var8, "null cannot be cast to non-null type kotlin.Array<T>");
         return this.lookupMethod(var4, var1, var8 as Class<?>[], this.loadReturnType(var2), var3);
      }
   }

   public fun findFunctionDescriptor(name: String, signature: String): FunctionDescriptor {
      var var5: java.util.Collection;
      if (var1 == "<init>") {
         var5 = CollectionsKt.toList(this.getConstructorDescriptors());
      } else {
         var var12: Name = Name.identifier(var1);
         var5 = this.getFunctions(var12);
      }

      var var13: java.lang.Iterable = var5;
      var var9: java.util.Collection = new ArrayList();

      for (Object var8 : var13) {
         if (RuntimeTypeMapper.INSTANCE.mapSignature(var8 as FunctionDescriptor).asString() == var2) {
            var9.add(var8);
         }
      }

      var var15: java.util.List = var9 as java.util.List;
      var var4: Int = (var9 as java.util.List).size();
      var var3: Boolean = true;
      if (var4 != 1) {
         var var16: java.lang.String = CollectionsKt.joinToString$default(var13, "\n", null, null, 0, null, <unrepresentable>.INSTANCE, 30, null);
         var var14: StringBuilder = new StringBuilder();
         var14.append("Function '");
         var14.append(var1);
         var14.append("' (JVM signature: ");
         var14.append(var2);
         var14.append(") not resolved in ");
         var14.append(this);
         var14.append(':');
         if (var16.length() != 0) {
            var3 = false;
         }

         if (var3) {
            var1 = " no members found";
         } else {
            var var11: StringBuilder = new StringBuilder();
            var11.append('\n');
            var11.append(var16);
            var1 = var11.toString();
         }

         var14.append(var1);
         throw (new KotlinReflectionInternalError(var14.toString())) as java.lang.Throwable;
      } else {
         return CollectionsKt.single(var15);
      }
   }

   public fun findMethodBySignature(name: String, desc: String): Method? {
      if (var1 == "<init>") {
         return null;
      } else {
         var var3: Array<Any> = this.loadParameterTypes(var2).toArray(new Class[0]);
         Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlin.Array<T>");
         var var7: Array<Class> = var3 as Class[];
         var var6: Class = this.loadReturnType(var2);
         var var4: Method = this.lookupMethod(this.getMethodOwner(), var1, var7, var6, false);
         if (var4 != null) {
            return var4;
         } else {
            if (this.getMethodOwner().isInterface()) {
               var var5: Method = this.lookupMethod(Object.class, var1, var7, var6, false);
               if (var5 != null) {
                  return var5;
               }
            }

            return null;
         }
      }
   }

   public fun findPropertyDescriptor(name: String, signature: String): PropertyDescriptor {
      var var4: MatchResult = LOCAL_PROPERTY_SIGNATURE.matchEntire(var2);
      var var3: Boolean = true;
      if (var4 != null) {
         var1 = var4.getDestructured().getMatch().getGroupValues().get(1);
         var var13: PropertyDescriptor = this.getLocalProperty(Integer.parseInt(var1));
         if (var13 != null) {
            return var13;
         } else {
            var var14: StringBuilder = new StringBuilder();
            var14.append("Local property #");
            var14.append(var1);
            var14.append(" not found in ");
            var14.append(this.getJClass());
            throw (new KotlinReflectionInternalError(var14.toString())) as java.lang.Throwable;
         }
      } else {
         var var15: Name = Name.identifier(var1);
         var var5: java.lang.Iterable = this.getProperties(var15);
         var var16: java.util.Collection = new ArrayList();

         for (var5 : var5) {
            if (RuntimeTypeMapper.INSTANCE.mapPropertySignature(var5 as PropertyDescriptor).asString() == var2) {
               var16.add(var5);
            }
         }

         var var17: java.util.List = var16 as java.util.List;
         if ((var16 as java.util.List).isEmpty()) {
            var var18: StringBuilder = new StringBuilder();
            var18.append("Property '");
            var18.append(var1);
            var18.append("' (JVM signature: ");
            var18.append(var2);
            var18.append(") not resolved in ");
            var18.append(this);
            throw (new KotlinReflectionInternalError(var18.toString())) as java.lang.Throwable;
         } else if (var17.size() != 1) {
            var var19: java.lang.Iterable = var17;
            var var28: java.util.Map = new LinkedHashMap();

            for (Object var8 : var19) {
               var var9: DescriptorVisibility = (var8 as PropertyDescriptor).getVisibility();
               var5 = (java.lang.Iterable)var28.get(var9);
               var4 = var5;
               if (var5 == null) {
                  var4 = new ArrayList();
                  var28.put(var9, var4);
               }

               (var4 as java.util.List).add(var8);
            }

            var var21: java.util.Collection = MapsKt.toSortedMap(var28, <unrepresentable>.INSTANCE).values();
            var var22: java.util.List = CollectionsKt.last(var21);
            if (var22.size() == 1) {
               return CollectionsKt.first(var22);
            } else {
               var var23: Name = Name.identifier(var1);
               var var27: java.lang.String = CollectionsKt.joinToString$default(
                  this.getProperties(var23), "\n", null, null, 0, null, <unrepresentable>.INSTANCE, 30, null
               );
               var var24: StringBuilder = new StringBuilder();
               var24.append("Property '");
               var24.append(var1);
               var24.append("' (JVM signature: ");
               var24.append(var2);
               var24.append(") not resolved in ");
               var24.append(this);
               var24.append(':');
               if (var27.length() != 0) {
                  var3 = false;
               }

               if (var3) {
                  var1 = " no members found";
               } else {
                  var var11: StringBuilder = new StringBuilder();
                  var11.append('\n');
                  var11.append(var27);
                  var1 = var11.toString();
               }

               var24.append(var1);
               throw (new KotlinReflectionInternalError(var24.toString())) as java.lang.Throwable;
            }
         } else {
            return CollectionsKt.single(var17);
         }
      }
   }

   public abstract fun getFunctions(name: Name): Collection<FunctionDescriptor> {
   }

   public abstract fun getLocalProperty(index: Int): PropertyDescriptor? {
   }

   protected fun getMembers(scope: MemberScope, belonginess: kotlin.reflect.jvm.internal.KDeclarationContainerImpl.MemberBelonginess): Collection<
         KCallableImpl<*>
      > {
      var var3: CreateKCallableVisitor = new CreateKCallableVisitor(this, this) {
         final KDeclarationContainerImpl this$0;

         {
            super(var2);
            this.this$0 = var1;
         }

         public KCallableImpl<?> visitConstructorDescriptor(ConstructorDescriptor var1, Unit var2) {
            var var3: StringBuilder = new StringBuilder();
            var3.append("No constructors should appear here: ");
            var3.append(var1);
            throw (new IllegalStateException(var3.toString())) as java.lang.Throwable;
         }
      };
      var var7: java.lang.Iterable = ResolutionScope.DefaultImpls.getContributedDescriptors$default(var1, null, null, 3, null);
      var var4: java.util.Collection = new ArrayList();

      for (DeclarationDescriptor var8 : var7) {
         label20:
         if (var8 is CallableMemberDescriptor
            && (var8 as CallableMemberDescriptor).getVisibility() == DescriptorVisibilities.INVISIBLE_FAKE xor true
            && var2.accept(var8 as CallableMemberDescriptor)) {
            var9 = var8.accept(var3, Unit.INSTANCE);
            break label20;
         } else {
            var9 = null;
         }

         if (var9 != null) {
            var4.add(var9);
         }
      }

      return CollectionsKt.toList(var4);
   }

   public abstract fun getProperties(name: Name): Collection<PropertyDescriptor> {
   }

   companion object Companion private constructor() {
      private final val DEFAULT_CONSTRUCTOR_MARKER: Class<*>
      internal final val LOCAL_PROPERTY_SIGNATURE: Regex

   }

   abstract inner class Data {
      @JvmStatic
      KProperty[] $$delegatedProperties = new KProperty[]{
         Reflection.property1(
            new PropertyReference1Impl(
               KDeclarationContainerImpl.Data::class, "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"
            )
         )
      };
      KDeclarationContainerImpl this$0;

      public final val moduleData: RuntimeModuleData

      open fun Data(var1: KDeclarationContainerImpl) {
         this.this$0 = var1;
         this.moduleData$delegate = ReflectProperties.lazySoft((new Function0<RuntimeModuleData>(this) {
            final KDeclarationContainerImpl.Data this$0;

            {
               super(0);
               this.this$0 = var1;
            }

            public final RuntimeModuleData invoke() {
               return ModuleByClassLoaderKt.getOrCreateModule(this.this$0.this$0.getJClass());
            }
         }) as Function0);
      }

      fun getModuleData(): RuntimeModuleData {
         return this.moduleData$delegate.getValue(this, $$delegatedProperties[0]) as RuntimeModuleData;
      }
   }

   protected enum class MemberBelonginess {
      @JvmStatic
      DECLARED,
      @JvmStatic
      INHERITED;
      @JvmStatic
      private KDeclarationContainerImpl.MemberBelonginess[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @JvmStatic
      fun {
         var var0: KDeclarationContainerImpl.MemberBelonginess = new KDeclarationContainerImpl.MemberBelonginess();
         DECLARED = var0;
         var var1: KDeclarationContainerImpl.MemberBelonginess = new KDeclarationContainerImpl.MemberBelonginess();
         INHERITED = var1;
         $VALUES = new KDeclarationContainerImpl.MemberBelonginess[]{var0, var1};
      }


      public fun accept(member: CallableMemberDescriptor): Boolean {
         var var6: CallableMemberDescriptor.Kind = var1.getKind();
         var var4: Boolean = var6.isReal();
         var var2: Boolean;
         if (this === DECLARED) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var4 == var2) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }
}
