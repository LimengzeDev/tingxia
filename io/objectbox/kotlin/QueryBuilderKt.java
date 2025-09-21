package io.objectbox.kotlin

import io.objectbox.Property
import io.objectbox.query.QueryBuilder
import io.objectbox.query.QueryBuilder.StringOrder

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.between(property: Property<T>, value1: Float, value2: Float): QueryBuilder<T> {
   var0 = var0.between(var1, (double)var2, (double)var3);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.between(property: Property<T>, value1: Int, value2: Int): QueryBuilder<T> {
   var0 = var0.between(var1, (long)var2, (long)var3);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.between(property: Property<T>, value1: Short, value2: Short): QueryBuilder<T> {
   var0 = var0.between(var1, (long)var2, (long)var3);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.equal(property: Property<T>, value: Float, tolerance: Float): QueryBuilder<T> {
   var0 = var0.equal(var1, (double)var2, (double)var3);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.equal(property: Property<T>, value: Int): QueryBuilder<T> {
   var0 = var0.equal(var1, (long)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.equal(property: Property<T>, value: Short): QueryBuilder<T> {
   var0 = var0.equal(var1, (long)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.greater(property: Property<T>, value: Float): QueryBuilder<T> {
   var0 = var0.greater(var1, (double)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.greater(property: Property<T>, value: Int): QueryBuilder<T> {
   var0 = var0.greater(var1, (long)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.greater(property: Property<T>, value: Short): QueryBuilder<T> {
   var0 = var0.greater(var1, (long)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.greaterOrEqual(property: Property<T>, value: Float): QueryBuilder<T> {
   var0 = var0.greaterOrEqual(var1, (double)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.greaterOrEqual(property: Property<T>, value: Int): QueryBuilder<T> {
   var0 = var0.greaterOrEqual(var1, (long)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.greaterOrEqual(property: Property<T>, value: Short): QueryBuilder<T> {
   var0 = var0.greaterOrEqual(var1, (long)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.inValues(property: Property<T>, values: IntArray): QueryBuilder<T> {
   var0 = var0.in(var1, var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.inValues(property: Property<T>, values: LongArray): QueryBuilder<T> {
   var0 = var0.in(var1, var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.inValues(property: Property<T>, values: Array<String>, stringOrder: StringOrder): QueryBuilder<T> {
   var0 = var0.in(var1, var2, var3);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.less(property: Property<T>, value: Float): QueryBuilder<T> {
   var0 = var0.less(var1, (double)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.less(property: Property<T>, value: Int): QueryBuilder<T> {
   var0 = var0.less(var1, (long)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.less(property: Property<T>, value: Short): QueryBuilder<T> {
   var0 = var0.less(var1, (long)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.lessOrEqual(property: Property<T>, value: Float): QueryBuilder<T> {
   var0 = var0.lessOrEqual(var1, (double)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.lessOrEqual(property: Property<T>, value: Int): QueryBuilder<T> {
   var0 = var0.lessOrEqual(var1, (long)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.lessOrEqual(property: Property<T>, value: Short): QueryBuilder<T> {
   var0 = var0.lessOrEqual(var1, (long)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.notEqual(property: Property<T>, value: Int): QueryBuilder<T> {
   var0 = var0.notEqual(var1, (long)var2);
   return var0;
}

@JvmSynthetic
public inline fun <reified T> QueryBuilder<T>.notEqual(property: Property<T>, value: Short): QueryBuilder<T> {
   var0 = var0.notEqual(var1, (long)var2);
   return var0;
}

