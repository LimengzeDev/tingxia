package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;

public abstract class AbstractClassTypeConstructor extends AbstractTypeConstructor implements TypeConstructor {
   public AbstractClassTypeConstructor(StorageManager var1) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      super(var1);
   }

   @Override
   protected KotlinType defaultSupertypeIfEmpty() {
      return KotlinBuiltIns.isSpecialClassWithNoSupertypes(this.getDeclarationDescriptor()) ? null : this.getBuiltIns().getAnyType();
   }

   @Override
   protected Collection<KotlinType> getAdditionalNeighboursInSupertypeGraph(boolean var1) {
      DeclarationDescriptor var3 = this.getDeclarationDescriptor().getContainingDeclaration();
      if (!(var3 instanceof ClassDescriptor)) {
         List var4 = Collections.emptyList();
         if (var4 == null) {
            $$$reportNull$$$0(3);
         }

         return var4;
      } else {
         SmartList var2 = new SmartList();
         ClassDescriptor var5 = (ClassDescriptor)var3;
         var2.add(var5.getDefaultType());
         ClassDescriptor var6 = var5.getCompanionObjectDescriptor();
         if (var1 && var6 != null) {
            var2.add(var6.getDefaultType());
         }

         return var2;
      }
   }

   @Override
   public KotlinBuiltIns getBuiltIns() {
      KotlinBuiltIns var1 = DescriptorUtilsKt.getBuiltIns(this.getDeclarationDescriptor());
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      return var1;
   }

   public abstract ClassDescriptor getDeclarationDescriptor();

   @Override
   protected boolean isSameClassifier(ClassifierDescriptor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      boolean var2;
      if (var1 instanceof ClassDescriptor && this.areFqNamesEqual(this.getDeclarationDescriptor(), var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
