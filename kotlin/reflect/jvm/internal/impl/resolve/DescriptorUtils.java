package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceFile;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;

public class DescriptorUtils {
   static final boolean $assertionsDisabled = false;
   public static final FqName JVM_NAME = new FqName("kotlin.jvm.JvmName");

   private DescriptorUtils() {
   }

   public static boolean areInSameModule(DeclarationDescriptor var0, DeclarationDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(14);
      }

      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

      return getContainingModule(var0).equals(getContainingModule(var1));
   }

   private static <D extends CallableDescriptor> void collectAllOverriddenDescriptors(D var0, Set<D> var1) {
      if (var0 == null) {
         $$$reportNull$$$0(68);
      }

      if (var1 == null) {
         $$$reportNull$$$0(69);
      }

      if (!var1.contains(var0)) {
         Iterator var2 = var0.getOriginal().getOverriddenDescriptors().iterator();

         while (var2.hasNext()) {
            var0 = ((CallableDescriptor)var2.next()).getOriginal();
            collectAllOverriddenDescriptors(var0, var1);
            var1.add(var0);
         }
      }
   }

   public static <D extends CallableDescriptor> Set<D> getAllOverriddenDescriptors(D var0) {
      if (var0 == null) {
         $$$reportNull$$$0(66);
      }

      LinkedHashSet var1 = new LinkedHashSet();
      collectAllOverriddenDescriptors(var0.getOriginal(), var1);
      return var1;
   }

   public static ClassDescriptor getClassDescriptorForType(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(43);
      }

      return getClassDescriptorForTypeConstructor(var0.getConstructor());
   }

   public static ClassDescriptor getClassDescriptorForTypeConstructor(TypeConstructor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(44);
      }

      ClassDescriptor var1 = (ClassDescriptor)var0.getDeclarationDescriptor();
      if (var1 == null) {
         $$$reportNull$$$0(45);
      }

      return var1;
   }

   public static ModuleDescriptor getContainingModule(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(19);
      }

      ModuleDescriptor var1 = getContainingModuleOrNull(var0);
      if (var1 == null) {
         $$$reportNull$$$0(20);
      }

      return var1;
   }

   public static ModuleDescriptor getContainingModuleOrNull(DeclarationDescriptor var0) {
      DeclarationDescriptor var1 = var0;
      if (var0 == null) {
         $$$reportNull$$$0(21);
         var1 = var0;
      }

      while (var1 != null) {
         if (var1 instanceof ModuleDescriptor) {
            return (ModuleDescriptor)var1;
         }

         if (var1 instanceof PackageViewDescriptor) {
            return ((PackageViewDescriptor)var1).getModule();
         }

         var1 = var1.getContainingDeclaration();
      }

      return null;
   }

   public static ModuleDescriptor getContainingModuleOrNull(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(18);
      }

      ClassifierDescriptor var1 = var0.getConstructor().getDeclarationDescriptor();
      return var1 == null ? null : getContainingModuleOrNull(var1);
   }

   public static SourceFile getContainingSourceFile(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(77);
      }

      Object var1 = var0;
      if (var0 instanceof PropertySetterDescriptor) {
         var1 = ((PropertySetterDescriptor)var0).getCorrespondingProperty();
      }

      if (var1 instanceof DeclarationDescriptorWithSource) {
         SourceFile var3 = ((DeclarationDescriptorWithSource)var1).getSource().getContainingFile();
         if (var3 == null) {
            $$$reportNull$$$0(78);
         }

         return var3;
      } else {
         SourceFile var2 = SourceFile.NO_SOURCE_FILE;
         if (var2 == null) {
            $$$reportNull$$$0(79);
         }

         return var2;
      }
   }

   public static DescriptorVisibility getDefaultConstructorVisibility(ClassDescriptor var0, boolean var1) {
      if (var0 == null) {
         $$$reportNull$$$0(46);
      }

      ClassKind var2 = var0.getKind();
      if (var2 == ClassKind.ENUM_CLASS || var2.isSingleton()) {
         DescriptorVisibility var7 = DescriptorVisibilities.PRIVATE;
         if (var7 == null) {
            $$$reportNull$$$0(47);
         }

         return var7;
      } else if (isSealedClass(var0)) {
         if (var1) {
            DescriptorVisibility var6 = DescriptorVisibilities.PROTECTED;
            if (var6 == null) {
               $$$reportNull$$$0(48);
            }

            return var6;
         } else {
            DescriptorVisibility var5 = DescriptorVisibilities.PRIVATE;
            if (var5 == null) {
               $$$reportNull$$$0(49);
            }

            return var5;
         }
      } else if (isAnonymousObject(var0)) {
         DescriptorVisibility var4 = DescriptorVisibilities.DEFAULT_VISIBILITY;
         if (var4 == null) {
            $$$reportNull$$$0(50);
         }

         return var4;
      } else {
         DescriptorVisibility var3 = DescriptorVisibilities.PUBLIC;
         if (var3 == null) {
            $$$reportNull$$$0(51);
         }

         return var3;
      }
   }

   public static ReceiverParameterDescriptor getDispatchReceiverParameterIfNeeded(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      return var0 instanceof ClassDescriptor ? ((ClassDescriptor)var0).getThisAsReceiverParameter() : null;
   }

   public static FqNameUnsafe getFqName(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      FqName var1 = getFqNameSafeIfPossible(var0);
      FqNameUnsafe var2;
      if (var1 != null) {
         var2 = var1.toUnsafe();
      } else {
         var2 = getFqNameUnsafe(var0);
      }

      return var2;
   }

   public static FqName getFqNameSafe(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      FqName var1 = getFqNameSafeIfPossible(var0);
      FqName var2;
      if (var1 != null) {
         var2 = var1;
      } else {
         var2 = getFqNameUnsafe(var0).toSafe();
      }

      if (var2 == null) {
         $$$reportNull$$$0(4);
      }

      return var2;
   }

   private static FqName getFqNameSafeIfPossible(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(5);
      }

      if (var0 instanceof ModuleDescriptor || ErrorUtils.isError(var0)) {
         return FqName.ROOT;
      } else if (var0 instanceof PackageViewDescriptor) {
         return ((PackageViewDescriptor)var0).getFqName();
      } else {
         return var0 instanceof PackageFragmentDescriptor ? ((PackageFragmentDescriptor)var0).getFqName() : null;
      }
   }

   private static FqNameUnsafe getFqNameUnsafe(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(6);
      }

      FqNameUnsafe var1 = getFqName(var0.getContainingDeclaration()).child(var0.getName());
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   public static <D extends DeclarationDescriptor> D getParentOfType(DeclarationDescriptor var0, Class<D> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      return getParentOfType(var0, var1, true);
   }

   public static <D extends DeclarationDescriptor> D getParentOfType(DeclarationDescriptor var0, Class<D> var1, boolean var2) {
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      if (var0 == null) {
         return null;
      } else {
         DeclarationDescriptor var3 = var0;
         if (var2) {
            var3 = var0.getContainingDeclaration();
         }

         while (var3 != null) {
            if (var1.isInstance(var3)) {
               return (D)var3;
            }

            var3 = var3.getContainingDeclaration();
         }

         return null;
      }
   }

   public static ClassDescriptor getSuperClassDescriptor(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(42);
      }

      Iterator var2 = var0.getTypeConstructor().getSupertypes().iterator();

      while (var2.hasNext()) {
         ClassDescriptor var1 = getClassDescriptorForType((KotlinType)var2.next());
         if (var1.getKind() != ClassKind.INTERFACE) {
            return var1;
         }
      }

      return null;
   }

   public static boolean isAnnotationClass(DeclarationDescriptor var0) {
      return isKindOf(var0, ClassKind.ANNOTATION_CLASS);
   }

   public static boolean isAnonymousObject(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(32);
      }

      boolean var1;
      if (isClass(var0) && var0.getName().equals(SpecialNames.NO_NAME_PROVIDED)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isClass(DeclarationDescriptor var0) {
      return isKindOf(var0, ClassKind.CLASS);
   }

   public static boolean isClassOrEnumClass(DeclarationDescriptor var0) {
      boolean var1;
      if (!isClass(var0) && !isEnumClass(var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isCompanionObject(DeclarationDescriptor var0) {
      boolean var1;
      if (isKindOf(var0, ClassKind.OBJECT) && ((ClassDescriptor)var0).isCompanionObject()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isDescriptorWithLocalVisibility(DeclarationDescriptor var0) {
      boolean var1;
      if (var0 instanceof DeclarationDescriptorWithVisibility && ((DeclarationDescriptorWithVisibility)var0).getVisibility() == DescriptorVisibilities.LOCAL) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isDirectSubclass(ClassDescriptor var0, ClassDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(24);
      }

      if (var1 == null) {
         $$$reportNull$$$0(25);
      }

      Iterator var2 = var0.getTypeConstructor().getSupertypes().iterator();

      while (var2.hasNext()) {
         if (isSameClass((KotlinType)var2.next(), var1.getOriginal())) {
            return true;
         }
      }

      return false;
   }

   public static boolean isEnumClass(DeclarationDescriptor var0) {
      return isKindOf(var0, ClassKind.ENUM_CLASS);
   }

   public static boolean isEnumEntry(DeclarationDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(34);
      }

      return isKindOf(var0, ClassKind.ENUM_ENTRY);
   }

   public static boolean isInterface(DeclarationDescriptor var0) {
      return isKindOf(var0, ClassKind.INTERFACE);
   }

   private static boolean isKindOf(DeclarationDescriptor var0, ClassKind var1) {
      if (var1 == null) {
         $$$reportNull$$$0(35);
      }

      boolean var2;
      if (var0 instanceof ClassDescriptor && ((ClassDescriptor)var0).getKind() == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean isLocal(DeclarationDescriptor var0) {
      DeclarationDescriptor var1 = var0;
      if (var0 == null) {
         $$$reportNull$$$0(1);
         var1 = var0;
      }

      while (var1 != null) {
         if (isAnonymousObject(var1) || isDescriptorWithLocalVisibility(var1)) {
            return true;
         }

         var1 = var1.getContainingDeclaration();
      }

      return false;
   }

   private static boolean isSameClass(KotlinType var0, DeclarationDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(28);
      }

      if (var1 == null) {
         $$$reportNull$$$0(29);
      }

      ClassifierDescriptor var2 = var0.getConstructor().getDeclarationDescriptor();
      if (var2 != null) {
         DeclarationDescriptor var3 = var2.getOriginal();
         if (var3 instanceof ClassifierDescriptor
            && var1 instanceof ClassifierDescriptor
            && ((ClassifierDescriptor)var1).getTypeConstructor().equals(((ClassifierDescriptor)var3).getTypeConstructor())) {
            return true;
         }
      }

      return false;
   }

   public static boolean isSealedClass(DeclarationDescriptor var0) {
      boolean var1;
      if ((isKindOf(var0, ClassKind.CLASS) || isKindOf(var0, ClassKind.INTERFACE)) && ((ClassDescriptor)var0).getModality() == Modality.SEALED) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isSubclass(ClassDescriptor var0, ClassDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(26);
      }

      if (var1 == null) {
         $$$reportNull$$$0(27);
      }

      return isSubtypeOfClass(var0.getDefaultType(), var1.getOriginal());
   }

   public static boolean isSubtypeOfClass(KotlinType var0, DeclarationDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(30);
      }

      if (var1 == null) {
         $$$reportNull$$$0(31);
      }

      if (isSameClass(var0, var1)) {
         return true;
      } else {
         Iterator var2 = var0.getConstructor().getSupertypes().iterator();

         while (var2.hasNext()) {
            if (isSubtypeOfClass((KotlinType)var2.next(), var1)) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean isTopLevelDeclaration(DeclarationDescriptor var0) {
      boolean var1;
      if (var0 != null && var0.getContainingDeclaration() instanceof PackageFragmentDescriptor) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean shouldRecordInitializerForProperty(VariableDescriptor var0, KotlinType var1) {
      if (var0 == null) {
         $$$reportNull$$$0(61);
      }

      if (var1 == null) {
         $$$reportNull$$$0(62);
      }

      boolean var4 = var0.isVar();
      boolean var3 = false;
      boolean var2 = var3;
      if (!var4) {
         if (KotlinTypeKt.isError(var1)) {
            var2 = var3;
         } else {
            if (TypeUtils.acceptsNullable(var1)) {
               return true;
            }

            KotlinBuiltIns var5 = DescriptorUtilsKt.getBuiltIns(var0);
            if (!KotlinBuiltIns.isPrimitiveType(var1)
               && !KotlinTypeChecker.DEFAULT.equalTypes(var5.getStringType(), var1)
               && !KotlinTypeChecker.DEFAULT.equalTypes(var5.getNumber().getDefaultType(), var1)
               && !KotlinTypeChecker.DEFAULT.equalTypes(var5.getAnyType(), var1)) {
               UnsignedTypes var6 = UnsignedTypes.INSTANCE;
               if (!UnsignedTypes.isUnsignedType(var1)) {
                  return var3;
               }
            }

            var2 = true;
         }
      }

      return var2;
   }

   public static <D extends CallableMemberDescriptor> D unwrapFakeOverride(D var0) {
      CallableMemberDescriptor var1 = var0;
      if (var0 == null) {
         $$$reportNull$$$0(57);
         var1 = var0;
      }

      while (var1.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
         Collection var2 = var1.getOverriddenDescriptors();
         if (var2.isEmpty()) {
            StringBuilder var3 = new StringBuilder();
            var3.append("Fake override should have at least one overridden descriptor: ");
            var3.append(var1);
            throw new IllegalStateException(var3.toString());
         }

         var1 = (CallableMemberDescriptor)var2.iterator().next();
      }

      if (var1 == null) {
         $$$reportNull$$$0(58);
      }

      return (D)var1;
   }

   public static <D extends DeclarationDescriptorWithVisibility> D unwrapFakeOverrideToAnyDeclaration(D var0) {
      if (var0 == null) {
         $$$reportNull$$$0(59);
      }

      if (var0 instanceof CallableMemberDescriptor) {
         return unwrapFakeOverride((D)((CallableMemberDescriptor)var0));
      } else {
         if (var0 == null) {
            $$$reportNull$$$0(60);
         }

         return (D)var0;
      }
   }
}
