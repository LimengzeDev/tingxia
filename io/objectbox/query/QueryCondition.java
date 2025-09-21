package io.objectbox.query;

public interface QueryCondition<T> {
   QueryCondition<T> and(QueryCondition<T> var1);

   QueryCondition<T> or(QueryCondition<T> var1);
}
