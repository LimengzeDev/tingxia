package com.google.common.collect;

import com.google.common.base.Preconditions;
import com.google.common.primitives.Booleans;
import java.io.Serializable;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
abstract class Cut<C extends Comparable> implements Comparable<Cut<C>>, Serializable {
   private static final long serialVersionUID = 0L;
   final C endpoint;

   Cut(C var1) {
      this.endpoint = (C)var1;
   }

   static <C extends Comparable> Cut<C> aboveAll() {
      return Cut.AboveAll.INSTANCE;
   }

   static <C extends Comparable> Cut<C> aboveValue(C var0) {
      return new Cut.AboveValue<>((C)var0);
   }

   static <C extends Comparable> Cut<C> belowAll() {
      return Cut.BelowAll.INSTANCE;
   }

   static <C extends Comparable> Cut<C> belowValue(C var0) {
      return new Cut.BelowValue<>((C)var0);
   }

   Cut<C> canonical(DiscreteDomain<C> var1) {
      return this;
   }

   public int compareTo(Cut<C> var1) {
      if (var1 == belowAll()) {
         return 1;
      } else if (var1 == aboveAll()) {
         return -1;
      } else {
         int var2 = Range.compareOrThrow(this.endpoint, var1.endpoint);
         return var2 != 0 ? var2 : Booleans.compare(this instanceof Cut.AboveValue, var1 instanceof Cut.AboveValue);
      }
   }

   abstract void describeAsLowerBound(StringBuilder var1);

   abstract void describeAsUpperBound(StringBuilder var1);

   C endpoint() {
      return this.endpoint;
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var5 = var1 instanceof Cut;
      boolean var4 = false;
      boolean var3 = var4;
      if (var5) {
         var1 = var1;

         int var2;
         try {
            var2 = this.compareTo(var1);
         } catch (ClassCastException var6) {
            return var4;
         }

         var3 = var4;
         if (var2 == 0) {
            var3 = true;
         }
      }

      return var3;
   }

   @CheckForNull
   abstract C greatestValueBelow(DiscreteDomain<C> var1);

   @Override
   public abstract int hashCode();

   abstract boolean isLessThan(C var1);

   @CheckForNull
   abstract C leastValueAbove(DiscreteDomain<C> var1);

   abstract BoundType typeAsLowerBound();

   abstract BoundType typeAsUpperBound();

   abstract Cut<C> withLowerBoundType(BoundType var1, DiscreteDomain<C> var2);

   abstract Cut<C> withUpperBoundType(BoundType var1, DiscreteDomain<C> var2);

   private static final class AboveAll extends Cut<Comparable<?>> {
      private static final Cut.AboveAll INSTANCE = new Cut.AboveAll();
      private static final long serialVersionUID = 0L;

      private AboveAll() {
         super("");
      }

      private Object readResolve() {
         return INSTANCE;
      }

      @Override
      public int compareTo(Cut<Comparable<?>> var1) {
         byte var2;
         if (var1 == this) {
            var2 = 0;
         } else {
            var2 = 1;
         }

         return var2;
      }

      @Override
      void describeAsLowerBound(StringBuilder var1) {
         throw new AssertionError();
      }

      @Override
      void describeAsUpperBound(StringBuilder var1) {
         var1.append("+∞)");
      }

      @Override
      Comparable<?> endpoint() {
         throw new IllegalStateException("range unbounded on this side");
      }

      @Override
      Comparable<?> greatestValueBelow(DiscreteDomain<Comparable<?>> var1) {
         return var1.maxValue();
      }

      @Override
      public int hashCode() {
         return System.identityHashCode(this);
      }

      @Override
      boolean isLessThan(Comparable<?> var1) {
         return false;
      }

      @Override
      Comparable<?> leastValueAbove(DiscreteDomain<Comparable<?>> var1) {
         throw new AssertionError();
      }

      @Override
      public String toString() {
         return "+∞";
      }

      @Override
      BoundType typeAsLowerBound() {
         throw new AssertionError("this statement should be unreachable");
      }

      @Override
      BoundType typeAsUpperBound() {
         throw new IllegalStateException();
      }

