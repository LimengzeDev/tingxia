package kotlin.reflect.jvm.internal.pcollections;

final class IntTree<V> {
   static final IntTree<Object> EMPTYNODE = new IntTree<>();
   private final long key;
   private final IntTree<V> left;
   private final IntTree<V> right;
   private final int size;
   private final V value;

   private IntTree() {
      this.size = 0;
      this.key = 0L;
      this.value = null;
      this.left = null;
      this.right = null;
   }

   private IntTree(long var1, V var3, IntTree<V> var4, IntTree<V> var5) {
      this.key = var1;
      this.value = (V)var3;
      this.left = var4;
      this.right = var5;
      this.size = var4.size + 1 + var5.size;
   }

   private long minKey() {
      IntTree var1 = this.left;
      return var1.size == 0 ? this.key : var1.minKey() + this.key;
   }

   private static <V> IntTree<V> rebalanced(long var0, V var2, IntTree<V> var3, IntTree<V> var4) {
      int var6 = var3.size;
      int var5 = var4.size;
      if (var6 + var5 > 1) {
         if (var6 >= var5 * 5) {
            IntTree var39 = var3.left;
            IntTree var34 = var3.right;
            if (var34.size < var39.size * 2) {
               long var25 = var3.key;
               Object var36 = var3.value;
               long var28 = var3.key;
               return new IntTree<>(var25 + var0, (V)var36, var39, new IntTree<>(-var28, (V)var2, var34.withKey(var34.key + var28), var4));
            }

            IntTree var41 = var34.left;
            IntTree var35 = var34.right;
            long var24 = var34.key;
            long var27 = var3.key;
            Object var38 = var34.value;
            long var30 = var34.key;
            var39 = new IntTree(-var30, var3.value, var39, var41.withKey(var41.key + var30));
            long var33 = var3.key;
            var30 = -var33;
            long var32 = var34.key;
            return new IntTree<>(var24 + var27 + var0, (V)var38, var39, new IntTree<>(var30 - var32, (V)var2, var35.withKey(var35.key + var32 + var33), var4));
         }

         if (var5 >= var6 * 5) {
            IntTree var17 = var4.left;
            IntTree var18 = var4.right;
            if (var17.size < var18.size * 2) {
               long var26 = var4.key;
               Object var37 = var4.value;
               long var23 = var4.key;
               return new IntTree<>(var26 + var0, (V)var37, new IntTree<>(-var23, (V)var2, var3, var17.withKey(var17.key + var23)), var18);
            }

            IntTree var21 = var17.left;
            IntTree var19 = var17.right;
            long var7 = var17.key;
            long var9 = var4.key;
            Object var20 = var17.value;
            long var15 = var4.key;
            long var11 = -var15;
            long var13 = var17.key;
            var2 = new IntTree<>(var11 - var13, var2, var3, var21.withKey(var21.key + var13 + var15));
            var11 = var17.key;
            return new IntTree<>(var7 + var9 + var0, (V)var20, var2, new IntTree<>(-var11, var4.value, var19.withKey(var19.key + var11), var18));
         }
      }

      return new IntTree<>(var0, (V)var2, var3, var4);
   }

   private IntTree<V> rebalanced(IntTree<V> var1, IntTree<V> var2) {
      return var1 == this.left && var2 == this.right ? this : rebalanced(this.key, this.value, var1, var2);
   }

   private IntTree<V> withKey(long var1) {
      return this.size != 0 && var1 != this.key ? new IntTree<>(var1, this.value, this.left, this.right) : this;
   }

   V get(long var1) {
      if (this.size == 0) {
         return null;
      } else {
         long var3 = this.key;
         if (var1 < var3) {
            return this.left.get(var1 - var3);
         } else {
            return var1 > var3 ? this.right.get(var1 - var3) : this.value;
         }
      }
   }

   IntTree<V> minus(long var1) {
      if (this.size == 0) {
         return this;
      } else {
         long var3 = this.key;
         if (var1 < var3) {
            return this.rebalanced(this.left.minus(var1 - var3), this.right);
         } else if (var1 > var3) {
            return this.rebalanced(this.left, this.right.minus(var1 - var3));
         } else {
            IntTree var5 = this.left;
            if (var5.size == 0) {
               var5 = this.right;
               return var5.withKey(var5.key + var3);
            } else {
               IntTree var6 = this.right;
               if (var6.size == 0) {
                  return var5.withKey(var5.key + var3);
               } else {
                  var3 = var6.minKey();
                  var1 = this.key;
                  var3 += var1;
                  var5 = this.right.get(var3 - var1);
                  var6 = this.right.minus(var3 - this.key);
                  var6 = var6.withKey(var6.key + this.key - var3);
                  IntTree var7 = this.left;
                  return rebalanced(var3, (V)var5, var7.withKey(var7.key + this.key - var3), var6);
               }
            }
         }
      }
   }

   IntTree<V> plus(long var1, V var3) {
      if (this.size == 0) {
         return new IntTree<>(var1, (V)var3, this, this);
      } else {
         long var4 = this.key;
         if (var1 < var4) {
            return this.rebalanced(this.left.plus(var1 - var4, (V)var3), this.right);
         } else if (var1 > var4) {
            return this.rebalanced(this.left, this.right.plus(var1 - var4, (V)var3));
         } else {
            return var3 == this.value ? this : new IntTree<>(var1, (V)var3, this.left, this.right);
         }
      }
   }
}
