package io.objectbox.kotlin

import io.objectbox.Box
import io.objectbox.query.Query
import io.objectbox.query.QueryBuilder

public inline fun <T> Box<T>.query(block: (QueryBuilder<T>) -> Unit): Query<T> {
   var var2: QueryBuilder = var0.query();
   var1.invoke(var2);
   var var3: Query = var2.build();
   return var3;
}

