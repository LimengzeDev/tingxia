package com.google.common.collect;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.io.Serializable;
import java.util.Comparator;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
final class GeneralRange<T> implements Serializable {
   private final Comparator<? super T> comparator;
   private final boolean hasLowerBound;
   private final boolean hasUpperBound;
   private final BoundType lowerBoundType;
   @CheckForNull
   private final T lowerEndpoint;
   @CheckForNull
   private transient GeneralRange<T> reverse;
   private final BoundType upperBoundType;
   @CheckForNull
   private final T upperEndpoint;

   private GeneralRange(Comparator<? super T> var1, boolean var2, @CheckForNull T var3, BoundType var4, boolean var5, @CheckForNull T var6, BoundType var7) {
      this.comparator = Preconditions.checkNotNull(var1);
      this.hasLowerBound = var2;
      this.hasUpperBound = var5;
      this.lowerEndpoint = (T)var3;
      this.lowerBoundType = Preconditions.checkNotNull(var4);
      this.upperEndpoint = (T)var6;
      this.upperBoundType = Preconditions.checkNotNull(var7);
      if (var2) {
         var1.compare(NullnessCasts.uncheckedCastNullableTToT(var3), NullnessCasts.uncheckedCastNullableTToT(var3));
      }

      if (var5) {
         var1.compare(NullnessCasts.uncheckedCastNullableTToT(var6), NullnessCasts.uncheckedCastNullableTToT(var6));
      }

      if (var2 && var5) {
         int var8 = var1.compare(NullnessCasts.uncheckedCastNullableTToT(var3), NullnessCasts.uncheckedCastNullableTToT(var6));
         boolean var9 = true;
         if (var8 <= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkArgument(var2, "lowerEndpoint (%s) > upperEndpoint (%s)", var3, var6);
         if (var8 == 0) {
            boolean var11;
            if (var4 != BoundType.OPEN) {
               var11 = true;
            } else {
               var11 = false;
            }

            if (var7 == BoundType.OPEN) {
               var9 = false;
            }

            Preconditions.checkArgument(var11 | var9);
         }
      }
   }

   static <T> GeneralRange<T> all(Comparator<? super T> var0) {
      return new GeneralRange<>(var0, false, null, BoundType.OPEN, false, null, BoundType.OPEN);
   }

   static <T> GeneralRange<T> downTo(Comparator<? super T> var0, @ParametricNullness T var1, BoundType var2) {
      return new GeneralRange<>(var0, true, (T)var1, var2, false, null, BoundType.OPEN);
   }

   static <T extends Comparable> GeneralRange<T> from(Range<T> var0) {
      boolean var1 = var0.hasLowerBound();
      Comparable var4 = null;
      Comparable var2;
      if (var1) {
         var2 = var0.lowerEndpoint();
      } else {
         var2 = null;
      }

      BoundType var3;
      if (var0.hasLowerBound()) {
         var3 = var0.lowerBoundType();
      } else {
         var3 = BoundType.OPEN;
      }

      if (var0.hasUpperBound()) {
         var4 = var0.upperEndpoint();
      }

      BoundType var5;
      if (var0.hasUpperBound()) {
         var5 = var0.upperBoundType();
      } else {
         var5 = BoundType.OPEN;
      }

      return new GeneralRange<>(Ordering.natural(), var0.hasLowerBound(), (T)var2, var3, var0.hasUpperBound(), (T)var4, var5);
   }

   static <T> GeneralRange<T> range(Comparator<? super T> var0, @ParametricNullness T var1, BoundType var2, @ParametricNullness T var3, BoundType var4) {
      return new GeneralRange<>(var0, true, (T)var1, var2, true, (T)var3, var4);
   }

   static <T> GeneralRange<T> upTo(Comparator<? super T> var0, @ParametricNullness T var1, BoundType var2) {
      return new GeneralRange<>(var0, false, null, BoundType.OPEN, true, (T)var1, var2);
   }

   Comparator<? super T> comparator() {
      return this.comparator;
   }

   boolean contains(@ParametricNullness T var1) {
      boolean var2;
      if (!this.tooLow((T)var1) && !this.tooHigh((T)var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var4 = var1 instanceof GeneralRange;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         var1 = var1;
         var2 = var3;
         if (this.comparator.equals(var1.comparator)) {
            var2 = var3;
            if (this.hasLowerBound == var1.hasLowerBound) {
               var2 = var3;
               if (this.hasUpperBound == var1.hasUpperBound) {
                  var2 = var3;
                  if (this.getLowerBoundType().equals(var1.getLowerBoundType())) {
                     var2 = var3;
                     if (this.getUpperBoundType().equals(var1.getUpperBoundType())) {
                        var2 = var3;
                        if (Objects.equal(this.getLowerEndpoint(), var1.getLowerEndpoint())) {
                           var2 = var3;
                           if (Objects.equal(this.getUpperEndpoint(), var1.getUpperEndpoint())) {
                              var2 = true;
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var2;
   }

   BoundType getLowerBoundType() {
      return this.lowerBoundType;
   }

   @CheckForNull
   T getLowerEndpoint() {
      return this.lowerEndpoint;
   }

   BoundType getUpperBoundType() {
      return this.upperBoundType;
   }

   @CheckForNull
   T getUpperEndpoint() {
      return this.upperEndpoint;
   }

   boolean hasLowerBound() {
      return this.hasLowerBound;
   }

   boolean hasUpperBound() {
      return this.hasUpperBound;
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(this.comparator, this.getLowerEndpoint(), this.getLowerBoundType(), this.getUpperEndpoint(), this.getUpperBoundType());
   }

   GeneralRange<T> intersect(GeneralRange<T> var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(this.comparator.equals(var1.comparator));
      boolean var4 = this.hasLowerBound;
      Object var6 = this.getLowerEndpoint();
      BoundType var9 = this.getLowerBoundType();
      boolean var3;
      BoundType var7;
      Object var8;
      if (!this.hasLowerBound()) {
         var3 = var1.hasLowerBound;
         var8 = var1.getLowerEndpoint();
         var7 = var1.getLowerBoundType();
      } else {
         var3 = var4;
         var8 = var6;
         var7 = var9;
         label54:
         if (var1.hasLowerBound()) {
            int var2 = this.comparator.compare(this.getLowerEndpoint(), (T)var1.getLowerEndpoint());
            if (var2 >= 0) {
               var3 = var4;
               var8 = var6;
               var7 = var9;
               if (var2 != 0) {
                  break label54;
               }

               var3 = var4;
               var8 = var6;
               var7 = var9;
               if (var1.getLowerBoundType() != BoundType.OPEN) {
                  break label54;
               }
            }

            var8 = var1.getLowerEndpoint();
            var7 = var1.getLowerBoundType();
            var3 = var4;
         }
      }

      boolean var5 = this.hasUpperBound;
      Object var10 = this.getUpperEndpoint();
      BoundType var11 = this.getUpperBoundType();
      if (!this.hasUpperBound()) {
         var4 = var1.hasUpperBound;
         var6 = var1.getUpperEndpoint();
         var9 = var1.getUpperBoundType();
      } else {
         var4 = var5;
         var6 = var10;
         var9 = var11;
         label45:
         if (var1.hasUpperBound()) {
            int var13 = this.comparator.compare(this.getUpperEndpoint(), (T)var1.getUpperEndpoint());
            if (var13 <= 0) {
               var4 = var5;
               var6 = var10;
               var9 = var11;
               if (var13 != 0) {
                  break label45;
               }

               var4 = var5;
               var6 = var10;
               var9 = var11;
               if (var1.getUpperBoundType() != BoundType.OPEN) {
                  break label45;
               }
            }

            var6 = var1.getUpperEndpoint();
            var9 = var1.getUpperBoundType();
            var4 = var5;
         }
      }

      if (var3 && var4) {
         int var14 = this.comparator.compare((T)var8, (T)var6);
         if (var14 > 0 || var14 == 0 && var7 == BoundType.OPEN && var9 == BoundType.OPEN) {
            var7 = BoundType.OPEN;
            BoundType var12 = BoundType.CLOSED;
            return new GeneralRange<>(this.comparator, var3, (T)var6, var7, var4, (T)var6, var12);
         }
      }

      return new GeneralRange<>(this.comparator, var3, (T)var8, var7, var4, (T)var6, var9);
   }

   boolean isEmpty() {
      boolean var1;
      if ((!this.hasUpperBound() || !this.tooLow(NullnessCasts.uncheckedCastNullableTToT(this.getUpperEndpoint())))
         && (!this.hasLowerBound() || !this.tooHigh(NullnessCasts.uncheckedCastNullableTToT(this.getLowerEndpoint())))) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   GeneralRange<T> reverse() {
      GeneralRange var2 = this.reverse;
      GeneralRange var1 = var2;
      if (var2 == null) {
         var1 = new GeneralRange<>(
            Ordering.from(this.comparator).reverse(),
            this.hasUpperBound,
            this.getUpperEndpoint(),
            this.getUpperBoundType(),
            this.hasLowerBound,
            this.getLowerEndpoint(),
            this.getLowerBoundType()
         );
         var1.reverse = this;
         this.reverse = var1;
      }

      return var1;
   }

   @Override
   public String toString() {
      String var4 = String.valueOf(this.comparator);
      char var1;
      if (this.lowerBoundType == BoundType.CLOSED) {
         var1 = '[';
      } else {
         var1 = '(';
      }

      Object var3;
      if (this.hasLowerBound) {
         var3 = this.lowerEndpoint;
      } else {
         var3 = "-∞";
      }

      String var5 = String.valueOf(var3);
      if (this.hasUpperBound) {
         var3 = this.upperEndpoint;
      } else {
         var3 = "∞";
      }

      var3 = String.valueOf(var3);
      char var2;
      if (this.upperBoundType == BoundType.CLOSED) {
         var2 = ']';
      } else {
         var2 = ')';
      }

      StringBuilder var6 = new StringBuilder(String.valueOf(var4).length() + 4 + String.valueOf(var5).length() + String.valueOf(var3).length());
      var6.append(var4);
      var6.append(":");
      var6.append(var1);
      var6.append(var5);
      var6.append(',');
      var6.append((String)var3);
      var6.append(var2);
      return var6.toString();
   }

   boolean tooHigh(@ParametricNullness T var1) {
      boolean var5 = this.hasUpperBound();
      boolean var4 = false;
      if (!var5) {
         return false;
      } else {
         Object var6 = NullnessCasts.uncheckedCastNullableTToT(this.getUpperEndpoint());
         int var3 = this.comparator.compare((T)var1, (T)var6);
         boolean var2;
         if (var3 > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         boolean var7;
         if (var3 == 0) {
            var7 = true;
         } else {
            var7 = false;
         }

         if (this.getUpperBoundType() == BoundType.OPEN) {
            var4 = true;
         }

         return var7 & var4 | var2;
      }
   }

   boolean tooLow(@ParametricNullness T var1) {
      boolean var5 = this.hasLowerBound();
      boolean var4 = false;
      if (!var5) {
         return false;
      } else {
         Object var6 = NullnessCasts.uncheckedCastNullableTToT(this.getLowerEndpoint());
         int var3 = this.comparator.compare((T)var1, (T)var6);
         boolean var2;
         if (var3 < 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         boolean var7;
         if (var3 == 0) {
            var7 = true;
         } else {
            var7 = false;
         }

         if (this.getLowerBoundType() == BoundType.OPEN) {
            var4 = true;
         }

         return var7 & var4 | var2;
      }
   }
}
