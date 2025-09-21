package kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinRetention;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;

public final class JavaAnnotationTargetMapper {
   public static final JavaAnnotationTargetMapper INSTANCE = new JavaAnnotationTargetMapper();
   private static final Map<String, KotlinRetention> retentionNameList = MapsKt.mapOf(
      new Pair[]{TuplesKt.to("RUNTIME", KotlinRetention.RUNTIME), TuplesKt.to("CLASS", KotlinRetention.BINARY), TuplesKt.to("SOURCE", KotlinRetention.SOURCE)}
   );
   private static final Map<String, EnumSet<KotlinTarget>> targetNameLists = MapsKt.mapOf(
      new Pair[]{
         TuplesKt.to("PACKAGE", EnumSet.noneOf(KotlinTarget.class)),
         TuplesKt.to("TYPE", EnumSet.of(KotlinTarget.CLASS, KotlinTarget.FILE)),
         TuplesKt.to("ANNOTATION_TYPE", EnumSet.of(KotlinTarget.ANNOTATION_CLASS)),
         TuplesKt.to("TYPE_PARAMETER", EnumSet.of(KotlinTarget.TYPE_PARAMETER)),
         TuplesKt.to("FIELD", EnumSet.of(KotlinTarget.FIELD)),
         TuplesKt.to("LOCAL_VARIABLE", EnumSet.of(KotlinTarget.LOCAL_VARIABLE)),
         TuplesKt.to("PARAMETER", EnumSet.of(KotlinTarget.VALUE_PARAMETER)),
         TuplesKt.to("CONSTRUCTOR", EnumSet.of(KotlinTarget.CONSTRUCTOR)),
         TuplesKt.to("METHOD", EnumSet.of(KotlinTarget.FUNCTION, KotlinTarget.PROPERTY_GETTER, KotlinTarget.PROPERTY_SETTER)),
         TuplesKt.to("TYPE_USE", EnumSet.of(KotlinTarget.TYPE))
      }
   );

   private JavaAnnotationTargetMapper() {
   }

   public final ConstantValue<?> mapJavaRetentionArgument$descriptors_jvm(JavaAnnotationArgument var1) {
      boolean var2 = var1 instanceof JavaEnumValueAnnotationArgument;
      Object var3 = null;
      JavaEnumValueAnnotationArgument var5;
      if (var2) {
         var5 = (JavaEnumValueAnnotationArgument)var1;
      } else {
         var5 = null;
      }

      EnumValue var6;
      if (var5 == null) {
         var6 = (EnumValue)var3;
      } else {
         Map var4 = retentionNameList;
         Name var7 = var5.getEntryName();
         String var8;
         if (var7 == null) {
            var8 = null;
         } else {
            var8 = var7.asString();
         }

         KotlinRetention var11 = (KotlinRetention)var4.get(var8);
         if (var11 == null) {
            var6 = (EnumValue)var3;
         } else {
            ClassId var9 = ClassId.topLevel(StandardNames.FqNames.annotationRetention);
            Intrinsics.checkNotNullExpressionValue(var9, "topLevel(StandardNames.FqNames.annotationRetention)");
            var3 = Name.identifier(var11.name());
            Intrinsics.checkNotNullExpressionValue(var3, "identifier(retention.name)");
            var6 = new EnumValue(var9, (Name)var3);
         }
      }

      return var6;
   }

   public final Set<KotlinTarget> mapJavaTargetArgumentByName(String var1) {
      EnumSet var2 = targetNameLists.get(var1);
      Set var3;
      if (var2 == null) {
         var3 = SetsKt.emptySet();
      } else {
         var3 = var2;
      }

      return var3;
   }

   public final ConstantValue<?> mapJavaTargetArguments$descriptors_jvm(List<? extends JavaAnnotationArgument> var1) {
      Intrinsics.checkNotNullParameter(var1, "arguments");
      Iterable var2 = var1;
      Collection var5 = new ArrayList();

      for (Object var3 : var2) {
         if (var3 instanceof JavaEnumValueAnnotationArgument) {
            var5.add(var3);
         }
      }

      Iterable var6 = (List)var5;
      Collection var12 = new ArrayList();

      for (JavaEnumValueAnnotationArgument var7 : var6) {
         JavaAnnotationTargetMapper var15 = INSTANCE;
         Name var8 = var7.getEntryName();
         String var9;
         if (var8 == null) {
            var9 = null;
         } else {
            var9 = var8.asString();
         }

         CollectionsKt.addAll(var12, var15.mapJavaTargetArgumentByName(var9));
      }

      var2 = (List)var12;
      Collection var10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));

      for (KotlinTarget var17 : var2) {
         ClassId var14 = ClassId.topLevel(StandardNames.FqNames.annotationTarget);
         Intrinsics.checkNotNullExpressionValue(var14, "topLevel(StandardNames.FqNames.annotationTarget)");
         Name var18 = Name.identifier(var17.name());
         Intrinsics.checkNotNullExpressionValue(var18, "identifier(kotlinTarget.name)");
         var10.add(new EnumValue(var14, var18));
      }

      return new ArrayValue((List<? extends ConstantValue<?>>)var10, <unrepresentable>.INSTANCE);
   }
}
