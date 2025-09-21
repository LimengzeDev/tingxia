package kotlin.reflect.jvm.internal.impl.resolve.scopes;

public abstract class DescriptorKindExclude {
   public abstract int getFullyExcludedDescriptorKinds();

   @Override
   public String toString() {
      return this.getClass().getSimpleName();
   }

   public static final class NonExtensions extends DescriptorKindExclude {
      public static final DescriptorKindExclude.NonExtensions INSTANCE = new DescriptorKindExclude.NonExtensions();
      private static final int fullyExcludedDescriptorKinds = DescriptorKindFilter.Companion.getALL_KINDS_MASK()
         & ~(DescriptorKindFilter.Companion.getFUNCTIONS_MASK() | DescriptorKindFilter.Companion.getVARIABLES_MASK());

      private NonExtensions() {
      }

      @Override
      public int getFullyExcludedDescriptorKinds() {
         return fullyExcludedDescriptorKinds;
      }
   }

   public static final class TopLevelPackages extends DescriptorKindExclude {
      public static final DescriptorKindExclude.TopLevelPackages INSTANCE = new DescriptorKindExclude.TopLevelPackages();

      private TopLevelPackages() {
      }

      @Override
      public int getFullyExcludedDescriptorKinds() {
         return 0;
      }
   }
}
