package com.google.android.exoplayer2.source.dash.manifest;

public final class UtcTimingElement {
   public final String schemeIdUri;
   public final String value;

   public UtcTimingElement(String var1, String var2) {
      this.schemeIdUri = var1;
      this.value = var2;
   }

   @Override
   public String toString() {
      String var2 = this.schemeIdUri;
      String var1 = this.value;
      StringBuilder var3 = new StringBuilder(String.valueOf(var2).length() + 2 + String.valueOf(var1).length());
      var3.append(var2);
      var3.append(", ");
      var3.append(var1);
      return var3.toString();
   }
}
