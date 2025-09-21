package io.objectbox.query;

abstract class LogicQueryCondition<T> extends QueryConditionImpl<T> {
   private final QueryConditionImpl<T> leftCondition;
   private final QueryConditionImpl<T> rightCondition;

   LogicQueryCondition(QueryConditionImpl<T> var1, QueryConditionImpl<T> var2) {
      this.leftCondition = var1;
      this.rightCondition = var2;
   }

   @Override
   void apply(QueryBuilder<T> var1) {
      this.leftCondition.apply(var1);
      long var2 = var1.internalGetLastCondition();
      this.rightCondition.apply(var1);
      this.applyOperator(var1, var2, var1.internalGetLastCondition());
   }

   abstract void applyOperator(QueryBuilder<T> var1, long var2, long var4);

   static class AndCondition<T> extends LogicQueryCondition<T> {
      AndCondition(QueryConditionImpl<T> var1, QueryConditionImpl<T> var2) {
         super(var1, var2);
      }

      @Override
      void applyOperator(QueryBuilder<T> var1, long var2, long var4) {
         var1.internalAnd(var2, var4);
      }
   }

   static class OrCondition<T> extends LogicQueryCondition<T> {
      OrCondition(QueryConditionImpl<T> var1, QueryConditionImpl<T> var2) {
         super(var1, var2);
      }

      @Override
      void applyOperator(QueryBuilder<T> var1, long var2, long var4) {
         var1.internalOr(var2, var4);
      }
   }
}
