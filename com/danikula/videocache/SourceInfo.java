package com.danikula.videocache;

public class SourceInfo {
   public final long length;
   public final String mime;
   public final String url;

   public SourceInfo(String var1, long var2, String var4) {
      this.url = var1;
      this.length = var2;
      this.mime = var4;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("SourceInfo{url='");
      var1.append(this.url);
      var1.append('\'');
      var1.append(", length=");
      var1.append(this.length);
      var1.append(", mime='");
      var1.append(this.mime);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
