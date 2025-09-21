package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.util.Util;

public final class ProgramInformation {
   public final String copyright;
   public final String lang;
   public final String moreInformationURL;
   public final String source;
   public final String title;

   public ProgramInformation(String var1, String var2, String var3, String var4, String var5) {
      this.title = var1;
      this.source = var2;
      this.copyright = var3;
      this.moreInformationURL = var4;
      this.lang = var5;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ProgramInformation)) {
         return false;
      } else {
         var1 = var1;
         if (!Util.areEqual(this.title, var1.title)
            || !Util.areEqual(this.source, var1.source)
            || !Util.areEqual(this.copyright, var1.copyright)
            || !Util.areEqual(this.moreInformationURL, var1.moreInformationURL)
            || !Util.areEqual(this.lang, var1.lang)) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public int hashCode() {
      String var6 = this.title;
      int var5 = 0;
      int var1;
      if (var6 != null) {
         var1 = var6.hashCode();
      } else {
         var1 = 0;
      }

      var6 = this.source;
      int var2;
      if (var6 != null) {
         var2 = var6.hashCode();
      } else {
         var2 = 0;
      }

      var6 = this.copyright;
      int var3;
      if (var6 != null) {
         var3 = var6.hashCode();
      } else {
         var3 = 0;
      }

      var6 = this.moreInformationURL;
      int var4;
      if (var6 != null) {
         var4 = var6.hashCode();
      } else {
         var4 = 0;
      }

      var6 = this.lang;
      if (var6 != null) {
         var5 = var6.hashCode();
      }

      return ((((527 + var1) * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5;
   }
}
