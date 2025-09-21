package com.google.android.gms.common.util;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;

public final class CrashUtils {
   private static final String[] zza = new String[]{"android.", "com.android.", "dalvik.", "java.", "javax."};

   public static boolean addDynamiteErrorToDropBox(Context var0, Throwable var1) {
      try {
         Preconditions.checkNotNull(var0);
         Preconditions.checkNotNull(var1);
      } catch (Exception var2) {
         Log.e("CrashUtils", "Error adding exception to DropBox!", var2);
      }

      return false;
   }
}
