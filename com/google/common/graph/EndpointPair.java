package com.google.common.graph;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Iterators;
import com.google.common.collect.UnmodifiableIterator;
import com.google.errorprone.annotations.Immutable;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
@Immutable(
   containerOf = {"N"}
)
public abstract class EndpointPair<N> implements Iterable<N> {
   private final N nodeU;
   private final N nodeV;

   private EndpointPair(N var1, N var2) {
      this.nodeU = Preconditions.checkNotNull((N)var1);
      this.nodeV = Preconditions.checkNotNull((N)var2);
   }

   static <N> EndpointPair<N> of(Graph<?> var0, N var1, N var2) {
      EndpointPair var3;
      if (var0.isDirected()) {
         var3 = ordered(var1, var2);
      } else {
         var3 = unordered(var1, var2);
      }

      return var3;
   }

   static <N> EndpointPair<N> of(Network<?, ?> var0, N var1, N var2) {
      EndpointPair var3;
      if (var0.isDirected()) {
         var3 = ordered(var1, var2);
      } else {
         var3 = unordered(var1, var2);
      }

      return var3;
   }

   public static <N> EndpointPair<N> ordered(N var0, N var1) {
      return new EndpointPair.Ordered<>(var0, var1);
   }

   public static <N> EndpointPair<N> unordered(N var0, N var1) {
      return new EndpointPair.Unordered<>(var1, var0);
   }

   public final N adjacentNode(N var1) {
      if (var1.equals(this.nodeU)) {
         return this.nodeV;
      } else if (var1.equals(this.nodeV)) {
         return this.nodeU;
      } else {
         String var2 = String.valueOf(this);
         String var3 = String.valueOf(var1);
         var1 = new StringBuilder(String.valueOf(var2).length() + 36 + String.valueOf(var3).length());
         var1.append("EndpointPair ");
         var1.append(var2);
         var1.append(" does not contain node ");
         var1.append(var3);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   @Override
   public abstract boolean equals(@CheckForNull Object var1);

   @Override
   public abstract int hashCode();

   public abstract boolean isOrdered();

   public final UnmodifiableIterator<N> iterator() {
      return Iterators.forArray(this.nodeU, this.nodeV);
   }

   public final N nodeU() {
      return this.nodeU;
   }

   public final N nodeV() {
      return this.nodeV;
   }

   public abstract N source();

   public abstract N target();

   private static final class Ordered<N> extends EndpointPair<N> {
      private Ordered(N var1, N var2) {
         super(var1, var2);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var2 = true;
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof EndpointPair)) {
            return false;
         } else {
            var1 = var1;
            if (this.isOrdered() != var1.isOrdered()) {
               return false;
            } else {
               if (!this.source().equals(var1.source()) || !this.target().equals(var1.target())) {
                  var2 = false;
               }

               return var2;
            }
         }
      }

      @Override
      public int hashCode() {
         return Objects.hashCode(this.source(), this.target());
      }

      @Override
      public boolean isOrdered() {
         return true;
      }

      @Override
      public N source() {
         return this.nodeU();
      }

      @Override
      public N target() {
         return this.nodeV();
      }

      @Override
      public String toString() {
         String var3 = String.valueOf(this.source());
         String var2 = String.valueOf(this.target());
         StringBuilder var1 = new StringBuilder(String.valueOf(var3).length() + 6 + String.valueOf(var2).length());
         var1.append("<");
         var1.append(var3);
         var1.append(" -> ");
         var1.append(var2);
         var1.append(">");
         return var1.toString();
      }
   }

   private static final class Unordered<N> extends EndpointPair<N> {
      private Unordered(N var1, N var2) {
         super(var1, var2);
      }

      @Override
      public boolean equals(@CheckForNull Object var1) {
         boolean var2 = true;
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof EndpointPair)) {
            return false;
         } else {
            var1 = var1;
            if (this.isOrdered() != var1.isOrdered()) {
               return false;
            } else if (this.nodeU().equals(var1.nodeU())) {
               return this.nodeV().equals(var1.nodeV());
            } else {
               if (!this.nodeU().equals(var1.nodeV()) || !this.nodeV().equals(var1.nodeU())) {
                  var2 = false;
               }

               return var2;
            }
         }
      }

      @Override
      public int hashCode() {
         return this.nodeU().hashCode() + this.nodeV().hashCode();
      }

      @Override
      public boolean isOrdered() {
         return false;
      }

      @Override
      public N source() {
         throw new UnsupportedOperationException(
            "Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't."
         );
      }

      @Override
      public N target() {
         throw new UnsupportedOperationException(
            "Cannot call source()/target() on a EndpointPair from an undirected graph. Consider calling adjacentNode(node) if you already have a node, or nodeU()/nodeV() if you don't."
         );
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.nodeU());
         String var3 = String.valueOf(this.nodeV());
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 4 + String.valueOf(var3).length());
         var1.append("[");
         var1.append(var2);
         var1.append(", ");
         var1.append(var3);
         var1.append("]");
         return var1.toString();
      }
   }
}
