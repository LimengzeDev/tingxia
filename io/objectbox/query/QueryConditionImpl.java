package io.objectbox.query;

abstract class QueryConditionImpl<T> implements QueryCondition<T> {
   @Override
   public QueryCondition<T> and(QueryCondition<T> var1) {
      return new LogicQueryCondition.AndCondition<>(this, (QueryConditionImpl<T>)var1);
   }

   abstract void apply(QueryBuilder<T> var1);

   @Override
   public QueryCondition<T> or(QueryCondition<T> var1) {
      return new LogicQueryCondition.OrCondition<>(this, (QueryConditionImpl<T>)var1);
   }
}
