package kotlin.reflect.jvm.internal

import java.lang.reflect.Method
import kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinFunction
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames
import kotlin.reflect.jvm.internal.impl.builtins.jvm.CloneableClassScope
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaConstructor
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaField
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaMethod
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi
import kotlin.reflect.jvm.internal.impl.load.java.SpecialBuiltinMembers
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassConstructorDescriptor
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaPropertyDescriptor
import kotlin.reflect.jvm.internal.impl.load.java.sources.JavaSourceElement
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaElement
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil
import kotlin.reflect.jvm.internal.impl.name.ClassId
import kotlin.reflect.jvm.internal.impl.name.FqName
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedCallableMemberDescriptor
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor

internal object RuntimeTypeMapper private constructor() {
   @JvmStatic
   public RuntimeTypeMapper INSTANCE = new RuntimeTypeMapper();

   private final val JAVA_LANG_VOID: ClassId
   private final val primitiveType: PrimitiveType?

   @JvmStatic
   fun {
      var var0: ClassId = ClassId.topLevel(new FqName("java.lang.Void"));
      JAVA_LANG_VOID = var0;
   }


   fun getPrimitiveType(var1: Class<?>): PrimitiveType {
      var var3: PrimitiveType;
      if (var1.isPrimitive()) {
         var var2: JvmPrimitiveType = JvmPrimitiveType.get(var1.getSimpleName());
         var3 = var2.getPrimitiveType();
      } else {
         var3 = null;
      }

      return var3;
   }

   private fun isKnownBuiltInFunction(descriptor: FunctionDescriptor): Boolean {
      if (!DescriptorFactory.isEnumValueOfMethod(var1) && !DescriptorFactory.isEnumValuesMethod(var1)) {
         return var1.getName() == CloneableClassScope.Companion.getCLONE_NAME() && var1.getValueParameters().isEmpty();
      } else {
         return true;
      }
   }

   private fun mapJvmFunctionSignature(descriptor: FunctionDescriptor): KotlinFunction {
      return new JvmFunctionSignature.KotlinFunction(
         new JvmMemberSignature.Method(this.mapName(var1), MethodSignatureMappingKt.computeJvmDescriptor$default(var1, false, false, 1, null))
      );
   }

   private fun mapName(descriptor: CallableMemberDescriptor): String {
      var var2: java.lang.String = SpecialBuiltinMembers.getJvmMethodNameIfSpecial(var1);
      var var3: java.lang.String;
      if (var2 != null) {
         var3 = var2;
      } else if (var1 is PropertyGetterDescriptor) {
         var var4: java.lang.String = DescriptorUtilsKt.getPropertyIfAccessor(var1).getName().asString();
         var3 = JvmAbi.getterName(var4);
      } else if (var1 is PropertySetterDescriptor) {
         var var5: java.lang.String = DescriptorUtilsKt.getPropertyIfAccessor(var1).getName().asString();
         var3 = JvmAbi.setterName(var5);
      } else {
         var3 = var1.getName().asString();
      }

      return var3;
   }

   public fun mapJvmClassToKotlinClassId(klass: Class<*>): ClassId {
      if (var1.isArray()) {
         var1 = var1.getComponentType();
         var var6: PrimitiveType = this.getPrimitiveType(var1);
         if (var6 != null) {
            return new ClassId(StandardNames.BUILT_INS_PACKAGE_FQ_NAME, var6.getArrayTypeName());
         } else {
            var var7: ClassId = ClassId.topLevel(StandardNames.FqNames.array.toSafe());
            return var7;
         }
      } else if (var1 == Void::class.javaPrimitiveType) {
         return JAVA_LANG_VOID;
      } else {
         var var2: PrimitiveType = this.getPrimitiveType(var1);
         if (var2 != null) {
            return new ClassId(StandardNames.BUILT_INS_PACKAGE_FQ_NAME, var2.getTypeName());
         } else {
            var var4: ClassId = ReflectClassUtilKt.getClassId(var1);
            if (!var4.isLocal()) {
               var var8: JavaToKotlinClassMap = JavaToKotlinClassMap.INSTANCE;
               var var3: FqName = var4.asSingleFqName();
               var var9: ClassId = var8.mapJavaToKotlin(var3);
               if (var9 != null) {
                  return var9;
               }
            }

            return var4;
         }
      }
   }

