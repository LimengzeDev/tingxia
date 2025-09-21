package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.FqNamesUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import kotlin.text.StringsKt;

public final class JavaToKotlinClassMap {
   private static final ClassId CLASS_CLASS_ID;
   private static final ClassId FUNCTION_N_CLASS_ID;
   private static final FqName FUNCTION_N_FQ_NAME;
   public static final JavaToKotlinClassMap INSTANCE;
   private static final ClassId K_CLASS_CLASS_ID;
   private static final ClassId K_FUNCTION_CLASS_ID;
   private static final String NUMBERED_FUNCTION_PREFIX;
   private static final String NUMBERED_K_FUNCTION_PREFIX;
   private static final String NUMBERED_K_SUSPEND_FUNCTION_PREFIX;
   private static final String NUMBERED_SUSPEND_FUNCTION_PREFIX;
   private static final HashMap<FqNameUnsafe, ClassId> javaToKotlin = new HashMap<>();
   private static final HashMap<FqNameUnsafe, ClassId> kotlinToJava = new HashMap<>();
   private static final List<JavaToKotlinClassMap.PlatformMutabilityMapping> mutabilityMappings;
   private static final HashMap<FqNameUnsafe, FqName> mutableToReadOnly = new HashMap<>();
   private static final HashMap<FqNameUnsafe, FqName> readOnlyToMutable = new HashMap<>();

