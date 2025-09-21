package com.google.common.base;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
public final class MoreObjects {
   private MoreObjects() {
   }

   public static <T> T firstNonNull(@CheckForNull T var0, T var1) {
      if (var0 != null) {
         return (T)var0;
      } else {
         java.util.Objects.requireNonNull(var1, "Both parameters are null");
         return (T)var1;
      }
   }

   public static MoreObjects.ToStringHelper toStringHelper(Class<?> var0) {
      return new MoreObjects.ToStringHelper(var0.getSimpleName());
   }

   public static MoreObjects.ToStringHelper toStringHelper(Object var0) {
      return new MoreObjects.ToStringHelper(var0.getClass().getSimpleName());
   }

   public static MoreObjects.ToStringHelper toStringHelper(String var0) {
      return new MoreObjects.ToStringHelper(var0);
   }

   public static final class ToStringHelper {
      private final String className;
      private final MoreObjects.ToStringHelper.ValueHolder holderHead;
      private MoreObjects.ToStringHelper.ValueHolder holderTail;
      private boolean omitEmptyValues;
      private boolean omitNullValues;

      private ToStringHelper(String var1) {
         MoreObjects.ToStringHelper.ValueHolder var2 = new MoreObjects.ToStringHelper.ValueHolder();
         this.holderHead = var2;
         this.holderTail = var2;
         this.omitNullValues = false;
         this.omitEmptyValues = false;
         this.className = Preconditions.checkNotNull(var1);
      }

      private MoreObjects.ToStringHelper.ValueHolder addHolder() {
         MoreObjects.ToStringHelper.ValueHolder var1 = new MoreObjects.ToStringHelper.ValueHolder();
         this.holderTail.next = var1;
         this.holderTail = var1;
         return var1;
      }

      private MoreObjects.ToStringHelper addHolder(@CheckForNull Object var1) {
         this.addHolder().value = var1;
         return this;
      }

      private MoreObjects.ToStringHelper addHolder(String var1, @CheckForNull Object var2) {
         MoreObjects.ToStringHelper.ValueHolder var3 = this.addHolder();
         var3.value = var2;
         var3.name = Preconditions.checkNotNull(var1);
         return this;
      }

      private MoreObjects.ToStringHelper.UnconditionalValueHolder addUnconditionalHolder() {
         MoreObjects.ToStringHelper.UnconditionalValueHolder var1 = new MoreObjects.ToStringHelper.UnconditionalValueHolder();
         this.holderTail.next = var1;
         this.holderTail = var1;
         return var1;
      }

      private MoreObjects.ToStringHelper addUnconditionalHolder(Object var1) {
         this.addUnconditionalHolder().value = var1;
         return this;
      }

      private MoreObjects.ToStringHelper addUnconditionalHolder(String var1, Object var2) {
         MoreObjects.ToStringHelper.UnconditionalValueHolder var3 = this.addUnconditionalHolder();
         var3.value = var2;
         var3.name = Preconditions.checkNotNull(var1);
         return this;
      }

      private static boolean isEmpty(Object var0) {
         boolean var3 = var0 instanceof CharSequence;
         boolean var1 = true;
         boolean var2 = true;
         if (var3) {
            if (((CharSequence)var0).length() == 0) {
               var1 = var2;
            } else {
               var1 = false;
            }

            return var1;
         } else if (var0 instanceof Collection) {
            return ((Collection)var0).isEmpty();
         } else if (var0 instanceof Map) {
            return ((Map)var0).isEmpty();
         } else if (var0 instanceof Optional) {
            return ((Optional)var0).isPresent() ^ true;
         } else if (var0.getClass().isArray()) {
            if (Array.getLength(var0) != 0) {
               var1 = false;
            }

            return var1;
         } else {
            return false;
         }
      }

      public MoreObjects.ToStringHelper add(String var1, char var2) {
         return this.addUnconditionalHolder(var1, String.valueOf(var2));
      }

      public MoreObjects.ToStringHelper add(String var1, double var2) {
         return this.addUnconditionalHolder(var1, String.valueOf(var2));
      }

      public MoreObjects.ToStringHelper add(String var1, float var2) {
         return this.addUnconditionalHolder(var1, String.valueOf(var2));
      }

      public MoreObjects.ToStringHelper add(String var1, int var2) {
         return this.addUnconditionalHolder(var1, String.valueOf(var2));
      }

      public MoreObjects.ToStringHelper add(String var1, long var2) {
         return this.addUnconditionalHolder(var1, String.valueOf(var2));
      }

      public MoreObjects.ToStringHelper add(String var1, @CheckForNull Object var2) {
         return this.addHolder(var1, var2);
      }

      public MoreObjects.ToStringHelper add(String var1, boolean var2) {
         return this.addUnconditionalHolder(var1, String.valueOf(var2));
      }

      public MoreObjects.ToStringHelper addValue(char var1) {
         return this.addUnconditionalHolder(String.valueOf(var1));
      }

      public MoreObjects.ToStringHelper addValue(double var1) {
         return this.addUnconditionalHolder(String.valueOf(var1));
      }

      public MoreObjects.ToStringHelper addValue(float var1) {
         return this.addUnconditionalHolder(String.valueOf(var1));
      }

      public MoreObjects.ToStringHelper addValue(int var1) {
         return this.addUnconditionalHolder(String.valueOf(var1));
      }

      public MoreObjects.ToStringHelper addValue(long var1) {
         return this.addUnconditionalHolder(String.valueOf(var1));
      }

      public MoreObjects.ToStringHelper addValue(@CheckForNull Object var1) {
         return this.addHolder(var1);
      }

      public MoreObjects.ToStringHelper addValue(boolean var1) {
         return this.addUnconditionalHolder(String.valueOf(var1));
      }

      public MoreObjects.ToStringHelper omitNullValues() {
         this.omitNullValues = true;
         return this;
      }

      @Override
      public String toString() {
         boolean var1 = this.omitNullValues;
         boolean var2 = this.omitEmptyValues;
         StringBuilder var6 = new StringBuilder(32);
         var6.append(this.className);
         var6.append('{');
         MoreObjects.ToStringHelper.ValueHolder var3 = this.holderHead.next;
         String var5 = "";

         while (var3 != null) {
            String var4;
            label43: {
               Object var7 = var3.value;
               if (!(var3 instanceof MoreObjects.ToStringHelper.UnconditionalValueHolder)) {
                  if (var7 == null) {
                     var4 = var5;
                     if (var1) {
                        break label43;
                     }
                  } else if (var2) {
                     var4 = var5;
                     if (isEmpty(var7)) {
                        break label43;
                     }
                  }
               }

               var6.append(var5);
               if (var3.name != null) {
                  var6.append(var3.name);
                  var6.append('=');
               }

               if (var7 != null && var7.getClass().isArray()) {
                  var4 = Arrays.deepToString(new Object[]{var7});
                  var6.append(var4, 1, var4.length() - 1);
               } else {
                  var6.append(var7);
               }

               var4 = ", ";
            }

            var3 = var3.next;
            var5 = var4;
         }

         var6.append('}');
         return var6.toString();
      }

      private static final class UnconditionalValueHolder extends MoreObjects.ToStringHelper.ValueHolder {
         private UnconditionalValueHolder() {
         }
      }

      private static class ValueHolder {
         @CheckForNull
         String name;
         @CheckForNull
         MoreObjects.ToStringHelper.ValueHolder next;
         @CheckForNull
         Object value;

         private ValueHolder() {
         }
      }
   }
}
