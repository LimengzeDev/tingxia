package kotlin.reflect.jvm.internal

import java.lang.reflect.GenericArrayType
import java.lang.reflect.ParameterizedType
import java.lang.reflect.Type
import java.lang.reflect.WildcardType
import java.util.ArrayList
import kotlin.jvm.functions.Function0
import kotlin.jvm.internal.KTypeBase
import kotlin.jvm.internal.PropertyReference1Impl
import kotlin.jvm.internal.Reflection
import kotlin.reflect.KClassifier
import kotlin.reflect.KProperty
import kotlin.reflect.KTypeProjection
import kotlin.reflect.jvm.KTypesJvm
import kotlin.reflect.jvm.internal.ReflectProperties.LazySoftVal
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt
import kotlin.reflect.jvm.internal.impl.types.KotlinType
import kotlin.reflect.jvm.internal.impl.types.TypeProjection
import kotlin.reflect.jvm.internal.impl.types.TypeUtils

internal class KTypeImpl : KTypeBase {
   @JvmStatic
   KProperty[] $$delegatedProperties = new KProperty[]{
      Reflection.property1(new PropertyReference1Impl(KTypeImpl::class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;")),
      Reflection.property1(new PropertyReference1Impl(KTypeImpl::class, "arguments", "getArguments()Ljava/util/List;"))
   };

   public open val annotations: List<Annotation>
      public open get() {
         return UtilKt.computeAnnotations(this.type);
      }

   public open val arguments: List<KTypeProjection>
      public open get() {
         return this.arguments$delegate.getValue(this, $$delegatedProperties[1]) as java.util.List<KTypeProjection>;
      }

   public open val classifier: KClassifier?
      public open get() {
         return this.classifier$delegate.getValue(this, $$delegatedProperties[0]) as KClassifier;
      }

   private final val computeJavaType: LazySoftVal<Type>?
   public open val isMarkedNullable: Boolean
      public open get() {
         return this.type.isMarkedNullable();
      }

   public open val javaType: Type?
      public open get() {
         var var2: Type;
         if (this.computeJavaType != null) {
            var2 = this.computeJavaType.invoke();
         } else {
            var2 = null;
         }

         return var2;
      }

   public final val type: KotlinType

   fun KTypeImpl(var1: KotlinType, var2: () -> Type) {
      this.type = var1;
      var var5: Function0;
      if (var2 !is ReflectProperties.LazySoftVal) {
         var5 = null;
      } else {
         var5 = var2;
      }

      var var6: ReflectProperties.LazySoftVal = var5 as ReflectProperties.LazySoftVal;
      if (var5 as ReflectProperties.LazySoftVal == null) {
         var6 = null;
         if (var2 != null) {
            var6 = ReflectProperties.lazySoft(var2);
         }
      }

      this.computeJavaType = var6;
      this.classifier$delegate = ReflectProperties.lazySoft((new Function0<KClassifier>(this) {
         final KTypeImpl this$0;

         {
            super(0);
            this.this$0 = var1;
         }

         public final KClassifier invoke() {
            return KTypeImpl.access$convert(this.this$0, this.this$0.getType());
         }
      }) as Function0);
      this.arguments$delegate = ReflectProperties.lazySoft((new Function0<java.util.List<? extends KTypeProjection>>(this, var2) {
         final Function0 $computeJavaType;
         final KTypeImpl this$0;

         {
            super(0);
            this.this$0 = var1;
            this.$computeJavaType = var2;
         }

         public final java.util.List<KTypeProjection> invoke() {
            var var3: java.util.List = this.this$0.getType().getArguments();
            if (var3.isEmpty()) {
               return CollectionsKt.emptyList();
            } else {
               var var4: Lazy = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, (new Function0<java.util.List<? extends Type>>(this) {
                  final <unrepresentable> this$0;

                  {
                     super(0);
                     this.this$0 = var1;
                  }

                  public final java.util.List<Type> invoke() {
                     var var1: Type = this.this$0.this$0.getJavaType();
                     return ReflectClassUtilKt.getParameterizedTypeArguments(var1);
                  }
               }) as Function0);
               var var10: java.lang.Iterable = var3;
               var var5: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
               var var1: Int = 0;

               for (Object var11 : var10) {
                  if (var1 < 0) {
                     CollectionsKt.throwIndexOverflow();
                  }

                  var var7: TypeProjection = var11 as TypeProjection;
                  var var12: KTypeProjection;
                  if ((var11 as TypeProjection).isStarProjection()) {
                     var12 = KTypeProjection.Companion.getSTAR();
                  } else {
                     var var8: KotlinType = var7.getType();
                     var var13: Function0 = null;
                     if (this.$computeJavaType != null) {
                        var13 = (new Function0<Type>(var1, this, var4, null) {
                           final int $i;
                           final Lazy $parameterizedTypeArguments$inlined;
                           final KProperty $parameterizedTypeArguments$metadata$inlined;
                           final <unrepresentable> this$0;

                           {
                              super(0);
                              this.$i = var1;
                              this.this$0 = var2;
                              this.$parameterizedTypeArguments$inlined = var3;
                              this.$parameterizedTypeArguments$metadata$inlined = var4;
                           }

                           public final Type invoke() {
                              var var1: Type = this.this$0.this$0.getJavaType();
                              if (var1 is Class<*>) {
                                 var var3: Class = var1 as Class<*>;
                                 var var4: Class<Object>;
                                 if ((var1 as Class<*>).isArray()) {
                                    var4 = (Class<Object>)var3.getComponentType();
                                 } else {
                                    var4 = Object::class.java;
                                 }

                                 var1 = var4;
                              } else if (var1 is GenericArrayType) {
                                 if (this.$i != 0) {
                                    var var6: StringBuilder = new StringBuilder();
                                    var6.append("Array type has been queried for a non-0th argument: ");
                                    var6.append(this.this$0.this$0);
                                    throw (new KotlinReflectionInternalError(var6.toString())) as java.lang.Throwable;
                                 }

                                 var1 = (var1 as GenericArrayType).getGenericComponentType();
                              } else {
                                 if (var1 !is ParameterizedType) {
                                    var var9: StringBuilder = new StringBuilder();
                                    var9.append("Non-generic type has been queried for arguments: ");
                                    var9.append(this.this$0.this$0);
                                    throw (new KotlinReflectionInternalError(var9.toString())) as java.lang.Throwable;
                                 }

                                 var1 = (this.$parameterizedTypeArguments$inlined.getValue() as java.util.List).get(this.$i) as Type;
                                 if (var1 is WildcardType) {
                                    var var2: WildcardType = var1 as WildcardType;
                                    var var7: Array<Type> = (var1 as WildcardType).getLowerBounds();
                                    var1 = ArraysKt.firstOrNull(var7);
                                    if (var1 == null) {
                                       var var8: Array<Type> = var2.getUpperBounds();
                                       var1 = ArraysKt.first(var8);
                                    }
                                 }
                              }

                              return var1;
                           }
                        }) as Function0;
                     }

                     var var14: KTypeImpl = new KTypeImpl(var8, var13);
                     var var2: Int = KTypeImpl$WhenMappings.$EnumSwitchMapping$0[var7.getProjectionKind().ordinal()];
                     if (var2 != 1) {
                        if (var2 != 2) {
                           if (var2 != 3) {
                              throw new NoWhenBranchMatchedException();
                           }

                           var12 = KTypeProjection.Companion.covariant(var14);
                        } else {
                           var12 = KTypeProjection.Companion.contravariant(var14);
                        }
                     } else {
                        var12 = KTypeProjection.Companion.invariant(var14);
                     }
                  }

                  var5.add(var12);
                  var1++;
               }

               return var5 as java.util.List<KTypeProjection>;
            }
         }
      }) as Function0);
   }

   private fun convert(type: KotlinType): KClassifier? {
      var var2: ClassifierDescriptor = var1.getConstructor().getDeclarationDescriptor();
      if (var2 is ClassDescriptor) {
         var var10: Class = UtilKt.toJavaClass(var2 as ClassDescriptor);
         if (var10 != null) {
            if (var10.isArray()) {
               var var6: TypeProjection = CollectionsKt.singleOrNull(var1.getArguments());
               if (var6 != null) {
                  var1 = var6.getType();
                  if (var1 != null) {
                     var var8: KClassifier = this.convert(var1);
                     if (var8 != null) {
                        return new KClassImpl<>(UtilKt.createArrayType(JvmClassMappingKt.getJavaClass(KTypesJvm.getJvmErasure(var8))));
                     }

                     var var9: StringBuilder = new StringBuilder();
                     var9.append("Cannot determine classifier for array element type: ");
                     var9.append(this);
                     throw (new KotlinReflectionInternalError(var9.toString())) as java.lang.Throwable;
                  }
               }

               return new KClassImpl(var10);
            } else if (!TypeUtils.isNullableType(var1)) {
               var var3: Class = ReflectClassUtilKt.getPrimitiveByWrapper(var10);
               var var5: Class = var10;
               if (var3 != null) {
                  var5 = var3;
               }

               return new KClassImpl(var5);
            } else {
               return new KClassImpl(var10);
            }
         } else {
            return null;
         }
      } else if (var2 is TypeParameterDescriptor) {
         return new KTypeParameterImpl(null, var2 as TypeParameterDescriptor);
      } else if (var2 !is TypeAliasDescriptor) {
         return null;
      } else {
         var var4: StringBuilder = new StringBuilder();
         var4.append("An operation is not implemented: ");
         var4.append("Type alias classifiers are not yet supported");
         throw (new NotImplementedError(var4.toString())) as java.lang.Throwable;
      }
   }

   public override operator fun equals(other: Any?): Boolean {
      var var2: Boolean;
      if (var1 is KTypeImpl && this.type == (var1 as KTypeImpl).type) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   fun getType(): KotlinType {
      return this.type;
   }

   public override fun hashCode(): Int {
      return this.type.hashCode();
   }

   internal fun makeNullableAsSpecified(nullable: Boolean): KTypeImpl {
      if (!FlexibleTypesKt.isFlexible(this.type) && this.isMarkedNullable() == var1) {
         return this;
      } else {
         var var2: KotlinType = TypeUtils.makeNullableAsSpecified(this.type, var1);
         return new KTypeImpl(var2, this.computeJavaType);
      }
   }

   public override fun toString(): String {
      return ReflectionObjectRenderer.INSTANCE.renderType(this.type);
   }
}
