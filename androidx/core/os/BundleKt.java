package androidx.core.os

import android.os.Bundle
import android.os.IBinder
import android.os.Parcelable
import android.os.Build.VERSION
import android.util.Size
import android.util.SizeF
import java.io.Serializable
import java.util.Objects

public fun bundleOf(vararg pairs: Pair<String, Any?>): Bundle {
   var var4: Bundle = new Bundle(var0.length);
   var var2: Int = var0.length;
   var var1: Int = 0;

   while (var1 < var2) {
      var var5: Pair = var0[var1];
      var1++;
      var var3: java.lang.String = var5.component1() as java.lang.String;
      var var11: Any = var5.component2();
      if (var11 == null) {
         var4.putString(var3, null);
      } else if (var11 is java.lang.Boolean) {
         var4.putBoolean(var3, var11 as java.lang.Boolean);
      } else if (var11 is java.lang.Byte) {
         var4.putByte(var3, (var11 as java.lang.Number).byteValue());
      } else if (var11 is Character) {
         var4.putChar(var3, var11 as Character);
      } else if (var11 is java.lang.Double) {
         var4.putDouble(var3, (var11 as java.lang.Number).doubleValue());
      } else if (var11 is java.lang.Float) {
         var4.putFloat(var3, (var11 as java.lang.Number).floatValue());
      } else if (var11 is Integer) {
         var4.putInt(var3, (var11 as java.lang.Number).intValue());
      } else if (var11 is java.lang.Long) {
         var4.putLong(var3, (var11 as java.lang.Number).longValue());
      } else if (var11 is java.lang.Short) {
         var4.putShort(var3, (var11 as java.lang.Number).shortValue());
      } else if (var11 is Bundle) {
         var4.putBundle(var3, var11 as Bundle);
      } else if (var11 is java.lang.CharSequence) {
         var4.putCharSequence(var3, var11 as java.lang.CharSequence);
      } else if (var11 is Parcelable) {
         var4.putParcelable(var3, var11 as Parcelable);
      } else if (var11 is boolean[]) {
         var4.putBooleanArray(var3, var11 as boolean[]);
      } else if (var11 is byte[]) {
         var4.putByteArray(var3, var11 as byte[]);
      } else if (var11 is char[]) {
         var4.putCharArray(var3, var11 as char[]);
      } else if (var11 is double[]) {
         var4.putDoubleArray(var3, var11 as double[]);
      } else if (var11 is float[]) {
         var4.putFloatArray(var3, var11 as float[]);
      } else if (var11 is int[]) {
         var4.putIntArray(var3, var11 as int[]);
      } else if (var11 is long[]) {
         var4.putLongArray(var3, var11 as long[]);
      } else if (var11 is short[]) {
         var4.putShortArray(var3, var11 as short[]);
      } else if (var11 is Object[]) {
         var var6: Class = var11.getClass().getComponentType();
         if (Parcelable.class.isAssignableFrom(var6)) {
            Objects.requireNonNull(var11, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
            var4.putParcelableArray(var3, var11 as Parcelable[]);
         } else if (java.lang.String.class.isAssignableFrom(var6)) {
            Objects.requireNonNull(var11, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
            var4.putStringArray(var3, var11 as java.lang.String[]);
         } else if (java.lang.CharSequence.class.isAssignableFrom(var6)) {
            Objects.requireNonNull(var11, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
            var4.putCharSequenceArray(var3, var11 as java.lang.CharSequence[]);
         } else {
            if (!Serializable.class.isAssignableFrom(var6)) {
               var var7: java.lang.String = var6.getCanonicalName();
               var var9: StringBuilder = new StringBuilder();
               var9.append("Illegal value array type ");
               var9.append((Object)var7);
               var9.append(" for key \"");
               var9.append(var3);
               var9.append('"');
               throw new IllegalArgumentException(var9.toString());
            }

            var4.putSerializable(var3, var11 as Serializable);
         }
      } else if (var11 is Serializable) {
         var4.putSerializable(var3, var11 as Serializable);
      } else if (VERSION.SDK_INT >= 18 && var11 is IBinder) {
         var4.putBinder(var3, var11 as IBinder);
      } else if (VERSION.SDK_INT < 21 || var11 !is Size) {
         if (VERSION.SDK_INT < 21 || var11 !is SizeF) {
            var var10: java.lang.String = var11.getClass().getCanonicalName();
            var var8: StringBuilder = new StringBuilder();
            var8.append("Illegal value type ");
            var8.append((Object)var10);
            var8.append(" for key \"");
            var8.append(var3);
            var8.append('"');
            throw new IllegalArgumentException(var8.toString());
         }

         var4.putSizeF(var3, var11 as SizeF);
      } else {
         var4.putSize(var3, var11 as Size);
      }
   }

   return var4;
}

