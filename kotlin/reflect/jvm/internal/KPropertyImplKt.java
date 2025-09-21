package kotlin.reflect.jvm.internal

import java.lang.reflect.Field
import java.lang.reflect.Method
import java.lang.reflect.Modifier
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.reflect.jvm.internal.KPropertyImpl.Accessor
import kotlin.reflect.jvm.internal.calls.Caller
import kotlin.reflect.jvm.internal.calls.CallerImpl
import kotlin.reflect.jvm.internal.calls.InlineClassAwareCallerKt
import kotlin.reflect.jvm.internal.calls.InternalUnderlyingValOfInlineClass
import kotlin.reflect.jvm.internal.calls.ThrowingCaller
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils
import kotlin.reflect.jvm.internal.impl.resolve.InlineClassesUtilsKt
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor
import kotlin.reflect.jvm.internal.impl.types.TypeUtils

internal final val boundReceiver: Any?
   internal final get() {
      return var0.getProperty().getBoundReceiver();
   }

@JvmSynthetic
fun `access$computeCallerForAccessor`(var0: KPropertyImpl.Accessor, var1: Boolean): Caller {
   return computeCallerForAccessor(var0, var1);
}

@JvmSynthetic
fun `access$isJvmFieldPropertyInCompanionObject`(var0: PropertyDescriptor): Boolean {
   return isJvmFieldPropertyInCompanionObject(var0);
}

