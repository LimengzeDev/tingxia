package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Set;
import kotlin.Pair;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;

public final class DeserializedDescriptorResolver {
   public static final DeserializedDescriptorResolver.Companion Companion = new DeserializedDescriptorResolver.Companion(null);
   private static final JvmMetadataVersion KOTLIN_1_1_EAP_METADATA_VERSION = new JvmMetadataVersion(1, 1, 2);
   private static final JvmMetadataVersion KOTLIN_1_3_M1_METADATA_VERSION = new JvmMetadataVersion(1, 1, 11);
   private static final JvmMetadataVersion KOTLIN_1_3_RC_METADATA_VERSION = new JvmMetadataVersion(1, 1, 13);
   private static final Set<KotlinClassHeader.Kind> KOTLIN_CLASS = SetsKt.setOf(KotlinClassHeader.Kind.CLASS);
   private static final Set<KotlinClassHeader.Kind> KOTLIN_FILE_FACADE_OR_MULTIFILE_CLASS_PART = SetsKt.setOf(
      new KotlinClassHeader.Kind[]{KotlinClassHeader.Kind.FILE_FACADE, KotlinClassHeader.Kind.MULTIFILE_CLASS_PART}
   );
   public DeserializationComponents components;

   private final DeserializedContainerAbiStability getAbiStability(KotlinJvmBinaryClass var1) {
      DeserializedContainerAbiStability var2;
      if (this.getComponents().getConfiguration().getAllowUnstableDependencies()) {
         var2 = DeserializedContainerAbiStability.STABLE;
      } else if (var1.getClassHeader().isUnstableFirBinary()) {
         var2 = DeserializedContainerAbiStability.FIR_UNSTABLE;
      } else if (var1.getClassHeader().isUnstableJvmIrBinary()) {
         var2 = DeserializedContainerAbiStability.IR_UNSTABLE;
      } else {
         var2 = DeserializedContainerAbiStability.STABLE;
      }

      return var2;
   }

   private final IncompatibleVersionErrorData<JvmMetadataVersion> getIncompatibility(KotlinJvmBinaryClass var1) {
      return !this.getSkipMetadataVersionCheck() && !var1.getClassHeader().getMetadataVersion().isCompatible()
         ? new IncompatibleVersionErrorData<>(var1.getClassHeader().getMetadataVersion(), JvmMetadataVersion.INSTANCE, var1.getLocation(), var1.getClassId())
         : null;
   }

   private final boolean getSkipMetadataVersionCheck() {
      return this.getComponents().getConfiguration().getSkipMetadataVersionCheck();
   }

