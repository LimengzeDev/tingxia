package androidx.constraintlayout.core.parser;

import java.util.Iterator;

public class CLArray extends CLContainer {
   public CLArray(char[] var1) {
      super(var1);
   }

   public static CLElement allocate(char[] var0) {
      return new CLArray(var0);
   }

   @Override
   protected String toFormattedJSON(int var1, int var2) {
      StringBuilder var4 = new StringBuilder();
      String var5 = this.toJSON();
      if (var2 <= 0 && var5.length() + var1 < MAX_LINE) {
         var4.append(var5);
      } else {
         var4.append("[\n");
         Iterator var7 = this.mElements.iterator();
         boolean var3 = true;

         while (var7.hasNext()) {
            CLElement var6 = (CLElement)var7.next();
            if (!var3) {
               var4.append(",\n");
            } else {
               var3 = false;
            }

            this.addIndent(var4, BASE_INDENT + var1);
            var4.append(var6.toFormattedJSON(BASE_INDENT + var1, var2 - 1));
         }

         var4.append("\n");
         this.addIndent(var4, var1);
         var4.append("]");
      }

      return var4.toString();
   }

   @Override
   protected String toJSON() {
      StringBuilder var3 = new StringBuilder();
      var3.append(this.getDebugName());
      var3.append("[");
      StringBuilder var4 = new StringBuilder(var3.toString());
      boolean var2 = true;

      for (int var1 = 0; var1 < this.mElements.size(); var1++) {
         if (!var2) {
            var4.append(", ");
         } else {
            var2 = false;
         }

         var4.append(this.mElements.get(var1).toJSON());
      }

      var3 = new StringBuilder();
      var3.append((Object)var4);
      var3.append("]");
      return var3.toString();
   }
}
