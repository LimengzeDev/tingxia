package com.google.firebase.components;

public final class Dependency {
   private final Class<?> anInterface;
   private final int injection;
   private final int type;

   private Dependency(Class<?> var1, int var2, int var3) {
      this.anInterface = Preconditions.checkNotNull(var1, "Null dependency anInterface.");
      this.type = var2;
      this.injection = var3;
   }

   public static Dependency deferred(Class<?> var0) {
      return new Dependency(var0, 0, 2);
   }

   private static String describeInjection(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 == 2) {
               return "deferred";
            } else {
               StringBuilder var1 = new StringBuilder();
               var1.append("Unsupported injection: ");
               var1.append(var0);
               throw new AssertionError(var1.toString());
            }
         } else {
            return "provider";
         }
      } else {
         return "direct";
      }
   }

   @Deprecated
   public static Dependency optional(Class<?> var0) {
      return new Dependency(var0, 0, 0);
   }

   public static Dependency optionalProvider(Class<?> var0) {
      return new Dependency(var0, 0, 1);
   }

   public static Dependency required(Class<?> var0) {
      return new Dependency(var0, 1, 0);
   }

   public static Dependency requiredProvider(Class<?> var0) {
      return new Dependency(var0, 1, 1);
   }

   public static Dependency setOf(Class<?> var0) {
      return new Dependency(var0, 2, 0);
   }

   public static Dependency setOfProvider(Class<?> var0) {
      return new Dependency(var0, 2, 1);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var4 = var1 instanceof Dependency;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         var1 = var1;
         var2 = var3;
         if (this.anInterface == var1.anInterface) {
            var2 = var3;
            if (this.type == var1.type) {
               var2 = var3;
               if (this.injection == var1.injection) {
                  var2 = true;
               }
            }
         }
      }

      return var2;
   }

   public Class<?> getInterface() {
      return this.anInterface;
   }

   @Override
   public int hashCode() {
      return ((this.anInterface.hashCode() ^ 1000003) * 1000003 ^ this.type) * 1000003 ^ this.injection;
   }

   public boolean isDeferred() {
      boolean var1;
      if (this.injection == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isDirectInjection() {
      boolean var1;
      if (this.injection == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isRequired() {
      int var1 = this.type;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   public boolean isSet() {
      boolean var1;
      if (this.type == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public String toString() {
      StringBuilder var3 = new StringBuilder("Dependency{anInterface=");
      var3.append(this.anInterface);
      var3.append(", type=");
      int var1 = this.type;
      String var2;
      if (var1 == 1) {
         var2 = "required";
      } else if (var1 == 0) {
         var2 = "optional";
      } else {
         var2 = "set";
      }

      var3.append(var2);
      var3.append(", injection=");
      var3.append(describeInjection(this.injection));
      var3.append("}");
      return var3.toString();
   }
}
