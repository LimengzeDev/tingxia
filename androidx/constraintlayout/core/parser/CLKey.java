package androidx.constraintlayout.core.parser;

import java.util.ArrayList;

public class CLKey extends CLContainer {
   private static ArrayList<String> sections;

   static {
      ArrayList var0 = new ArrayList();
      sections = var0;
      var0.add("ConstraintSets");
      sections.add("Variables");
      sections.add("Generate");
      sections.add("Transitions");
      sections.add("KeyFrames");
      sections.add("KeyAttributes");
      sections.add("KeyPositions");
      sections.add("KeyCycles");
   }

   public CLKey(char[] var1) {
      super(var1);
   }

   public static CLElement allocate(String var0, CLElement var1) {
      CLKey var2 = new CLKey(var0.toCharArray());
      var2.setStart(0L);
      var2.setEnd((long)(var0.length() - 1));
      var2.set(var1);
      return var2;
   }

   public static CLElement allocate(char[] var0) {
      return new CLKey(var0);
   }

   public String getName() {
      return this.content();
   }

   public CLElement getValue() {
      return this.mElements.size() > 0 ? this.mElements.get(0) : null;
   }

   public void set(CLElement var1) {
      if (this.mElements.size() > 0) {
         this.mElements.set(0, var1);
      } else {
         this.mElements.add(var1);
      }
   }

   @Override
   protected String toFormattedJSON(int var1, int var2) {
      StringBuilder var4 = new StringBuilder(this.getDebugName());
      this.addIndent(var4, var1);
      String var3 = this.content();
      if (this.mElements.size() > 0) {
         var4.append(var3);
         var4.append(": ");
         if (sections.contains(var3)) {
            var2 = 3;
         }

         if (var2 > 0) {
            var4.append(this.mElements.get(0).toFormattedJSON(var1, var2 - 1));
         } else {
            var3 = this.mElements.get(0).toJSON();
            if (var3.length() + var1 < MAX_LINE) {
               var4.append(var3);
            } else {
               var4.append(this.mElements.get(0).toFormattedJSON(var1, var2 - 1));
            }
         }

         return var4.toString();
      } else {
         var4 = new StringBuilder();
         var4.append(var3);
         var4.append(": <> ");
         return var4.toString();
      }
   }

   @Override
   protected String toJSON() {
      if (this.mElements.size() > 0) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.getDebugName());
         var2.append(this.content());
         var2.append(": ");
         var2.append(this.mElements.get(0).toJSON());
         return var2.toString();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append(this.getDebugName());
         var1.append(this.content());
         var1.append(": <> ");
         return var1.toString();
      }
   }
}
