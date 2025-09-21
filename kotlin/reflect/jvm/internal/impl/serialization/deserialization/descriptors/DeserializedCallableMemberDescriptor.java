package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirement;

public interface DeserializedCallableMemberDescriptor extends CallableMemberDescriptor, DeserializedMemberDescriptor {
   public static final class DefaultImpls {
      public static List<VersionRequirement> getVersionRequirements(DeserializedCallableMemberDescriptor var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         return DeserializedMemberDescriptor.DefaultImpls.getVersionRequirements(var0);
      }
   }
}
