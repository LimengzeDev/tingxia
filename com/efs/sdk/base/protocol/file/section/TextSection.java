package com.efs.sdk.base.protocol.file.section;

public class TextSection extends AbsSection {
   private String body;

   public TextSection(String var1) {
      super("text");
      this.name = var1;
   }

   @Override
   public String changeToStr() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getDeclarationLine());
      var1.append("\n");
      var1.append(this.body);
      var1.append("\n");
      return var1.toString();
   }

   public void setBody(String var1) {
      this.body = var1;
   }
}
