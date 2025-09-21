package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class DeserializedClassConstructorDescriptor extends ClassConstructorDescriptorImpl implements DeserializedCallableMemberDescriptor {
   private final DeserializedContainerSource containerSource;
   private DeserializedMemberDescriptor.CoroutinesCompatibilityMode coroutinesExperimentalCompatibilityMode;
   private final NameResolver nameResolver;
   private final ProtoBuf.Constructor proto;
   private final TypeTable typeTable;
   private final VersionRequirementTable versionRequirementTable;

   public DeserializedClassConstructorDescriptor(
      ClassDescriptor var1,
      ConstructorDescriptor var2,
      Annotations var3,
      boolean var4,
      CallableMemberDescriptor.Kind var5,
      ProtoBuf.Constructor var6,
      NameResolver var7,
      TypeTable var8,
      VersionRequirementTable var9,
      DeserializedContainerSource var10,
      SourceElement var11
   ) {
      Intrinsics.checkNotNullParameter(var1, "containingDeclaration");
      Intrinsics.checkNotNullParameter(var3, "annotations");
      Intrinsics.checkNotNullParameter(var5, "kind");
      Intrinsics.checkNotNullParameter(var6, "proto");
      Intrinsics.checkNotNullParameter(var7, "nameResolver");
      Intrinsics.checkNotNullParameter(var8, "typeTable");
      Intrinsics.checkNotNullParameter(var9, "versionRequirementTable");
      if (var11 == null) {
         var11 = SourceElement.NO_SOURCE;
      }

      super(var1, var2, var3, var4, var5, var11);
      this.proto = var6;
      this.nameResolver = var7;
      this.typeTable = var8;
      this.versionRequirementTable = var9;
      this.containerSource = var10;
      this.coroutinesExperimentalCompatibilityMode = DeserializedMemberDescriptor.CoroutinesCompatibilityMode.COMPATIBLE;
   }

   protected DeserializedClassConstructorDescriptor createSubstitutedCopy(
      DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6
   ) {
      Intrinsics.checkNotNullParameter(var1, "newOwner");
      Intrinsics.checkNotNullParameter(var3, "kind");
      Intrinsics.checkNotNullParameter(var5, "annotations");
      Intrinsics.checkNotNullParameter(var6, "source");
      DeserializedClassConstructorDescriptor var7 = new DeserializedClassConstructorDescriptor(
         (ClassDescriptor)var1,
         (ConstructorDescriptor)var2,
         var5,
         this.isPrimary,
         var3,
         this.getProto(),
         this.getNameResolver(),
         this.getTypeTable(),
         this.getVersionRequirementTable(),
         this.getContainerSource(),
         var6
      );
      var7.setHasStableParameterNames(this.hasStableParameterNames());
      var7.setCoroutinesExperimentalCompatibilityMode$deserialization(this.getCoroutinesExperimentalCompatibilityMode());
      return var7;
   }

   @Override
   public DeserializedContainerSource getContainerSource() {
      return this.containerSource;
   }

   public DeserializedMemberDescriptor.CoroutinesCompatibilityMode getCoroutinesExperimentalCompatibilityMode() {
      return this.coroutinesExperimentalCompatibilityMode;
   }

   @Override
   public NameResolver getNameResolver() {
      return this.nameResolver;
   }

   public ProtoBuf.Constructor getProto() {
      return this.proto;
   }

   @Override
   public TypeTable getTypeTable() {
      return this.typeTable;
   }

   @Override
   public VersionRequirementTable getVersionRequirementTable() {
      return this.versionRequirementTable;
   }

   @Override
   public List<VersionRequirement> getVersionRequirements() {
      return DeserializedCallableMemberDescriptor.DefaultImpls.getVersionRequirements(this);
   }

   @Override
   public boolean isExternal() {
      return false;
   }

   @Override
   public boolean isInline() {
      return false;
   }

   @Override
   public boolean isSuspend() {
      return false;
   }

   @Override
   public boolean isTailrec() {
      return false;
   }

   public void setCoroutinesExperimentalCompatibilityMode$deserialization(DeserializedMemberDescriptor.CoroutinesCompatibilityMode var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.coroutinesExperimentalCompatibilityMode = var1;
   }
}
