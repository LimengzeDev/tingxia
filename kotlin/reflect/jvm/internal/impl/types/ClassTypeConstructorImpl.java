package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public class ClassTypeConstructorImpl extends AbstractClassTypeConstructor implements TypeConstructor {
   private final ClassDescriptor classDescriptor;
   private final List<TypeParameterDescriptor> parameters;
   private final Collection<KotlinType> supertypes;

   public ClassTypeConstructorImpl(ClassDescriptor var1, List<? extends TypeParameterDescriptor> var2, Collection<KotlinType> var3, StorageManager var4) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var4 == null) {
         $$$reportNull$$$0(3);
      }

      super(var4);
      this.classDescriptor = var1;
      this.parameters = Collections.unmodifiableList(new ArrayList<>(var2));
      this.supertypes = Collections.unmodifiableCollection(var3);
   }

   @Override
   protected Collection<KotlinType> computeSupertypes() {
      Collection var1 = this.supertypes;
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   @Override
   public ClassDescriptor getDeclarationDescriptor() {
      ClassDescriptor var1 = this.classDescriptor;
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   @Override
   public List<TypeParameterDescriptor> getParameters() {
      List var1 = this.parameters;
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   @Override
   protected SupertypeLoopChecker getSupertypeLoopChecker() {
      SupertypeLoopChecker.EMPTY var1 = SupertypeLoopChecker.EMPTY.INSTANCE;
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   @Override
   public boolean isDenotable() {
      return true;
   }

   @Override
   public String toString() {
      return DescriptorUtils.getFqName(this.classDescriptor).asString();
   }
}
