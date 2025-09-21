package kotlin.properties

import kotlin.reflect.KProperty

private class NotNullVar<T> : ReadWriteProperty<Object, T> {
   private final var value: Any?


   public override operator fun getValue(thisRef: Any?, property: KProperty<*>): Any {
      if (this.value != null) {
         return this.value;
      } else {
         var1 = new StringBuilder();
         var1.append("Property ");
         var1.append(var2.getName());
         var1.append(" should be initialized before get.");
         throw new IllegalStateException(var1.toString());
      }
   }

   public override operator fun setValue(thisRef: Any?, property: KProperty<*>, value: Any) {
      this.value = (T)var3;
   }
}
