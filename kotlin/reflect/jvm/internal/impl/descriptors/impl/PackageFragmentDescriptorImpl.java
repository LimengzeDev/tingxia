package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public abstract class PackageFragmentDescriptorImpl extends DeclarationDescriptorNonRootImpl implements PackageFragmentDescriptor {
   private final FqName fqName;

   public PackageFragmentDescriptorImpl(ModuleDescriptor var1, FqName var2) {
      Intrinsics.checkNotNullParameter(var1, "module");
      Intrinsics.checkNotNullParameter(var2, "fqName");
      super(var1, Annotations.Companion.getEMPTY(), var2.shortNameOrSpecial(), SourceElement.NO_SOURCE);
      this.fqName = var2;
   }

   @Override
   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      Intrinsics.checkNotNullParameter(var1, "visitor");
      return (R)var1.visitPackageFragmentDescriptor(this, var2);
   }

   @Override
   public ModuleDescriptor getContainingDeclaration() {
      return (ModuleDescriptor)super.getContainingDeclaration();
   }

   @Override
   public final FqName getFqName() {
      return this.fqName;
   }

   @Override
   public SourceElement getSource() {
      SourceElement var1 = SourceElement.NO_SOURCE;
      Intrinsics.checkNotNullExpressionValue(var1, "NO_SOURCE");
      return var1;
   }

   @Override
   public String toString() {
      return Intrinsics.stringPlus("package ", this.fqName);
   }
}
