package com.google.android.exoplayer2.source;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Log;
import com.google.common.collect.Lists;
import java.util.Arrays;

public final class TrackGroup implements Bundleable {
   public static final Bundleable.Creator<TrackGroup> CREATOR = TrackGroup$$ExternalSyntheticLambda0.INSTANCE;
   private static final int FIELD_FORMATS = 0;
   private static final int FIELD_ID = 1;
   private static final String TAG = "TrackGroup";
   private final Format[] formats;
   private int hashCode;
   public final String id;
   public final int length;

   public TrackGroup(String var1, Format... var2) {
      boolean var3;
      if (var2.length > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkArgument(var3);
      this.id = var1;
      this.formats = var2;
      this.length = var2.length;
      this.verifyCorrectness();
   }

   public TrackGroup(Format... var1) {
      this("", var1);
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   private static void logErrorMessage(String var0, String var1, String var2, int var3) {
      StringBuilder var4 = new StringBuilder(String.valueOf(var0).length() + 78 + String.valueOf(var1).length() + String.valueOf(var2).length());
      var4.append("Different ");
      var4.append(var0);
      var4.append(" combined in one TrackGroup: '");
      var4.append(var1);
      var4.append("' (track 0) and '");
      var4.append(var2);
      var4.append("' (track ");
      var4.append(var3);
      var4.append(")");
      Log.e("TrackGroup", "", new IllegalStateException(var4.toString()));
   }

   private static String normalizeLanguage(String var0) {
      return var0 != null && !var0.equals("und") ? var0 : "";
   }

   private static int normalizeRoleFlags(int var0) {
      return var0 | 16384;
   }

   private void verifyCorrectness() {
      String var3 = normalizeLanguage(this.formats[0].language);
      int var2 = normalizeRoleFlags(this.formats[0].roleFlags);
      int var1 = 1;

      while (true) {
         Format[] var4 = this.formats;
         if (var1 >= var4.length) {
            return;
         }

         if (!var3.equals(normalizeLanguage(var4[var1].language))) {
            logErrorMessage("languages", this.formats[0].language, this.formats[var1].language, var1);
            return;
         }

         if (var2 != normalizeRoleFlags(this.formats[var1].roleFlags)) {
            logErrorMessage("role flags", Integer.toBinaryString(this.formats[0].roleFlags), Integer.toBinaryString(this.formats[var1].roleFlags), var1);
            return;
         }

         var1++;
      }
   }

   public TrackGroup copyWithId(String var1) {
      return new TrackGroup(var1, this.formats);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.length != var1.length || !this.id.equals(var1.id) || !Arrays.equals((Object[])this.formats, (Object[])var1.formats)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public Format getFormat(int var1) {
      return this.formats[var1];
   }

   @Override
   public int hashCode() {
      if (this.hashCode == 0) {
         this.hashCode = (527 + this.id.hashCode()) * 31 + Arrays.hashCode((Object[])this.formats);
      }

      return this.hashCode;
   }

   public int indexOf(Format var1) {
      int var2 = 0;

      while (true) {
         Format[] var3 = this.formats;
         if (var2 >= var3.length) {
            return -1;
         }

         if (var1 == var3[var2]) {
            return var2;
         }

         var2++;
      }
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putParcelableArrayList(keyForField(0), BundleableUtil.toBundleArrayList(Lists.newArrayList(this.formats)));
      var1.putString(keyForField(1), this.id);
      return var1;
   }
}
