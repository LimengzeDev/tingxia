package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.DeprecationLevel;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

public final class VersionRequirement {
   public static final VersionRequirement.Companion Companion = new VersionRequirement.Companion(null);
   private final Integer errorCode;
   private final ProtoBuf.VersionRequirement.VersionKind kind;
   private final DeprecationLevel level;
   private final String message;
   private final VersionRequirement.Version version;

   public VersionRequirement(VersionRequirement.Version var1, ProtoBuf.VersionRequirement.VersionKind var2, DeprecationLevel var3, Integer var4, String var5) {
      Intrinsics.checkNotNullParameter(var1, "version");
      Intrinsics.checkNotNullParameter(var2, "kind");
      Intrinsics.checkNotNullParameter(var3, "level");
      super();
      this.version = var1;
      this.kind = var2;
      this.level = var3;
      this.errorCode = var4;
      this.message = var5;
   }

   public final ProtoBuf.VersionRequirement.VersionKind getKind() {
      return this.kind;
   }

   public final VersionRequirement.Version getVersion() {
      return this.version;
   }

   @Override
   public String toString() {
      StringBuilder var3 = new StringBuilder();
      var3.append("since ");
      var3.append(this.version);
      var3.append(' ');
      var3.append(this.level);
      Integer var1 = this.errorCode;
      String var2 = "";
      String var5;
      if (var1 != null) {
         var5 = Intrinsics.stringPlus(" error ", var1);
      } else {
         var5 = "";
      }

      var3.append(var5);
      String var4 = this.message;
      String var6 = var2;
      if (var4 != null) {
         var6 = Intrinsics.stringPlus(": ", var4);
      }

      var3.append(var6);
      return var3.toString();
   }

   public static final class Companion {
      private Companion() {
      }

      public final List<VersionRequirement> create(MessageLite var1, NameResolver var2, VersionRequirementTable var3) {
         Intrinsics.checkNotNullParameter(var1, "proto");
         Intrinsics.checkNotNullParameter(var2, "nameResolver");
         Intrinsics.checkNotNullParameter(var3, "table");
         List var7;
         if (var1 instanceof ProtoBuf.Class) {
            var7 = ((ProtoBuf.Class)var1).getVersionRequirementList();
         } else if (var1 instanceof ProtoBuf.Constructor) {
            var7 = ((ProtoBuf.Constructor)var1).getVersionRequirementList();
         } else if (var1 instanceof ProtoBuf.Function) {
            var7 = ((ProtoBuf.Function)var1).getVersionRequirementList();
         } else if (var1 instanceof ProtoBuf.Property) {
            var7 = ((ProtoBuf.Property)var1).getVersionRequirementList();
         } else {
            if (!(var1 instanceof ProtoBuf.TypeAlias)) {
               throw new IllegalStateException(Intrinsics.stringPlus("Unexpected declaration: ", var1.getClass()));
            }

            var7 = ((ProtoBuf.TypeAlias)var1).getVersionRequirementList();
         }

         Intrinsics.checkNotNullExpressionValue(var7, "ids");
         Iterable var4 = var7;
         Collection var8 = new ArrayList();

         for (Integer var5 : var4) {
            VersionRequirement.Companion var6 = VersionRequirement.Companion;
            Intrinsics.checkNotNullExpressionValue(var5, "id");
            VersionRequirement var10 = var6.create(var5, var2, var3);
            if (var10 != null) {
               var8.add(var10);
            }
         }

         return (List<VersionRequirement>)var8;
      }

      public final VersionRequirement create(int var1, NameResolver var2, VersionRequirementTable var3) {
         Intrinsics.checkNotNullParameter(var2, "nameResolver");
         Intrinsics.checkNotNullParameter(var3, "table");
         ProtoBuf.VersionRequirement var6 = var3.get(var1);
         String var5 = null;
         if (var6 == null) {
            return null;
         } else {
            VersionRequirement.Version.Companion var7 = VersionRequirement.Version.Companion;
            Integer var10;
            if (var6.hasVersion()) {
               var10 = var6.getVersion();
            } else {
               var10 = null;
            }

            Integer var4;
            if (var6.hasVersionFull()) {
               var4 = var6.getVersionFull();
            } else {
               var4 = null;
            }

            VersionRequirement.Version var14 = var7.decode(var10, var4);
            ProtoBuf.VersionRequirement.Level var11 = var6.getLevel();
            Intrinsics.checkNotNull(var11);
            var1 = VersionRequirement.Companion.WhenMappings.$EnumSwitchMapping$0[var11.ordinal()];
            DeprecationLevel var12;
            if (var1 != 1) {
               if (var1 != 2) {
                  if (var1 != 3) {
                     throw new NoWhenBranchMatchedException();
                  }

                  var12 = DeprecationLevel.HIDDEN;
               } else {
                  var12 = DeprecationLevel.ERROR;
               }
            } else {
               var12 = DeprecationLevel.WARNING;
            }

            if (var6.hasErrorCode()) {
               var4 = var6.getErrorCode();
            } else {
               var4 = null;
            }

            if (var6.hasMessage()) {
               var5 = var2.getString(var6.getMessage());
            }

            ProtoBuf.VersionRequirement.VersionKind var9 = var6.getVersionKind();
            Intrinsics.checkNotNullExpressionValue(var9, "info.versionKind");
            return new VersionRequirement(var14, var9, var12, var4, var5);
         }
      }
   }

   public static final class Version {
      public static final VersionRequirement.Version.Companion Companion = new VersionRequirement.Version.Companion(null);
      public static final VersionRequirement.Version INFINITY = new VersionRequirement.Version(256, 256, 256);
      private final int major;
      private final int minor;
      private final int patch;

      public Version(int var1, int var2, int var3) {
         this.major = var1;
         this.minor = var2;
         this.patch = var3;
      }

      public final String asString() {
         int var1;
         StringBuilder var2;
         if (this.patch == 0) {
            var2 = new StringBuilder();
            var2.append(this.major);
            var2.append('.');
            var1 = this.minor;
         } else {
            var2 = new StringBuilder();
            var2.append(this.major);
            var2.append('.');
            var2.append(this.minor);
            var2.append('.');
            var1 = this.patch;
         }

         var2.append(var1);
         return var2.toString();
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof VersionRequirement.Version)) {
            return false;
         } else {
            var1 = var1;
            if (this.major != var1.major) {
               return false;
            } else {
               return this.minor != var1.minor ? false : this.patch == var1.patch;
            }
         }
      }

      @Override
      public int hashCode() {
         return (this.major * 31 + this.minor) * 31 + this.patch;
      }

      @Override
      public String toString() {
         return this.asString();
      }

      public static final class Companion {
         private Companion() {
         }

         public final VersionRequirement.Version decode(Integer var1, Integer var2) {
            VersionRequirement.Version var3;
            if (var2 != null) {
               var3 = new VersionRequirement.Version(var2 & 0xFF, var2 >> 8 & 0xFF, var2 >> 16 & 0xFF);
            } else if (var1 != null) {
               var3 = new VersionRequirement.Version(var1 & 7, var1 >> 3 & 15, var1 >> 7 & 127);
            } else {
               var3 = VersionRequirement.Version.INFINITY;
            }

            return var3;
         }
      }
   }
}