   public fun mapPropertySignature(possiblyOverriddenProperty: PropertyDescriptor): JvmPropertySignature {
      var var8: CallableMemberDescriptor = DescriptorUtils.unwrapFakeOverride(var1);
      var var5: PropertyDescriptor = (var8 as PropertyDescriptor).getOriginal();
      var var2: Boolean = var5 is DeserializedPropertyDescriptor;
      var var9: JvmFunctionSignature.KotlinFunction = null;
      if (var2) {
         var var3: DeserializedPropertyDescriptor = var5 as DeserializedPropertyDescriptor;
         var var26: ProtoBuf.Property = (var5 as DeserializedPropertyDescriptor).getProto();
         var var6: GeneratedMessageLite.ExtendableMessage = var26;
         var var7: GeneratedMessageLite.GeneratedExtension = JvmProtoBuf.propertySignature;
         var var30: JvmProtoBuf.JvmPropertySignature = ProtoBufUtilKt.getExtensionOrNull(var6, var7);
         if (var30 != null) {
            return new JvmPropertySignature.KotlinProperty(var5, var26, var30, var3.getNameResolver(), var3.getTypeTable());
         }
      } else if (var5 is JavaPropertyDescriptor) {
         var var21: SourceElement = (var5 as JavaPropertyDescriptor).getSource();
         var var10: SourceElement = var21;
         if (var21 !is JavaSourceElement) {
            var10 = null;
         }

         var var11: JavaSourceElement = var10 as JavaSourceElement;
         var var12: JavaElement;
         if (var10 as JavaSourceElement != null) {
            var12 = var11.getJavaElement();
         } else {
            var12 = null;
         }

         var var13: JvmPropertySignature;
         if (var12 is ReflectJavaField) {
            var13 = new JvmPropertySignature.JavaField((var12 as ReflectJavaField).getMember());
         } else {
            if (var12 !is ReflectJavaMethod) {
               var var25: StringBuilder = new StringBuilder();
               var25.append("Incorrect resolution sequence for Java field ");
               var25.append(var5);
               var25.append(" (source = ");
               var25.append(var12);
               var25.append(')');
               throw (new KotlinReflectionInternalError(var25.toString())) as java.lang.Throwable;
            }

            var var31: Method = (var12 as ReflectJavaMethod).getMember();
            var var14: PropertySetterDescriptor = var5.getSetter();
            var var15: SourceElement;
            if (var14 != null) {
               var15 = var14.getSource();
            } else {
               var15 = null;
            }

            var21 = var15;
            if (var15 !is JavaSourceElement) {
               var21 = null;
            }

            var var16: JavaSourceElement = var21 as JavaSourceElement;
            var var17: JavaElement;
            if (var21 as JavaSourceElement != null) {
               var17 = var16.getJavaElement();
            } else {
               var17 = null;
            }

            var var23: JavaElement = var17;
            if (var17 !is ReflectJavaMethod) {
               var23 = null;
            }

            var var24: ReflectJavaMethod = var23 as ReflectJavaMethod;
            var var18: Method = null;
            if (var24 != null) {
               var18 = var24.getMember();
            }

            var13 = new JvmPropertySignature.JavaMethodProperty(var31, var18);
         }

         return var13;
      }

      var var19: PropertyGetterDescriptor = var5.getGetter();
      var var27: FunctionDescriptor = var19;
      var var20: RuntimeTypeMapper = this;
      var var28: JvmFunctionSignature.KotlinFunction = this.mapJvmFunctionSignature(var27);
      var var29: PropertySetterDescriptor = var5.getSetter();
      if (var29 != null) {
         var9 = var20.mapJvmFunctionSignature(var29);
      }

      return new JvmPropertySignature.MappedKotlinProperty(var28, var9);
   }

