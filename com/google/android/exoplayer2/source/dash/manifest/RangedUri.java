package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.util.UriUtil;

public final class RangedUri {
   private int hashCode;
   public final long length;
   private final String referenceUri;
   public final long start;

   public RangedUri(String var1, long var2, long var4) {
      String var6 = var1;
      if (var1 == null) {
         var6 = "";
      }

      this.referenceUri = var6;
      this.start = var2;
      this.length = var4;
   }

   public RangedUri attemptMerge(RangedUri var1, String var2) {
      String var11 = this.resolveUriString(var2);
      if (var1 != null && var11.equals(var1.resolveUriString(var2))) {
         long var7 = this.length;
         long var3 = -1L;
         if (var7 != -1L) {
            long var5 = this.start;
            if (var5 + var7 == var1.start) {
               long var13 = var1.length;
               if (var13 != -1L) {
                  var3 = var7 + var13;
               }

               return new RangedUri(var11, var5, var3);
            }
         }

         long var9 = var1.length;
         if (var9 != -1L) {
            long var12 = var1.start;
            if (var12 + var9 == this.start) {
               if (var7 != -1L) {
                  var3 = var9 + var7;
               }

               return new RangedUri(var11, var12, var3);
            }
         }
      }

      return null;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.start != var1.start || this.length != var1.length || !this.referenceUri.equals(var1.referenceUri)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      if (this.hashCode == 0) {
         this.hashCode = ((527 + (int)this.start) * 31 + (int)this.length) * 31 + this.referenceUri.hashCode();
      }

      return this.hashCode;
   }

   public Uri resolveUri(String var1) {
      return UriUtil.resolveToUri(var1, this.referenceUri);
   }

   public String resolveUriString(String var1) {
      return UriUtil.resolve(var1, this.referenceUri);
   }

   @Override
   public String toString() {
      String var6 = this.referenceUri;
      long var1 = this.start;
      long var3 = this.length;
      StringBuilder var5 = new StringBuilder(String.valueOf(var6).length() + 81);
      var5.append("RangedUri(referenceUri=");
      var5.append(var6);
      var5.append(", start=");
      var5.append(var1);
      var5.append(", length=");
      var5.append(var3);
      var5.append(")");
      return var5.toString();
   }
}
