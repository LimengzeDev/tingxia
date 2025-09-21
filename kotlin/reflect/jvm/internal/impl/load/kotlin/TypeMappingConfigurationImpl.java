package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public final class TypeMappingConfigurationImpl implements TypeMappingConfiguration<JvmType> {
   public static final TypeMappingConfigurationImpl INSTANCE = new TypeMappingConfigurationImpl();

   private TypeMappingConfigurationImpl() {
   }

   @Override
   public KotlinType commonSupertype(Collection<? extends KotlinType> var1) {
      Intrinsics.checkNotNullParameter(var1, "types");
      throw new AssertionError(
         Intrinsics.stringPlus(
            "There should be no intersection type in existing descriptors, but found: ",
            CollectionsKt.joinToString$default(var1, null, null, null, 0, null, null, 63, null)
         )
      );
   }

   @Override
   public String getPredefinedFullInternalNameForClass(ClassDescriptor var1) {
      return TypeMappingConfiguration.DefaultImpls.getPredefinedFullInternalNameForClass(this, var1);
   }

   @Override
   public String getPredefinedInternalNameForClass(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      return null;
   }

   public JvmType getPredefinedTypeForClass(ClassDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "classDescriptor");
      return null;
   }

   @Override
   public KotlinType preprocessType(KotlinType var1) {
      return TypeMappingConfiguration.DefaultImpls.preprocessType(this, var1);
   }

   @Override
   public void processErrorType(KotlinType var1, ClassDescriptor var2) {
      Intrinsics.checkNotNullParameter(var1, "kotlinType");
      Intrinsics.checkNotNullParameter(var2, "descriptor");
   }

   @Override
   public boolean releaseCoroutines() {
      return TypeMappingConfiguration.DefaultImpls.releaseCoroutines(this);
   }
}
