package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnchancementUtilsKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.TypeSystemCommonBackendContext;
import kotlin.reflect.jvm.internal.impl.types.model.KotlinTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;

public final class TypeSignatureMappingKt {
   public static final <T> T boxTypeIfNeeded(JvmTypeFactory<T> var0, T var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "possiblyPrimitiveType");
      Object var3 = var1;
      if (var2) {
         var3 = var0.boxType(var1);
      }

      return (T)var3;
   }

   public static final <T> T mapBuiltInType(TypeSystemCommonBackendContext var0, KotlinTypeMarker var1, JvmTypeFactory<T> var2, TypeMappingMode var3) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "type");
      Intrinsics.checkNotNullParameter(var2, "typeFactory");
      Intrinsics.checkNotNullParameter(var3, "mode");
      TypeConstructorMarker var7 = var0.typeConstructor(var1);
      if (!var0.isClassTypeConstructor(var7)) {
         return null;
      } else {
         PrimitiveType var8 = var0.getPrimitiveType(var7);
         boolean var4 = true;
         boolean var6 = true;
         if (var8 != null) {
            Object var15 = var2.createPrimitiveType(var8);
            boolean var5 = var6;
            if (!var0.isNullableType(var1)) {
               if (TypeEnchancementUtilsKt.hasEnhancedNullability(var0, var1)) {
                  var5 = var6;
               } else {
                  var5 = false;
               }
            }

            return boxTypeIfNeeded(var2, (T)var15, var5);
         } else {
            PrimitiveType var12 = var0.getPrimitiveArrayType(var7);
            if (var12 != null) {
               return (T)var2.createFromString(Intrinsics.stringPlus("[", JvmPrimitiveType.get(var12).getDesc()));
            } else {
               if (var0.isUnderKotlinPackage(var7)) {
                  FqNameUnsafe var9 = var0.getClassFqNameUnsafe(var7);
                  ClassId var10;
                  if (var9 == null) {
                     var10 = null;
                  } else {
                     var10 = JavaToKotlinClassMap.INSTANCE.mapKotlinToJava(var9);
                  }

                  if (var10 != null) {
                     if (!var3.getKotlinCollectionsToJavaCollections()) {
                        label66: {
                           Iterable var13 = JavaToKotlinClassMap.INSTANCE.getMutabilityMappings();
                           if (!(var13 instanceof Collection) || !((Collection)var13).isEmpty()) {
                              Iterator var14 = var13.iterator();

                              while (var14.hasNext()) {
                                 if (Intrinsics.areEqual(((JavaToKotlinClassMap.PlatformMutabilityMapping)var14.next()).getJavaClass(), var10)) {
                                    break label66;
                                 }
                              }
                           }

                           var4 = false;
                        }

                        if (var4) {
                           return null;
                        }
                     }

                     String var11 = JvmClassName.byClassId(var10).getInternalName();
                     Intrinsics.checkNotNullExpressionValue(var11, "byClassId(classId).internalName");
                     return (T)var2.createObjectType(var11);
                  }
               }

               return null;
            }
         }
      }
   }
}
