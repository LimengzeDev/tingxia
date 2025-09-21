package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.functions.FunctionClassKind;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class StandardNames {
   public static final FqName ANNOTATION_PACKAGE_FQ_NAME;
   public static final FqName BUILT_INS_PACKAGE_FQ_NAME;
   public static final Set<FqName> BUILT_INS_PACKAGE_FQ_NAMES;
   public static final Name BUILT_INS_PACKAGE_NAME;
   public static final Name CHAR_CODE;
   public static final FqName COLLECTIONS_PACKAGE_FQ_NAME;
   public static final FqName CONTINUATION_INTERFACE_FQ_NAME_EXPERIMENTAL;
   public static final FqName CONTINUATION_INTERFACE_FQ_NAME_RELEASE;
   public static final FqName COROUTINES_INTRINSICS_PACKAGE_FQ_NAME_EXPERIMENTAL;
   public static final FqName COROUTINES_PACKAGE_FQ_NAME_EXPERIMENTAL;
   public static final FqName COROUTINES_PACKAGE_FQ_NAME_RELEASE;
   public static final Name ENUM_VALUES;
   public static final Name ENUM_VALUE_OF;
   public static final StandardNames INSTANCE = new StandardNames();
   public static final FqName KOTLIN_REFLECT_FQ_NAME;
   public static final List<String> PREFIXES = CollectionsKt.listOf(new String[]{"KProperty", "KMutableProperty", "KFunction", "KSuspendFunction"});
   public static final FqName RANGES_PACKAGE_FQ_NAME;
   public static final FqName RESULT_FQ_NAME = new FqName("kotlin.Result");
   public static final FqName TEXT_PACKAGE_FQ_NAME;

   static {
      Name var0 = Name.identifier("values");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"values\")");
      ENUM_VALUES = var0;
      var0 = Name.identifier("valueOf");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"valueOf\")");
      ENUM_VALUE_OF = var0;
      var0 = Name.identifier("code");
      Intrinsics.checkNotNullExpressionValue(var0, "identifier(\"code\")");
      CHAR_CODE = var0;
      FqName var9 = new FqName("kotlin.coroutines");
      COROUTINES_PACKAGE_FQ_NAME_RELEASE = var9;
      FqName var1 = var9.child(Name.identifier("experimental"));
      Intrinsics.checkNotNullExpressionValue(var1, "COROUTINES_PACKAGE_FQ_NAME_RELEASE.child(Name.identifier(\"experimental\"))");
      COROUTINES_PACKAGE_FQ_NAME_EXPERIMENTAL = var1;
      FqName var2 = var1.child(Name.identifier("intrinsics"));
      Intrinsics.checkNotNullExpressionValue(var2, "COROUTINES_PACKAGE_FQ_NAME_EXPERIMENTAL.child(Name.identifier(\"intrinsics\"))");
      COROUTINES_INTRINSICS_PACKAGE_FQ_NAME_EXPERIMENTAL = var2;
      var1 = var1.child(Name.identifier("Continuation"));
      Intrinsics.checkNotNullExpressionValue(var1, "COROUTINES_PACKAGE_FQ_NAME_EXPERIMENTAL.child(Name.identifier(\"Continuation\"))");
      CONTINUATION_INTERFACE_FQ_NAME_EXPERIMENTAL = var1;
      var1 = var9.child(Name.identifier("Continuation"));
      Intrinsics.checkNotNullExpressionValue(var1, "COROUTINES_PACKAGE_FQ_NAME_RELEASE.child(Name.identifier(\"Continuation\"))");
      CONTINUATION_INTERFACE_FQ_NAME_RELEASE = var1;
      var1 = new FqName("kotlin.reflect");
      KOTLIN_REFLECT_FQ_NAME = var1;
      Name var13 = Name.identifier("kotlin");
      Intrinsics.checkNotNullExpressionValue(var13, "identifier(\"kotlin\")");
      BUILT_INS_PACKAGE_NAME = var13;
      FqName var3 = FqName.topLevel(var13);
      Intrinsics.checkNotNullExpressionValue(var3, "topLevel(BUILT_INS_PACKAGE_NAME)");
      BUILT_INS_PACKAGE_FQ_NAME = var3;
      FqName var5 = var3.child(Name.identifier("annotation"));
      Intrinsics.checkNotNullExpressionValue(var5, "BUILT_INS_PACKAGE_FQ_NAME.child(Name.identifier(\"annotation\"))");
      ANNOTATION_PACKAGE_FQ_NAME = var5;
      FqName var4 = var3.child(Name.identifier("collections"));
      Intrinsics.checkNotNullExpressionValue(var4, "BUILT_INS_PACKAGE_FQ_NAME.child(Name.identifier(\"collections\"))");
      COLLECTIONS_PACKAGE_FQ_NAME = var4;
      var2 = var3.child(Name.identifier("ranges"));
      Intrinsics.checkNotNullExpressionValue(var2, "BUILT_INS_PACKAGE_FQ_NAME.child(Name.identifier(\"ranges\"))");
      RANGES_PACKAGE_FQ_NAME = var2;
      FqName var6 = var3.child(Name.identifier("text"));
      Intrinsics.checkNotNullExpressionValue(var6, "BUILT_INS_PACKAGE_FQ_NAME.child(Name.identifier(\"text\"))");
      TEXT_PACKAGE_FQ_NAME = var6;
      var6 = var3.child(Name.identifier("internal"));
      Intrinsics.checkNotNullExpressionValue(var6, "BUILT_INS_PACKAGE_FQ_NAME.child(Name.identifier(\"internal\"))");
      BUILT_INS_PACKAGE_FQ_NAMES = SetsKt.setOf(new FqName[]{var3, var4, var2, var5, var1, var6, var9});
   }

   private StandardNames() {
   }

   @JvmStatic
   public static final ClassId getFunctionClassId(int var0) {
      return new ClassId(BUILT_INS_PACKAGE_FQ_NAME, Name.identifier(getFunctionName(var0)));
   }

   @JvmStatic
   public static final String getFunctionName(int var0) {
      return Intrinsics.stringPlus("Function", var0);
   }

   @JvmStatic
   public static final FqName getPrimitiveFqName(PrimitiveType var0) {
      Intrinsics.checkNotNullParameter(var0, "primitiveType");
      FqName var1 = BUILT_INS_PACKAGE_FQ_NAME.child(var0.getTypeName());
      Intrinsics.checkNotNullExpressionValue(var1, "BUILT_INS_PACKAGE_FQ_NAME.child(primitiveType.typeName)");
      return var1;
   }

   @JvmStatic
   public static final String getSuspendFunctionName(int var0) {
      return Intrinsics.stringPlus(FunctionClassKind.SuspendFunction.getClassNamePrefix(), var0);
   }

   @JvmStatic
   public static final boolean isPrimitiveArray(FqNameUnsafe var0) {
      Intrinsics.checkNotNullParameter(var0, "arrayFqName");
      boolean var1;
      if (StandardNames.FqNames.arrayClassFqNameToPrimitiveType.get(var0) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static final class FqNames {
      public static final StandardNames.FqNames INSTANCE;
      public static final FqNameUnsafe _boolean;
      public static final FqNameUnsafe _byte;
      public static final FqNameUnsafe _char;
      public static final FqNameUnsafe _double;
      public static final FqNameUnsafe _enum;
      public static final FqNameUnsafe _float;
      public static final FqNameUnsafe _int;
      public static final FqNameUnsafe _long;
      public static final FqNameUnsafe _short;
      public static final FqName annotation;
      public static final FqName annotationRetention;
      public static final FqName annotationTarget;
      public static final FqNameUnsafe any;
      public static final FqNameUnsafe array;
      public static final Map<FqNameUnsafe, PrimitiveType> arrayClassFqNameToPrimitiveType;
      public static final FqNameUnsafe charSequence;
      public static final FqNameUnsafe cloneable;
      public static final FqName collection;
      public static final FqName comparable;
      public static final FqName deprecated;
      public static final FqName deprecatedSinceKotlin;
      public static final FqName deprecationLevel;
      public static final FqName extensionFunctionType;
      public static final Map<FqNameUnsafe, PrimitiveType> fqNameToPrimitiveType;
      public static final FqNameUnsafe functionSupertype;
      public static final FqNameUnsafe intRange;
      public static final FqName iterable;
      public static final FqName iterator;
      public static final FqNameUnsafe kCallable = reflect("KCallable");
      public static final FqNameUnsafe kClass = reflect("KClass");
      public static final FqNameUnsafe kDeclarationContainer = reflect("KDeclarationContainer");
      public static final FqNameUnsafe kMutableProperty0 = reflect("KMutableProperty0");
      public static final FqNameUnsafe kMutableProperty1 = reflect("KMutableProperty1");
      public static final FqNameUnsafe kMutableProperty2 = reflect("KMutableProperty2");
      public static final FqNameUnsafe kMutablePropertyFqName = reflect("KMutableProperty");
      public static final ClassId kProperty;
      public static final FqNameUnsafe kProperty0 = reflect("KProperty0");
      public static final FqNameUnsafe kProperty1 = reflect("KProperty1");
      public static final FqNameUnsafe kProperty2 = reflect("KProperty2");
      public static final FqNameUnsafe kPropertyFqName;
      public static final FqName list;
      public static final FqName listIterator;
      public static final FqNameUnsafe longRange;
      public static final FqName map;
      public static final FqName mapEntry;
      public static final FqName mustBeDocumented;
      public static final FqName mutableCollection;
      public static final FqName mutableIterable;
      public static final FqName mutableIterator;
      public static final FqName mutableList;
      public static final FqName mutableListIterator;
      public static final FqName mutableMap;
      public static final FqName mutableMapEntry;
      public static final FqName mutableSet;
      public static final FqNameUnsafe nothing;
      public static final FqNameUnsafe number;
      public static final FqName parameterName;
      public static final Set<Name> primitiveArrayTypeShortNames;
      public static final Set<Name> primitiveTypeShortNames;
      public static final FqName publishedApi;
      public static final FqName repeatable;
      public static final FqName replaceWith;
      public static final FqName retention;
      public static final FqName set;
      public static final FqNameUnsafe string;
      public static final FqName suppress;
      public static final FqName target;
      public static final FqName throwable;
      public static final ClassId uByte;
      public static final FqName uByteArrayFqName;
      public static final FqName uByteFqName;
      public static final ClassId uInt;
      public static final FqName uIntArrayFqName;
      public static final FqName uIntFqName;
      public static final ClassId uLong;
      public static final FqName uLongArrayFqName;
      public static final FqName uLongFqName;
      public static final ClassId uShort;
      public static final FqName uShortArrayFqName;
      public static final FqName uShortFqName;
      public static final FqNameUnsafe unit;
      public static final FqName unsafeVariance;

      static {
         StandardNames.FqNames var3 = new StandardNames.FqNames();
         INSTANCE = var3;
         any = var3.fqNameUnsafe("Any");
         nothing = var3.fqNameUnsafe("Nothing");
         cloneable = var3.fqNameUnsafe("Cloneable");
         suppress = var3.fqName("Suppress");
         unit = var3.fqNameUnsafe("Unit");
         charSequence = var3.fqNameUnsafe("CharSequence");
         string = var3.fqNameUnsafe("String");
         array = var3.fqNameUnsafe("Array");
         _boolean = var3.fqNameUnsafe("Boolean");
         _char = var3.fqNameUnsafe("Char");
         _byte = var3.fqNameUnsafe("Byte");
         _short = var3.fqNameUnsafe("Short");
         _int = var3.fqNameUnsafe("Int");
         _long = var3.fqNameUnsafe("Long");
         _float = var3.fqNameUnsafe("Float");
         _double = var3.fqNameUnsafe("Double");
         number = var3.fqNameUnsafe("Number");
         _enum = var3.fqNameUnsafe("Enum");
         functionSupertype = var3.fqNameUnsafe("Function");
         throwable = var3.fqName("Throwable");
         comparable = var3.fqName("Comparable");
         intRange = var3.rangesFqName("IntRange");
         longRange = var3.rangesFqName("LongRange");
         deprecated = var3.fqName("Deprecated");
         deprecatedSinceKotlin = var3.fqName("DeprecatedSinceKotlin");
         deprecationLevel = var3.fqName("DeprecationLevel");
         replaceWith = var3.fqName("ReplaceWith");
         extensionFunctionType = var3.fqName("ExtensionFunctionType");
         parameterName = var3.fqName("ParameterName");
         annotation = var3.fqName("Annotation");
         target = var3.annotationName("Target");
         annotationTarget = var3.annotationName("AnnotationTarget");
         annotationRetention = var3.annotationName("AnnotationRetention");
         retention = var3.annotationName("Retention");
         repeatable = var3.annotationName("Repeatable");
         mustBeDocumented = var3.annotationName("MustBeDocumented");
         unsafeVariance = var3.fqName("UnsafeVariance");
         publishedApi = var3.fqName("PublishedApi");
         iterator = var3.collectionsFqName("Iterator");
         iterable = var3.collectionsFqName("Iterable");
         collection = var3.collectionsFqName("Collection");
         list = var3.collectionsFqName("List");
         listIterator = var3.collectionsFqName("ListIterator");
         set = var3.collectionsFqName("Set");
         FqName var4 = var3.collectionsFqName("Map");
         map = var4;
         var4 = var4.child(Name.identifier("Entry"));
         Intrinsics.checkNotNullExpressionValue(var4, "map.child(Name.identifier(\"Entry\"))");
         mapEntry = var4;
         mutableIterator = var3.collectionsFqName("MutableIterator");
         mutableIterable = var3.collectionsFqName("MutableIterable");
         mutableCollection = var3.collectionsFqName("MutableCollection");
         mutableList = var3.collectionsFqName("MutableList");
         mutableListIterator = var3.collectionsFqName("MutableListIterator");
         mutableSet = var3.collectionsFqName("MutableSet");
         var4 = var3.collectionsFqName("MutableMap");
         mutableMap = var4;
         var4 = var4.child(Name.identifier("MutableEntry"));
         Intrinsics.checkNotNullExpressionValue(var4, "mutableMap.child(Name.identifier(\"MutableEntry\"))");
         mutableMapEntry = var4;
         FqNameUnsafe var22 = reflect("KProperty");
         kPropertyFqName = var22;
         ClassId var23 = ClassId.topLevel(var22.toSafe());
         Intrinsics.checkNotNullExpressionValue(var23, "topLevel(kPropertyFqName.toSafe())");
         kProperty = var23;
         FqName var7 = var3.fqName("UByte");
         uByteFqName = var7;
         FqName var6 = var3.fqName("UShort");
         uShortFqName = var6;
         FqName var5 = var3.fqName("UInt");
         uIntFqName = var5;
         var4 = var3.fqName("ULong");
         uLongFqName = var4;
         ClassId var40 = ClassId.topLevel(var7);
         Intrinsics.checkNotNullExpressionValue(var40, "topLevel(uByteFqName)");
         uByte = var40;
         ClassId var37 = ClassId.topLevel(var6);
         Intrinsics.checkNotNullExpressionValue(var37, "topLevel(uShortFqName)");
         uShort = var37;
         ClassId var32 = ClassId.topLevel(var5);
         Intrinsics.checkNotNullExpressionValue(var32, "topLevel(uIntFqName)");
         uInt = var32;
         ClassId var25 = ClassId.topLevel(var4);
         Intrinsics.checkNotNullExpressionValue(var25, "topLevel(uLongFqName)");
         uLong = var25;
         uByteArrayFqName = var3.fqName("UByteArray");
         uShortArrayFqName = var3.fqName("UShortArray");
         uIntArrayFqName = var3.fqName("UIntArray");
         uLongArrayFqName = var3.fqName("ULongArray");
         HashSet var15 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.newHashSetWithExpectedSize(PrimitiveType.values().length);
         PrimitiveType[] var26 = PrimitiveType.values();
         int var2 = var26.length;
         byte var1 = 0;

         for (int var0 = 0; var0 < var2; var0++) {
            PrimitiveType var33 = var26[var0];
            var15.add(var33.getTypeName());
         }

         Collection var27 = var15;
         primitiveTypeShortNames = var15;
         HashSet var16 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.newHashSetWithExpectedSize(PrimitiveType.values().length);

         for (PrimitiveType var28 : PrimitiveType.values()) {
            var16.add(var28.getArrayTypeName());
         }

         Collection var29 = var16;
         primitiveArrayTypeShortNames = var16;
         HashMap var17 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.newHashMapWithExpectedSize(PrimitiveType.values().length);
         PrimitiveType[] var41 = PrimitiveType.values();
         var2 = var41.length;
         int var10 = 0;

         while (var10 < var2) {
            PrimitiveType var30 = var41[var10];
            var10++;
            Map var8 = var17;
            StandardNames.FqNames var35 = INSTANCE;
            String var38 = var30.getTypeName().asString();
            Intrinsics.checkNotNullExpressionValue(var38, "primitiveType.typeName.asString()");
            var8.put(var35.fqNameUnsafe(var38), var30);
         }

         fqNameToPrimitiveType = var17;
         HashMap var36 = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.newHashMapWithExpectedSize(PrimitiveType.values().length);
         PrimitiveType[] var31 = PrimitiveType.values();
         var2 = var31.length;
         var10 = var1;

         while (var10 < var2) {
            PrimitiveType var43 = var31[var10];
            var10++;
            Map var18 = var36;
            StandardNames.FqNames var42 = INSTANCE;
            String var39 = var43.getArrayTypeName().asString();
            Intrinsics.checkNotNullExpressionValue(var39, "primitiveType.arrayTypeName.asString()");
            var18.put(var42.fqNameUnsafe(var39), var43);
         }

         arrayClassFqNameToPrimitiveType = var36;
      }

      private FqNames() {
      }

      private final FqName annotationName(String var1) {
         FqName var2 = StandardNames.ANNOTATION_PACKAGE_FQ_NAME.child(Name.identifier(var1));
         Intrinsics.checkNotNullExpressionValue(var2, "ANNOTATION_PACKAGE_FQ_NAME.child(Name.identifier(simpleName))");
         return var2;
      }

      private final FqName collectionsFqName(String var1) {
         FqName var2 = StandardNames.COLLECTIONS_PACKAGE_FQ_NAME.child(Name.identifier(var1));
         Intrinsics.checkNotNullExpressionValue(var2, "COLLECTIONS_PACKAGE_FQ_NAME.child(Name.identifier(simpleName))");
         return var2;
      }

      private final FqName fqName(String var1) {
         FqName var2 = StandardNames.BUILT_INS_PACKAGE_FQ_NAME.child(Name.identifier(var1));
         Intrinsics.checkNotNullExpressionValue(var2, "BUILT_INS_PACKAGE_FQ_NAME.child(Name.identifier(simpleName))");
         return var2;
      }

      private final FqNameUnsafe fqNameUnsafe(String var1) {
         FqNameUnsafe var2 = this.fqName(var1).toUnsafe();
         Intrinsics.checkNotNullExpressionValue(var2, "fqName(simpleName).toUnsafe()");
         return var2;
      }

      private final FqNameUnsafe rangesFqName(String var1) {
         FqNameUnsafe var2 = StandardNames.RANGES_PACKAGE_FQ_NAME.child(Name.identifier(var1)).toUnsafe();
         Intrinsics.checkNotNullExpressionValue(var2, "RANGES_PACKAGE_FQ_NAME.child(Name.identifier(simpleName)).toUnsafe()");
         return var2;
      }

      @JvmStatic
      public static final FqNameUnsafe reflect(String var0) {
         Intrinsics.checkNotNullParameter(var0, "simpleName");
         FqNameUnsafe var1 = StandardNames.KOTLIN_REFLECT_FQ_NAME.child(Name.identifier(var0)).toUnsafe();
         Intrinsics.checkNotNullExpressionValue(var1, "KOTLIN_REFLECT_FQ_NAME.child(Name.identifier(simpleName)).toUnsafe()");
         return var1;
      }
   }
}
