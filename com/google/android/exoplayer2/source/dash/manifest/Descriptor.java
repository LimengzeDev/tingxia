package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.util.Util;

public final class Descriptor {
   public final String id;
   public final String schemeIdUri;
   public final String value;

   public Descriptor(String var1, String var2, String var3) {
      this.schemeIdUri = var1;
      this.value = var2;
      this.id = var3;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!Util.areEqual(this.schemeIdUri, var1.schemeIdUri) || !Util.areEqual(this.value, var1.value) || !Util.areEqual(this.id, var1.id)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int var3 = this.schemeIdUri.hashCode();
      String var4 = this.value;
      int var2 = 0;
      int var1;
      if (var4 != null) {
         var1 = var4.hashCode();
      } else {
         var1 = 0;
      }

      var4 = this.id;
      if (var4 != null) {
         var2 = var4.hashCode();
      }

      return (var3 * 31 + var1) * 31 + var2;
   }
}
