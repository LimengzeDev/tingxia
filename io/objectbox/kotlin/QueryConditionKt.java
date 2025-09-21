package io.objectbox.kotlin

import io.objectbox.query.QueryCondition

public infix fun <T> QueryCondition<T>.and(queryCondition: QueryCondition<T>): QueryCondition<T> {
   var0 = var0.and(var1);
   return var0;
}

public infix fun <T> QueryCondition<T>.or(queryCondition: QueryCondition<T>): QueryCondition<T> {
   var0 = var0.or(var1);
   return var0;
}

