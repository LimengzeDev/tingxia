package kotlin.reflect.jvm.internal.impl.load.kotlin.header;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;

public final class KotlinClassHeader {
   private final String[] data;
   private final int extraInt;
   private final String extraString;
   private final String[] incompatibleData;
   private final KotlinClassHeader.Kind kind;
   private final JvmMetadataVersion metadataVersion;
   private final String packageName;
   private final String[] strings;

   public KotlinClassHeader(
      KotlinClassHeader.Kind var1, JvmMetadataVersion var2, String[] var3, String[] var4, String[] var5, String var6, int var7, String var8
   ) {
      Intrinsics.checkNotNullParameter(var1, "kind");
      Intrinsics.checkNotNullParameter(var2, "metadataVersion");
      super();
      this.kind = var1;
      this.metadataVersion = var2;
      this.data = var3;
      this.incompatibleData = var4;
      this.strings = var5;
      this.extraString = var6;
      this.extraInt = var7;
      this.packageName = var8;
   }

   private final boolean has(int var1, int var2) {
      boolean var3;
      if ((var1 & var2) != 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public final String[] getData() {
      return this.data;
   }

   public final String[] getIncompatibleData() {
      return this.incompatibleData;
   }

   public final KotlinClassHeader.Kind getKind() {
      return this.kind;
   }

   public final JvmMetadataVersion getMetadataVersion() {
      return this.metadataVersion;
   }

   public final String getMultifileClassName() {
      String var2 = this.extraString;
      boolean var1;
      if (this.getKind() == KotlinClassHeader.Kind.MULTIFILE_CLASS_PART) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (!var1) {
         var2 = null;
      }

      return var2;
   }

   public final List<String> getMultifilePartNames() {
      String[] var2 = this.data;
      boolean var1;
      if (this.getKind() == KotlinClassHeader.Kind.MULTIFILE_CLASS) {
         var1 = true;
      } else {
         var1 = false;
      }

      Object var3 = null;
      if (!var1) {
         var2 = null;
      }

      List var4;
      if (var2 == null) {
         var4 = (List)var3;
      } else {
         var4 = ArraysKt.asList(var2);
      }

      if (var4 == null) {
         var4 = CollectionsKt.emptyList();
      }

      return var4;
   }

   public final String[] getStrings() {
      return this.strings;
   }

   public final boolean isPreRelease() {
      return this.has(this.extraInt, 2);
   }

   public final boolean isUnstableFirBinary() {
      boolean var1;
      if (this.has(this.extraInt, 64) && !this.has(this.extraInt, 32)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final boolean isUnstableJvmIrBinary() {
      boolean var1;
      if (this.has(this.extraInt, 16) && !this.has(this.extraInt, 32)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.kind);
      var1.append(" version=");
      var1.append(this.metadataVersion);
      return var1.toString();
   }

   public static enum Kind {
      CLASS(1),
      FILE_FACADE(2),
      MULTIFILE_CLASS(4),
      MULTIFILE_CLASS_PART(5),
      SYNTHETIC_CLASS(3),
      UNKNOWN(0);

      private static final KotlinClassHeader.Kind[] $VALUES = $values();
      public static final KotlinClassHeader.Kind.Companion Companion = new KotlinClassHeader.Kind.Companion(null);
      private static final Map<Integer, KotlinClassHeader.Kind> entryById;
      private final int id;

      static {
         int var0 = 0;
         KotlinClassHeader.Kind[] var2 = values();
         Map var3 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(var2.length), 16));

         for (int var1 = var2.length; var0 < var1; var0++) {
            KotlinClassHeader.Kind var4 = var2[var0];
            var3.put(var4.getId(), var4);
         }

         entryById = var3;
      }

      private Kind(int var3) {
         this.id = var3;
      }

      @JvmStatic
      public static final KotlinClassHeader.Kind getById(int var0) {
         return Companion.getById(var0);
      }

      public final int getId() {
         return this.id;
      }

      public static final class Companion {
         private Companion() {
         }

         @JvmStatic
         public final KotlinClassHeader.Kind getById(int var1) {
            KotlinClassHeader.Kind var3 = KotlinClassHeader.Kind.entryById.get(var1);
            KotlinClassHeader.Kind var2 = var3;
            if (var3 == null) {
               var2 = KotlinClassHeader.Kind.UNKNOWN;
            }

            return var2;
         }
      }
   }
}
