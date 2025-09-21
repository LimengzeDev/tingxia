package kotlin.reflect.jvm.internal.impl.metadata.builtins;

import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

public final class BuiltInsBinaryVersion extends BinaryVersion {
   public static final BuiltInsBinaryVersion.Companion Companion = new BuiltInsBinaryVersion.Companion(null);
   public static final BuiltInsBinaryVersion INSTANCE = new BuiltInsBinaryVersion(1, 0, 7);
   public static final BuiltInsBinaryVersion INVALID_VERSION = new BuiltInsBinaryVersion();

   public BuiltInsBinaryVersion(int... var1) {
      Intrinsics.checkNotNullParameter(var1, "numbers");
      int[] var2 = new int[var1.length];
      System.arraycopy(var1, 0, var2, 0, var1.length);
      super(var2);
   }

   public boolean isCompatible() {
      return this.isCompatibleTo(INSTANCE);
   }

   public static final class Companion {
      private Companion() {
      }

      public final BuiltInsBinaryVersion readFrom(InputStream var1) {
         Intrinsics.checkNotNullParameter(var1, "stream");
         DataInputStream var2 = new DataInputStream(var1);
         Iterable var3 = new IntRange(1, var2.readInt());
         Collection var4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var3, 10));
         Iterator var7 = var3.iterator();

         while (var7.hasNext()) {
            ((IntIterator)var7).nextInt();
            var4.add(var2.readInt());
         }

         int[] var6 = CollectionsKt.toIntArray(var4);
         int[] var5 = new int[var6.length];
         System.arraycopy(var6, 0, var5, 0, var6.length);
         return new BuiltInsBinaryVersion(var5);
      }
   }
}
