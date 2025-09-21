package androidx.constraintlayout.core.parser;

import java.util.Iterator;

public class CLObject extends CLContainer implements Iterable<CLKey> {
   public CLObject(char[] var1) {
      super(var1);
   }

   public static CLObject allocate(char[] var0) {
      return new CLObject(var0);
   }

   @Override
   public Iterator iterator() {
      return new CLObject.CLObjectIterator(this, this);
   }

   public String toFormattedJSON() {
      return this.toFormattedJSON(0, 0);
   }

   @Override
   public String toFormattedJSON(int var1, int var2) {
      StringBuilder var5 = new StringBuilder(this.getDebugName());
      var5.append("{\n");
      Iterator var6 = this.mElements.iterator();
      boolean var3 = true;

      while (var6.hasNext()) {
         CLElement var4 = (CLElement)var6.next();
         if (!var3) {
            var5.append(",\n");
         } else {
            var3 = false;
         }

         var5.append(var4.toFormattedJSON(BASE_INDENT + var1, var2 - 1));
      }

      var5.append("\n");
      this.addIndent(var5, var1);
      var5.append("}");
      return var5.toString();
   }

   @Override
   public String toJSON() {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.getDebugName());
      var2.append("{ ");
      StringBuilder var3 = new StringBuilder(var2.toString());
      Iterator var4 = this.mElements.iterator();
      boolean var1 = true;

      while (var4.hasNext()) {
         CLElement var5 = (CLElement)var4.next();
         if (!var1) {
            var3.append(", ");
         } else {
            var1 = false;
         }

         var3.append(var5.toJSON());
      }

      var3.append(" }");
      return var3.toString();
   }

   private class CLObjectIterator implements Iterator {
      int index;
      CLObject myObject;
      final CLObject this$0;

      public CLObjectIterator(CLObject var1, CLObject var2) {
         this.this$0 = var1;
         this.index = 0;
         this.myObject = var2;
      }

      @Override
      public boolean hasNext() {
         boolean var1;
         if (this.index < this.myObject.size()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      @Override
      public Object next() {
         CLKey var1 = (CLKey)this.myObject.mElements.get(this.index);
         this.index++;
         return var1;
      }
   }
}
