package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

public interface PackageViewDescriptor extends DeclarationDescriptor {
   FqName getFqName();

   List<PackageFragmentDescriptor> getFragments();

   MemberScope getMemberScope();

   ModuleDescriptor getModule();

   boolean isEmpty();

   public static final class DefaultImpls {
      public static boolean isEmpty(PackageViewDescriptor var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         return var0.getFragments().isEmpty();
      }
   }
}
