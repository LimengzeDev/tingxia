package kotlin.reflect.jvm.internal.impl.types.checker;

public final class Ref<T> {
   private T value;

   public Ref(T var1) {
      this.value = (T)var1;
   }

   public final T getValue() {
      return this.value;
   }
}
