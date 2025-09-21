package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.HashMap;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DelegatedDescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.java.JavaVisibilities;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;

public class JavaDescriptorVisibilities {
   public static final DescriptorVisibility PACKAGE_VISIBILITY;
   public static final DescriptorVisibility PROTECTED_AND_PACKAGE;
   public static final DescriptorVisibility PROTECTED_STATIC_VISIBILITY;
   private static final Map<Visibility, DescriptorVisibility> visibilitiesMapping = new HashMap<>();

   static {
      DelegatedDescriptorVisibility var1 = new DelegatedDescriptorVisibility(JavaVisibilities.PackageVisibility.INSTANCE) {
         @Override
         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            return JavaDescriptorVisibilities.areInSamePackage(var2, var3);
         }
      };
      PACKAGE_VISIBILITY = var1;
      DelegatedDescriptorVisibility var2 = new DelegatedDescriptorVisibility(JavaVisibilities.ProtectedStaticVisibility.INSTANCE) {
         @Override
         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            return JavaDescriptorVisibilities.isVisibleForProtectedAndPackage(var1, var2, var3);
         }
      };
      PROTECTED_STATIC_VISIBILITY = var2;
      DelegatedDescriptorVisibility var0 = new DelegatedDescriptorVisibility(JavaVisibilities.ProtectedAndPackage.INSTANCE) {
         @Override
         public boolean isVisible(ReceiverValue var1, DeclarationDescriptorWithVisibility var2, DeclarationDescriptor var3) {
            if (var2 == null) {
               $$$reportNull$$$0(0);
            }

            if (var3 == null) {
               $$$reportNull$$$0(1);
            }

            return JavaDescriptorVisibilities.isVisibleForProtectedAndPackage(var1, var2, var3);
         }
      };
      PROTECTED_AND_PACKAGE = var0;
      recordVisibilityMapping(var1);
      recordVisibilityMapping(var2);
      recordVisibilityMapping(var0);
   }

   private static boolean areInSamePackage(DeclarationDescriptor var0, DeclarationDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      boolean var3 = false;
      PackageFragmentDescriptor var4 = DescriptorUtils.getParentOfType(var0, PackageFragmentDescriptor.class, false);
      PackageFragmentDescriptor var5 = DescriptorUtils.getParentOfType(var1, PackageFragmentDescriptor.class, false);
      boolean var2 = var3;
      if (var5 != null) {
         var2 = var3;
         if (var4 != null) {
            var2 = var3;
            if (var4.getFqName().equals(var5.getFqName())) {
               var2 = true;
            }
         }
      }

      return var2;
   }

   private static boolean isVisibleForProtectedAndPackage(ReceiverValue var0, DeclarationDescriptorWithVisibility var1, DeclarationDescriptor var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      return areInSamePackage(DescriptorUtils.unwrapFakeOverrideToAnyDeclaration(var1), var2)
         ? true
         : DescriptorVisibilities.PROTECTED.isVisible(var0, var1, var2);
   }

   private static void recordVisibilityMapping(DescriptorVisibility var0) {
      visibilitiesMapping.put(var0.getDelegate(), var0);
   }

   public static DescriptorVisibility toDescriptorVisibility(Visibility var0) {
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      DescriptorVisibility var1 = visibilitiesMapping.get(var0);
      if (var1 == null) {
         DescriptorVisibility var2 = DescriptorVisibilities.toDescriptorVisibility(var0);
         if (var2 == null) {
            $$$reportNull$$$0(5);
         }

         return var2;
      } else {
         if (var1 == null) {
            $$$reportNull$$$0(6);
         }

         return var1;
      }
   }
}
