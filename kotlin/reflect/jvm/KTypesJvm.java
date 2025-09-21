package kotlin.reflect.jvm

import java.util.Objects
import kotlin.reflect.KClass
import kotlin.reflect.KClassifier
import kotlin.reflect.KType
import kotlin.reflect.KTypeParameter
import kotlin.reflect.jvm.internal.KTypeImpl
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor

internal final val jvmErasure: KClass<*>
   internal final get() {
      var var7: KClass;
      if (var0 is KClass) {
         var7 = var0 as KClass;
      } else {
         if (var0 !is KTypeParameter) {
            var var13: StringBuilder = new StringBuilder();
            var13.append("Cannot calculate JVM erasure for type: ");
            var13.append(var0);
            throw (new KotlinReflectionInternalError(var13.toString())) as java.lang.Throwable;
         }

         var var5: java.util.List = (var0 as KTypeParameter).getUpperBounds();
         var var6: java.util.Iterator = var5.iterator();

         while (true) {
            var var2: Boolean = var6.hasNext();
            var8 = null;
            if (!var2) {
               break;
            }

            var var3: Any = var6.next();
            var var9: KType = var3 as KType;
            Objects.requireNonNull(var3 as KType, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
            var var10: ClassifierDescriptor = (var9 as KTypeImpl).getType().getConstructor().getDeclarationDescriptor();
            if (var10 !is ClassDescriptor) {
               var10 = null;
            }

            var var1: Boolean;
            if (var10 as ClassDescriptor != null
               && (var10 as ClassDescriptor).getKind() != ClassKind.INTERFACE
               && (var10 as ClassDescriptor).getKind() != ClassKind.ANNOTATION_CLASS) {
               var1 = true;
            } else {
               var1 = false;
            }

            if (var1) {
               var8 = var3;
               break;
            }
         }

         var var12: KType = var8 as KType;
         if (var8 as KType == null) {
            var12 = CollectionsKt.firstOrNull(var5);
         }

         if (var12 != null) {
            var var14: KClass = getJvmErasure(var12);
            if (var14 != null) {
               return var14;
            }
         }

         var7 = Any::class;
      }

      return var7;
   }

public final val jvmErasure: KClass<*>
   public final get() {
      var var1: KClassifier = var0.getClassifier();
      if (var1 != null) {
         var var2: KClass = getJvmErasure(var1);
         if (var2 != null) {
            return var2;
         }
      }

      var var3: StringBuilder = new StringBuilder();
      var3.append("Cannot calculate JVM erasure for type: ");
      var3.append(var0);
      throw (new KotlinReflectionInternalError(var3.toString())) as java.lang.Throwable;
   }

@JvmSynthetic
fun `getJvmErasure$annotations`(var0: KType) {
}

