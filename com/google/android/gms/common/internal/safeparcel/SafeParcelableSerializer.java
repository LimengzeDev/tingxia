package com.google.android.gms.common.internal.safeparcel;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable.Creator;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.internal.common.zzag;
import java.util.ArrayList;
import java.util.Iterator;

public final class SafeParcelableSerializer {
   private SafeParcelableSerializer() {
   }

   public static <T extends SafeParcelable> T deserializeFromBytes(byte[] var0, Creator<T> var1) {
      Preconditions.checkNotNull(var1);
      Parcel var2 = Parcel.obtain();
      var2.unmarshall(var0, 0, var0.length);
      var2.setDataPosition(0);
      SafeParcelable var3 = (SafeParcelable)var1.createFromParcel(var2);
      var2.recycle();
      return (T)var3;
   }

   public static <T extends SafeParcelable> T deserializeFromIntentExtra(Intent var0, String var1, Creator<T> var2) {
      byte[] var3 = var0.getByteArrayExtra(var1);
      return var3 == null ? null : deserializeFromBytes(var3, var2);
   }

   public static <T extends SafeParcelable> T deserializeFromString(String var0, Creator<T> var1) {
      return deserializeFromBytes(Base64Utils.decodeUrlSafe(var0), var1);
   }

   @Deprecated
   public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromBundle(Bundle var0, String var1, Creator<T> var2) {
      ArrayList var6 = (ArrayList)var0.getSerializable(var1);
      if (var6 == null) {
         return null;
      } else {
         ArrayList var5 = new ArrayList(var6.size());
         int var4 = var6.size();

         for (int var3 = 0; var3 < var4; var3++) {
            var5.add(deserializeFromBytes((byte[])var6.get(var3), var2));
         }

         return var5;
      }
   }

   public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromBundleSafe(Bundle var0, String var1, Creator<T> var2) {
      return deserializeIterableFromBytes(var0.getByteArray(var1), var2);
   }

   public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromBytes(byte[] var0, Creator<T> var1) {
      if (var0 == null) {
         return null;
      } else {
         int var2 = var0.length;
         Parcel var3 = Parcel.obtain();
         var3.unmarshall(var0, 0, var2);
         var3.setDataPosition(0);

         try {
            var6 = new ArrayList();
            var3.readTypedList(var6, var1);
         } finally {
            var3.recycle();
         }

         return var6;
      }
   }

   @Deprecated
   public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromIntentExtra(Intent var0, String var1, Creator<T> var2) {
      ArrayList var6 = (ArrayList)var0.getSerializableExtra(var1);
      if (var6 == null) {
         return null;
      } else {
         ArrayList var5 = new ArrayList(var6.size());
         int var4 = var6.size();

         for (int var3 = 0; var3 < var4; var3++) {
            var5.add(deserializeFromBytes((byte[])var6.get(var3), var2));
         }

         return var5;
      }
   }

   public static <T extends SafeParcelable> ArrayList<T> deserializeIterableFromIntentExtraSafe(Intent var0, String var1, Creator<T> var2) {
      return deserializeIterableFromBytes(var0.getByteArrayExtra(var1), var2);
   }

   @Deprecated
   public static <T extends SafeParcelable> void serializeIterableToBundle(Iterable<T> var0, Bundle var1, String var2) {
      ArrayList var3 = new ArrayList();
      Iterator var4 = var0.iterator();

      while (var4.hasNext()) {
         var3.add(serializeToBytes((T)var4.next()));
      }

      var1.putSerializable(var2, var3);
   }

   public static <T extends SafeParcelable> void serializeIterableToBundleSafe(Iterable<T> var0, Bundle var1, String var2) {
      var1.putByteArray(var2, zza(var0));
   }

   @Deprecated
   public static <T extends SafeParcelable> void serializeIterableToIntentExtra(Iterable<T> var0, Intent var1, String var2) {
      ArrayList var3 = new ArrayList();
      Iterator var4 = var0.iterator();

      while (var4.hasNext()) {
         var3.add(serializeToBytes((T)var4.next()));
      }

      var1.putExtra(var2, var3);
   }

   public static <T extends SafeParcelable> void serializeIterableToIntentExtraSafe(Iterable<T> var0, Intent var1, String var2) {
      var1.putExtra(var2, zza(var0));
   }

   public static <T extends SafeParcelable> byte[] serializeToBytes(T var0) {
      Parcel var1 = Parcel.obtain();
      var0.writeToParcel(var1, 0);
      byte[] var2 = var1.marshall();
      var1.recycle();
      return var2;
   }

   public static <T extends SafeParcelable> void serializeToIntentExtra(T var0, Intent var1, String var2) {
      var1.putExtra(var2, serializeToBytes(var0));
   }

   public static <T extends SafeParcelable> String serializeToString(T var0) {
      return Base64Utils.encodeUrlSafe(serializeToBytes(var0));
   }

   private static <T extends SafeParcelable> byte[] zza(Iterable<T> var0) {
      Parcel var1 = Parcel.obtain();

      try {
         var1.writeTypedList(zzag.zzj(var0));
         var4 = var1.marshall();
      } finally {
         var1.recycle();
      }

      return var4;
   }
}
