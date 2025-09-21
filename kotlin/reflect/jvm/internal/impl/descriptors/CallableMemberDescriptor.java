package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;

public interface CallableMemberDescriptor extends CallableDescriptor, MemberDescriptor {
   CallableMemberDescriptor copy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5);

   CallableMemberDescriptor.Kind getKind();

   CallableMemberDescriptor getOriginal();

   @Override
   Collection<? extends CallableMemberDescriptor> getOverriddenDescriptors();

   void setOverriddenDescriptors(Collection<? extends CallableMemberDescriptor> var1);

   public static enum Kind {
      DECLARATION,
      DELEGATION,
      FAKE_OVERRIDE,
      SYNTHESIZED;
      private static final CallableMemberDescriptor.Kind[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         CallableMemberDescriptor.Kind var0 = new CallableMemberDescriptor.Kind();
         DECLARATION = var0;
         CallableMemberDescriptor.Kind var2 = new CallableMemberDescriptor.Kind();
         FAKE_OVERRIDE = var2;
         CallableMemberDescriptor.Kind var1 = new CallableMemberDescriptor.Kind();
         DELEGATION = var1;
         CallableMemberDescriptor.Kind var3 = new CallableMemberDescriptor.Kind();
         SYNTHESIZED = var3;
         $VALUES = new CallableMemberDescriptor.Kind[]{var0, var2, var1, var3};
      }

      public boolean isReal() {
         boolean var1;
         if (this != FAKE_OVERRIDE) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }
}
