package kotlin.reflect.full

import java.util.ArrayList
import kotlin.reflect.KClassifier
import kotlin.reflect.KType
import kotlin.reflect.KTypeProjection
import kotlin.reflect.KVariance
import kotlin.reflect.jvm.internal.KClassifierImpl
import kotlin.reflect.jvm.internal.KTypeImpl
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
import kotlin.reflect.jvm.internal.impl.types.KotlinType
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory
import kotlin.reflect.jvm.internal.impl.types.SimpleType
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionBase
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl
import kotlin.reflect.jvm.internal.impl.types.Variance

public final val starProjectedType: KType
   public final get() {
      var var1: KClassifier;
      if (var0 !is KClassifierImpl) {
         var1 = null;
      } else {
         var1 = var0;
      }

      var var4: KClassifierImpl = var1 as KClassifierImpl;
      if (var1 as KClassifierImpl != null) {
         var var5: ClassifierDescriptor = var4.getDescriptor();
         if (var5 != null) {
            var var6: TypeConstructor = var5.getTypeConstructor();
            var var7: java.util.List = var6.getParameters();
            if (var7.isEmpty()) {
               return createType$default(var0, null, false, null, 7, null);
            }

            var var2: java.lang.Iterable = var7;
            var var8: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var7, 10));

            for (TypeParameterDescriptor var9 : var2) {
               var8.add(KTypeProjection.Companion.getSTAR());
            }

            return createType$default(var0, var8 as java.util.List, false, null, 6, null);
         }
      }

      return createType$default(var0, null, false, null, 7, null);
   }

private fun createKotlinType(typeAnnotations: Annotations, typeConstructor: TypeConstructor, arguments: List<KTypeProjection>, nullable: Boolean): SimpleType {
   var var6: java.util.List = var1.getParameters();
   var var7: java.util.Collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));
   var var8: java.util.Iterator = var2.iterator();

   for (int var4 = 0; var8.hasNext(); var4++) {
      var var11: KTypeImpl = (KTypeImpl)var8.next();
      if (var4 < 0) {
         CollectionsKt.throwIndexOverflow();
      }

      var var9: KTypeProjection = var11 as KTypeProjection;
      var11 = (var11 as KTypeProjection).getType() as KTypeImpl;
      var var13: KotlinType;
      if (var11 != null) {
         var13 = var11.getType();
      } else {
         var13 = null;
      }

      var var16: KVariance = var9.getVariance();
      var var15: TypeProjectionBase;
      if (var16 == null) {
         var11 = (KTypeImpl)var6.get(var4);
         var15 = new StarProjectionImpl(var11 as TypeParameterDescriptor);
      } else {
         var var5: Int = KClassifiers$WhenMappings.$EnumSwitchMapping$0[var16.ordinal()];
         if (var5 != 1) {
            if (var5 != 2) {
               if (var5 != 3) {
                  throw new NoWhenBranchMatchedException();
               }

               var var17: Variance = Variance.OUT_VARIANCE;
               var15 = new TypeProjectionImpl(var17, var13);
            } else {
               var var18: Variance = Variance.IN_VARIANCE;
               var15 = new TypeProjectionImpl(var18, var13);
            }
         } else {
            var var19: Variance = Variance.INVARIANT;
            var15 = new TypeProjectionImpl(var19, var13);
         }
      }

      var7.add(var15);
   }

   return KotlinTypeFactory.simpleType$default(var0, var1, var7 as java.util.List, var3, null, 16, null);
}

public fun KClassifier.createType(arguments: List<KTypeProjection>, nullable: Boolean, annotations: List<Annotation>): KType {
   var var4: KClassifier;
   if (var0 !is KClassifierImpl) {
      var4 = null;
   } else {
      var4 = var0;
   }

   var var9: KClassifierImpl = var4 as KClassifierImpl;
   if (var4 as KClassifierImpl != null) {
      var var10: ClassifierDescriptor = var9.getDescriptor();
      if (var10 != null) {
         var var11: TypeConstructor = var10.getTypeConstructor();
         var var5: java.util.List = var11.getParameters();
         if (var5.size() == var1.size()) {
            var var6: Annotations;
            if (var3.isEmpty()) {
               var6 = Annotations.Companion.getEMPTY();
            } else {
               var6 = Annotations.Companion.getEMPTY();
            }

            return new KTypeImpl(createKotlinType(var6, var11, var1, var2), null, 2, null);
         }

         var var8: StringBuilder = new StringBuilder();
         var8.append("Class declares ");
         var8.append(var5.size());
         var8.append(" type parameters, but ");
         var8.append(var1.size());
         var8.append(" were provided.");
         throw (new IllegalArgumentException(var8.toString())) as java.lang.Throwable;
      }
   }

   var var7: StringBuilder = new StringBuilder();
   var7.append("Cannot create type for an unsupported classifier: ");
   var7.append(var0);
   var7.append(" (");
   var7.append(var0.getClass());
   var7.append(')');
   throw (new KotlinReflectionInternalError(var7.toString())) as java.lang.Throwable;
}

@JvmSynthetic
fun `createType$default`(var0: KClassifier, var1: java.util.List, var2: Boolean, var3: java.util.List, var4: Int, var5: Any): KType {
   if ((var4 and 1) != 0) {
      var1 = CollectionsKt.emptyList();
   }

   if ((var4 and 2) != 0) {
      var2 = false;
   }

   if ((var4 and 4) != 0) {
      var3 = CollectionsKt.emptyList();
   }

   return createType(var0, var1, var2, var3);
}

@JvmSynthetic
fun `getStarProjectedType$annotations`(var0: KClassifier) {
}

