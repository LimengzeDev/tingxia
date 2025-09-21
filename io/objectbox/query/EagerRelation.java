package io.objectbox.query;

import io.objectbox.relation.RelationInfo;

class EagerRelation<S, T> {
   public final int limit;
   public final RelationInfo<S, T> relationInfo;

   EagerRelation(int var1, RelationInfo<S, T> var2) {
      this.limit = var1;
      this.relationInfo = var2;
   }
}
