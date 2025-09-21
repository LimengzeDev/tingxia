package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;

public final class ClassData {
   private final ProtoBuf.Class classProto;
   private final BinaryVersion metadataVersion;
   private final NameResolver nameResolver;
   private final SourceElement sourceElement;

   public ClassData(NameResolver var1, ProtoBuf.Class var2, BinaryVersion var3, SourceElement var4) {
      Intrinsics.checkNotNullParameter(var1, "nameResolver");
      Intrinsics.checkNotNullParameter(var2, "classProto");
      Intrinsics.checkNotNullParameter(var3, "metadataVersion");
      Intrinsics.checkNotNullParameter(var4, "sourceElement");
      super();
      this.nameResolver = var1;
      this.classProto = var2;
      this.metadataVersion = var3;
      this.sourceElement = var4;
   }

   public final NameResolver component1() {
      return this.nameResolver;
   }

   public final ProtoBuf.Class component2() {
      return this.classProto;
   }

   public final BinaryVersion component3() {
      return this.metadataVersion;
   }

   public final SourceElement component4() {
      return this.sourceElement;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ClassData)) {
         return false;
      } else {
         var1 = var1;
         if (!Intrinsics.areEqual(this.nameResolver, var1.nameResolver)) {
            return false;
         } else if (!Intrinsics.areEqual(this.classProto, var1.classProto)) {
            return false;
         } else {
            return !Intrinsics.areEqual(this.metadataVersion, var1.metadataVersion) ? false : Intrinsics.areEqual(this.sourceElement, var1.sourceElement);
         }
      }
   }

   @Override
   public int hashCode() {
      return ((this.nameResolver.hashCode() * 31 + this.classProto.hashCode()) * 31 + this.metadataVersion.hashCode()) * 31 + this.sourceElement.hashCode();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ClassData(nameResolver=");
      var1.append(this.nameResolver);
      var1.append(", classProto=");
      var1.append(this.classProto);
      var1.append(", metadataVersion=");
      var1.append(this.metadataVersion);
      var1.append(", sourceElement=");
      var1.append(this.sourceElement);
      var1.append(')');
      return var1.toString();
   }
}
