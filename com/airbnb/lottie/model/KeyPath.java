package com.airbnb.lottie.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class KeyPath {
   public static final KeyPath COMPOSITION = new KeyPath("COMPOSITION");
   private final List<String> keys;
   private KeyPathElement resolvedElement;

   private KeyPath(KeyPath var1) {
      this.keys = new ArrayList<>(var1.keys);
      this.resolvedElement = var1.resolvedElement;
   }

   public KeyPath(String... var1) {
      this.keys = Arrays.asList(var1);
   }

   private boolean endsWithGlobstar() {
      List var1 = this.keys;
      return ((String)var1.get(var1.size() - 1)).equals("**");
   }

   private boolean isContainer(String var1) {
      return "__container".equals(var1);
   }

   public KeyPath addKey(String var1) {
      KeyPath var2 = new KeyPath(this);
      var2.keys.add(var1);
      return var2;
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         KeyPath var3 = (KeyPath)var1;
         if (!this.keys.equals(var3.keys)) {
            return false;
         } else {
            var1 = this.resolvedElement;
            KeyPathElement var5 = var3.resolvedElement;
            if (var1 != null) {
               var2 = var1.equals(var5);
            } else if (var5 != null) {
               var2 = false;
            }

            return var2;
         }
      } else {
         return false;
      }
   }

   public boolean fullyResolvesTo(String var1, int var2) {
      int var3 = this.keys.size();
      boolean var6 = false;
      boolean var7 = false;
      if (var2 >= var3) {
         return false;
      } else {
         boolean var10;
         if (var2 == this.keys.size() - 1) {
            var10 = true;
         } else {
            var10 = false;
         }

         String var8 = this.keys.get(var2);
         if (!var8.equals("**")) {
            boolean var11;
            if (!var8.equals(var1) && !var8.equals("*")) {
               var11 = false;
            } else {
               var11 = true;
            }

            if (!var10) {
               if (var2 != this.keys.size() - 2) {
                  return var7;
               }

               if (!this.endsWithGlobstar()) {
                  return var7;
               }
            }

            boolean var12 = var7;
            if (var11) {
               var12 = true;
            }

            return var12;
         } else {
            boolean var4;
            if (!var10 && this.keys.get(var2 + 1).equals(var1)) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (!var4) {
               if (var10) {
                  return true;
               } else {
                  var2++;
                  return var2 < this.keys.size() - 1 ? false : this.keys.get(var2).equals(var1);
               }
            } else {
               if (var2 != this.keys.size() - 2) {
                  if (var2 != this.keys.size() - 3) {
                     return var6;
                  }

                  if (!this.endsWithGlobstar()) {
                     return var6;
                  }
               }

               return true;
            }
         }
      }
   }

   public KeyPathElement getResolvedElement() {
      return this.resolvedElement;
   }

   @Override
   public int hashCode() {
      int var2 = this.keys.hashCode();
      KeyPathElement var3 = this.resolvedElement;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      return var2 * 31 + var1;
   }

   public int incrementDepthBy(String var1, int var2) {
      if (this.isContainer(var1)) {
         return 0;
      } else if (!this.keys.get(var2).equals("**")) {
         return 1;
      } else if (var2 == this.keys.size() - 1) {
         return 0;
      } else {
         return this.keys.get(var2 + 1).equals(var1) ? 2 : 0;
      }
   }

   public String keysToString() {
      return this.keys.toString();
   }

   public boolean matches(String var1, int var2) {
      if (this.isContainer(var1)) {
         return true;
      } else {
         return var2 >= this.keys.size() ? false : this.keys.get(var2).equals(var1) || this.keys.get(var2).equals("**") || this.keys.get(var2).equals("*");
      }
   }

   public boolean propagateToChildren(String var1, int var2) {
      boolean var3 = "__container".equals(var1);
      boolean var4 = true;
      if (var3) {
         return true;
      } else {
         var3 = var4;
         if (var2 >= this.keys.size() - 1) {
            if (this.keys.get(var2).equals("**")) {
               var3 = var4;
            } else {
               var3 = false;
            }
         }

         return var3;
      }
   }

   public KeyPath resolve(KeyPathElement var1) {
      KeyPath var2 = new KeyPath(this);
      var2.resolvedElement = var1;
      return var2;
   }

   @Override
   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append("KeyPath{keys=");
      var2.append(this.keys);
      var2.append(",resolved=");
      boolean var1;
      if (this.resolvedElement != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      var2.append(var1);
      var2.append('}');
      return var2.toString();
   }
}
