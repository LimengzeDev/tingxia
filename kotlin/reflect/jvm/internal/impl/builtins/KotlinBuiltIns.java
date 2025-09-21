package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.functions.BuiltInFictitiousFunctionClassFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorUtilKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.AdditionalClassPartsProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.PlatformDependentDeclarationFilter;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public abstract class KotlinBuiltIns {
   static final boolean $assertionsDisabled = false;
   public static final Name BUILTINS_MODULE_NAME = Name.special("<built-ins module>");
   private final MemoizedFunctionToNotNull<Name, ClassDescriptor> builtInClassesByName;
   private final NotNullLazyValue<Collection<PackageViewDescriptor>> builtInPackagesImportedByDefault;
   private ModuleDescriptorImpl builtInsModule;
   private NotNullLazyValue<ModuleDescriptorImpl> postponedBuiltInsModule;
   private final NotNullLazyValue<KotlinBuiltIns.Primitives> primitives;
   private final StorageManager storageManager;

   protected KotlinBuiltIns(StorageManager var1) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      super();
      this.storageManager = var1;
      this.builtInPackagesImportedByDefault = var1.createLazyValue(
         new Function0<Collection<PackageViewDescriptor>>(this) {
            final KotlinBuiltIns this$0;

            {
               this.this$0 = var1;
            }

            public Collection<PackageViewDescriptor> invoke() {
               return Arrays.asList(
                  this.this$0.getBuiltInsModule().getPackage(StandardNames.BUILT_INS_PACKAGE_FQ_NAME),
                  this.this$0.getBuiltInsModule().getPackage(StandardNames.COLLECTIONS_PACKAGE_FQ_NAME),
                  this.this$0.getBuiltInsModule().getPackage(StandardNames.RANGES_PACKAGE_FQ_NAME),
                  this.this$0.getBuiltInsModule().getPackage(StandardNames.ANNOTATION_PACKAGE_FQ_NAME)
               );
            }
         }
      );
      this.primitives = var1.createLazyValue(new Function0<KotlinBuiltIns.Primitives>(this) {
         final KotlinBuiltIns this$0;

         {
            this.this$0 = var1;
         }

         public KotlinBuiltIns.Primitives invoke() {
            EnumMap var9 = new EnumMap<>(PrimitiveType.class);
            HashMap var6 = new HashMap();
            HashMap var7 = new HashMap();

            for (PrimitiveType var5 : PrimitiveType.values()) {
               SimpleType var3 = this.this$0.getBuiltInTypeByClassName(var5.getTypeName().asString());
               SimpleType var8 = this.this$0.getBuiltInTypeByClassName(var5.getArrayTypeName().asString());
               var9.put(var5, var8);
               var6.put(var3, var8);
               var7.put(var8, var3);
            }

            return new KotlinBuiltIns.Primitives(var9, var6, var7);
         }
      });
      this.builtInClassesByName = var1.createMemoizedFunction(new Function1<Name, ClassDescriptor>(this) {
         final KotlinBuiltIns this$0;

         {
            this.this$0 = var1;
         }

         public ClassDescriptor invoke(Name var1) {
            ClassifierDescriptor var2 = this.this$0.getBuiltInsPackageScope().getContributedClassifier(var1, NoLookupLocation.FROM_BUILTINS);
            if (var2 != null) {
               if (var2 instanceof ClassDescriptor) {
                  return (ClassDescriptor)var2;
               } else {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Must be a class descriptor ");
                  var3.append(var1);
                  var3.append(", but was ");
                  var3.append(var2);
                  throw new AssertionError(var3.toString());
               }
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("Built-in class ");
               var4.append(StandardNames.BUILT_INS_PACKAGE_FQ_NAME.child(var1));
               var4.append(" is not found");
               throw new AssertionError(var4.toString());
            }
         }
      });
   }

   private static boolean classFqNameEquals(ClassifierDescriptor var0, FqNameUnsafe var1) {
      if (var0 == null) {
         $$$reportNull$$$0(103);
      }

      if (var1 == null) {
         $$$reportNull$$$0(104);
      }

      boolean var2;
      if (var0.getName().equals(var1.shortName()) && var1.equals(DescriptorUtils.getFqName(var0))) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private ClassDescriptor getBuiltInClassByName(String var1) {
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      ClassDescriptor var2 = this.builtInClassesByName.invoke(Name.identifier(var1));
      if (var2 == null) {
         $$$reportNull$$$0(15);
      }

      return var2;
   }

   private SimpleType getBuiltInTypeByClassName(String var1) {
      if (var1 == null) {
         $$$reportNull$$$0(46);
      }

      SimpleType var2 = this.getBuiltInClassByName(var1).getDefaultType();
      if (var2 == null) {
         $$$reportNull$$$0(47);
      }

      return var2;
   }

   private static KotlinType getElementTypeForUnsignedArray(KotlinType var0, ModuleDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(71);
      }

      if (var1 == null) {
         $$$reportNull$$$0(72);
      }

      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      if (var2 == null) {
         return null;
      } else if (!UnsignedTypes.INSTANCE.isShortNameOfUnsignedArray(var2.getName())) {
         return null;
      } else {
         ClassId var3 = DescriptorUtilsKt.getClassId(var2);
         if (var3 == null) {
            return null;
         } else {
            ClassId var4 = UnsignedTypes.INSTANCE.getUnsignedClassIdByArrayClassId(var3);
            if (var4 == null) {
               return null;
            } else {
               ClassDescriptor var5 = FindClassInModuleKt.findClassAcrossModuleDependencies(var1, var4);
               return var5 == null ? null : var5.getDefaultType();
            }
         }
      }
   }

   public static PrimitiveType getPrimitiveArrayType(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(77);
      }

      PrimitiveType var1;
      if (StandardNames.FqNames.primitiveArrayTypeShortNames.contains(var0.getName())) {
         var1 = StandardNames.FqNames.arrayClassFqNameToPrimitiveType.get(DescriptorUtils.getFqName(var0));
      } else {
         var1 = null;
      }

      return var1;
   }

   private ClassDescriptor getPrimitiveClassDescriptor(PrimitiveType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      return this.getBuiltInClassByName(var1.getTypeName().asString());
   }

   public static PrimitiveType getPrimitiveType(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(76);
      }

      PrimitiveType var1;
      if (StandardNames.FqNames.primitiveTypeShortNames.contains(var0.getName())) {
         var1 = StandardNames.FqNames.fqNameToPrimitiveType.get(DescriptorUtils.getFqName(var0));
      } else {
         var1 = null;
      }

      return var1;
   }

   public static boolean isAny(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(108);
      }

      return classFqNameEquals(var0, StandardNames.FqNames.any);
   }

   public static boolean isAnyOrNullableAny(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(139);
      }

      return isConstructedFromGivenClass(var0, StandardNames.FqNames.any);
   }

   public static boolean isArray(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(88);
      }

      return isConstructedFromGivenClass(var0, StandardNames.FqNames.array);
   }

   public static boolean isArrayOrPrimitiveArray(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(89);
      }

      boolean var1;
      if (!classFqNameEquals(var0, StandardNames.FqNames.array) && getPrimitiveArrayType(var0) == null) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isBuiltIn(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(9);
      }

      boolean var1 = false;
      if (DescriptorUtils.getParentOfType(var0, BuiltInsPackageFragment.class, false) != null) {
         var1 = true;
      }

      return var1;
   }

   private static boolean isConstructedFromGivenClass(KotlinType var0, FqNameUnsafe var1) {
      if (var0 == null) {
         $$$reportNull$$$0(97);
      }

      if (var1 == null) {
         $$$reportNull$$$0(98);
      }

      return isTypeConstructorForGivenClass(var0.getConstructor(), var1);
   }

   private static boolean isConstructedFromGivenClassAndNotNullable(KotlinType var0, FqNameUnsafe var1) {
      if (var0 == null) {
         $$$reportNull$$$0(134);
      }

      if (var1 == null) {
         $$$reportNull$$$0(135);
      }

      boolean var2;
      if (isConstructedFromGivenClass(var0, var1) && !var0.isMarkedNullable()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean isDefaultBound(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(141);
      }

      return isNullableAny(var0);
   }

   public static boolean isDeprecated(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(159);
      }

      boolean var1 = var0.getOriginal().getAnnotations().hasAnnotation(StandardNames.FqNames.deprecated);
      boolean var2 = true;
      if (var1) {
         return true;
      } else if (!(var0 instanceof PropertyDescriptor)) {
         return false;
      } else {
         PropertyDescriptor var4 = (PropertyDescriptor)var0;
         boolean var3 = var4.isVar();
         PropertyGetterDescriptor var5 = var4.getGetter();
         PropertySetterDescriptor var7 = var4.getSetter();
         if (var5 != null && isDeprecated(var5)) {
            if (!var3) {
               return var2;
            }

            if (var7 != null && isDeprecated(var7)) {
               return var2;
            }
         }

         return false;
      }
   }

   public static boolean isKClass(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(156);
      }

      return classFqNameEquals(var0, StandardNames.FqNames.kClass);
   }

   private static boolean isNotNullConstructedFromGivenClass(KotlinType var0, FqNameUnsafe var1) {
      if (var0 == null) {
         $$$reportNull$$$0(105);
      }

      if (var1 == null) {
         $$$reportNull$$$0(106);
      }

      boolean var2;
      if (!var0.isMarkedNullable() && isConstructedFromGivenClass(var0, var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean isNothing(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(136);
      }

      boolean var1;
      if (isNothingOrNullableNothing(var0) && !TypeUtils.isNullableType(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isNothingOrNullableNothing(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(138);
      }

      return isConstructedFromGivenClass(var0, StandardNames.FqNames.nothing);
   }

   public static boolean isNullableAny(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(140);
      }

      boolean var1;
      if (isAnyOrNullableAny(var0) && var0.isMarkedNullable()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isPrimitiveArray(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(91);
      }

      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      boolean var1;
      if (var2 != null && getPrimitiveArrayType(var2) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isPrimitiveClass(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(96);
      }

      boolean var1;
      if (getPrimitiveType(var0) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isPrimitiveType(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(94);
      }

      boolean var1;
      if (!var0.isMarkedNullable() && isPrimitiveTypeOrNullablePrimitiveType(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isPrimitiveTypeOrNullablePrimitiveType(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(95);
      }

      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      boolean var1;
      if (var2 instanceof ClassDescriptor && isPrimitiveClass((ClassDescriptor)var2)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isSpecialClassWithNoSupertypes(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(107);
      }

      boolean var1;
      if (!classFqNameEquals(var0, StandardNames.FqNames.any) && !classFqNameEquals(var0, StandardNames.FqNames.nothing)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isString(KotlinType var0) {
      boolean var1;
      if (var0 != null && isNotNullConstructedFromGivenClass(var0, StandardNames.FqNames.string)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isTypeConstructorForGivenClass(TypeConstructor var0, FqNameUnsafe var1) {
      if (var0 == null) {
         $$$reportNull$$$0(101);
      }

      if (var1 == null) {
         $$$reportNull$$$0(102);
      }

      ClassifierDescriptor var3 = var0.getDeclarationDescriptor();
      boolean var2;
      if (var3 instanceof ClassDescriptor && classFqNameEquals(var3, var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean isUByteArray(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(128);
      }

      return isConstructedFromGivenClassAndNotNullable(var0, StandardNames.FqNames.uByteArrayFqName.toUnsafe());
   }

   public static boolean isUIntArray(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(130);
      }

      return isConstructedFromGivenClassAndNotNullable(var0, StandardNames.FqNames.uIntArrayFqName.toUnsafe());
   }

   public static boolean isULongArray(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(131);
      }

      return isConstructedFromGivenClassAndNotNullable(var0, StandardNames.FqNames.uLongArrayFqName.toUnsafe());
   }

   public static boolean isUShortArray(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(129);
      }

      return isConstructedFromGivenClassAndNotNullable(var0, StandardNames.FqNames.uShortArrayFqName.toUnsafe());
   }

   public static boolean isUnderKotlinPackage(DeclarationDescriptor var0) {
      DeclarationDescriptor var1 = var0;
      if (var0 == null) {
         $$$reportNull$$$0(10);
         var1 = var0;
      }

      while (var1 != null) {
         if (var1 instanceof PackageFragmentDescriptor) {
            return ((PackageFragmentDescriptor)var1).getFqName().startsWith(StandardNames.BUILT_INS_PACKAGE_NAME);
         }

         var1 = var1.getContainingDeclaration();
      }

      return false;
   }

   public static boolean isUnit(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(142);
      }

      return isNotNullConstructedFromGivenClass(var0, StandardNames.FqNames.unit);
   }

   public static boolean isUnsignedArrayType(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(132);
      }

      boolean var1;
      if (!isUByteArray(var0) && !isUShortArray(var0) && !isUIntArray(var0) && !isULongArray(var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   protected void createBuiltInsModule(boolean var1) {
      ModuleDescriptorImpl var2 = new ModuleDescriptorImpl(BUILTINS_MODULE_NAME, this.storageManager, this, null);
      this.builtInsModule = var2;
      var2.initialize(
         BuiltInsLoader.Companion
            .getInstance()
            .createPackageFragmentProvider(
               this.storageManager,
               this.builtInsModule,
               this.getClassDescriptorFactories(),
               this.getPlatformDependentDeclarationFilter(),
               this.getAdditionalClassPartsProvider(),
               var1
            )
      );
      var2 = this.builtInsModule;
      var2.setDependencies(var2);
   }

   protected AdditionalClassPartsProvider getAdditionalClassPartsProvider() {
      AdditionalClassPartsProvider.None var1 = AdditionalClassPartsProvider.None.INSTANCE;
      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      return var1;
   }

   public ClassDescriptor getAny() {
      return this.getBuiltInClassByName("Any");
   }

   public SimpleType getAnyType() {
      SimpleType var1 = this.getAny().getDefaultType();
      if (var1 == null) {
         $$$reportNull$$$0(50);
      }

      return var1;
   }

   public ClassDescriptor getArray() {
      return this.getBuiltInClassByName("Array");
   }

   public KotlinType getArrayElementType(KotlinType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(67);
      }

      if (isArray(var1)) {
         if (var1.getArguments().size() == 1) {
            var1 = var1.getArguments().get(0).getType();
            if (var1 == null) {
               $$$reportNull$$$0(68);
            }

            return var1;
         } else {
            throw new IllegalStateException();
         }
      } else {
         KotlinType var2 = TypeUtils.makeNotNullable(var1);
         KotlinType var3 = this.primitives.invoke().kotlinArrayTypeToPrimitiveKotlinType.get(var2);
         if (var3 != null) {
            if (var3 == null) {
               $$$reportNull$$$0(69);
            }

            return var3;
         } else {
            ModuleDescriptor var7 = DescriptorUtils.getContainingModuleOrNull(var2);
            if (var7 != null) {
               var2 = getElementTypeForUnsignedArray(var2, var7);
               if (var2 != null) {
                  if (var2 == null) {
                     $$$reportNull$$$0(70);
                  }

                  return var2;
               }
            }

            StringBuilder var6 = new StringBuilder();
            var6.append("not array: ");
            var6.append(var1);
            throw new IllegalStateException(var6.toString());
         }
      }
   }

   public SimpleType getArrayType(Variance var1, KotlinType var2) {
      if (var1 == null) {
         $$$reportNull$$$0(82);
      }

      if (var2 == null) {
         $$$reportNull$$$0(83);
      }

      SimpleType var3 = this.getArrayType(var1, var2, Annotations.Companion.getEMPTY());
      if (var3 == null) {
         $$$reportNull$$$0(84);
      }

      return var3;
   }

   public SimpleType getArrayType(Variance var1, KotlinType var2, Annotations var3) {
      if (var1 == null) {
         $$$reportNull$$$0(78);
      }

      if (var2 == null) {
         $$$reportNull$$$0(79);
      }

      if (var3 == null) {
         $$$reportNull$$$0(80);
      }

      List var4 = Collections.singletonList(new TypeProjectionImpl(var1, var2));
      SimpleType var5 = KotlinTypeFactory.simpleNotNullType(var3, this.getArray(), var4);
      if (var5 == null) {
         $$$reportNull$$$0(81);
      }

      return var5;
   }

   public SimpleType getBooleanType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.BOOLEAN);
      if (var1 == null) {
         $$$reportNull$$$0(63);
      }

      return var1;
   }

   public ClassDescriptor getBuiltInClassByFqName(FqName var1) {
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      ClassDescriptor var2 = DescriptorUtilKt.resolveClassByFqName(this.getBuiltInsModule(), var1, NoLookupLocation.FROM_BUILTINS);
      if (var2 == null) {
         $$$reportNull$$$0(13);
      }

      return var2;
   }

   public ModuleDescriptorImpl getBuiltInsModule() {
      if (this.builtInsModule == null) {
         this.builtInsModule = this.postponedBuiltInsModule.invoke();
      }

      ModuleDescriptorImpl var1 = this.builtInsModule;
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   public MemberScope getBuiltInsPackageScope() {
      MemberScope var1 = this.getBuiltInsModule().getPackage(StandardNames.BUILT_INS_PACKAGE_FQ_NAME).getMemberScope();
      if (var1 == null) {
         $$$reportNull$$$0(11);
      }

      return var1;
   }

   public SimpleType getByteType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.BYTE);
      if (var1 == null) {
         $$$reportNull$$$0(56);
      }

      return var1;
   }

   public SimpleType getCharType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.CHAR);
      if (var1 == null) {
         $$$reportNull$$$0(62);
      }

      return var1;
   }

   protected Iterable<ClassDescriptorFactory> getClassDescriptorFactories() {
      List var1 = Collections.singletonList(new BuiltInFictitiousFunctionClassFactory(this.storageManager, this.getBuiltInsModule()));
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   public ClassDescriptor getCollection() {
      ClassDescriptor var1 = this.getBuiltInClassByFqName(StandardNames.FqNames.collection);
      if (var1 == null) {
         $$$reportNull$$$0(34);
      }

      return var1;
   }

   public ClassDescriptor getComparable() {
      return this.getBuiltInClassByName("Comparable");
   }

   public SimpleType getDefaultBound() {
      SimpleType var1 = this.getNullableAnyType();
      if (var1 == null) {
         $$$reportNull$$$0(52);
      }

      return var1;
   }

   public SimpleType getDoubleType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.DOUBLE);
      if (var1 == null) {
         $$$reportNull$$$0(61);
      }

      return var1;
   }

   public SimpleType getFloatType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.FLOAT);
      if (var1 == null) {
         $$$reportNull$$$0(60);
      }

      return var1;
   }

   public ClassDescriptor getFunction(int var1) {
      return this.getBuiltInClassByName(StandardNames.getFunctionName(var1));
   }

   public SimpleType getIntType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.INT);
      if (var1 == null) {
         $$$reportNull$$$0(58);
      }

      return var1;
   }

   public ClassDescriptor getKClass() {
      ClassDescriptor var1 = this.getBuiltInClassByFqName(StandardNames.FqNames.kClass.toSafe());
      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      return var1;
   }

   public SimpleType getLongType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.LONG);
      if (var1 == null) {
         $$$reportNull$$$0(59);
      }

      return var1;
   }

   public ClassDescriptor getNothing() {
      return this.getBuiltInClassByName("Nothing");
   }

   public SimpleType getNothingType() {
      SimpleType var1 = this.getNothing().getDefaultType();
      if (var1 == null) {
         $$$reportNull$$$0(48);
      }

      return var1;
   }

   public SimpleType getNullableAnyType() {
      SimpleType var1 = this.getAnyType().makeNullableAsSpecified(true);
      if (var1 == null) {
         $$$reportNull$$$0(51);
      }

      return var1;
   }

   public SimpleType getNullableNothingType() {
      SimpleType var1 = this.getNothingType().makeNullableAsSpecified(true);
      if (var1 == null) {
         $$$reportNull$$$0(49);
      }

      return var1;
   }

   public ClassDescriptor getNumber() {
      return this.getBuiltInClassByName("Number");
   }

   public SimpleType getNumberType() {
      SimpleType var1 = this.getNumber().getDefaultType();
      if (var1 == null) {
         $$$reportNull$$$0(55);
      }

      return var1;
   }

   protected PlatformDependentDeclarationFilter getPlatformDependentDeclarationFilter() {
      PlatformDependentDeclarationFilter.NoPlatformDependent var1 = PlatformDependentDeclarationFilter.NoPlatformDependent.INSTANCE;
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   public SimpleType getPrimitiveArrayKotlinType(PrimitiveType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(73);
      }

      SimpleType var2 = this.primitives.invoke().primitiveTypeToArrayKotlinType.get(var1);
      if (var2 == null) {
         $$$reportNull$$$0(74);
      }

      return var2;
   }

   public SimpleType getPrimitiveKotlinType(PrimitiveType var1) {
      if (var1 == null) {
         $$$reportNull$$$0(53);
      }

      SimpleType var2 = this.getPrimitiveClassDescriptor(var1).getDefaultType();
      if (var2 == null) {
         $$$reportNull$$$0(54);
      }

      return var2;
   }

   public SimpleType getShortType() {
      SimpleType var1 = this.getPrimitiveKotlinType(PrimitiveType.SHORT);
      if (var1 == null) {
         $$$reportNull$$$0(57);
      }

      return var1;
   }

   protected StorageManager getStorageManager() {
      StorageManager var1 = this.storageManager;
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   public ClassDescriptor getString() {
      return this.getBuiltInClassByName("String");
   }

   public SimpleType getStringType() {
      SimpleType var1 = this.getString().getDefaultType();
      if (var1 == null) {
         $$$reportNull$$$0(65);
      }

      return var1;
   }

   public ClassDescriptor getSuspendFunction(int var1) {
      ClassDescriptor var2 = this.getBuiltInClassByFqName(
         StandardNames.COROUTINES_PACKAGE_FQ_NAME_RELEASE.child(Name.identifier(StandardNames.getSuspendFunctionName(var1)))
      );
      if (var2 == null) {
         $$$reportNull$$$0(18);
      }

      return var2;
   }

   public ClassDescriptor getUnit() {
      return this.getBuiltInClassByName("Unit");
   }

   public SimpleType getUnitType() {
      SimpleType var1 = this.getUnit().getDefaultType();
      if (var1 == null) {
         $$$reportNull$$$0(64);
      }

      return var1;
   }

   public void setBuiltInsModule(ModuleDescriptorImpl var1) {
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      this.storageManager.compute(new Function0<Void>(this, var1) {
         final KotlinBuiltIns this$0;
         final ModuleDescriptorImpl val$module;

         {
            this.this$0 = var1;
            this.val$module = var2;
         }

         public Void invoke() {
            if (this.this$0.builtInsModule == null) {
               this.this$0.builtInsModule = this.val$module;
               return null;
            } else {
               StringBuilder var1 = new StringBuilder();
               var1.append("Built-ins module is already set: ");
               var1.append(this.this$0.builtInsModule);
               var1.append(" (attempting to reset to ");
               var1.append(this.val$module);
               var1.append(")");
               throw new AssertionError(var1.toString());
            }
         }
      });
   }

   private static class Primitives {
      public final Map<SimpleType, SimpleType> kotlinArrayTypeToPrimitiveKotlinType;
      public final Map<KotlinType, SimpleType> primitiveKotlinTypeToKotlinArrayType;
      public final Map<PrimitiveType, SimpleType> primitiveTypeToArrayKotlinType;

      private Primitives(Map<PrimitiveType, SimpleType> var1, Map<KotlinType, SimpleType> var2, Map<SimpleType, SimpleType> var3) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         if (var3 == null) {
            $$$reportNull$$$0(2);
         }

         super();
         this.primitiveTypeToArrayKotlinType = var1;
         this.primitiveKotlinTypeToKotlinArrayType = var2;
         this.kotlinArrayTypeToPrimitiveKotlinType = var3;
      }
   }
}