   static {
      JavaToKotlinClassMap var3 = new JavaToKotlinClassMap();
      INSTANCE = var3;
      StringBuilder var4 = new StringBuilder();
      var4.append(FunctionClassKind.Function.getPackageFqName().toString());
      var4.append('.');
      var4.append(FunctionClassKind.Function.getClassNamePrefix());
      NUMBERED_FUNCTION_PREFIX = var4.toString();
      var4 = new StringBuilder();
      var4.append(FunctionClassKind.KFunction.getPackageFqName().toString());
      var4.append('.');
      var4.append(FunctionClassKind.KFunction.getClassNamePrefix());
      NUMBERED_K_FUNCTION_PREFIX = var4.toString();
      var4 = new StringBuilder();
      var4.append(FunctionClassKind.SuspendFunction.getPackageFqName().toString());
      var4.append('.');
      var4.append(FunctionClassKind.SuspendFunction.getClassNamePrefix());
      NUMBERED_SUSPEND_FUNCTION_PREFIX = var4.toString();
      var4 = new StringBuilder();
      var4.append(FunctionClassKind.KSuspendFunction.getPackageFqName().toString());
      var4.append('.');
      var4.append(FunctionClassKind.KSuspendFunction.getClassNamePrefix());
      NUMBERED_K_SUSPEND_FUNCTION_PREFIX = var4.toString();
      ClassId var28 = ClassId.topLevel(new FqName("kotlin.jvm.functions.FunctionN"));
      Intrinsics.checkNotNullExpressionValue(var28, "topLevel(FqName(\"kotlin.jvm.functions.FunctionN\"))");
      FUNCTION_N_CLASS_ID = var28;
      FqName var29 = var28.asSingleFqName();
      Intrinsics.checkNotNullExpressionValue(var29, "FUNCTION_N_CLASS_ID.asSingleFqName()");
      FUNCTION_N_FQ_NAME = var29;
      ClassId var30 = ClassId.topLevel(new FqName("kotlin.reflect.KFunction"));
      Intrinsics.checkNotNullExpressionValue(var30, "topLevel(FqName(\"kotlin.reflect.KFunction\"))");
      K_FUNCTION_CLASS_ID = var30;
      ClassId var31 = ClassId.topLevel(new FqName("kotlin.reflect.KClass"));
      Intrinsics.checkNotNullExpressionValue(var31, "topLevel(FqName(\"kotlin.reflect.KClass\"))");
      K_CLASS_CLASS_ID = var31;
      CLASS_CLASS_ID = var3.classId(Class.class);
      ClassId var32 = ClassId.topLevel(StandardNames.FqNames.iterable);
      Intrinsics.checkNotNullExpressionValue(var32, "topLevel(FqNames.iterable)");
      FqName var6 = StandardNames.FqNames.mutableIterable;
      FqName var5 = var32.getPackageFqName();
      FqName var7 = var32.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var7, "kotlinReadOnly.packageFqName");
      var6 = FqNamesUtilKt.tail(var6, var7);
      int var1 = 0;
      ClassId var42 = new ClassId(var5, var6, false);
      JavaToKotlinClassMap.PlatformMutabilityMapping var33 = new JavaToKotlinClassMap.PlatformMutabilityMapping(
         access$classId(var3, Iterable.class), var32, var42
      );
      ClassId var43 = ClassId.topLevel(StandardNames.FqNames.iterator);
      Intrinsics.checkNotNullExpressionValue(var43, "topLevel(FqNames.iterator)");
      var6 = StandardNames.FqNames.mutableIterator;
      var7 = var43.getPackageFqName();
      FqName var8 = var43.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var8, "kotlinReadOnly.packageFqName");
      ClassId var51 = new ClassId(var7, FqNamesUtilKt.tail(var6, var8), false);
      JavaToKotlinClassMap.PlatformMutabilityMapping var44 = new JavaToKotlinClassMap.PlatformMutabilityMapping(
         access$classId(var3, Iterator.class), var43, var51
      );
      ClassId var52 = ClassId.topLevel(StandardNames.FqNames.collection);
      Intrinsics.checkNotNullExpressionValue(var52, "topLevel(FqNames.collection)");
      var8 = StandardNames.FqNames.mutableCollection;
      FqName var9 = var52.getPackageFqName();
      var7 = var52.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var7, "kotlinReadOnly.packageFqName");
      ClassId var61 = new ClassId(var9, FqNamesUtilKt.tail(var8, var7), false);
      JavaToKotlinClassMap.PlatformMutabilityMapping var53 = new JavaToKotlinClassMap.PlatformMutabilityMapping(
         access$classId(var3, Collection.class), var52, var61
      );
      ClassId var62 = ClassId.topLevel(StandardNames.FqNames.list);
      Intrinsics.checkNotNullExpressionValue(var62, "topLevel(FqNames.list)");
      var8 = StandardNames.FqNames.mutableList;
      var9 = var62.getPackageFqName();
      FqName var10 = var62.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var10, "kotlinReadOnly.packageFqName");
      ClassId var67 = new ClassId(var9, FqNamesUtilKt.tail(var8, var10), false);
      JavaToKotlinClassMap.PlatformMutabilityMapping var63 = new JavaToKotlinClassMap.PlatformMutabilityMapping(access$classId(var3, List.class), var62, var67);
      ClassId var68 = ClassId.topLevel(StandardNames.FqNames.set);
      Intrinsics.checkNotNullExpressionValue(var68, "topLevel(FqNames.set)");
      var9 = StandardNames.FqNames.mutableSet;
      FqName var11 = var68.getPackageFqName();
      var10 = var68.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var10, "kotlinReadOnly.packageFqName");
      ClassId var72 = new ClassId(var11, FqNamesUtilKt.tail(var9, var10), false);
      JavaToKotlinClassMap.PlatformMutabilityMapping var69 = new JavaToKotlinClassMap.PlatformMutabilityMapping(access$classId(var3, Set.class), var68, var72);
      ClassId var73 = ClassId.topLevel(StandardNames.FqNames.listIterator);
      Intrinsics.checkNotNullExpressionValue(var73, "topLevel(FqNames.listIterator)");
      var10 = StandardNames.FqNames.mutableListIterator;
      FqName var12 = var73.getPackageFqName();
      var11 = var73.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var11, "kotlinReadOnly.packageFqName");
      ClassId var77 = new ClassId(var12, FqNamesUtilKt.tail(var10, var11), false);
      JavaToKotlinClassMap.PlatformMutabilityMapping var74 = new JavaToKotlinClassMap.PlatformMutabilityMapping(
         access$classId(var3, ListIterator.class), var73, var77
      );
      ClassId var78 = ClassId.topLevel(StandardNames.FqNames.map);
      Intrinsics.checkNotNullExpressionValue(var78, "topLevel(FqNames.map)");
      var12 = StandardNames.FqNames.mutableMap;
      var11 = var78.getPackageFqName();
      FqName var13 = var78.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var13, "kotlinReadOnly.packageFqName");
      ClassId var82 = new ClassId(var11, FqNamesUtilKt.tail(var12, var13), false);
      JavaToKotlinClassMap.PlatformMutabilityMapping var79 = new JavaToKotlinClassMap.PlatformMutabilityMapping(access$classId(var3, Map.class), var78, var82);
      ClassId var83 = ClassId.topLevel(StandardNames.FqNames.map).createNestedClassId(StandardNames.FqNames.mapEntry.shortName());
      Intrinsics.checkNotNullExpressionValue(var83, "topLevel(FqNames.map).createNestedClassId(FqNames.mapEntry.shortName())");
      var12 = StandardNames.FqNames.mutableMapEntry;
      FqName var14 = var83.getPackageFqName();
      var13 = var83.getPackageFqName();
      Intrinsics.checkNotNullExpressionValue(var13, "kotlinReadOnly.packageFqName");
      ClassId var86 = new ClassId(var14, FqNamesUtilKt.tail(var12, var13), false);
      List var34 = CollectionsKt.listOf(
         new JavaToKotlinClassMap.PlatformMutabilityMapping[]{
            var33,
            var44,
            var53,
            var63,
            var69,
            var74,
            var79,
            new JavaToKotlinClassMap.PlatformMutabilityMapping(access$classId(var3, Entry.class), var83, var86)
         }
      );
      mutabilityMappings = var34;
      var3.addTopLevel(Object.class, StandardNames.FqNames.any);
      var3.addTopLevel(String.class, StandardNames.FqNames.string);
      var3.addTopLevel(CharSequence.class, StandardNames.FqNames.charSequence);
      var3.addTopLevel(Throwable.class, StandardNames.FqNames.throwable);
      var3.addTopLevel(Cloneable.class, StandardNames.FqNames.cloneable);
      var3.addTopLevel(Number.class, StandardNames.FqNames.number);
      var3.addTopLevel(Comparable.class, StandardNames.FqNames.comparable);
      var3.addTopLevel(Enum.class, StandardNames.FqNames._enum);
      var3.addTopLevel(Annotation.class, StandardNames.FqNames.annotation);

      for (JavaToKotlinClassMap.PlatformMutabilityMapping var19 : var34) {
         INSTANCE.addMapping(var19);
      }

      JvmPrimitiveType[] var36 = JvmPrimitiveType.values();
      int var2 = var36.length;
      int var0 = 0;

      while (var0 < var2) {
         JvmPrimitiveType var54 = var36[var0];
         var0++;
         JavaToKotlinClassMap var45 = INSTANCE;
         ClassId var20 = ClassId.topLevel(var54.getWrapperFqName());
         Intrinsics.checkNotNullExpressionValue(var20, "topLevel(jvmType.wrapperFqName)");
         StandardNames var64 = StandardNames.INSTANCE;
         PrimitiveType var55 = var54.getPrimitiveType();
         Intrinsics.checkNotNullExpressionValue(var55, "jvmType.primitiveType");
         ClassId var56 = ClassId.topLevel(StandardNames.getPrimitiveFqName(var55));
         Intrinsics.checkNotNullExpressionValue(var56, "topLevel(StandardNames.getPrimitiveFqName(jvmType.primitiveType))");
         var45.add(var20, var56);
      }

      for (ClassId var46 : CompanionObjectMapping.INSTANCE.allClassesWithIntrinsicCompanions()) {
         JavaToKotlinClassMap var37 = INSTANCE;
         StringBuilder var57 = new StringBuilder();
         var57.append("kotlin.jvm.internal.");
         var57.append(var46.getShortClassName().asString());
         var57.append("CompanionObject");
         ClassId var58 = ClassId.topLevel(new FqName(var57.toString()));
         Intrinsics.checkNotNullExpressionValue(var58, "topLevel(FqName(\"kotlin.jvm.internal.\" + classId.shortClassName.asString() + \"CompanionObject\"))");
         ClassId var47 = var46.createNestedClassId(SpecialNames.DEFAULT_NAME_FOR_COMPANION_OBJECT);
         Intrinsics.checkNotNullExpressionValue(var47, "classId.createNestedClassId(SpecialNames.DEFAULT_NAME_FOR_COMPANION_OBJECT)");
         var37.add(var58, var47);
      }

      var0 = 0;

      while (true) {
         var2 = var0 + 1;
         JavaToKotlinClassMap var38 = INSTANCE;
         ClassId var48 = ClassId.topLevel(new FqName(Intrinsics.stringPlus("kotlin.jvm.functions.Function", var0)));
         Intrinsics.checkNotNullExpressionValue(var48, "topLevel(FqName(\"kotlin.jvm.functions.Function$i\"))");
         StandardNames var22 = StandardNames.INSTANCE;
         var38.add(var48, StandardNames.getFunctionClassId(var0));
         var38.addKotlinToJava(new FqName(Intrinsics.stringPlus(NUMBERED_K_FUNCTION_PREFIX, var0)), K_FUNCTION_CLASS_ID);
         if (var2 >= 23) {
            var0 = var1;

            while (true) {
               var1 = var0 + 1;
               FunctionClassKind var23 = FunctionClassKind.KSuspendFunction;
               var4 = new StringBuilder();
               var4.append(var23.getPackageFqName().toString());
               var4.append('.');
               var4.append(var23.getClassNamePrefix());
               String var40 = var4.toString();
               var3 = INSTANCE;
               var3.addKotlinToJava(new FqName(Intrinsics.stringPlus(var40, var0)), K_FUNCTION_CLASS_ID);
               if (var1 >= 22) {
                  FqName var41 = StandardNames.FqNames.nothing.toSafe();
                  Intrinsics.checkNotNullExpressionValue(var41, "nothing.toSafe()");
                  var3.addKotlinToJava(var41, var3.classId(Void.class));
                  return;
               }

               var0 = var1;
            }
         }

         var0 = var2;
      }
   }

   private JavaToKotlinClassMap() {
   }

   private final void add(ClassId var1, ClassId var2) {
      this.addJavaToKotlin(var1, var2);
      FqName var3 = var2.asSingleFqName();
      Intrinsics.checkNotNullExpressionValue(var3, "kotlinClassId.asSingleFqName()");
      this.addKotlinToJava(var3, var1);
   }

   private final void addJavaToKotlin(ClassId var1, ClassId var2) {
      Map var3 = javaToKotlin;
      FqNameUnsafe var4 = var1.asSingleFqName().toUnsafe();
      Intrinsics.checkNotNullExpressionValue(var4, "javaClassId.asSingleFqName().toUnsafe()");
      var3.put(var4, var2);
   }

   private final void addKotlinToJava(FqName var1, ClassId var2) {
      Map var3 = kotlinToJava;
      FqNameUnsafe var4 = var1.toUnsafe();
      Intrinsics.checkNotNullExpressionValue(var4, "kotlinFqNameUnsafe.toUnsafe()");
      var3.put(var4, var2);
   }

   private final void addMapping(JavaToKotlinClassMap.PlatformMutabilityMapping var1) {
      ClassId var4 = var1.component1();
      ClassId var3 = var1.component2();
      ClassId var2 = var1.component3();
      this.add(var4, var3);
      FqName var5 = var2.asSingleFqName();
      Intrinsics.checkNotNullExpressionValue(var5, "mutableClassId.asSingleFqName()");
      this.addKotlinToJava(var5, var4);
      FqName var9 = var3.asSingleFqName();
      Intrinsics.checkNotNullExpressionValue(var9, "readOnlyClassId.asSingleFqName()");
      FqName var6 = var2.asSingleFqName();
      Intrinsics.checkNotNullExpressionValue(var6, "mutableClassId.asSingleFqName()");
      Map var11 = mutableToReadOnly;
      FqNameUnsafe var7 = var2.asSingleFqName().toUnsafe();
      Intrinsics.checkNotNullExpressionValue(var7, "mutableClassId.asSingleFqName().toUnsafe()");
      var11.put(var7, var9);
      Map var8 = readOnlyToMutable;
      FqNameUnsafe var10 = var9.toUnsafe();
      Intrinsics.checkNotNullExpressionValue(var10, "readOnlyFqName.toUnsafe()");
      var8.put(var10, var6);
   }

   private final void addTopLevel(Class<?> var1, FqName var2) {
      ClassId var3 = this.classId(var1);
      ClassId var4 = ClassId.topLevel(var2);
      Intrinsics.checkNotNullExpressionValue(var4, "topLevel(kotlinFqName)");
      this.add(var3, var4);
   }

   private final void addTopLevel(Class<?> var1, FqNameUnsafe var2) {
      FqName var3 = var2.toSafe();
      Intrinsics.checkNotNullExpressionValue(var3, "kotlinFqName.toSafe()");
      this.addTopLevel(var1, var3);
   }

   private final ClassId classId(Class<?> var1) {
      if (!var1.isPrimitive()) {
         var1.isArray();
      }

      Class var2 = var1.getDeclaringClass();
      ClassId var3;
      if (var2 == null) {
         var3 = ClassId.topLevel(new FqName(var1.getCanonicalName()));
         Intrinsics.checkNotNullExpressionValue(var3, "topLevel(FqName(clazz.canonicalName))");
      } else {
         var3 = this.classId(var2).createNestedClassId(Name.identifier(var1.getSimpleName()));
         Intrinsics.checkNotNullExpressionValue(var3, "classId(outer).createNestedClassId(Name.identifier(clazz.simpleName))");
      }

      return var3;
   }

   private final boolean isKotlinFunctionWithBigArity(FqNameUnsafe var1, String var2) {
      String var5 = var1.asString();
      Intrinsics.checkNotNullExpressionValue(var5, "kotlinFqName.asString()");
      String var6 = StringsKt.substringAfter(var5, var2, "");
      CharSequence var8 = var6;
      int var3 = var8.length();
      boolean var4 = true;
      boolean var9;
      if (var3 > 0) {
         var9 = true;
      } else {
         var9 = false;
      }

      if (var9 && !StringsKt.startsWith$default(var8, '0', false, 2, null)) {
         Integer var7 = StringsKt.toIntOrNull(var6);
         if (var7 == null || var7 < 23) {
            var4 = false;
         }

         return var4;
      } else {
         return false;
      }
   }

   public final FqName getFUNCTION_N_FQ_NAME() {
      return FUNCTION_N_FQ_NAME;
   }

   public final List<JavaToKotlinClassMap.PlatformMutabilityMapping> getMutabilityMappings() {
      return mutabilityMappings;
   }

   public final boolean isMutable(FqNameUnsafe var1) {
      Map var2 = mutableToReadOnly;
      Objects.requireNonNull(var2, "null cannot be cast to non-null type kotlin.collections.Map<K, *>");
      return var2.containsKey(var1);
   }

   public final boolean isReadOnly(FqNameUnsafe var1) {
      Map var2 = readOnlyToMutable;
      Objects.requireNonNull(var2, "null cannot be cast to non-null type kotlin.collections.Map<K, *>");
      return var2.containsKey(var1);
   }

   public final ClassId mapJavaToKotlin(FqName var1) {
      Intrinsics.checkNotNullParameter(var1, "fqName");
      return javaToKotlin.get(var1.toUnsafe());
   }

   public final ClassId mapKotlinToJava(FqNameUnsafe var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinFqName");
      ClassId var2;
      if (this.isKotlinFunctionWithBigArity(var1, NUMBERED_FUNCTION_PREFIX)) {
         var2 = FUNCTION_N_CLASS_ID;
      } else if (this.isKotlinFunctionWithBigArity(var1, NUMBERED_SUSPEND_FUNCTION_PREFIX)) {
         var2 = FUNCTION_N_CLASS_ID;
      } else if (this.isKotlinFunctionWithBigArity(var1, NUMBERED_K_FUNCTION_PREFIX)) {
         var2 = K_FUNCTION_CLASS_ID;
      } else if (this.isKotlinFunctionWithBigArity(var1, NUMBERED_K_SUSPEND_FUNCTION_PREFIX)) {
         var2 = K_FUNCTION_CLASS_ID;
      } else {
         var2 = kotlinToJava.get(var1);
      }

      return var2;
   }

   public final FqName mutableToReadOnly(FqNameUnsafe var1) {
      return mutableToReadOnly.get(var1);
   }

   public final FqName readOnlyToMutable(FqNameUnsafe var1) {
      return readOnlyToMutable.get(var1);
   }

   public static final class PlatformMutabilityMapping {
      private final ClassId javaClass;
      private final ClassId kotlinMutable;
      private final ClassId kotlinReadOnly;

      public PlatformMutabilityMapping(ClassId var1, ClassId var2, ClassId var3) {
         Intrinsics.checkNotNullParameter(var1, "javaClass");
         Intrinsics.checkNotNullParameter(var2, "kotlinReadOnly");
         Intrinsics.checkNotNullParameter(var3, "kotlinMutable");
         super();
         this.javaClass = var1;
         this.kotlinReadOnly = var2;
         this.kotlinMutable = var3;
      }

      public final ClassId component1() {
         return this.javaClass;
      }

      public final ClassId component2() {
         return this.kotlinReadOnly;
      }

      public final ClassId component3() {
         return this.kotlinMutable;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof JavaToKotlinClassMap.PlatformMutabilityMapping)) {
            return false;
         } else {
            var1 = var1;
            if (!Intrinsics.areEqual(this.javaClass, var1.javaClass)) {
               return false;
            } else {
               return !Intrinsics.areEqual(this.kotlinReadOnly, var1.kotlinReadOnly) ? false : Intrinsics.areEqual(this.kotlinMutable, var1.kotlinMutable);
            }
         }
      }

      public final ClassId getJavaClass() {
         return this.javaClass;
      }

      @Override
      public int hashCode() {
         return (this.javaClass.hashCode() * 31 + this.kotlinReadOnly.hashCode()) * 31 + this.kotlinMutable.hashCode();
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("PlatformMutabilityMapping(javaClass=");
         var1.append(this.javaClass);
         var1.append(", kotlinReadOnly=");
         var1.append(this.kotlinReadOnly);
         var1.append(", kotlinMutable=");
         var1.append(this.kotlinMutable);
         var1.append(')');
         return var1.toString();
      }
   }
}
