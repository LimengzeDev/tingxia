package kotlin.reflect.jvm.internal

import java.lang.reflect.Array
import java.lang.reflect.ParameterizedType
import java.lang.reflect.Type
import java.lang.reflect.WildcardType
import java.util.ArrayList
import java.util.Arrays
import java.util.Comparator
import java.util.Objects
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function0
import kotlin.reflect.KCallable
import kotlin.reflect.KParameter
import kotlin.reflect.KType
import kotlin.reflect.KTypeParameter
import kotlin.reflect.KVisibility
import kotlin.reflect.full.IllegalCallableAccessException
import kotlin.reflect.jvm.KTypesJvm
import kotlin.reflect.jvm.ReflectJvmMapping
import kotlin.reflect.jvm.internal.ReflectProperties.LazySoftVal
import kotlin.reflect.jvm.internal.calls.Caller
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.Modality
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor
import kotlin.reflect.jvm.internal.impl.types.KotlinType

internal abstract class KCallableImpl<R> : KCallable<R>, KTypeParameterOwnerImpl {
   private final val _annotations: LazySoftVal<List<Annotation>>
   private final val _parameters: LazySoftVal<ArrayList<KParameter>>
   private final val _returnType: LazySoftVal<KTypeImpl>
   private final val _typeParameters: LazySoftVal<List<KTypeParameterImpl>>
   public open val annotations: List<Annotation>
      public open get() {
         var var1: Any = this._annotations.invoke();
         return var1 as java.util.List<java.lang.annotation.Annotation>;
      }

