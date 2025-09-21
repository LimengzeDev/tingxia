package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionSpecificBehaviorKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;

public final class DeserializationContext {
   private final DeserializationComponents components;
   private final DeserializedContainerSource containerSource;
   private final DeclarationDescriptor containingDeclaration;
   private final MemberDeserializer memberDeserializer;
   private final BinaryVersion metadataVersion;
   private final NameResolver nameResolver;
   private final TypeDeserializer typeDeserializer;
   private final TypeTable typeTable;
   private final VersionRequirementTable versionRequirementTable;

   public DeserializationContext(
      DeserializationComponents var1,
      NameResolver var2,
      DeclarationDescriptor var3,
      TypeTable var4,
      VersionRequirementTable var5,
      BinaryVersion var6,
      DeserializedContainerSource var7,
      TypeDeserializer var8,
      List<ProtoBuf.TypeParameter> var9
   ) {
      label12: {
         Intrinsics.checkNotNullParameter(var1, "components");
         Intrinsics.checkNotNullParameter(var2, "nameResolver");
         Intrinsics.checkNotNullParameter(var3, "containingDeclaration");
         Intrinsics.checkNotNullParameter(var4, "typeTable");
         Intrinsics.checkNotNullParameter(var5, "versionRequirementTable");
         Intrinsics.checkNotNullParameter(var6, "metadataVersion");
         Intrinsics.checkNotNullParameter(var9, "typeParameters");
         super();
         this.components = var1;
         this.nameResolver = var2;
         this.containingDeclaration = var3;
         this.typeTable = var4;
         this.versionRequirementTable = var5;
         this.metadataVersion = var6;
         this.containerSource = var7;
         StringBuilder var10 = new StringBuilder();
         var10.append("Deserializer for \"");
         var10.append(var3.getName());
         var10.append('"');
         var12 = var10.toString();
         if (var7 != null) {
            var11 = var7.getPresentableString();
            if (var11 != null) {
               break label12;
            }
         }

         var11 = "[container not found]";
      }

      this.typeDeserializer = new TypeDeserializer(this, var8, var9, var12, var11, false, 32, null);
      this.memberDeserializer = new MemberDeserializer(this);
   }

   public final DeserializationContext childContext(
      DeclarationDescriptor var1, List<ProtoBuf.TypeParameter> var2, NameResolver var3, TypeTable var4, VersionRequirementTable var5, BinaryVersion var6
   ) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      Intrinsics.checkNotNullParameter(var2, "typeParameterProtos");
      Intrinsics.checkNotNullParameter(var3, "nameResolver");
      Intrinsics.checkNotNullParameter(var4, "typeTable");
      Intrinsics.checkNotNullParameter(var5, "versionRequirementTable");
      Intrinsics.checkNotNullParameter(var6, "metadataVersion");
      DeserializationComponents var7 = this.components;
      if (!VersionSpecificBehaviorKt.isVersionRequirementTableWrittenCorrectly(var6)) {
         var5 = this.versionRequirementTable;
      }

      return new DeserializationContext(var7, var3, var1, var4, var5, var6, this.containerSource, this.typeDeserializer, var2);
   }

   public final DeserializationComponents getComponents() {
      return this.components;
   }

   public final DeserializedContainerSource getContainerSource() {
      return this.containerSource;
   }

   public final DeclarationDescriptor getContainingDeclaration() {
      return this.containingDeclaration;
   }

   public final MemberDeserializer getMemberDeserializer() {
      return this.memberDeserializer;
   }

   public final NameResolver getNameResolver() {
      return this.nameResolver;
   }

   public final StorageManager getStorageManager() {
      return this.components.getStorageManager();
   }

   public final TypeDeserializer getTypeDeserializer() {
      return this.typeDeserializer;
   }

   public final TypeTable getTypeTable() {
      return this.typeTable;
   }

   public final VersionRequirementTable getVersionRequirementTable() {
      return this.versionRequirementTable;
   }
}
