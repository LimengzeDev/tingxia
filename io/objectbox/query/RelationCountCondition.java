package io.objectbox.query;

import io.objectbox.relation.RelationInfo;

public class RelationCountCondition<T> extends QueryConditionImpl<T> {
   private final int relationCount;
   private final RelationInfo<T, ?> relationInfo;

   public RelationCountCondition(RelationInfo<T, ?> var1, int var2) {
      this.relationInfo = var1;
      this.relationCount = var2;
   }

   @Override
   void apply(QueryBuilder<T> var1) {
      var1.relationCount(this.relationInfo, this.relationCount);
   }
}
