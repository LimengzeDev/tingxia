package com.drake.net.transform

import kotlinx.coroutines.Deferred

data class DeferredTransform<T, R>(deferred: Deferred<Any>, block: (Any) -> Any) {
   public final val block: (Any) -> Any
   public final val deferred: Deferred<Any>

   init {
      this.deferred = var1;
      this.block = var2;
   }

   public operator fun component1(): Deferred<Any> {
      return this.deferred;
   }

   public operator fun component2(): (Any) -> Any {
      return this.block;
   }

   public fun copy(deferred: Deferred<Any>, block: (Any) -> Any): DeferredTransform<Any, Any> {
      return new DeferredTransform<>(var1, var2);
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this === var1) {
         return true;
      } else if (var1 !is DeferredTransform) {
         return false;
      } else {
         var1 = var1;
         if (!(this.deferred == var1.deferred)) {
            return false;
         } else {
            return this.block == var1.block;
         }
      }
   }

   public override fun hashCode(): Int {
      return this.deferred.hashCode() * 31 + this.block.hashCode();
   }

   public override fun toString(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("DeferredTransform(deferred=");
      var1.append(this.deferred);
      var1.append(", block=");
      var1.append(this.block);
      var1.append(')');
      return var1.toString();
   }
}