   public fun mapSignature(possiblySubstitutedFunction: FunctionDescriptor): JvmFunctionSignature {
      var var3: CallableMemberDescriptor = DescriptorUtils.unwrapFakeOverride(var1);
      var var5: FunctionDescriptor = (var3 as FunctionDescriptor).getOriginal();
      if (var5 is DeserializedCallableMemberDescriptor) {
         var var6: DeserializedCallableMemberDescriptor = var5 as DeserializedCallableMemberDescriptor;
         var var27: MessageLite = (var5 as DeserializedCallableMemberDescriptor).getProto();
         if (var27 is ProtoBuf.Function) {
            var var24: JvmMemberSignature.Method = JvmProtoBufUtil.INSTANCE
               .getJvmMethodSignature(var27 as ProtoBuf.Function, var6.getNameResolver(), var6.getTypeTable());
            if (var24 != null) {
               return new JvmFunctionSignature.KotlinFunction(var24);
            }
         }

         if (var27 is ProtoBuf.Constructor) {
            var var25: JvmMemberSignature.Method = JvmProtoBufUtil.INSTANCE
               .getJvmConstructorSignature(var27 as ProtoBuf.Constructor, var6.getNameResolver(), var6.getTypeTable());
            if (var25 != null) {
               var var17: DeclarationDescriptor = var1.getContainingDeclaration();
               var var18: JvmFunctionSignature;
               if (InlineClassesUtilsKt.isInlineClass(var17)) {
                  var18 = new JvmFunctionSignature.KotlinFunction(var25);
               } else {
                  var18 = new JvmFunctionSignature.KotlinConstructor(var25);
               }

               return var18;
            }
         }

         return this.mapJvmFunctionSignature(var5);
      } else if (var5 is JavaMethodDescriptor) {
         var var26: SourceElement = (var5 as JavaMethodDescriptor).getSource();
         var var11: SourceElement = var26;
         if (var26 !is JavaSourceElement) {
            var11 = null;
         }

         var var12: JavaSourceElement = var11 as JavaSourceElement;
         var var13: JavaElement;
         if (var11 as JavaSourceElement != null) {
            var13 = var12.getJavaElement();
         } else {
            var13 = null;
         }

         if (var13 !is ReflectJavaMethod) {
            var13 = null;
         }

         var var14: ReflectJavaMethod = var13 as ReflectJavaMethod;
         if (var13 as ReflectJavaMethod != null) {
            var var15: Method = var14.getMember();
            if (var15 != null) {
               return new JvmFunctionSignature.JavaMethod(var15);
            }
         }

         var var16: StringBuilder = new StringBuilder();
         var16.append("Incorrect resolution sequence for Java method ");
         var16.append(var5);
         throw (new KotlinReflectionInternalError(var16.toString())) as java.lang.Throwable;
      } else if (var5 !is JavaClassConstructorDescriptor) {
         if (this.isKnownBuiltInFunction(var5)) {
            return this.mapJvmFunctionSignature(var5);
         } else {
            var var10: StringBuilder = new StringBuilder();
            var10.append("Unknown origin of ");
            var10.append(var5);
            var10.append(" (");
            var10.append(var5.getClass());
            var10.append(')');
            throw (new KotlinReflectionInternalError(var10.toString())) as java.lang.Throwable;
         }
      } else {
         var var20: SourceElement = (var5 as JavaClassConstructorDescriptor).getSource();
         var var7: SourceElement = var20;
         if (var20 !is JavaSourceElement) {
            var7 = null;
         }

         var var21: JavaSourceElement = var7 as JavaSourceElement;
         var var8: JavaElement = null;
         if (var21 != null) {
            var8 = var21.getJavaElement();
         }

         if (var8 is ReflectJavaConstructor) {
            return new JvmFunctionSignature.JavaConstructor((var8 as ReflectJavaConstructor).getMember());
         } else {
            if (var8 is ReflectJavaClass) {
               var var22: ReflectJavaClass = var8 as ReflectJavaClass;
               if ((var8 as ReflectJavaClass).isAnnotationType()) {
                  return new JvmFunctionSignature.FakeJavaAnnotationConstructor(var22.getElement());
               }
            }

            var var23: StringBuilder = new StringBuilder();
            var23.append("Incorrect resolution sequence for Java constructor ");
            var23.append(var5);
            var23.append(" (");
            var23.append(var8);
            var23.append(')');
            throw (new KotlinReflectionInternalError(var23.toString())) as java.lang.Throwable;
         }
      }
   }
}