   private final boolean isCompiledWith13M1(KotlinJvmBinaryClass var1) {
      boolean var2;
      if (!this.getComponents().getConfiguration().getSkipPrereleaseCheck()
         && var1.getClassHeader().isPreRelease()
         && Intrinsics.areEqual(var1.getClassHeader().getMetadataVersion(), KOTLIN_1_3_M1_METADATA_VERSION)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private final boolean isPreReleaseInvisible(KotlinJvmBinaryClass var1) {
      boolean var2;
      if ((
            !this.getComponents().getConfiguration().getReportErrorsOnPreReleaseDependencies()
               || !var1.getClassHeader().isPreRelease() && !Intrinsics.areEqual(var1.getClassHeader().getMetadataVersion(), KOTLIN_1_1_EAP_METADATA_VERSION)
         )
         && !this.isCompiledWith13M1(var1)) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private final String[] readData(KotlinJvmBinaryClass var1, Set<? extends KotlinClassHeader.Kind> var2) {
      KotlinClassHeader var4 = var1.getClassHeader();
      String[] var3 = var4.getData();
      String[] var5 = var3;
      if (var3 == null) {
         var5 = var4.getIncompatibleData();
      }

      if (var5 == null || !var2.contains(var4.getKind())) {
         var5 = null;
      }

      return var5;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final MemberScope createKotlinPackagePartScope(PackageFragmentDescriptor var1, KotlinJvmBinaryClass var2) {
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      Intrinsics.checkNotNullParameter(var2, "kotlinClass");
      String[] var4 = this.readData(var2, KOTLIN_FILE_FACADE_OR_MULTIFILE_CLASS_PART);
      if (var4 == null) {
         return null;
      } else {
         String[] var3 = var2.getClassHeader().getStrings();
         if (var3 == null) {
            return null;
         } else {
            boolean var8 = false /* VF: Semaphore variable */;

            try {
               var8 = true;
               JvmProtoBufUtil var5 = JvmProtoBufUtil.INSTANCE;
               var11 = JvmProtoBufUtil.readPackageDataFrom(var4, var3);
               var8 = false;
            } catch (InvalidProtocolBufferException var9) {
               IllegalStateException var13 = new IllegalStateException(Intrinsics.stringPlus("Could not read data from ", var2.getLocation()), var9);
               throw var13;
            } finally {
               if (var8) {
                  label52:
                  if (!access$getSkipMetadataVersionCheck(this) && !var2.getClassHeader().getMetadataVersion().isCompatible()) {
                     var11 = null;
                     break label52;
                  }
               }
            }

            if (var11 == null) {
               return null;
            } else {
               JvmNameResolver var14 = (JvmNameResolver)var11.component1();
               ProtoBuf.Package var12 = (ProtoBuf.Package)var11.component2();
               NameResolver var16 = var14;
               JvmPackagePartSource var15 = new JvmPackagePartSource(
                  var2, var12, var16, this.getIncompatibility(var2), this.isPreReleaseInvisible(var2), this.getAbiStability(var2)
               );
               return new DeserializedPackageMemberScope(
                  var1, var12, var16, var2.getClassHeader().getMetadataVersion(), var15, this.getComponents(), <unrepresentable>.INSTANCE
               );
            }
         }
      }
   }

   public final DeserializationComponents getComponents() {
      DeserializationComponents var1 = this.components;
      if (var1 != null) {
         return var1;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("components");
         throw null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final ClassData readClassData$descriptors_jvm(KotlinJvmBinaryClass var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinClass");
      String[] var4 = this.readData(var1, KOTLIN_CLASS);
      if (var4 == null) {
         return null;
      } else {
         String[] var3 = var1.getClassHeader().getStrings();
         if (var3 == null) {
            return null;
         } else {
            boolean var7 = false /* VF: Semaphore variable */;

            Pair var2;
            try {
               var7 = true;
               JvmProtoBufUtil var11 = JvmProtoBufUtil.INSTANCE;
               var2 = JvmProtoBufUtil.readClassDataFrom(var4, var3);
               var7 = false;
            } catch (InvalidProtocolBufferException var8) {
               IllegalStateException var10 = new IllegalStateException(Intrinsics.stringPlus("Could not read data from ", var1.getLocation()), var8);
               throw var10;
            } finally {
               if (var7) {
                  label52:
                  if (!access$getSkipMetadataVersionCheck(this) && !var1.getClassHeader().getMetadataVersion().isCompatible()) {
                     var2 = null;
                     break label52;
                  }
               }
            }

            if (var2 == null) {
               return null;
            } else {
               JvmNameResolver var13 = (JvmNameResolver)var2.component1();
               ProtoBuf.Class var12 = (ProtoBuf.Class)var2.component2();
               KotlinJvmBinarySourceElement var14 = new KotlinJvmBinarySourceElement(
                  var1, this.getIncompatibility(var1), this.isPreReleaseInvisible(var1), this.getAbiStability(var1)
               );
               return new ClassData(var13, var12, var1.getClassHeader().getMetadataVersion(), var14);
            }
         }
      }
   }

   public final ClassDescriptor resolveClass(KotlinJvmBinaryClass var1) {
      Intrinsics.checkNotNullParameter(var1, "kotlinClass");
      ClassData var2 = this.readClassData$descriptors_jvm(var1);
      return var2 == null ? null : this.getComponents().getClassDeserializer().deserializeClass(var1.getClassId(), var2);
   }

   public final void setComponents(DeserializationComponentsForJava var1) {
      Intrinsics.checkNotNullParameter(var1, "components");
      this.setComponents(var1.getComponents());
   }

   public final void setComponents(DeserializationComponents var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.components = var1;
   }

   public static final class Companion {
      private Companion() {
      }

      public final JvmMetadataVersion getKOTLIN_1_3_RC_METADATA_VERSION$descriptors_jvm() {
         return DeserializedDescriptorResolver.KOTLIN_1_3_RC_METADATA_VERSION;
      }
   }
}
