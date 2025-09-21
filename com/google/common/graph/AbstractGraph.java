package com.google.common.graph;

import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public abstract class AbstractGraph<N> extends AbstractBaseGraph<N> implements Graph<N> {
   @Override
   public final boolean equals(@CheckForNull Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Graph)) {
         return false;
      } else {
         var1 = var1;
         if (this.isDirected() != var1.isDirected() || !this.nodes().equals(var1.nodes()) || !this.edges().equals(var1.edges())) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public final int hashCode() {
      return this.edges().hashCode();
   }

   @Override
   public String toString() {
      boolean var1 = this.isDirected();
      boolean var2 = this.allowsSelfLoops();
      String var4 = String.valueOf(this.nodes());
      String var5 = String.valueOf(this.edges());
      StringBuilder var3 = new StringBuilder(String.valueOf(var4).length() + 59 + String.valueOf(var5).length());
      var3.append("isDirected: ");
      var3.append(var1);
      var3.append(", allowsSelfLoops: ");
      var3.append(var2);
      var3.append(", nodes: ");
      var3.append(var4);
      var3.append(", edges: ");
      var3.append(var5);
      return var3.toString();
   }
}