private fun Accessor<*, *>.computeCallerForAccessor(isGetter: Boolean): Caller<*> {
   if (KDeclarationContainerImpl.Companion.getLOCAL_PROPERTY_SIGNATURE$kotlin_reflection().matches(var0.getProperty().getSignature())) {
      return ThrowingCaller.INSTANCE;
   } else {
      label131: {
         var var4: Function0 = new Function0<java.lang.Boolean>(var0) {
            final KPropertyImpl.Accessor $this_computeCallerForAccessor;

            {
               super(0);
               this.$this_computeCallerForAccessor = var1;
            }

            public final boolean invoke() {
               return this.$this_computeCallerForAccessor.getProperty().getDescriptor().getAnnotations().hasAnnotation(UtilKt.getJVM_STATIC());
            }
         };
         var var3: Function1 = new Function1<Field, CallerImpl<? extends Field>>(var0, var1, new Function0<java.lang.Boolean>(var0) {
            final KPropertyImpl.Accessor $this_computeCallerForAccessor;

            {
               super(0);
               this.$this_computeCallerForAccessor = var1;
            }

            public final boolean invoke() {
               return TypeUtils.isNullableType(this.$this_computeCallerForAccessor.getProperty().getDescriptor().getType()) xor true;
            }
         }, var4) {
            final boolean $isGetter;
            final <unrepresentable> $isJvmStaticProperty$1;
            final <unrepresentable> $isNotNullProperty$2;
            final KPropertyImpl.Accessor $this_computeCallerForAccessor;

            {
               super(1);
               this.$this_computeCallerForAccessor = var1;
               this.$isGetter = var2;
               this.$isNotNullProperty$2 = var3;
               this.$isJvmStaticProperty$1 = var4;
            }

            public final CallerImpl<Field> invoke(Field var1) {
               var var3: CallerImpl;
               if (!KPropertyImplKt.access$isJvmFieldPropertyInCompanionObject(this.$this_computeCallerForAccessor.getProperty().getDescriptor())
                  && Modifier.isStatic(var1.getModifiers())) {
                  if (this.$isJvmStaticProperty$1.invoke()) {
                     if (this.$isGetter) {
                        var var5: CallerImpl.FieldGetter;
                        if (this.$this_computeCallerForAccessor.isBound()) {
                           var5 = new CallerImpl.FieldGetter.BoundJvmStaticInObject(var1);
                        } else {
                           var5 = new CallerImpl.FieldGetter.JvmStaticInObject(var1);
                        }

                        var3 = var5;
                     } else {
                        var var6: CallerImpl.FieldSetter;
                        if (this.$this_computeCallerForAccessor.isBound()) {
                           var6 = new CallerImpl.FieldSetter.BoundJvmStaticInObject(var1, this.$isNotNullProperty$2.invoke());
                        } else {
                           var6 = new CallerImpl.FieldSetter.JvmStaticInObject(var1, this.$isNotNullProperty$2.invoke());
                        }

                        var3 = var6;
                     }
                  } else if (this.$isGetter) {
                     var3 = new CallerImpl.FieldGetter.Static(var1);
                  } else {
                     var3 = new CallerImpl.FieldSetter.Static(var1, this.$isNotNullProperty$2.invoke());
                  }
               } else if (this.$isGetter) {
                  var var2: CallerImpl.FieldGetter;
                  if (this.$this_computeCallerForAccessor.isBound()) {
                     var2 = new CallerImpl.FieldGetter.BoundInstance(var1, KPropertyImplKt.getBoundReceiver(this.$this_computeCallerForAccessor));
                  } else {
                     var2 = new CallerImpl.FieldGetter.Instance(var1);
                  }

                  var3 = var2;
               } else {
                  var var4: CallerImpl.FieldSetter;
                  if (this.$this_computeCallerForAccessor.isBound()) {
                     var4 = new CallerImpl.FieldSetter.BoundInstance(
                        var1, this.$isNotNullProperty$2.invoke(), KPropertyImplKt.getBoundReceiver(this.$this_computeCallerForAccessor)
                     );
                  } else {
                     var4 = new CallerImpl.FieldSetter.Instance(var1, this.$isNotNullProperty$2.invoke());
                  }

                  var3 = var4;
               }

               return var3;
            }
         };
         var var2: JvmPropertySignature = RuntimeTypeMapper.INSTANCE.mapPropertySignature(var0.getProperty().getDescriptor());
         var var12: Caller;
         if (var2 !is JvmPropertySignature.KotlinProperty) {
            if (var2 is JvmPropertySignature.JavaField) {
               var12 = var3.invoke((var2 as JvmPropertySignature.JavaField).getField());
            } else {
               if (var2 !is JvmPropertySignature.JavaMethodProperty) {
                  if (var2 is JvmPropertySignature.MappedKotlinProperty) {
                     var var23: JvmFunctionSignature.KotlinFunction;
                     if (var1) {
                        var23 = (var2 as JvmPropertySignature.MappedKotlinProperty).getGetterSignature();
                     } else {
                        var23 = (var2 as JvmPropertySignature.MappedKotlinProperty).getSetterSignature();
                        if (var23 == null) {
                           var var26: StringBuilder = new StringBuilder();
                           var26.append("No setter found for property ");
                           var26.append(var0.getProperty());
                           throw (new KotlinReflectionInternalError(var26.toString())) as java.lang.Throwable;
                        }
                     }

                     var var24: Method = var0.getProperty().getContainer().findMethodBySignature(var23.getMethodName(), var23.getMethodDesc());
                     if (var24 != null) {
                        Modifier.isStatic(var24.getModifiers());
                        var var7: Caller;
                        if (var0.isBound()) {
                           var7 = new CallerImpl.Method.BoundInstance(var24, getBoundReceiver(var0));
                        } else {
                           var7 = new CallerImpl.Method.Instance(var24);
                        }

                        return var7;
                     }

                     var var25: StringBuilder = new StringBuilder();
                     var25.append("No accessor found for property ");
                     var25.append(var0.getProperty());
                     throw (new KotlinReflectionInternalError(var25.toString())) as java.lang.Throwable;
                  }

                  throw new NoWhenBranchMatchedException();
               }

               var var21: Method;
               if (var1) {
                  var21 = (var2 as JvmPropertySignature.JavaMethodProperty).getGetterMethod();
               } else {
                  var var27: JvmPropertySignature.JavaMethodProperty = var2 as JvmPropertySignature.JavaMethodProperty;
                  var21 = (var2 as JvmPropertySignature.JavaMethodProperty).getSetterMethod();
                  if (var21 == null) {
                     var var6: StringBuilder = new StringBuilder();
                     var6.append("No source found for setter of Java method property: ");
                     var6.append(var27.getGetterMethod());
                     throw (new KotlinReflectionInternalError(var6.toString())) as java.lang.Throwable;
                  }
               }

               var var22: CallerImpl.Method;
               if (var0.isBound()) {
                  var22 = new CallerImpl.Method.BoundInstance(var21, getBoundReceiver(var0));
               } else {
                  var22 = new CallerImpl.Method.Instance(var21);
               }

               var12 = var22;
            }
         } else {
            var var5: JvmPropertySignature.KotlinProperty;
            label117: {
               var5 = var2 as JvmPropertySignature.KotlinProperty;
               var var8: JvmProtoBuf.JvmPropertySignature = (var2 as JvmPropertySignature.KotlinProperty).getSignature();
               if (var1) {
                  if (var8.hasGetter()) {
                     var9 = var8.getGetter();
                     break label117;
                  }
               } else if (var8.hasSetter()) {
                  var9 = var8.getSetter();
                  break label117;
               }

               var9 = null;
            }

            var var10: Method;
            if (var9 != null) {
               var10 = var0.getProperty()
                  .getContainer()
                  .findMethodBySignature(var5.getNameResolver().getString(var9.getName()), var5.getNameResolver().getString(var9.getDesc()));
            } else {
               var10 = null;
            }

            if (var10 == null) {
               if (InlineClassesUtilsKt.isUnderlyingPropertyOfInlineClass(var0.getProperty().getDescriptor())
                  && var0.getProperty().getDescriptor().getVisibility() == DescriptorVisibilities.INTERNAL) {
                  var var17: Class = InlineClassAwareCallerKt.toInlineClass(var0.getProperty().getDescriptor().getContainingDeclaration());
                  if (var17 == null) {
                     break label131;
                  }

                  var var18: Method = InlineClassAwareCallerKt.getUnboxMethod(var17, var0.getProperty().getDescriptor());
                  if (var18 == null) {
                     break label131;
                  }

                  var var19: InternalUnderlyingValOfInlineClass;
                  if (var0.isBound()) {
                     var19 = new InternalUnderlyingValOfInlineClass.Bound(var18, getBoundReceiver(var0));
                  } else {
                     var19 = new InternalUnderlyingValOfInlineClass.Unbound(var18);
                  }

                  var12 = var19;
               } else {
                  var var15: Field = var0.getProperty().getJavaField();
                  if (var15 == null) {
                     var var16: StringBuilder = new StringBuilder();
                     var16.append("No accessors or field is found for property ");
                     var16.append(var0.getProperty());
                     throw (new KotlinReflectionInternalError(var16.toString())) as java.lang.Throwable;
                  }

                  var12 = var3.invoke(var15);
               }
            } else if (!Modifier.isStatic(var10.getModifiers())) {
               var var11: CallerImpl.Method;
               if (var0.isBound()) {
                  var11 = new CallerImpl.Method.BoundInstance(var10, getBoundReceiver(var0));
               } else {
                  var11 = new CallerImpl.Method.Instance(var10);
               }

               var12 = var11;
            } else if (var4.invoke()) {
               var var13: CallerImpl.Method;
               if (var0.isBound()) {
                  var13 = new CallerImpl.Method.BoundJvmStaticInObject(var10);
               } else {
                  var13 = new CallerImpl.Method.JvmStaticInObject(var10);
               }

               var12 = var13;
            } else {
               var var14: CallerImpl.Method;
               if (var0.isBound()) {
                  var14 = new CallerImpl.Method.BoundStatic(var10, getBoundReceiver(var0));
               } else {
                  var14 = new CallerImpl.Method.Static(var10);
               }

               var12 = var14;
            }
         }

         return InlineClassAwareCallerKt.createInlineClassAwareCallerIfNeeded$default(var12, var0.getDescriptor(), false, 2, null);
      }

      var var20: StringBuilder = new StringBuilder();
      var20.append("Underlying property of inline class ");
      var20.append(var0.getProperty());
      var20.append(" should have a field");
      throw (new KotlinReflectionInternalError(var20.toString())) as java.lang.Throwable;
   }
}

private fun PropertyDescriptor.isJvmFieldPropertyInCompanionObject(): Boolean {
   var var3: DeclarationDescriptor = var0.getContainingDeclaration();
   if (!DescriptorUtils.isCompanionObject(var3)) {
      return false;
   } else {
      var3 = var3.getContainingDeclaration();
      if (DescriptorUtils.isInterface(var3) || DescriptorUtils.isAnnotationClass(var3)) {
         if (var0 !is DeserializedPropertyDescriptor) {
            return false;
         }

         if (!JvmProtoBufUtil.isMovedFromInterfaceCompanion((var0 as DeserializedPropertyDescriptor).getProto())) {
            return false;
         }
      }

      return true;
   }
}

