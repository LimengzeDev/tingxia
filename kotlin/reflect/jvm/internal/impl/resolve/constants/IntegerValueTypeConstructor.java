package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class IntegerValueTypeConstructor implements TypeConstructor {
   private final ModuleDescriptor module;
   private final ArrayList<KotlinType> supertypes;
   private final long value;

   @Override
   public KotlinBuiltIns getBuiltIns() {
      return this.module.getBuiltIns();
   }

   public Void getDeclarationDescriptor() {
      return null;
   }

   @Override
   public List<TypeParameterDescriptor> getParameters() {
      return CollectionsKt.emptyList();
   }

   @Override
   public Collection<KotlinType> getSupertypes() {
      return this.supertypes;
   }

   @Override
   public boolean isDenotable() {
      return false;
   }

   @Override
   public TypeConstructor refine(KotlinTypeRefiner var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
      return this;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("IntegerValueType(");
      var1.append(this.value);
      var1.append(')');
      return var1.toString();
   }
}