   public abstract val caller: Caller<*>
   public abstract val container: KDeclarationContainerImpl
   public abstract val defaultCaller: Caller<*>?
   public abstract val descriptor: CallableMemberDescriptor
   public open val isAbstract: Boolean
      public open get() {
         var var1: Boolean;
         if (this.getDescriptor().getModality() === Modality.ABSTRACT) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   protected final val isAnnotationConstructor: Boolean
      protected final get() {
         var var1: Boolean;
         if (this.getName() == "<init>" && this.getContainer().getJClass().isAnnotation()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public abstract val isBound: Boolean
   public open val isFinal: Boolean
      public open get() {
         var var1: Boolean;
         if (this.getDescriptor().getModality() === Modality.FINAL) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public open val isOpen: Boolean
      public open get() {
         var var1: Boolean;
         if (this.getDescriptor().getModality() === Modality.OPEN) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

   public open val parameters: List<KParameter>
      public open get() {
         var var1: Any = this._parameters.invoke();
         return var1 as java.util.List<KParameter>;
      }

   public open val returnType: KType
      public open get() {
         var var1: Any = this._returnType.invoke();
         return var1 as KType;
      }

   public open val typeParameters: List<KTypeParameter>
      public open get() {
         var var1: Any = this._typeParameters.invoke();
         return var1 as java.util.List<KTypeParameter>;
      }

   public open val visibility: KVisibility?
      public open get() {
         var var1: DescriptorVisibility = this.getDescriptor().getVisibility();
         return UtilKt.toKVisibility(var1);
      }


   open fun KCallableImpl() {
      var var1: ReflectProperties.LazySoftVal = ReflectProperties.lazySoft((new Function0<java.util.List<? extends java.lang.annotation.Annotation>>(this) {
         final KCallableImpl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final java.util.List<java.lang.annotation.Annotation> invoke() {
            return UtilKt.computeAnnotations(this.this$0.getDescriptor());
         }
      }) as Function0);
      this._annotations = var1;
      var1 = ReflectProperties.lazySoft((new Function0<ArrayList<KParameter>>(this) {
         final KCallableImpl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final ArrayList<KParameter> invoke() {
            var var7: CallableMemberDescriptor = this.this$0.getDescriptor();
            var var6: ArrayList = new ArrayList();
            var var1: Int;
            if (!this.this$0.isBound()) {
               var var8: ReceiverParameterDescriptor = UtilKt.getInstanceReceiverParameter(var7);
               var var2: Byte;
               if (var8 != null) {
                  var6.add(new KParameterImpl(this.this$0, 0, KParameter.Kind.INSTANCE, (new Function0<ParameterDescriptor>(var8) {
                     final ReceiverParameterDescriptor $instanceReceiver;

                     {
                        super(0);
                        this.$instanceReceiver = var1;
                     }

                     public final ParameterDescriptor invoke() {
                        return this.$instanceReceiver;
                     }
                  }) as Function0<? extends ParameterDescriptor>));
                  var2 = 1;
               } else {
                  var2 = 0;
               }

               var8 = var7.getExtensionReceiverParameter();
               var1 = var2;
               if (var8 != null) {
                  var6.add(new KParameterImpl(this.this$0, var2, KParameter.Kind.EXTENSION_RECEIVER, (new Function0<ParameterDescriptor>(var8) {
                     final ReceiverParameterDescriptor $extensionReceiver;

                     {
                        super(0);
                        this.$extensionReceiver = var1;
                     }

                     public final ParameterDescriptor invoke() {
                        return this.$extensionReceiver;
                     }
                  }) as Function0<? extends ParameterDescriptor>));
                  var1 = var2 + 1;
               }
            } else {
               var1 = 0;
            }

            var var12: java.util.List = var7.getValueParameters();
            var var4: Int = var12.size();

            for (int var9 = 0; var9 < var4; var1++) {
               var6.add(new KParameterImpl(this.this$0, var1, KParameter.Kind.VALUE, (new Function0<ParameterDescriptor>(var7, var9) {
                  final CallableMemberDescriptor $descriptor;
                  final int $i;

                  {
                     super(0);
                     this.$descriptor = var1;
                     this.$i = var2;
                  }

                  public final ParameterDescriptor invoke() {
                     var var1: Any = this.$descriptor.getValueParameters().get(this.$i);
                     return var1 as ParameterDescriptor;
                  }
               }) as Function0<? extends ParameterDescriptor>));
               var9++;
            }

            if (this.this$0.isAnnotationConstructor() && var7 is JavaCallableMemberDescriptor) {
               var var10: java.util.List = var6;
               if (var6.size() > 1) {
                  CollectionsKt.sortWith(var10, new Comparator<T>() {
                     @Override
                     public final int compare(T var1, T var2) {
                        return ComparisonsKt.compareValues((var1 as KParameter).getName(), (var2 as KParameter).getName());
                     }
                  });
               }
            }

            var6.trimToSize();
            return var6;
         }
      }) as Function0);
      this._parameters = var1;
      var1 = ReflectProperties.lazySoft((new Function0<KTypeImpl>(this) {
         final KCallableImpl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KTypeImpl invoke() {
            var var1: KotlinType = this.this$0.getDescriptor().getReturnType();
            return new KTypeImpl(var1, (new Function0<Type>(this) {
               final <unrepresentable> this$0;

               {
                  super(0);
                  this.this$0 = var1;
               }

               public final Type invoke() {
                  var var1: Type = KCallableImpl.access$extractContinuationArgument(this.this$0.this$0);
                  if (var1 == null) {
                     var1 = this.this$0.this$0.getCaller().getReturnType();
                  }

                  return var1;
               }
            }) as Function0<? extends Type>);
         }
      }) as Function0);
      this._returnType = var1;
      var1 = ReflectProperties.lazySoft((new Function0<java.util.List<? extends KTypeParameterImpl>>(this) {
         final KCallableImpl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final java.util.List<KTypeParameterImpl> invoke() {
            var var1: java.util.List = this.this$0.getDescriptor().getTypeParameters();
            var var2: java.lang.Iterable = var1;
            var var5: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var1, 10));

            for (TypeParameterDescriptor var6 : var2) {
               var var3: KTypeParameterOwnerImpl = this.this$0;
               var5.add(new KTypeParameterImpl(var3, var6));
            }

            return var5 as java.util.List<KTypeParameterImpl>;
         }
      }) as Function0);
      this._typeParameters = var1;
   }

   private fun callAnnotationConstructor(args: Map<KParameter, Any?>): Any {
      var var2: java.lang.Iterable = this.getParameters();
      var var3: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));

      for (KParameter var5 : var2) {
         if (var1.containsKey(var5)) {
            var2 = (java.lang.Iterable)var1.get(var5);
            if (var2 == null) {
               var var9: StringBuilder = new StringBuilder();
               var9.append("Annotation argument value cannot be null (");
               var9.append(var5);
               var9.append(')');
               throw (new IllegalArgumentException(var9.toString())) as java.lang.Throwable;
            }
         } else if (var5.isOptional()) {
            var2 = null;
         } else {
            if (!var5.isVararg()) {
               var var10: StringBuilder = new StringBuilder();
               var10.append("No argument provided for a required parameter: ");
               var10.append(var5);
               throw (new IllegalArgumentException(var10.toString())) as java.lang.Throwable;
            }

            var2 = (java.lang.Iterable)this.defaultEmptyArray(var5.getType());
         }

         var3.add(var2);
      }

      var var16: java.util.List = var3 as java.util.List;
      var var11: Caller = this.getDefaultCaller();
      if (var11 != null) {
         var var10000: IllegalAccessException;
         label44: {
            try {
               var2 = var16.toArray(new Object[0]);
            } catch (IllegalAccessException var8) {
               var10000 = var8;
               break label44;
            }

            if (var2 != null) {
               try {
                  return (R)var11.call(var2);
               } catch (IllegalAccessException var6) {
                  var10000 = var6;
               }
            } else {
               try {
                  throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
               } catch (IllegalAccessException var7) {
                  var10000 = var7;
               }
            }
         }

         throw (new IllegalCallableAccessException(var10000)) as java.lang.Throwable;
      } else {
         var var12: StringBuilder = new StringBuilder();
         var12.append("This callable does not support a default call: ");
         var12.append(this.getDescriptor());
         throw (new KotlinReflectionInternalError(var12.toString())) as java.lang.Throwable;
      }
   }

   private fun defaultEmptyArray(type: KType): Any {
      var var2: Class = JvmClassMappingKt.getJavaClass(KTypesJvm.getJvmErasure(var1));
      if (var2.isArray()) {
         var var4: Any = Array.newInstance(var2.getComponentType(), 0);
         return var4;
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Cannot instantiate the default empty array of type ");
         var3.append(var2.getSimpleName());
         var3.append(", because it is not an array type");
         throw (new KotlinReflectionInternalError(var3.toString())) as java.lang.Throwable;
      }
   }

   private fun extractContinuationArgument(): Type? {
      var var2: CallableMemberDescriptor = this.getDescriptor();
      if (var2 !is FunctionDescriptor) {
         var2 = null;
      }

      var var3: FunctionDescriptor = var2 as FunctionDescriptor;
      var var6: Type = null;
      if (var3 != null) {
         var6 = null;
         if (var3.isSuspend()) {
            var3 = CollectionsKt.lastOrNull(this.getCaller().getParameterTypes());
            var2 = var3;
            if (var3 !is ParameterizedType) {
               var2 = null;
            }

            var var5: ParameterizedType = var2 as ParameterizedType;
            var var11: Type;
            if (var2 as ParameterizedType != null) {
               var11 = var5.getRawType();
            } else {
               var11 = null;
            }

            var6 = null;
            if (var11 == Continuation::class.java) {
               var var8: Array<Type> = var5.getActualTypeArguments();
               var3 = ArraysKt.single(var8);
               var2 = var3;
               if (var3 !is WildcardType) {
                  var2 = null;
               }

               var var13: WildcardType = var2 as WildcardType;
               var6 = null;
               if (var13 != null) {
                  var var14: Array<Type> = var13.getLowerBounds();
                  var6 = null;
                  if (var14 != null) {
                     var6 = ArraysKt.first(var14);
                  }
               }
            }
         }
      }

      return var6;
   }

   public override fun call(vararg args: Any?): Any {
      try {
         return (R)this.getCaller().call(var1);
      } catch (IllegalAccessException var2) {
         throw (new IllegalCallableAccessException(var2)) as java.lang.Throwable;
      }
   }

   public override fun callBy(args: Map<KParameter, Any?>): Any {
      var var2: Any;
      if (this.isAnnotationConstructor()) {
         var2 = this.callAnnotationConstructor(var1);
      } else {
         var2 = this.callDefaultMethod$kotlin_reflection(var1, null);
      }

      return (R)var2;
   }

   internal fun callDefaultMethod(args: Map<KParameter, Any?>, continuationArgument: Continuation<*>?): Any {
      var var9: java.util.List = this.getParameters();
      var var11: ArrayList = new ArrayList(var9.size());
      var var10: ArrayList = new ArrayList(1);
      var var13: java.util.Iterator = var9.iterator();
      var var5: Int = 0;
      var var6: Boolean = false;
      var var3: Int = 0;

      while (true) {
         var var8: Boolean = var13.hasNext();
         var var24: Any = null;
         if (!var8) {
            if (var2 != null) {
               var11.add(var2);
            }

            if (!var6) {
               var var22: Array<Any> = var11.toArray(new Object[0]);
               Objects.requireNonNull(var22, "null cannot be cast to non-null type kotlin.Array<T>");
               return this.call(Arrays.copyOf(var22, var22.length));
            } else {
               var10.add(var3);
               var var18: Caller = this.getDefaultCaller();
               if (var18 != null) {
                  var11.addAll(var10);
                  var11.add(null);

                  var var10000: IllegalAccessException;
                  label60: {
                     try {
                        var23 = var11.toArray(new Object[0]);
                     } catch (IllegalAccessException var16) {
                        var10000 = var16;
                        break label60;
                     }

                     if (var23 != null) {
                        try {
                           return (R)var18.call(var23);
                        } catch (IllegalAccessException var14) {
                           var10000 = var14;
                        }
                     } else {
                        try {
                           throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
                        } catch (IllegalAccessException var15) {
                           var10000 = var15;
                        }
                     }
                  }

                  throw (new IllegalCallableAccessException(var10000)) as java.lang.Throwable;
               } else {
                  var var19: StringBuilder = new StringBuilder();
                  var19.append("This callable does not support a default call: ");
                  var19.append(this.getDescriptor());
                  throw (new KotlinReflectionInternalError(var19.toString())) as java.lang.Throwable;
               }
            }
         }

         var var12: KParameter = var13.next() as KParameter;
         var var4: Int = var3;
         if (var5 != 0) {
            var4 = var3;
            if (var5 % 32 == 0) {
               var10.add(var3);
               var4 = 0;
            }
         }

         var var7: Boolean;
         if (var1.containsKey(var12)) {
            var11.add(var1.get(var12));
            var7 = var6;
         } else if (var12.isOptional()) {
            if (!UtilKt.isInlineClassType(var12.getType())) {
               var24 = UtilKt.defaultPrimitiveValue(ReflectJvmMapping.getJavaType(var12.getType()));
            }

            var11.add(var24);
            var4 |= 1 shl var5 % 32;
            var7 = true;
         } else {
            if (!var12.isVararg()) {
               var var17: StringBuilder = new StringBuilder();
               var17.append("No argument provided for a required parameter: ");
               var17.append(var12);
               throw (new IllegalArgumentException(var17.toString())) as java.lang.Throwable;
            }

            var11.add(this.defaultEmptyArray(var12.getType()));
            var7 = var6;
         }

         var6 = var7;
         var3 = var4;
         if (var12.getKind() === KParameter.Kind.VALUE) {
            var5++;
            var6 = var7;
            var3 = var4;
         }
      }
   }

   abstract fun getDescriptor(): CallableMemberDescriptor
}
