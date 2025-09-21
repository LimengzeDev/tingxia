package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

public abstract class BinaryVersion {
   public static final BinaryVersion.Companion Companion = new BinaryVersion.Companion(null);
   private final int major;
   private final int minor;
   private final int[] numbers;
   private final int patch;
   private final List<Integer> rest;

   public BinaryVersion(int... var1) {
      Intrinsics.checkNotNullParameter(var1, "numbers");
      super();
      this.numbers = var1;
      Integer var4 = ArraysKt.getOrNull(var1, 0);
      byte var3 = -1;
      int var2;
      if (var4 == null) {
         var2 = -1;
      } else {
         var2 = var4;
      }

      this.major = var2;
      var4 = ArraysKt.getOrNull(var1, 1);
      if (var4 == null) {
         var2 = -1;
      } else {
         var2 = var4;
      }

      this.minor = var2;
      var4 = ArraysKt.getOrNull(var1, 2);
      if (var4 == null) {
         var2 = var3;
      } else {
         var2 = var4;
      }

      this.patch = var2;
      List var5;
      if (var1.length > 3) {
         var5 = CollectionsKt.toList(ArraysKt.asList(var1).subList(3, var1.length));
      } else {
         var5 = CollectionsKt.emptyList();
      }

      this.rest = var5;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 != null && Intrinsics.areEqual(this.getClass(), var1.getClass())) {
         int var2 = this.major;
         var1 = var1;
         if (var2 == var1.major && this.minor == var1.minor && this.patch == var1.patch && Intrinsics.areEqual(this.rest, var1.rest)) {
            return true;
         }
      }

      return false;
   }

   public final int getMajor() {
      return this.major;
   }

   public final int getMinor() {
      return this.minor;
   }

   @Override
   public int hashCode() {
      int var1 = this.major;
      var1 += var1 * 31 + this.minor;
      var1 += var1 * 31 + this.patch;
      return var1 + var1 * 31 + this.rest.hashCode();
   }

   public final boolean isAtLeast(int var1, int var2, int var3) {
      int var4 = this.major;
      boolean var5 = true;
      if (var4 > var1) {
         return true;
      } else if (var4 < var1) {
         return false;
      } else {
         var1 = this.minor;
         if (var1 > var2) {
            return true;
         } else if (var1 < var2) {
            return false;
         } else {
            if (this.patch < var3) {
               var5 = false;
            }

            return var5;
         }
      }
   }

   public final boolean isAtLeast(BinaryVersion var1) {
      Intrinsics.checkNotNullParameter(var1, "version");
      return this.isAtLeast(var1.major, var1.minor, var1.patch);
   }

   public final boolean isAtMost(int var1, int var2, int var3) {
      int var4 = this.major;
      boolean var5 = true;
      if (var4 < var1) {
         return true;
      } else if (var4 > var1) {
         return false;
      } else {
         var1 = this.minor;
         if (var1 < var2) {
            return true;
         } else if (var1 > var2) {
            return false;
         } else {
            if (this.patch > var3) {
               var5 = false;
            }

            return var5;
         }
      }
   }

   protected final boolean isCompatibleTo(BinaryVersion var1) {
      Intrinsics.checkNotNullParameter(var1, "ourVersion");
      int var2 = this.major;
      boolean var3 = true;
      if (var2 == 0 ? var1.major != 0 || this.minor != var1.minor : var2 != var1.major || this.minor > var1.minor) {
         var3 = false;
      }

      return var3;
   }

   public final int[] toArray() {
      return this.numbers;
   }

   @Override
   public String toString() {
      int[] var5 = this.toArray();
      ArrayList var6 = new ArrayList();

      for (int var4 : var5) {
         boolean var2;
         if (var4 != -1) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            break;
         }

         var6.add(var4);
      }

      List var7 = var6;
      String var8;
      if (var7.isEmpty()) {
         var8 = "unknown";
      } else {
         var8 = CollectionsKt.joinToString$default(var7, ".", null, null, 0, null, null, 62, null);
      }

      return var8;
   }

   public static final class Companion {
      private Companion() {
      }
   }
}