      @Override
      Cut<Comparable<?>> withLowerBoundType(BoundType var1, DiscreteDomain<Comparable<?>> var2) {
         throw new AssertionError("this statement should be unreachable");
      }

      @Override
      Cut<Comparable<?>> withUpperBoundType(BoundType var1, DiscreteDomain<Comparable<?>> var2) {
         throw new IllegalStateException();
      }
   }

   private static final class AboveValue<C extends Comparable> extends Cut<C> {
      private static final long serialVersionUID = 0L;

      AboveValue(C var1) {
         super(Preconditions.checkNotNull((C)var1));
      }

      @Override
      Cut<C> canonical(DiscreteDomain<C> var1) {
         Comparable var2 = this.leastValueAbove(var1);
         Cut var3;
         if (var2 != null) {
            var3 = belowValue(var2);
         } else {
            var3 = Cut.aboveAll();
         }

         return var3;
      }

      @Override
      void describeAsLowerBound(StringBuilder var1) {
         var1.append('(');
         var1.append(this.endpoint);
      }

      @Override
      void describeAsUpperBound(StringBuilder var1) {
         var1.append(this.endpoint);
         var1.append(']');
      }

      @Override
      C greatestValueBelow(DiscreteDomain<C> var1) {
         return this.endpoint;
      }

      @Override
      public int hashCode() {
         return ~this.endpoint.hashCode();
      }

