package com.google.android.gms.internal.common;

import java.io.IOException;
import java.util.Iterator;

final class zzv implements Iterable<String> {
   final CharSequence zza;
   final zzx zzb;

   zzv(zzx var1, CharSequence var2) {
      this.zzb = var1;
      this.zza = var2;
   }

   @Override
   public final Iterator<String> iterator() {
      return zzx.zze(this.zzb, this.zza);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public final String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append('[');
      Iterator var1 = this.iterator();

      label29: {
         IOException var10000;
         label28: {
            try {
               if (!var1.hasNext()) {
                  break label29;
               }

               var2.append(zzq.zza(var1.next(), ", "));
            } catch (IOException var4) {
               var10000 = var4;
               boolean var10001 = false;
               break label28;
            }

            while (true) {
               try {
                  if (!var1.hasNext()) {
                     break label29;
                  }

                  var2.append(", ");
                  var2.append(zzq.zza(var1.next(), ", "));
               } catch (IOException var3) {
                  var10000 = var3;
                  boolean var6 = false;
                  break;
               }
            }
         }

         IOException var5 = var10000;
         throw new AssertionError(var5);
      }

      var2.append(']');
      return var2.toString();
   }
}
