package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

final class CapturedTypeParameterDescriptor implements TypeParameterDescriptor {
   private final DeclarationDescriptor declarationDescriptor;
   private final int declaredTypeParametersCount;
   private final TypeParameterDescriptor originalDescriptor;

   public CapturedTypeParameterDescriptor(TypeParameterDescriptor var1, DeclarationDescriptor var2, int var3) {
      Intrinsics.checkNotNullParameter(var1, "originalDescriptor");
      Intrinsics.checkNotNullParameter(var2, "declarationDescriptor");
      super();
      this.originalDescriptor = var1;
      this.declarationDescriptor = var2;
      this.declaredTypeParametersCount = var3;
   }

   @Override
   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return this.originalDescriptor.accept(var1, var2);
   }

   @Override
   public Annotations getAnnotations() {
      return this.originalDescriptor.getAnnotations();
   }

   @Override
   public DeclarationDescriptor getContainingDeclaration() {
      return this.declarationDescriptor;
   }

   @Override
   public SimpleType getDefaultType() {
      return this.originalDescriptor.getDefaultType();
   }

   @Override
   public int getIndex() {
      return this.declaredTypeParametersCount + this.originalDescriptor.getIndex();
   }

   @Override
   public Name getName() {
      return this.originalDescriptor.getName();
   }

   @Override
   public TypeParameterDescriptor getOriginal() {
      TypeParameterDescriptor var1 = this.originalDescriptor.getOriginal();
      Intrinsics.checkNotNullExpressionValue(var1, "originalDescriptor.original");
      return var1;
   }

   @Override
   public SourceElement getSource() {
      return this.originalDescriptor.getSource();
   }

   @Override
   public StorageManager getStorageManager() {
      return this.originalDescriptor.getStorageManager();
   }

   @Override
   public TypeConstructor getTypeConstructor() {
      return this.originalDescriptor.getTypeConstructor();
   }

   @Override
   public List<KotlinType> getUpperBounds() {
      return this.originalDescriptor.getUpperBounds();
   }

   @Override
   public Variance getVariance() {
      return this.originalDescriptor.getVariance();
   }

   @Override
   public boolean isCapturedFromOuterDeclaration() {
      return true;
   }

   @Override
   public boolean isReified() {
      return this.originalDescriptor.isReified();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.originalDescriptor);
      var1.append("[inner-copy]");
      return var1.toString();
   }
}