      @Override
      boolean isLessThan(C var1) {
         boolean var2;
         if (Range.compareOrThrow(this.endpoint, var1) < 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @CheckForNull
      @Override
      C leastValueAbove(DiscreteDomain<C> var1) {
         return (C)var1.next(this.endpoint);
      }

      @Override
      public String toString() {
         String var2 = String.valueOf(this.endpoint);
         StringBuilder var1 = new StringBuilder(String.valueOf(var2).length() + 2);
         var1.append("/");
         var1.append(var2);
         var1.append("\\");
         return var1.toString();
      }

      @Override
      BoundType typeAsLowerBound() {
         return BoundType.OPEN;
      }

      @Override
      BoundType typeAsUpperBound() {
         return BoundType.CLOSED;
      }

      @Override
      Cut<C> withLowerBoundType(BoundType var1, DiscreteDomain<C> var2) {
         int var3 = <unrepresentable>.$SwitchMap$com$google$common$collect$BoundType[var1.ordinal()];
         if (var3 != 1) {
            if (var3 == 2) {
               return this;
            } else {
               throw new AssertionError();
            }
         } else {
            Comparable var4 = var2.next(this.endpoint);
            Cut var5;
            if (var4 == null) {
               var5 = Cut.belowAll();
            } else {
               var5 = belowValue(var4);
            }

            return var5;
         }
      }

      @Override
      Cut<C> withUpperBoundType(BoundType var1, DiscreteDomain<C> var2) {
         int var3 = <unrepresentable>.$SwitchMap$com$google$common$collect$BoundType[var1.ordinal()];
         if (var3 != 1) {
            if (var3 == 2) {
               Comparable var4 = var2.next(this.endpoint);
               Cut var5;
               if (var4 == null) {
                  var5 = Cut.aboveAll();
               } else {
                  var5 = belowValue(var4);
               }

               return var5;
            } else {
               throw new AssertionError();
            }
         } else {
            return this;
         }
      }
   }

   private static final class BelowAll extends Cut<Comparable<?>> {
      private static final Cut.BelowAll INSTANCE = new Cut.BelowAll();
      private static final long serialVersionUID = 0L;

      private BelowAll() {
         super("");
      }

      private Object readResolve() {
         return INSTANCE;
      }

      @Override
      Cut<Comparable<?>> canonical(DiscreteDomain<Comparable<?>> var1) {
         try {
            return Cut.belowValue(var1.minValue());
         } catch (NoSuchElementException var2) {
            return this;
         }
      }

      @Override
      public int compareTo(Cut<Comparable<?>> var1) {
         byte var2;
         if (var1 == this) {
            var2 = 0;
         } else {
            var2 = -1;
         }

         return var2;
      }

      @Override
      void describeAsLowerBound(StringBuilder var1) {
         var1.append("(-∞");
      }

      @Override
      void describeAsUpperBound(StringBuilder var1) {
         throw new AssertionError();
      }

      @Override
      Comparable<?> endpoint() {
         throw new IllegalStateException("range unbounded on this side");
      }

      @Override
      Comparable<?> greatestValueBelow(DiscreteDomain<Comparable<?>> var1) {
         throw new AssertionError();
      }

      @Override
      public int hashCode() {
         return System.identityHashCode(this);
      }

      @Override
      boolean isLessThan(Comparable<?> var1) {
         return true;
      }

      @Override
      Comparable<?> leastValueAbove(DiscreteDomain<Comparable<?>> var1) {
         return var1.minValue();
      }

      @Override
      public String toString() {
         return "-∞";
      }

      @Override
      BoundType typeAsLowerBound() {
         throw new IllegalStateException();
      }

      @Override
      BoundType typeAsUpperBound() {
         throw new AssertionError("this statement should be unreachable");
      }

      @Override
      Cut<Comparable<?>> withLowerBoundType(BoundType var1, DiscreteDomain<Comparable<?>> var2) {
         throw new IllegalStateException();
      }

      @Override
      Cut<Comparable<?>> withUpperBoundType(BoundType var1, DiscreteDomain<Comparable<?>> var2) {
         throw new AssertionError("this statement should be unreachable");
      }
   }

   private static final class BelowValue<C extends Comparable> extends Cut<C> {
      private static final long serialVersionUID = 0L;

      BelowValue(C var1) {
         super(Preconditions.checkNotNull((C)var1));
      }

      @Override
      void describeAsLowerBound(StringBuilder var1) {
         var1.append('[');
         var1.append(this.endpoint);
      }

      @Override
      void describeAsUpperBound(StringBuilder var1) {
         var1.append(this.endpoint);
         var1.append(')');
      }

      @CheckForNull
      @Override
      C greatestValueBelow(DiscreteDomain<C> var1) {
         return (C)var1.previous(this.endpoint);
      }

      @Override
      public int hashCode() {
         return this.endpoint.hashCode();
      }

      @Override
      boolean isLessThan(C var1) {
         boolean var2;
         if (Range.compareOrThrow(this.endpoint, var1) <= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      C leastValueAbove(DiscreteDomain<C> var1) {
         return this.endpoint;
      }

      @Override
      public String toString() {
         String var1 = String.valueOf(this.endpoint);
         StringBuilder var2 = new StringBuilder(String.valueOf(var1).length() + 2);
         var2.append("\\");
         var2.append(var1);
         var2.append("/");
         return var2.toString();
      }

      @Override
      BoundType typeAsLowerBound() {
         return BoundType.CLOSED;
      }

      @Override
      BoundType typeAsUpperBound() {
         return BoundType.OPEN;
      }

      @Override
      Cut<C> withLowerBoundType(BoundType var1, DiscreteDomain<C> var2) {
         int var3 = <unrepresentable>.$SwitchMap$com$google$common$collect$BoundType[var1.ordinal()];
         if (var3 != 1) {
            if (var3 == 2) {
               Comparable var4 = var2.previous(this.endpoint);
               Object var5;
               if (var4 == null) {
                  var5 = Cut.belowAll();
               } else {
                  var5 = new Cut.AboveValue<>(var4);
               }

               return (Cut<C>)var5;
            } else {
               throw new AssertionError();
            }
         } else {
            return this;
         }
      }

      @Override
      Cut<C> withUpperBoundType(BoundType var1, DiscreteDomain<C> var2) {
         int var3 = <unrepresentable>.$SwitchMap$com$google$common$collect$BoundType[var1.ordinal()];
         if (var3 != 1) {
            if (var3 == 2) {
               return this;
            } else {
               throw new AssertionError();
            }
         } else {
            Comparable var4 = var2.previous(this.endpoint);
            Object var5;
            if (var4 == null) {
               var5 = Cut.aboveAll();
            } else {
               var5 = new Cut.AboveValue<>(var4);
            }

            return (Cut<C>)var5;
         }
      }
   }
}
