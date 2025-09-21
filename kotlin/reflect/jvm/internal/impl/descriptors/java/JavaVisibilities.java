package kotlin.reflect.jvm.internal.impl.descriptors.java;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;

public final class JavaVisibilities {
   public static final JavaVisibilities INSTANCE = new JavaVisibilities();

   private JavaVisibilities() {
   }

   public static final class PackageVisibility extends Visibility {
      public static final JavaVisibilities.PackageVisibility INSTANCE = new JavaVisibilities.PackageVisibility();

      private PackageVisibility() {
         super("package", false);
      }

      @Override
      public Integer compareTo(Visibility var1) {
         Intrinsics.checkNotNullParameter(var1, "visibility");
         if (this == var1) {
            return 0;
         } else {
            return Visibilities.INSTANCE.isPrivate(var1) ? 1 : -1;
         }
      }

      @Override
      public String getInternalDisplayName() {
         return "public/*package*/";
      }

      @Override
      public Visibility normalize() {
         return Visibilities.Protected.INSTANCE;
      }
   }

   public static final class ProtectedAndPackage extends Visibility {
      public static final JavaVisibilities.ProtectedAndPackage INSTANCE = new JavaVisibilities.ProtectedAndPackage();

      private ProtectedAndPackage() {
         super("protected_and_package", true);
      }

      @Override
      public Integer compareTo(Visibility var1) {
         Intrinsics.checkNotNullParameter(var1, "visibility");
         if (Intrinsics.areEqual(this, var1)) {
            return 0;
         } else if (var1 == Visibilities.Internal.INSTANCE) {
            return null;
         } else {
            byte var2;
            if (Visibilities.INSTANCE.isPrivate(var1)) {
               var2 = 1;
            } else {
               var2 = -1;
            }

            return Integer.valueOf(var2);
         }
      }

      @Override
      public String getInternalDisplayName() {
         return "protected/*protected and package*/";
      }

      @Override
      public Visibility normalize() {
         return Visibilities.Protected.INSTANCE;
      }
   }

   public static final class ProtectedStaticVisibility extends Visibility {
      public static final JavaVisibilities.ProtectedStaticVisibility INSTANCE = new JavaVisibilities.ProtectedStaticVisibility();

      private ProtectedStaticVisibility() {
         super("protected_static", true);
      }

      @Override
      public String getInternalDisplayName() {
         return "protected/*protected static*/";
      }

      @Override
      public Visibility normalize() {
         return Visibilities.Protected.INSTANCE;
      }
   }
}
