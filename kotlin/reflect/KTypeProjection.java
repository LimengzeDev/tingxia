package kotlin.reflect

data class KTypeProjection(variance: KVariance?, type: KType?) {
   @JvmStatic
   public KTypeProjection.Companion Companion = new KTypeProjection.Companion(null);
   @JvmStatic
   public KTypeProjection star = new KTypeProjection(null, null);

   public final val type: KType?
   public final val variance: KVariance?

   init {
      this.variance = var1;
      this.type = var2;
      var var3: Boolean;
      if (var1 == null) {
         var3 = true;
      } else {
         var3 = false;
      }

      var var4: Boolean;
      if (var2 == null) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var3 == var4) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3) {
         var var6: java.lang.String;
         if (var1 == null) {
            var6 = "Star projection must have no type specified.";
         } else {
            var var7: StringBuilder = new StringBuilder();
            var7.append("The projection variance ");
            var7.append(var1);
            var7.append(" requires type to be specified.");
            var6 = var7.toString();
         }

         throw new IllegalArgumentException(var6.toString());
      }
   }

   @JvmStatic
   fun contravariant(var0: KType): KTypeProjection {
      return Companion.contravariant(var0);
   }

   @JvmStatic
   fun covariant(var0: KType): KTypeProjection {
      return Companion.covariant(var0);
   }

   @JvmStatic
   fun invariant(var0: KType): KTypeProjection {
      return Companion.invariant(var0);
   }

   public operator fun component1(): KVariance? {
      return this.variance;
   }

   public operator fun component2(): KType? {
      return this.type;
   }

   public fun copy(variance: KVariance?, type: KType?): KTypeProjection {
      return new KTypeProjection(var1, var2);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is KTypeProjection) {
         return false;
      } else {
         var1 = var1;
         if (this.variance != var1.variance) {
            return false;
         } else {
            return this.type == var1.type;
         }
      }
   }

   public override fun hashCode(): Int {
      var var2: Int = 0;
      var var1: Int;
      if (this.variance == null) {
         var1 = 0;
      } else {
         var1 = this.variance.hashCode();
      }

      if (this.type != null) {
         var2 = this.type.hashCode();
      }

      return var1 * 31 + var2;
   }

   public override fun toString(): String {
      var var1: Int;
      if (this.variance == null) {
         var1 = -1;
      } else {
         var1 = KTypeProjection.WhenMappings.$EnumSwitchMapping$0[this.variance.ordinal()];
      }

      var var4: java.lang.String;
      if (var1 != -1) {
         if (var1 != 1) {
            if (var1 != 2) {
               if (var1 != 3) {
                  throw new NoWhenBranchMatchedException();
               }

               var var3: StringBuilder = new StringBuilder();
               var3.append("out ");
               var3.append(this.type);
               var4 = var3.toString();
            } else {
               var var5: StringBuilder = new StringBuilder();
               var5.append("in ");
               var5.append(this.type);
               var4 = var5.toString();
            }
         } else {
            var4 = java.lang.String.valueOf(this.type);
         }
      } else {
         var4 = "*";
      }

      return var4;
   }

   companion object Companion private constructor() {
      public final val STAR: KTypeProjection
         public final get() {
            return KTypeProjection.star;
         }

      internal final val star: KTypeProjection


      public fun contravariant(type: KType): KTypeProjection {
         return new KTypeProjection(KVariance.IN, var1);
      }

      public fun covariant(type: KType): KTypeProjection {
         return new KTypeProjection(KVariance.OUT, var1);
      }

      public fun invariant(type: KType): KTypeProjection {
         return new KTypeProjection(KVariance.INVARIANT, var1);
      }
   }
}
