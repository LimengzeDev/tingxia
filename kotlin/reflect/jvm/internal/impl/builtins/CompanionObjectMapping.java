package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class CompanionObjectMapping {
   public static final CompanionObjectMapping INSTANCE = new CompanionObjectMapping();
   private static final Set<ClassId> classIds;

   static {
      Iterable var2 = PrimitiveType.NUMBER_TYPES;
      StandardNames var0 = StandardNames.INSTANCE;
      Function1 var1 = (Function1)(new Function1<PrimitiveType, FqName>(StandardNames.INSTANCE) {
         @Override
         public final String getName() {
            return "getPrimitiveFqName";
         }

         @Override
         public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(StandardNames.class);
         }

         @Override
         public final String getSignature() {
            return "getPrimitiveFqName(Lorg/jetbrains/kotlin/builtins/PrimitiveType;)Lorg/jetbrains/kotlin/name/FqName;";
         }

         public final FqName invoke(PrimitiveType var1) {
            Intrinsics.checkNotNullParameter(var1, "p0");
            return StandardNames.getPrimitiveFqName(var1);
         }
      });
      Collection var3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));
      Iterator var13 = var2.iterator();

      while (var13.hasNext()) {
         var3.add(var1.invoke(var13.next()));
      }

      Collection var8 = (List)var3;
      FqName var4 = StandardNames.FqNames.string.toSafe();
      Intrinsics.checkNotNullExpressionValue(var4, "string.toSafe()");
      Collection var9 = CollectionsKt.plus(var8, var4);
      FqName var5 = StandardNames.FqNames._boolean.toSafe();
      Intrinsics.checkNotNullExpressionValue(var5, "_boolean.toSafe()");
      Collection var6 = CollectionsKt.plus(var9, var5);
      FqName var10 = StandardNames.FqNames._enum.toSafe();
      Intrinsics.checkNotNullExpressionValue(var10, "_enum.toSafe()");
      Iterable var11 = CollectionsKt.plus(var6, var10);
      Collection var7 = new LinkedHashSet();
      Iterator var12 = var11.iterator();

      while (var12.hasNext()) {
         var7.add(ClassId.topLevel((FqName)var12.next()));
      }

      classIds = (Set<ClassId>)var7;
   }

   private CompanionObjectMapping() {
   }

   public final Set<ClassId> allClassesWithIntrinsicCompanions() {
      return classIds;
   }

   public final Set<ClassId> getClassIds() {
      return classIds;
   }
}
