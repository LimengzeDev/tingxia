package com.google.common.graph;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.Maps;
import com.google.common.collect.Ordering;
import com.google.errorprone.annotations.Immutable;
import java.util.Comparator;
import java.util.Map;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
@Immutable
public final class ElementOrder<T> {
   @CheckForNull
   private final Comparator<T> comparator;
   private final ElementOrder.Type type;

   private ElementOrder(ElementOrder.Type var1, @CheckForNull Comparator<T> var2) {
      this.type = Preconditions.checkNotNull(var1);
      this.comparator = var2;
      ElementOrder.Type var6 = ElementOrder.Type.SORTED;
      boolean var5 = true;
      boolean var3;
      if (var1 == var6) {
         var3 = true;
      } else {
         var3 = false;
      }

      boolean var4;
      if (var2 != null) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var3 != var4) {
         var5 = false;
      }

      Preconditions.checkState(var5);
   }

   public static <S> ElementOrder<S> insertion() {
      return new ElementOrder(ElementOrder.Type.INSERTION, null);
   }

   public static <S extends Comparable<? super S>> ElementOrder<S> natural() {
      return new ElementOrder<>(ElementOrder.Type.SORTED, Ordering.natural());
   }

   public static <S> ElementOrder<S> sorted(Comparator<S> var0) {
      return new ElementOrder(ElementOrder.Type.SORTED, Preconditions.checkNotNull(var0));
   }

   public static <S> ElementOrder<S> stable() {
      return new ElementOrder(ElementOrder.Type.STABLE, null);
   }

   public static <S> ElementOrder<S> unordered() {
      return new ElementOrder(ElementOrder.Type.UNORDERED, null);
   }

   <T1 extends T> ElementOrder<T1> cast() {
      return this;
   }

   public Comparator<T> comparator() {
      Comparator var1 = this.comparator;
      if (var1 != null) {
         return var1;
      } else {
         throw new UnsupportedOperationException("This ordering does not define a comparator.");
      }
   }

   <K extends T, V> Map<K, V> createMap(int var1) {
      int var2 = <unrepresentable>.$SwitchMap$com$google$common$graph$ElementOrder$Type[this.type.ordinal()];
      if (var2 != 1) {
         if (var2 == 2 || var2 == 3) {
            return Maps.newLinkedHashMapWithExpectedSize(var1);
         } else if (var2 == 4) {
            return Maps.newTreeMap(this.comparator());
         } else {
            throw new AssertionError();
         }
      } else {
         return Maps.newHashMapWithExpectedSize(var1);
      }
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ElementOrder)) {
         return false;
      } else {
         var1 = var1;
         if (this.type != var1.type || !Objects.equal(this.comparator, var1.comparator)) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(this.type, this.comparator);
   }

   @Override
   public String toString() {
      MoreObjects.ToStringHelper var1 = MoreObjects.toStringHelper(this).add("type", this.type);
      Comparator var2 = this.comparator;
      if (var2 != null) {
         var1.add("comparator", var2);
      }

      return var1.toString();
   }

   public ElementOrder.Type type() {
      return this.type;
   }

   public static enum Type {
      INSERTION,
      SORTED,
      STABLE,
      UNORDERED;
      private static final ElementOrder.Type[] $VALUES = $values();
   }
}
