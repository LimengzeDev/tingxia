package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

public interface DeserializedMemberDescriptor extends DeserializedDescriptor, MemberDescriptor, DescriptorWithContainerSource {
   DeserializedContainerSource getContainerSource();

   NameResolver getNameResolver();

   MessageLite getProto();

   TypeTable getTypeTable();

   VersionRequirementTable getVersionRequirementTable();

   List<VersionRequirement> getVersionRequirements();

   public static enum CoroutinesCompatibilityMode {
      COMPATIBLE,
      INCOMPATIBLE,
      NEEDS_WRAPPER;
      private static final DeserializedMemberDescriptor.CoroutinesCompatibilityMode[] $VALUES = $values();
   }

   public static final class DefaultImpls {
      public static List<VersionRequirement> getVersionRequirements(DeserializedMemberDescriptor var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         return VersionRequirement.Companion.create(var0.getProto(), var0.getNameResolver(), var0.getVersionRequirementTable());
      }
   }
}
