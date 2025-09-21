package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;

public final class VersionRequirementTable {
   public static final VersionRequirementTable.Companion Companion = new VersionRequirementTable.Companion(null);
   private static final VersionRequirementTable EMPTY = new VersionRequirementTable(CollectionsKt.emptyList());
   private final List<ProtoBuf.VersionRequirement> infos;

   private VersionRequirementTable(List<ProtoBuf.VersionRequirement> var1) {
      this.infos = var1;
   }

   public final ProtoBuf.VersionRequirement get(int var1) {
      return CollectionsKt.getOrNull(this.infos, var1);
   }

   public static final class Companion {
      private Companion() {
      }

      public final VersionRequirementTable create(ProtoBuf.VersionRequirementTable var1) {
         Intrinsics.checkNotNullParameter(var1, "table");
         VersionRequirementTable var2;
         if (var1.getRequirementCount() == 0) {
            var2 = this.getEMPTY();
         } else {
            List var3 = var1.getRequirementList();
            Intrinsics.checkNotNullExpressionValue(var3, "table.requirementList");
            var2 = new VersionRequirementTable(var3, null);
         }

         return var2;
      }

      public final VersionRequirementTable getEMPTY() {
         return VersionRequirementTable.EMPTY;
      }
   }
}
