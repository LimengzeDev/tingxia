package com.efs.sdk.base.protocol.file.section;

public abstract class AbsSection {
   public static final String SEP_LINE_BREAK = "linebreak";
   public static final String SEP_ORIGIN_LINE_BREAK = "\n";
   String name = "";
   String sep;
   String type;
   String version = "1.0";

   public AbsSection(String var1) {
      this.sep = "";
      this.type = var1;
   }

   public abstract String changeToStr();

   String getDeclarationLine() {
      StringBuilder var1 = new StringBuilder("section:");
      var1.append(this.name);
      var1.append(",");
      var1.append(this.type);
      var1.append(",");
      var1.append(this.version);
      var1.append(",");
      var1.append(this.sep);
      return var1.toString();
   }

   public void setSep(String var1) {
      if (var1.equals("\n")) {
         this.sep = "linebreak";
      } else {
         this.sep = var1;
      }
   }
}
