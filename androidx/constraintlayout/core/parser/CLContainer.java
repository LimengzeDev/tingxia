package androidx.constraintlayout.core.parser;

import java.io.PrintStream;
import java.util.ArrayList;

public class CLContainer extends CLElement {
   ArrayList<CLElement> mElements = new ArrayList<>();

   public CLContainer(char[] var1) {
      super(var1);
   }

   public static CLElement allocate(char[] var0) {
      return new CLContainer(var0);
   }

   public void add(CLElement var1) {
      this.mElements.add(var1);
      if (CLParser.DEBUG) {
         PrintStream var3 = System.out;
         StringBuilder var2 = new StringBuilder();
         var2.append("added element ");
         var2.append(var1);
         var2.append(" to ");
         var2.append(this);
         var3.println(var2.toString());
      }
   }

   public CLElement get(int var1) throws CLParsingException {
      if (var1 >= 0 && var1 < this.mElements.size()) {
         return this.mElements.get(var1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("no element at index ");
         var2.append(var1);
         throw new CLParsingException(var2.toString(), this);
      }
   }

   public CLElement get(String var1) throws CLParsingException {
      for (CLKey var3 : this.mElements) {
         if (var3.content().equals(var1)) {
            return var3.getValue();
         }
      }

      StringBuilder var4 = new StringBuilder();
      var4.append("no element for key <");
      var4.append(var1);
      var4.append(">");
      throw new CLParsingException(var4.toString(), this);
   }

   public CLArray getArray(int var1) throws CLParsingException {
      CLElement var2 = this.get(var1);
      if (var2 instanceof CLArray) {
         return (CLArray)var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("no array at index ");
         var3.append(var1);
         throw new CLParsingException(var3.toString(), this);
      }
   }

   public CLArray getArray(String var1) throws CLParsingException {
      CLElement var3 = this.get(var1);
      if (var3 instanceof CLArray) {
         return (CLArray)var3;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("no array found for key <");
         var2.append(var1);
         var2.append(">, found [");
         var2.append(var3.getStrClass());
         var2.append("] : ");
         var2.append(var3);
         throw new CLParsingException(var2.toString(), this);
      }
   }

   public CLArray getArrayOrNull(String var1) {
      CLElement var2 = this.getOrNull(var1);
      return var2 instanceof CLArray ? (CLArray)var2 : null;
   }

   public boolean getBoolean(int var1) throws CLParsingException {
      CLElement var2 = this.get(var1);
      if (var2 instanceof CLToken) {
         return ((CLToken)var2).getBoolean();
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("no boolean at index ");
         var3.append(var1);
         throw new CLParsingException(var3.toString(), this);
      }
   }

   public boolean getBoolean(String var1) throws CLParsingException {
      CLElement var3 = this.get(var1);
      if (var3 instanceof CLToken) {
         return ((CLToken)var3).getBoolean();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("no boolean found for key <");
         var2.append(var1);
         var2.append(">, found [");
         var2.append(var3.getStrClass());
         var2.append("] : ");
         var2.append(var3);
         throw new CLParsingException(var2.toString(), this);
      }
   }

   public float getFloat(int var1) throws CLParsingException {
      CLElement var2 = this.get(var1);
      if (var2 != null) {
         return var2.getFloat();
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("no float at index ");
         var3.append(var1);
         throw new CLParsingException(var3.toString(), this);
      }
   }

   public float getFloat(String var1) throws CLParsingException {
      CLElement var3 = this.get(var1);
      if (var3 != null) {
         return var3.getFloat();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("no float found for key <");
         var2.append(var1);
         var2.append(">, found [");
         var2.append(var3.getStrClass());
         var2.append("] : ");
         var2.append(var3);
         throw new CLParsingException(var2.toString(), this);
      }
   }

   public float getFloatOrNaN(String var1) {
      CLElement var2 = this.getOrNull(var1);
      return var2 instanceof CLNumber ? var2.getFloat() : Float.NaN;
   }

   public int getInt(int var1) throws CLParsingException {
      CLElement var2 = this.get(var1);
      if (var2 != null) {
         return var2.getInt();
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("no int at index ");
         var3.append(var1);
         throw new CLParsingException(var3.toString(), this);
      }
   }

   public int getInt(String var1) throws CLParsingException {
      CLElement var3 = this.get(var1);
      if (var3 != null) {
         return var3.getInt();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("no int found for key <");
         var2.append(var1);
         var2.append(">, found [");
         var2.append(var3.getStrClass());
         var2.append("] : ");
         var2.append(var3);
         throw new CLParsingException(var2.toString(), this);
      }
   }

   public CLObject getObject(int var1) throws CLParsingException {
      CLElement var2 = this.get(var1);
      if (var2 instanceof CLObject) {
         return (CLObject)var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("no object at index ");
         var3.append(var1);
         throw new CLParsingException(var3.toString(), this);
      }
   }

   public CLObject getObject(String var1) throws CLParsingException {
      CLElement var2 = this.get(var1);
      if (var2 instanceof CLObject) {
         return (CLObject)var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("no object found for key <");
         var3.append(var1);
         var3.append(">, found [");
         var3.append(var2.getStrClass());
         var3.append("] : ");
         var3.append(var2);
         throw new CLParsingException(var3.toString(), this);
      }
   }

   public CLObject getObjectOrNull(String var1) {
      CLElement var2 = this.getOrNull(var1);
      return var2 instanceof CLObject ? (CLObject)var2 : null;
   }

   public CLElement getOrNull(int var1) {
      return var1 >= 0 && var1 < this.mElements.size() ? this.mElements.get(var1) : null;
   }

   public CLElement getOrNull(String var1) {
      for (CLKey var3 : this.mElements) {
         if (var3.content().equals(var1)) {
            return var3.getValue();
         }
      }

      return null;
   }

   public String getString(int var1) throws CLParsingException {
      CLElement var2 = this.get(var1);
      if (var2 instanceof CLString) {
         return var2.content();
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("no string at index ");
         var3.append(var1);
         throw new CLParsingException(var3.toString(), this);
      }
   }

   public String getString(String var1) throws CLParsingException {
      CLElement var3 = this.get(var1);
      if (var3 instanceof CLString) {
         return var3.content();
      } else {
         String var2 = null;
         if (var3 != null) {
            var2 = var3.getStrClass();
         }

         StringBuilder var4 = new StringBuilder();
         var4.append("no string found for key <");
         var4.append(var1);
         var4.append(">, found [");
         var4.append(var2);
         var4.append("] : ");
         var4.append(var3);
         throw new CLParsingException(var4.toString(), this);
      }
   }

   public String getStringOrNull(int var1) {
      CLElement var2 = this.getOrNull(var1);
      return var2 instanceof CLString ? var2.content() : null;
   }

   public String getStringOrNull(String var1) {
      CLElement var2 = this.getOrNull(var1);
      return var2 instanceof CLString ? var2.content() : null;
   }

   public boolean has(String var1) {
      for (CLElement var3 : this.mElements) {
         if (var3 instanceof CLKey && ((CLKey)var3).content().equals(var1)) {
            return true;
         }
      }

      return false;
   }

   public ArrayList<String> names() {
      ArrayList var1 = new ArrayList();

      for (CLElement var3 : this.mElements) {
         if (var3 instanceof CLKey) {
            var1.add(((CLKey)var3).content());
         }
      }

      return var1;
   }

   public void put(String var1, CLElement var2) {
      for (CLKey var4 : this.mElements) {
         if (var4.content().equals(var1)) {
            var4.set(var2);
            return;
         }
      }

      CLKey var5 = (CLKey)CLKey.allocate(var1, var2);
      this.mElements.add(var5);
   }

   public void putNumber(String var1, float var2) {
      this.put(var1, new CLNumber(var2));
   }

   public void remove(String var1) {
      ArrayList var3 = new ArrayList();

      for (CLElement var4 : this.mElements) {
         if (((CLKey)var4).content().equals(var1)) {
            var3.add(var4);
         }
      }

      for (CLElement var5 : var3) {
         this.mElements.remove(var5);
      }
   }

   public int size() {
      return this.mElements.size();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();

      for (CLElement var2 : this.mElements) {
         if (var1.length() > 0) {
            var1.append("; ");
         }

         var1.append(var2);
      }

      StringBuilder var4 = new StringBuilder();
      var4.append(super.toString());
      var4.append(" = <");
      var4.append((Object)var1);
      var4.append(" >");
      return var4.toString();
   }
}
