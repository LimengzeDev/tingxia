package io.objectbox.query;

public class QueryThreadLocal<T> extends ThreadLocal<Query<T>> {
   private final Query<T> original;

   public QueryThreadLocal(Query<T> var1) {
      this.original = var1;
   }

   protected Query<T> initialValue() {
      return this.original.copy();
   }
}
