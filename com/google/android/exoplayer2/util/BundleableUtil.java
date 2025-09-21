package com.google.android.exoplayer2.util;

import android.os.Bundle;
import android.util.SparseArray;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Bundleable.Creator;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class BundleableUtil {
   private BundleableUtil() {
   }

   public static void ensureClassLoader(Bundle var0) {
      if (var0 != null) {
         var0.setClassLoader(Util.castNonNull(BundleableUtil.class.getClassLoader()));
      }
   }

   public static <T extends Bundleable> ImmutableList<T> fromBundleList(Creator<T> var0, List<Bundle> var1) {
      ImmutableList.Builder var3 = ImmutableList.builder();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         var3.add(var0.fromBundle(Assertions.checkNotNull((Bundle)var1.get(var2))));
      }

      return var3.build();
   }

   public static <T extends Bundleable> List<T> fromBundleNullableList(Creator<T> var0, List<Bundle> var1, List<T> var2) {
      if (var1 != null) {
         var2 = fromBundleList(var0, var1);
      }

      return (List<T>)var2;
   }

   public static <T extends Bundleable> SparseArray<T> fromBundleNullableSparseArray(Creator<T> var0, SparseArray<Bundle> var1, SparseArray<T> var2) {
      if (var1 == null) {
         return var2;
      } else {
         var2 = new SparseArray(var1.size());

         for (int var3 = 0; var3 < var1.size(); var3++) {
            var2.put(var1.keyAt(var3), var0.fromBundle((Bundle)var1.valueAt(var3)));
         }

         return var2;
      }
   }

   public static <T extends Bundleable> T fromNullableBundle(Creator<T> var0, Bundle var1) {
      Bundleable var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = var0.fromBundle(var1);
      }

      return (T)var2;
   }

   public static <T extends Bundleable> T fromNullableBundle(Creator<T> var0, Bundle var1, T var2) {
      if (var1 != null) {
         var2 = var0.fromBundle(var1);
      }

      return (T)var2;
   }

   public static <T extends Bundleable> ArrayList<Bundle> toBundleArrayList(Collection<T> var0) {
      ArrayList var1 = new ArrayList(var0.size());
      Iterator var2 = var0.iterator();

      while (var2.hasNext()) {
         var1.add(((Bundleable)var2.next()).toBundle());
      }

      return var1;
   }

   public static <T extends Bundleable> ImmutableList<Bundle> toBundleList(List<T> var0) {
      ImmutableList.Builder var2 = ImmutableList.builder();

      for (int var1 = 0; var1 < var0.size(); var1++) {
         var2.add(((Bundleable)var0.get(var1)).toBundle());
      }

      return var2.build();
   }

   public static <T extends Bundleable> SparseArray<Bundle> toBundleSparseArray(SparseArray<T> var0) {
      SparseArray var2 = new SparseArray(var0.size());

      for (int var1 = 0; var1 < var0.size(); var1++) {
         var2.put(var0.keyAt(var1), ((Bundleable)var0.valueAt(var1)).toBundle());
      }

      return var2;
   }

   public static Bundle toNullableBundle(Bundleable var0) {
      Bundle var1;
      if (var0 == null) {
         var1 = null;
      } else {
         var1 = var0.toBundle();
      }

      return var1;
   }
}
