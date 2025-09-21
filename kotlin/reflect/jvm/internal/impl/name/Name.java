package kotlin.reflect.jvm.internal.impl.name;

public final class Name implements Comparable<Name> {
   private final String name;
   private final boolean special;

   private Name(String var1, boolean var2) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      super();
      this.name = var1;
      this.special = var2;
   }

   public static Name guessByFirstCharacter(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(6);
      }

      return var0.startsWith("<") ? special(var0) : identifier(var0);
   }

   public static Name identifier(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      return new Name(var0, false);
   }

   public static boolean isValidIdentifier(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      if (!var0.isEmpty() && !var0.startsWith("<")) {
         for (int var1 = 0; var1 < var0.length(); var1++) {
            char var2 = var0.charAt(var1);
            if (var2 == '.' || var2 == '/' || var2 == '\\') {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static Name special(String var0) {
      if (var0 == null) {
         $$$reportNull$$$0(5);
      }

      if (var0.startsWith("<")) {
         return new Name(var0, true);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("special name must start with '<': ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public String asString() {
      String var1 = this.name;
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      return var1;
   }

   public int compareTo(Name var1) {
      return this.name.compareTo(var1.name);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof Name)) {
         return false;
      } else {
         var1 = var1;
         return this.special != var1.special ? false : this.name.equals(var1.name);
      }
   }

   public String getIdentifier() {
      if (!this.special) {
         String var2 = this.asString();
         if (var2 == null) {
            $$$reportNull$$$0(2);
         }

         return var2;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("not identifier: ");
         var1.append(this);
         throw new IllegalStateException(var1.toString());
      }
   }

   @Override
   public int hashCode() {
      return this.name.hashCode() * 31 + this.special;
   }

   public boolean isSpecial() {
      return this.special;
   }

   @Override
   public String toString() {
      return this.name;
   }
}
