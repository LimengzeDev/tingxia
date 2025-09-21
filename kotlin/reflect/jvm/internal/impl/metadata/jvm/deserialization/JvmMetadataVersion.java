package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

public final class JvmMetadataVersion extends BinaryVersion {
   public static final JvmMetadataVersion.Companion Companion = new JvmMetadataVersion.Companion(null);
   public static final JvmMetadataVersion INSTANCE = new JvmMetadataVersion(1, 5, 1);
   public static final JvmMetadataVersion INVALID_VERSION = new JvmMetadataVersion();
   private final boolean isStrictSemantics;

   public JvmMetadataVersion(int... var1) {
      Intrinsics.checkNotNullParameter(var1, "numbers");
      this(var1, false);
   }

   public JvmMetadataVersion(int[] var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "versionArray");
      int[] var3 = new int[var1.length];
      System.arraycopy(var1, 0, var3, 0, var1.length);
      super(var3);
      this.isStrictSemantics = var2;
   }

   public boolean isCompatible() {
      int var1 = this.getMajor();
      boolean var4 = false;
      if (var1 == 1 && this.getMinor() == 0) {
         return var4;
      } else {
         boolean var2;
         if (this.isStrictSemantics) {
            var2 = this.isCompatibleTo(INSTANCE);
         } else {
            var1 = this.getMajor();
            JvmMetadataVersion var5 = INSTANCE;
            if (var1 == var5.getMajor() && this.getMinor() <= var5.getMinor() + 1) {
               var2 = true;
            } else {
               var2 = false;
            }
         }

         boolean var3 = var4;
         if (var2) {
            var3 = true;
         }

         return var3;
      }
   }

   public static final class Companion {
      private Companion() {
      }
   }
}
