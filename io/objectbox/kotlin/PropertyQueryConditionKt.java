package io.objectbox.kotlin

import io.objectbox.query.PropertyQueryCondition
import io.objectbox.query.QueryCondition

public infix fun <T> PropertyQueryCondition<T>.alias(name: String): QueryCondition<T> {
   var var2: QueryCondition = var0.alias(var1);
   return var2;
}

