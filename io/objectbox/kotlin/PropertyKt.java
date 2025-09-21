package io.objectbox.kotlin

import io.objectbox.Property
import io.objectbox.query.PropertyQueryCondition
import java.util.Date

public infix fun <T> Property<T>.contains(value: String): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.contains(var1);
   return var2;
}

public infix fun <T> Property<T>.endsWith(value: String): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.endsWith(var1);
   return var2;
}

public infix fun <T> Property<T>.equal(value: Int): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.equal(var1);
   return var2;
}

public infix fun <T> Property<T>.equal(value: Long): PropertyQueryCondition<T> {
   var var3: PropertyQueryCondition = var0.equal(var1);
   return var3;
}

public infix fun <T> Property<T>.equal(value: String): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.equal(var1);
   return var2;
}

public infix fun <T> Property<T>.equal(value: Date): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.equal(var1);
   return var2;
}

public infix fun <T> Property<T>.equal(value: Short): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.equal(var1);
   return var2;
}

public infix fun <T> Property<T>.equal(value: Boolean): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.equal(var1);
   return var2;
}

public infix fun <T> Property<T>.equal(value: ByteArray): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.equal(var1);
   return var2;
}

public infix fun <T> Property<T>.greater(value: Double): PropertyQueryCondition<T> {
   var var3: PropertyQueryCondition = var0.greater(var1);
   return var3;
}

public infix fun <T> Property<T>.greater(value: Int): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.greater(var1);
   return var2;
}

public infix fun <T> Property<T>.greater(value: Long): PropertyQueryCondition<T> {
   var var3: PropertyQueryCondition = var0.greater(var1);
   return var3;
}

public infix fun <T> Property<T>.greater(value: String): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.greater(var1);
   return var2;
}

public infix fun <T> Property<T>.greater(value: Date): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.greater(var1);
   return var2;
}

public infix fun <T> Property<T>.greater(value: Short): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.greater(var1);
   return var2;
}

public infix fun <T> Property<T>.greater(value: ByteArray): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.greater(var1);
   return var2;
}

public infix fun <T> Property<T>.less(value: Double): PropertyQueryCondition<T> {
   var var3: PropertyQueryCondition = var0.less(var1);
   return var3;
}

public infix fun <T> Property<T>.less(value: Int): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.less(var1);
   return var2;
}

public infix fun <T> Property<T>.less(value: Long): PropertyQueryCondition<T> {
   var var3: PropertyQueryCondition = var0.less(var1);
   return var3;
}

public infix fun <T> Property<T>.less(value: String): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.less(var1);
   return var2;
}

public infix fun <T> Property<T>.less(value: Date): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.less(var1);
   return var2;
}

public infix fun <T> Property<T>.less(value: Short): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.less(var1);
   return var2;
}

public infix fun <T> Property<T>.less(value: ByteArray): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.less(var1);
   return var2;
}

public infix fun <T> Property<T>.notEqual(value: Int): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.notEqual(var1);
   return var2;
}

public infix fun <T> Property<T>.notEqual(value: Long): PropertyQueryCondition<T> {
   var var3: PropertyQueryCondition = var0.notEqual(var1);
   return var3;
}

public infix fun <T> Property<T>.notEqual(value: String): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.notEqual(var1);
   return var2;
}

public infix fun <T> Property<T>.notEqual(value: Date): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.notEqual(var1);
   return var2;
}

public infix fun <T> Property<T>.notEqual(value: Short): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.notEqual(var1);
   return var2;
}

public infix fun <T> Property<T>.notEqual(value: Boolean): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.notEqual(var1);
   return var2;
}

public infix fun <T> Property<T>.notOneOf(value: IntArray): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.notOneOf(var1);
   return var2;
}

public infix fun <T> Property<T>.notOneOf(value: LongArray): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.notOneOf(var1);
   return var2;
}

public infix fun <T> Property<T>.oneOf(value: IntArray): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.oneOf(var1);
   return var2;
}

public infix fun <T> Property<T>.oneOf(value: LongArray): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.oneOf(var1);
   return var2;
}

public infix fun <T> Property<T>.oneOf(value: Array<String>): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.oneOf(var1);
   return var2;
}

public infix fun <T> Property<T>.startsWith(value: String): PropertyQueryCondition<T> {
   var var2: PropertyQueryCondition = var0.startsWith(var1);
   return var2;
}

