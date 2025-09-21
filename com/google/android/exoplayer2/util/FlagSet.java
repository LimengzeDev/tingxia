package com.google.android.exoplayer2.util;

import android.util.SparseBooleanArray;

public final class FlagSet {
   private final SparseBooleanArray flags;

   private FlagSet(SparseBooleanArray var1) {
      this.flags = var1;
   }

   public boolean contains(int var1) {
      return this.flags.get(var1);
   }

   public boolean containsAny(int... var1) {
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (this.contains(var1[var2])) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof FlagSet)) {
         return false;
      } else {
         var1 = var1;
         if (Util.SDK_INT < 24) {
            if (this.size() != var1.size()) {
               return false;
            } else {
               for (int var2 = 0; var2 < this.size(); var2++) {
                  if (this.get(var2) != var1.get(var2)) {
                     return false;
                  }
               }

               return true;
            }
         } else {
            return this.flags.equals(var1.flags);
         }
      }
   }

   public int get(int var1) {
      Assertions.checkIndex(var1, 0, this.size());
      return this.flags.keyAt(var1);
   }

   @Override
   public int hashCode() {
      if (Util.SDK_INT >= 24) {
         return this.flags.hashCode();
      } else {
         int var2 = this.size();

         for (int var1 = 0; var1 < this.size(); var1++) {
            var2 = var2 * 31 + this.get(var1);
         }

         return var2;
      }
   }

   public int size() {
      return this.flags.size();
   }

   public static final class Builder {
      private boolean buildCalled;
      private final SparseBooleanArray flags = new SparseBooleanArray();

      public FlagSet.Builder add(int var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.flags.append(var1, true);
         return this;
      }

      public FlagSet.Builder addAll(FlagSet var1) {
         for (int var2 = 0; var2 < var1.size(); var2++) {
            this.add(var1.get(var2));
         }

         return this;
      }

      public FlagSet.Builder addAll(int... var1) {
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            this.add(var1[var2]);
         }

         return this;
      }

      public FlagSet.Builder addIf(int var1, boolean var2) {
         return var2 ? this.add(var1) : this;
      }

      public FlagSet build() {
         Assertions.checkState(this.buildCalled ^ true);
         this.buildCalled = true;
         return new FlagSet(this.flags);
      }

      public FlagSet.Builder remove(int var1) {
         Assertions.checkState(this.buildCalled ^ true);
         this.flags.delete(var1);
         return this;
      }

      public FlagSet.Builder removeAll(int... var1) {
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            this.remove(var1[var2]);
         }

         return this;
      }

      public FlagSet.Builder removeIf(int var1, boolean var2) {
         return var2 ? this.remove(var1) : this;
      }
   }
}
