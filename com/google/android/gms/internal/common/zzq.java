package com.google.android.gms.internal.common;

import javax.annotation.CheckForNull;

public final class zzq {
   static final CharSequence zza(@CheckForNull Object var0, String var1) {
      var0.getClass();
      if (var0 instanceof CharSequence) {
         var0 = (CharSequence)var0;
      } else {
         var0 = var0.toString();
      }

      return (CharSequence)var0;
   }
}
