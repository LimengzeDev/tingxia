package kotlin.reflect.jvm.internal

import java.lang.ref.WeakReference

private class WeakClassLoaderBox(classLoader: ClassLoader) {
   public final val identityHashCode: Int
   public final val ref: WeakReference<ClassLoader>
   public final var temporaryStrongRef: ClassLoader?
      internal set

   init {
      this.ref = new WeakReference<>(var1);
      this.identityHashCode = System.identityHashCode(var1);
      this.temporaryStrongRef = var1;
   }

   public override operator fun equals(other: Any?): Boolean {
      var var2: Boolean;
      if (var1 is WeakClassLoaderBox && this.ref.get() === (var1 as WeakClassLoaderBox).ref.get()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public override fun hashCode(): Int {
      return this.identityHashCode;
   }

   public override fun toString(): String {
      var var1: ClassLoader = this.ref.get();
      if (var1 != null) {
         var var2: java.lang.String = var1.toString();
         if (var2 != null) {
            return var2;
         }
      }

      return "<null>";
   }
}
